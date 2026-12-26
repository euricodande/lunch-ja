# Lunch Já: product spec

A tuck shop where customers order ahead and collect with an order number, and a private area where the owner manages stock and orders. This file decides what gets built. [design.md](design.md) decides how it looks.

## Overview

**Stack:** Java 25 and Spring Boot 4.2, PostgreSQL, Docker, React with TypeScript and Tailwind (Vite). One repo with two folders, `api/` and `web/`.

**Users**

- **Customer:** no account, so no row in `users`. Browses, fills a cart and types a name and phone number at checkout. Those two values are saved on the order. The customer collects and pays in the shop.
- **Owner:** has a row in `users` and logs in. Manages products, stock and orders.

**Must have**

- Product list with pages, plus a product page (the API also supports search and a category filter). The list shows 12, then a “Show more” button; the page number stays in the address
- Cart kept in the browser, and checkout with name and phone number
- Owner login, with every inventory endpoint protected
- Product create, edit and archive through the API
- Stock changes recorded as a history, never as a silent edit
- Inventory screen with stock levels and restock; adjustments and the low-stock list through the API
- Orders that can never sell more than what is in stock
- Order list and status changes through the API, and an orders screen where the owner marks orders ready, collected or cancelled
- A public page where customers check an order by its number: placed, ready, collected or cancelled
- Add and edit products on screen, with a live preview
- Owner dashboard with plain numbers, no charts
- Dark mode: follows the device, with a switch in the footer
- Accessibility to WCAG 2.2, level AA, on every screen
- Sales report through the API: revenue and units sold per day, plus top products

**Extras, only if there is time**

- Stock adjustments and low-stock filter on the inventory screen
- Sales report screen
- Search box and category filter on the storefront

**Out of scope for version 1**

| Left out | Why |
| --- | --- |
| Customer accounts and preferences | Need sign-up, password reset and more personal data to protect; a reservation needs only a name and phone number |
| More than one shop | Every table and query would need a shop id and strict separation between shops |
| Staff accounts | One role is enough to learn login and protected routes |
| Online payments and delivery | Need a payment provider, refunds and address handling; customers pay on collection |
| Image uploads | Need separate file storage plus size and type checks; an image URL shows the same result |
| Email and SMS | Need an outside provider, and Render’s free plan blocks the usual email ports |
| Barcode scanning | Needs camera access and barcode data for every product |
| Offline mode | Needs a local copy of the data, a queue of changes, and rules for when two devices sold the same item |
| Batches and expiry dates | Change how every sale picks its stock, so they come soon after version 1 |

### Data model

Every table has an `id` primary key that the database generates. **FK** marks a foreign key, which points to the `id` of another table. Money is stored as whole cents, because floating-point numbers cannot hold values like 0.10 exactly and totals drift.

| Table | Columns | Rules |
| --- | --- | --- |
| `users` | id, full\_name, email, password\_hash, role, created\_at | Email unique; only the role `OWNER` exists for now |
| `categories` | id, name, slug | Slug unique; add a description only if a screen shows it |
| `products` | id, category\_id (FK to `categories`), name, slug, description, price\_cents, image\_url, stock\_quantity, low\_stock\_threshold, active, created\_at, updated\_at | Slug unique; name at most 40 characters, description at most 60; the database rejects negative stock; archived means `active = false` |
| `stock_movements` | id, product\_id (FK to `products`), order\_id (FK to `orders`, optional), user\_id (FK to `users`, optional), type, quantity\_change, note, created\_at | Rows are only added, never edited or deleted, so there is no updated\_at; a mistake is fixed with a new `ADJUSTMENT` |
| `orders` | id, reference, checkout\_key, customer\_name, customer\_phone, status, total\_cents, created\_at, updated\_at, collected\_at | Reference and checkout\_key unique; collected\_at stays empty until the order is collected |
| `order_items` | id, order\_id (FK to `orders`), product\_id (FK to `products`), product\_name, unit\_price\_cents, quantity | Copies name and price at the time of sale, so old orders stay correct when the product is renamed or its price changes |

### What the terms mean

- **slug:** the readable, unique part of a web address. The product “Still Water 1 L” has the slug `still-water-1l`, so its page is `/products/still-water-1l`. Categories work the same way.
- **low\_stock\_threshold:** the number at or below which a product appears in the low-stock list. Each product has its own.
- **stock\_movements:** the history of why stock changed. `stock_quantity` says how many there are now; the movements explain how it got there.
- **quantity\_change:** how much one movement adds or removes, such as `+24` or `-2`.
- **note:** an optional reason in the owner’s words, such as “2 bottles broken”.
- **reference:** the short code a customer shows at collection, such as `7KQ4`. It has 4 random characters and never uses O, 0, I or 1, because they look alike. That gives about a million codes, so it hides how many orders there are, but somebody could still try codes until one works. That is why the public order page never shows a name or phone, and why its address allows only a few tries per minute.
- **checkout\_key:** a random id that the browser makes once for each checkout. If the same key arrives twice, because of a double press or a bad connection, the API returns the first order and does not create a second one.

| Movement type | When it is used | quantity\_change | Order | User |
| --- | --- | --- | --- | --- |
| `RESTOCK` | New stock arrives | Positive | Empty | Owner |
| `SALE` | A customer places an order | Negative | Set | Empty |
| `ADJUSTMENT` | A count was wrong, or items broke or were lost | Either | Empty | Owner |
| `RETURN` | The owner cancels an order | Positive | Set | Owner |

### Order status

- `PENDING`: the order is placed and its stock is already taken off the shelf count.
- `READY`: the owner has packed it.
- `COLLECTED`: the customer has paid and taken it. This is final.
- `CANCELLED`: the stock goes back. This is final.

