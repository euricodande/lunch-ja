# Lunch Já

Skip the queue, not lunch. A tuck shop where customers order ahead, then collect and pay at the counter with an order number. The owner manages stock and orders in a private area.

A portfolio project, not a real shop. **Status:** in development.

## What it does

- **Customers** browse the menu, fill a cart, order without an account and check their order by its number.
- **The owner** logs in to manage products, restock and move orders from placed to collected.
- Orders can never sell more than what is in stock.
- Every screen targets WCAG 2.2, level AA.

## Built with

Java 25, Spring Boot 4.2, PostgreSQL, Docker, React, TypeScript, Tailwind CSS

## Where things are

| Path | What is in it |
| --- | --- |
| `api/` | Spring Boot API |
| `web/` | React web app |
| [docs/spec.md](docs/spec.md) | Scope, data model, API and decisions |
| [docs/design.md](docs/design.md) | Colours, type, components, screens and accessibility |

## Run it locally

You need Java 25 and Docker. Copy `.env.example` to `.env` and choose a password in it. Then:

```bash
docker compose up -d --wait
cd api
./mvnw spring-boot:run "-Dspring-boot.run.profiles=dev"
```
To run the API as the same Docker image that runs online: `docker compose --profile api up -d --build`

## How work flows

Each ticket gets a branch and a pull request into `develop`. When it works on staging, `develop` goes into `main`, which is production.