Only the owner can cancel, from `PENDING` or `READY`. Cancelling after `READY` covers customers who never come.

### Demo products

Four categories, five products each. Pictures are in `web/public/food/`, named after the slug, so `image_url` is `/food/hot-dog.webp`. Prices are in Namibian dollars.

| Category | Name | Slug | Price | Description | Stock |
| --- | --- | --- | --- | --- | --- |
| Hot food | Hot Dog | `hot-dog` | N$30.00 | Mustard and crisp lettuce | 12 |
| Hot food | Chip Roll | `chip-roll` | N$25.00 | Fresh chips, tomato sauce | 3 |
| Hot food | Cheeseburger | `cheeseburger` | N$45.00 | Beef, cheese, lettuce and tomato | 14 |
| Hot food | Pizza Slice | `pizza-slice` | N$24.00 | Pepperoni, cheese and basil | 9 |
| Hot food | Cheese Toastie | `cheese-toastie` | N$22.00 | Ham and melted cheese | 11 |
| Sweet treats | Pink Doughnut | `pink-doughnut` | N$18.00 | Iced, with sprinkles | 8 |
| Sweet treats | Choc Doughnut | `choc-doughnut` | N$18.00 | Dark icing, with sprinkles | 10 |
| Sweet treats | Blueberry Muffin | `blueberry-muffin` | N$20.00 | Baked this morning | 7 |
| Sweet treats | Choc Chip Cookie | `choc-chip-cookie` | N$12.00 | Big, with dark chocolate | 18 |
| Sweet treats | Ice Lolly | `ice-lolly` | N$10.00 | Berry, orange and pineapple | 15 |
| Drinks | Orange Soda | `orange-soda` | N$16.00 | 330 ml, cold | 0 |
| Drinks | Still Water | `still-water` | N$11.00 | 500 ml, cold | 24 |
| Drinks | Apple Juice | `apple-juice` | N$15.00 | 250 ml, cold | 16 |
| Drinks | Iced Tea | `iced-tea` | N$17.00 | Lemon and mint, 350 ml | 10 |
| Drinks | Hot Chocolate | `hot-chocolate` | N$20.00 | Whipped cream, marshmallows | 12 |
| Snacks | Salted Chips | `salted-chips` | N$14.00 | Crunchy, 45 g | 20 |
| Snacks | Chilli Chips | `chilli-chips` | N$14.00 | Hot and crunchy, 45 g | 9 |
| Snacks | Popcorn | `popcorn` | N$12.00 | Salted, 60 g | 15 |
| Snacks | Red Apple | `red-apple` | N$8.00 | Crisp and sweet | 20 |
| Snacks | Bananas | `bananas` | N$10.00 | Two, ripe | 13 |

`low_stock_threshold` is 5 for all of them.

One product runs low and one is sold out on purpose, so the demo shows both states.

### What counts as a sale

Only `COLLECTED` orders count in the sales report, because customers pay when they collect. `PENDING` and `READY` orders are not paid yet, and `CANCELLED` orders never were.

- A sale belongs to the day in `collected_at`, not the day the order was placed. Days follow the shop’s time zone, `Africa/Windhoek`.
- Revenue uses the prices saved in `order_items`, so later price changes do not alter past reports.
- Do not build the report from `SALE` stock movements. Those are written when an order is placed, before anyone has paid.

### API outline

| Method and path | Access | Purpose |
| --- | --- | --- |
| `GET /api/categories` | Public | List categories |
| `GET /api/products?search=&category=&page=&size=` | Public | Active products, one page at a time |
| `GET /api/products/{slug}` | Public | One product |
| `POST /api/orders` | Public | Reserve an order; `409` if stock is too low or a price changed; the same `checkout_key` returns the first order again |
| `GET /api/orders/{reference}` | Public | Status, items and total. Never the name or phone. Limited tries per minute |
| `POST /api/auth/login` | Public | Returns a token that lasts one hour |
| `POST /api/auth/renew` | Owner | Swaps a valid token for a new one, for the “Stay logged in?” button |
| `GET /api/admin/products?lowStock=true` | Owner | Inventory list, archived products included |
| `POST /api/admin/products` | Owner | Create a product |
| `PUT /api/admin/products/{id}` | Owner | Edit or archive a product |
| `POST /api/admin/products/{id}/stock-movements` | Owner | Restock or adjust |
| `GET /api/admin/products/{id}/stock-movements` | Owner | Stock history |
| `GET /api/admin/orders?status=` | Owner | List orders |
| `PATCH /api/admin/orders/{id}/status` | Owner | Change the order status, including cancelling |
| `GET /api/admin/dashboard` | Owner | The numbers for the dashboard, in one answer |
| `GET /api/admin/reports/sales?from=&to=` | Owner | Revenue and units sold per day, plus the top 5 products by units |

### Decisions already made

- **Login:** a signed token (JWT) checked by Spring Security’s own support. The web app keeps it in memory only, so refreshing the page means logging in again. An HttpOnly cookie is a good upgrade after version 1.
- **Overselling:** the order transaction locks the product rows, always in id order, before it checks stock.
- **Prices:** the API always charges the database price. The browser also sends the total the customer saw. If it is different, nothing is ordered: the API answers `409` with the new prices, and the customer sees the new total before trying again.
- **Accessibility:** the target is WCAG 2.2 level AA. Section 9 of [design.md](design.md) has the rules and the test for every screen. axe runs in the browser tests on every pull request.
- **Dark mode:** every colour is a named variable with a light and a dark value, so no screen needs extra work.
- **Database changes:** only through Flyway migration files, never by hand and never by letting Hibernate change tables.
