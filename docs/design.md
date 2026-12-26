# Lunch Já design

The design for the shop: brand, theme values, components and screens. Follow it exactly.
Decided on 25 December 2026. **Accessibility is a requirement, not an extra: section 9 applies to every screen.**

**The shop:** a tuck shop where people order ahead, skip the lunch queue, then collect and pay at the counter with an order number. It is a portfolio project, not a real shop.

## 1. Brand

**Name:** Lunch Já. Always written with the accent. Say "Lunch Ja" only where accents are not allowed, such as a web address.
**Line on the menu page:** Skip the queue, not lunch.
**Mood:** warm, funny and appetising, but not a carnival. The food brings the colour and the interface stays calm.
**Direction:** soft pop. Buttons and food look as if you could pick them up.

| Choice | Why | Drawback, and why it is acceptable |
| --- | --- | --- |
| Name: Lunch Já | Short, easy to remember, and says what you get | People may drop the accent. The name still reads correctly |
| Soft pop | Depth shows what can be pressed, and it suits food | Can look childish. Dark berry and few colours keep it grown up |
| Fork J logo | Hints at food without naming one dish, and is a letter of the name | A fork is a common food symbol. Making it the letter J is what makes it ours |
| Berry and honey | Berry is a food colour with strong contrast; honey pulls the eye to the next step | Honey on cream is too weak to read (about 1.6:1). So honey is only used on berry or in dark mode |
| Sansita and Figtree | Sansita is chunky and warm; Figtree is clear at small sizes | Sansita reads badly when small. It is never used below 28 px |
| Spotlight and grid menu | One big product sells; the priced grid stays quick to scan | The spotlight uses space. The grid still starts on the first desktop screen |

### Logo

| Use | File |
| --- | --- |
| Full logo on berry | `wordmark-on-dark.svg` |
| Full logo on cream | `wordmark-on-light.svg` |
| Mark alone | `mark-berry.svg`, `mark-honey.svg` |
| Browser tab | `favicon.svg`, redrawn for 16 px |
| Phone home screen | `app-icon.svg` |
| One-colour printing | `wordmark-black.svg`, `mark-black.svg` |

- Height in the header: 48 px on desktop, 28 px on phones.
- Keep free space around it equal to the width of one fork tooth or more.
- Below 28 px tall, use the mark or the favicon, not the full logo.
- Do not stretch it, tilt it, outline it, add a shadow or change its colours.
- The header logo is a link with the label "Lunch Já, home".

<details>
<summary>SVG code</summary>

Mark, berry (`#ffbb2e` for honey, `#000` for black):

```svg
<svg xmlns="http://www.w3.org/2000/svg" viewBox="40 0 440 512" role="img" aria-label="Lunch Já"><path fill="#651130" d="M235 24L241 24C249.9 24 257 31.1 257 40L257 185C257 193.3 263.7 200 272 200C280.3 200 287 193.3 287 185L287 40C287 31.1 294.1 24 303 24L309 24C317.9 24 325 31.1 325 40L325 185C325 193.3 331.7 200 340 200C348.3 200 355 193.3 355 185L355 40C355 31.1 362.1 24 371 24L377 24C385.9 24 393 31.1 393 40L393 185C393 193.3 399.7 200 408 200C416.3 200 423 193.3 423 185L423 40C423 31.1 430.1 24 439 24L445 24C453.9 24 461 31.1 461 40L461 222Q461 292 391 292L384 292L384 326Q384 362.9 372.1 393.4Q360 424.3 336.6 446.3Q314.2 467.4 283.6 478.1Q255.2 488 222 488Q166.7 488 126 458.7Q87.3 430.8 68.8 381.4Q65.7 373.3 66 364.5Q66.3 355.8 69.9 347.8Q73.6 339.8 80 333.8Q86.4 327.9 94.6 324.8Q102.7 321.7 111.5 322Q120.2 322.3 128.2 325.9Q136.2 329.6 142.2 336Q148.1 342.4 151.2 350.6Q169.7 400 222 400Q257.4 400 276.4 382.2Q296 363.7 296 326L296 292L289 292Q219 292 219 222L219 40C219 31.1 226.1 24 235 24Z"/></svg>
```

Browser tab icon:

```svg
<svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 16 16"><rect width="16" height="16" rx="3.6" fill="#651130"/><path fill="#fff0dc" d="M6 2H8V6H9V2H11V6H12V2H14V7Q14 9 12 9H11V11Q11 14 7.5 14H6Q3 14 2 11.5V10H4V10.5Q4.6 12 6.2 12H7.3Q9 12 9 10.5V9H8Q6 9 6 7Z"/></svg>
```

Full logo for berry areas. On cream, change both fills to `#651130`:

```svg
<svg xmlns="http://www.w3.org/2000/svg" viewBox="40 -790 4171 820" role="img" aria-label="Lunch Já"><path fill="#fff0dc" d="M45 -660H309V-99H470L458 0H45ZM1060 -134Q1060 -99 1067 -69Q1074 -39 1091 -10Q1073 2 1040 8.5Q1007 15 981 15Q871 15 834 -44Q807 -8 771.5 7Q736 22 687 22Q611 22 570.5 -8.5Q530 -39 515.5 -94.5Q501 -150 501 -236V-510H747V-241Q747 -137 751.5 -98Q756 -59 776 -59Q805 -59 812.5 -86.5Q820 -114 820 -162V-510H1060ZM1130 -510 1322 -522 1332 -432Q1353 -486 1395 -508Q1437 -530 1502 -530Q1594 -530 1638 -483Q1682 -436 1682 -342V-134Q1682 -99 1689 -69Q1696 -39 1713 -10Q1695 2 1664 8.5Q1633 15 1606 15Q1528 15 1485 -21Q1442 -57 1442 -131V-346Q1442 -351 1442 -383Q1442 -415 1433 -435Q1424 -455 1405 -455Q1384 -455 1377 -436Q1370 -417 1370 -385V-351V0H1130ZM1977 -270Q1977 -197 2000.5 -159.5Q2024 -122 2087 -122Q2157 -122 2196 -193Q2214 -190 2225.5 -172Q2237 -154 2237 -133Q2237 -56 2178.5 -17Q2120 22 2032 22Q1892 22 1813 -53.5Q1734 -129 1734 -268Q1734 -402 1813.5 -466Q1893 -530 2036 -530Q2129 -530 2190 -500.5Q2251 -471 2251 -398Q2251 -353 2212.5 -331Q2174 -309 2120 -309Q2074 -309 2060 -317Q2062 -357 2062 -381Q2062 -421 2055 -445Q2048 -469 2023 -469Q1995 -469 1986 -411Q1977 -353 1977 -270ZM2517 -601Q2517 -517 2509 -485Q2553 -530 2646 -530Q2740 -530 2785 -483.5Q2830 -437 2830 -342V-134Q2830 -99 2837 -69Q2844 -39 2861 -10Q2843 2 2811.5 8.5Q2780 15 2754 15Q2676 15 2633 -21Q2590 -57 2590 -131V-346Q2590 -382 2588.5 -401.5Q2587 -421 2579 -438Q2571 -455 2553 -455Q2531 -455 2524 -435Q2517 -415 2517 -381V-351V0H2277V-700L2517 -724ZM3595.8 0ZM3818.8 22Q3723.8 22 3659.8 -14Q3595.8 -50 3595.8 -129Q3595.8 -228 3691.3 -259.5Q3786.8 -291 3934.8 -291V-378Q3934.8 -421 3925.8 -446Q3916.8 -471 3886.8 -471Q3847.8 -471 3834.3 -444.5Q3820.8 -418 3820.8 -370Q3820.8 -351 3822.8 -317Q3814.8 -313 3795.3 -311Q3775.8 -309 3762.8 -309Q3708.8 -309 3670.3 -331Q3631.8 -353 3631.8 -398Q3631.8 -475 3714.3 -502.5Q3796.8 -530 3893.8 -530Q4026.8 -530 4100.8 -489.5Q4174.8 -449 4174.8 -342V-134Q4174.8 -99 4181.8 -69Q4188.8 -39 4205.8 -10Q4187.8 2 4155.3 8.5Q4122.8 15 4096.8 15Q3986.8 15 3949.8 -44Q3934.8 -9 3899.8 6.5Q3864.8 22 3818.8 22ZM3934.8 -148V-241Q3877.8 -241 3853.8 -215.5Q3829.8 -190 3829.8 -133Q3829.8 -98 3842.3 -74.5Q3854.8 -51 3882.8 -51Q3911.8 -51 3923.3 -79.5Q3934.8 -108 3934.8 -148ZM4027.8 -766Q4050.8 -753 4068.3 -729.5Q4085.8 -706 4085.8 -683Q4085.8 -656 4068.3 -640.5Q4050.8 -625 4029.3 -618Q4007.8 -611 3959.8 -599L3802.8 -564L3782.8 -618Z"/><path fill="#ffbb2e" d="M3254.4 -659.7L3263.1 -659.7C3275.6 -659.7 3285.7 -649.5 3285.7 -637L3285.7 -431C3285.7 -419.3 3295.3 -409.7 3307 -409.7C3318.8 -409.7 3328.3 -419.3 3328.3 -431L3328.3 -637C3328.3 -649.5 3338.5 -659.7 3351 -659.7L3359.6 -659.7C3372.2 -659.7 3382.3 -649.5 3382.3 -637L3382.3 -431C3382.3 -419.3 3391.8 -409.7 3403.6 -409.7C3415.4 -409.7 3424.9 -419.3 3424.9 -431L3424.9 -637C3424.9 -649.5 3435 -659.7 3447.6 -659.7L3456.2 -659.7C3468.7 -659.7 3478.9 -649.5 3478.9 -637L3478.9 -431C3478.9 -419.3 3488.4 -409.7 3500.2 -409.7C3511.9 -409.7 3521.5 -419.3 3521.5 -431L3521.5 -637C3521.5 -649.5 3531.6 -659.7 3544.1 -659.7L3552.8 -659.7C3565.3 -659.7 3575.4 -649.5 3575.4 -637L3575.4 -378.5Q3575.4 -279.1 3476 -279.1L3466.1 -279.1L3466.1 -230.8Q3466.1 -178.4 3449.2 -135.2Q3432 -91.2 3398.8 -60Q3367 -30 3323.5 -14.9Q3283.1 -0.8 3236 -0.8Q3157.5 -0.8 3099.8 -42.4Q3044.8 -82 3018.5 -152.1Q3014.1 -163.7 3014.6 -176.1Q3015 -188.6 3020.1 -199.9Q3025.3 -211.2 3034.3 -219.7Q3043.4 -228.2 3055.1 -232.5Q3066.7 -236.9 3079.1 -236.5Q3091.5 -236 3102.9 -230.9Q3114.2 -225.8 3122.7 -216.7Q3131.1 -207.6 3135.5 -196Q3161.8 -125.7 3236 -125.7Q3286.3 -125.7 3313.2 -151Q3341.1 -177.3 3341.1 -230.8L3341.1 -279.1L3331.2 -279.1Q3231.8 -279.1 3231.8 -378.5L3231.8 -637C3231.8 -649.5 3241.9 -659.7 3254.4 -659.7Z"/></svg>
```

</details>

## 2. Colours

Each colour has one job. Use the name, never the hex value, in a component.

| Name | Job | Light | Dark |
| --- | --- | --- | --- |
| `page` | Page background | `#fffaf1` | `#1d060e` |
| `tray` | Food trays, quiet buttons, lines | `#f6e3cd` | `#3a1420` |
| `tray-hover` | Quiet button on hover | `#edd3b6` | `#4d1d2c` |
| `ink` | Main text | `#3a0a1c` | `#ffeedd` |
| `muted` | Less important text | `#74495a` | `#dcb0b4` |
| `hero` | Berry areas: header, spotlight, order steps | `#651130` | `#4a1024` |
| `glow` | Light behind the spotlight food | `#96203f` | `#86203f` |
| `on-hero` | Text on berry | `#fff0dc` | `#ffeedd` |
| `action` | Main button | `#651130` | `#ffbb2e` |
| `action-hover` | Main button on hover | `#7d1a3c` | `#ffcb5c` |
| `on-action` | Text on the main button | `#fff0dc` | `#2a0613` |
| `action-icon` | Plus and number on the add button | `#ffbb2e` | `#2a0613` |
| `honey` | Main button on berry | `#ffbb2e` | same |
| `honey-hover` | The same button on hover | `#ffcb5c` | same |
| `on-honey` | Text on honey | `#3a0a1c` | `#2a0613` |
| `ok`, `ok-soft` | In stock, success | `#17703a`, `#dff0dc` | `#7fe39d`, `#12301d` |
| `warn`, `warn-soft` | Running low, price changed | `#8a4a00`, `#fdebc4` | `#ffc970`, `#3a2608` |
| `err`, `err-soft` | Sold out, mistakes | `#bf2408`, `#fde3da` | `#ffa08c`, `#431409` |
| `danger`, `danger-hover` | Button that confirms cancelling | `#bf2408`, `#a01c05` | same |
| `field` | Inside of inputs, and paper | `#ffffff` | `#2a0b16` |
| `field-line` | Input border | `#a0808a` | same |
| `ring` | Keyboard focus | `#3a0a1c` | `#ffeedd` |
| `switch-on`, `switch-off` | Switch background | `#17703a`, `#8a6873` | same |

- **Contrast** compares how light the text is with how light its background is. 1:1 is invisible, 21:1 is black on white. The standard asks for 4.5:1 for text, and 3:1 for large text, borders and icons.
- Every text pair here passes 4.5:1 in both modes, on hover and on disabled buttons too. The lowest is honey on `glow`, at 4.82:1. The input border is 3.39:1 on the page.
- **Never colour alone:** low stock, sold out, mistakes and success also have words, and an icon where there is a warning.
- **On berry:** use honey buttons. **On cream:** use berry buttons.
- **Dark mode:** follows the device until the visitor uses the switch in the footer. After that, their choice is remembered.
- **Paper stays paper:** the receipt slip has `data-theme="light"`, so it stays white in dark mode. Give it `bg-field text-ink` too, because text colour is otherwise inherited from the dark page.

## 3. Type

| Use | Font | Size | Line height |
| --- | --- | --- | --- |
| Giant word behind the spotlight | Sansita 900 | Fills the width | 0.95 |
| Page title | Sansita 900 | 56 to 68 px desktop, 40 to 44 px phone | 1.0 |
| Section title | Sansita 800 | 32 to 36 px | 1.05 |
| Sold-out stamp | Sansita 900 | 28 px | 1.0 |
| Order number on the receipt | Figtree 800 | 50 px | 1.0 |
| Product name | Figtree 800 | 21 px desktop, 18 px phone | 1.25 |
| Price | Figtree 700 | 21 px desktop, 18 px phone | 1.25 |
| Button | Figtree 800 | 19 px main, 17 px quiet | 1.25 |
| Text | Figtree 500 or 600 | 18 px | 1.45 |
| Small text | Figtree 500 to 700 | 16 px | 1.35 |

- Sansita is 900 from 40 px, and 800 from 28 to 39 px. **Below 28 px, always use Figtree.** Its strokes fill in when small. The stamp is the one exception to the weight rule.
- No text below 16 px. Set sizes in `rem`, so they follow the reader's browser setting.
- Prices and totals use `tabular-nums`, so the digits line up.
- Prices are in Namibian dollars and look like `N$30.00`. Keep the format in one function.

## 4. Shape and space

**Corner radius.** Bigger things get rounder corners. Not full ovals, because they waste space and cut into the food.

| Class | Size | Use |
| --- | --- | --- |
| `rounded-stamp` | 12 px | Stamp, number badges |
| `rounded-small` | 16 px | Quiet buttons, tabs, amount buttons |
| `rounded-control` | 20 px | Main buttons, inputs, messages |
| `rounded-tray` | 26 px | Food trays on phones |
| `rounded-tray-lg` | 32 px | Food trays on desktop, paper |
| `rounded-panel` | 40 px | Cart panel and sheet, large berry areas |

**Shadows.** Only on things you can press, or that float. Everything else is flat, so a shadow always means something.

| Class | Use |
| --- | --- |
| `shadow-raised` | Coloured buttons at rest |
| `shadow-lifted` | The same buttons on hover, moved up 2 px |
| `shadow-sunk` | Any button while pressed, moved down 1 px |
| `shadow-floating` | Cart panel, dialog |
| `drop-shadow-floating` | Paper slip, because it follows the zigzag edge |
| `drop-shadow-food` | Food pictures |

**Spacing.** Steps in px: 4, 8, 12, 16, 20, 24, 32, 48, 72. In Tailwind, divide by 4: 20 px is `p-5`.

- Page margin: 20 px on phones, 32 px from 768 px, 72 px from 1024 px.
- Widest content: 1296 px (`max-w-shop`), centred.
- Product grid: 2 columns, 3 from 768 px (`md`), 4 from 1024 px (`lg`).
- Everything you tap is at least 44 by 44 px, text links in the header and footer included. Buttons are 48 px or more.
- Heights are minimums (`min-h-15`, never `h-15`), so large text makes a button grow instead of being cut.

**Movement.** 150 ms, only on hover and press. The cart panel slides in 200 ms. If the visitor asks for less movement, nothing moves.

## 5. Tailwind theme

Tested with Tailwind 4.3.5 and Vite: it builds, both themes and the two fonts load, and the focus ring changes on berry.

```bash
npm install tailwindcss @tailwindcss/vite @fontsource/sansita @fontsource-variable/figtree
```

`src/index.css`:

```css
@import "tailwindcss";
@import "@fontsource/sansita/800.css";
@import "@fontsource/sansita/900.css";
@import "@fontsource-variable/figtree";

@custom-variant dark (&:where([data-theme="dark"], [data-theme="dark"] *));

/* 1. The colours. Light first, dark second. Components never use a hex value. */
:root,
[data-theme="light"] {
  color-scheme: light;
  --page: #fffaf1;
  --tray: #f6e3cd;
  --tray-hover: #edd3b6;
  --ink: #3a0a1c;
  --muted: #74495a;
  --hero: #651130;
  --glow: #96203f;
  --on-hero: #fff0dc;
  --action: #651130;
  --action-hover: #7d1a3c;
  --on-action: #fff0dc;
  --action-icon: #ffbb2e;
  --on-honey: #3a0a1c;
  --ok: #17703a;
  --ok-soft: #dff0dc;
  --warn: #8a4a00;
  --warn-soft: #fdebc4;
  --err: #bf2408;
  --err-soft: #fde3da;
  --field: #ffffff;
  --ring: #3a0a1c;
}

[data-theme="dark"] {
  color-scheme: dark;
  --page: #1d060e;
  --tray: #3a1420;
  --tray-hover: #4d1d2c;
  --ink: #ffeedd;
  --muted: #dcb0b4;
  --hero: #4a1024;
  --glow: #86203f;
  --on-hero: #ffeedd;
  --action: #ffbb2e;
  --action-hover: #ffcb5c;
  --on-action: #2a0613;
  --action-icon: #2a0613;
  --on-honey: #2a0613;
  --ok: #7fe39d;
  --ok-soft: #12301d;
  --warn: #ffc970;
  --warn-soft: #3a2608;
  --err: #ffa08c;
  --err-soft: #431409;
  --field: #2a0b16;
  --ring: #ffeedd;
}

/* 2. Colours that change with the theme. "inline" makes each class read the
      variable where it is used, so a light paper slip works on a dark page. */
@theme inline {
  --color-page: var(--page);
  --color-tray: var(--tray);
  --color-tray-hover: var(--tray-hover);
  --color-ink: var(--ink);
  --color-muted: var(--muted);
  --color-hero: var(--hero);
  --color-glow: var(--glow);
  --color-on-hero: var(--on-hero);
  --color-action: var(--action);
  --color-action-hover: var(--action-hover);
  --color-on-action: var(--on-action);
  --color-action-icon: var(--action-icon);
  --color-on-honey: var(--on-honey);
  --color-ok: var(--ok);
  --color-ok-soft: var(--ok-soft);
  --color-warn: var(--warn);
  --color-warn-soft: var(--warn-soft);
  --color-err: var(--err);
  --color-err-soft: var(--err-soft);
  --color-field: var(--field);
  --color-ring: var(--ring);
}

/* 3. Values that are the same in both themes. */
@theme {
  --color-honey: #ffbb2e;
  --color-honey-hover: #ffcb5c;
  --color-danger: #bf2408;
  --color-danger-hover: #a01c05;
  --color-field-line: #a0808a;
  --color-switch-on: #17703a;
  --color-switch-off: #8a6873;

  --font-display: "Sansita", serif;
  --font-sans: "Figtree Variable", system-ui, sans-serif;

  --radius-stamp: 0.75rem;
  --radius-small: 1rem;
  --radius-control: 1.25rem;
  --radius-tray: 1.625rem;
  --radius-tray-lg: 2rem;
  --radius-panel: 2.5rem;

  --shadow-raised:
    inset 0 2px 2px rgb(255 255 255 / 0.35),
    inset 0 -4px 7px rgb(0 0 0 / 0.18), 0 10px 18px -8px rgb(58 10 28 / 0.45);
  --shadow-lifted:
    inset 0 2px 2px rgb(255 255 255 / 0.4),
    inset 0 -4px 7px rgb(0 0 0 / 0.16), 0 16px 24px -8px rgb(58 10 28 / 0.5);
  --shadow-sunk: inset 0 4px 8px rgb(0 0 0 / 0.32);
  --shadow-floating: 0 26px 26px rgb(58 10 28 / 0.26);
  --drop-shadow-floating: 0 26px 26px rgb(58 10 28 / 0.26);
  --drop-shadow-food: 0 18px 14px rgb(58 10 28 / 0.28);

  --container-shop: 81rem;
}

/* 4. Rules for the whole site. */
@layer base {
  html {
    /* The fixed header and cart bar must never cover the focused item. */
    scroll-padding-block: 7rem 6rem;
  }
  body {
    background-color: var(--page);
    color: var(--ink);
    font-family: var(--font-sans);
    font-weight: 500;
  }
  button:not(:disabled) {
    cursor: pointer;
  }
  :focus-visible {
    outline: 3px solid var(--ring);
    outline-offset: 3px;
  }
  /* Windows high contrast removes our colours and shadows, so draw edges. */
  @media (forced-colors: active) {
    button,
    input,
    select,
    [data-button] {
      border: 2px solid ButtonText;
    }
    [aria-current],
    [aria-selected="true"],
    [aria-checked="true"] {
      border: 4px solid Highlight;
    }
  }
  @media (prefers-reduced-motion: reduce) {
    *,
    ::before,
    ::after {
      animation-duration: 0.01ms !important;
      animation-iteration-count: 1 !important;
      transition-duration: 0.01ms !important;
      scroll-behavior: auto !important;
    }
  }
}

/* 5. The berry area: background, text and a cream focus ring in one class. */
@utility surface-berry {
  --ring: var(--on-hero);
  background-color: var(--hero);
  background-image: radial-gradient(
    circle at 74% 60%,
    var(--glow) 0,
    var(--hero) 50%
  );
  color: var(--on-hero);
}
```

In `index.html`, inside `<head>` and before any other script. It runs before the first paint, so a dark page never flashes white:

```html
<script>
  (function () {
    var saved = null;
    try { saved = localStorage.getItem("theme"); } catch (e) {}
    var dark = saved
      ? saved === "dark"
      : matchMedia("(prefers-color-scheme: dark)").matches;
    document.documentElement.dataset.theme = dark ? "dark" : "light";
  })();
</script>
```

- The footer switch sets `document.documentElement.dataset.theme` and saves `"light"` or `"dark"` in `localStorage` under `theme`.
- Why variables: a component says `bg-action` once and both themes work. The alternative is `dark:` on every class, which is easy to forget somewhere.
- `surface-berry` sets the berry background, its text colour and a cream focus ring together.

## 6. Components

All of them: keyboard focus is a 3 px `ring` outline, 3 px away from the edge. It is never removed. Icons are drawn lines with round ends, 3 px thick, and are hidden from screen readers when there are words beside them.

### Buttons

| Type | Use | Height | Look |
| --- | --- | --- | --- |
| Main | The next step. One per screen | 60 px | `action`, raised |
| Honey | The next step, on berry | 60 px | `honey`, raised |
| Quiet | Everything else | 48 px | `tray`, flat |
| Danger | Only the button that confirms cancelling | 60 px | `danger`, white text, raised |
| Add | Plus on a product | 52 px square | `action` with `action-icon`; honey in the spotlight |

| State | What changes |
| --- | --- |
| Hover | Lighter colour, moves up 2 px, larger shadow. Danger gets darker. Quiet only changes colour |
| Focus | The ring |
| Pressed | Shadow turns inwards, moves down 1 px |
| Disabled | `tray` background, `muted` text, no shadow. On berry: see-through cream |
| Working | Spinner and one word, such as "Placing". Set `aria-busy` and ignore more clicks |

```text
main    min-h-15 px-6 py-2 rounded-control bg-action text-on-action text-[1.1875rem] font-extrabold shadow-raised
        hover:bg-action-hover hover:shadow-lifted hover:-translate-y-0.5
        active:shadow-sunk active:translate-y-px
        disabled:bg-tray disabled:text-muted disabled:shadow-none disabled:translate-y-0
honey   as main, with bg-honey text-on-honey hover:bg-honey-hover
        disabled:bg-on-hero/15 disabled:text-on-hero
quiet   min-h-12 px-6 py-2 rounded-small bg-tray text-ink text-[1.0625rem] font-extrabold
        hover:bg-tray-hover active:shadow-sunk
        disabled:bg-tray disabled:text-muted disabled:shadow-none
danger  as main, with bg-danger text-white hover:bg-danger-hover
```

- In a table row, a main button is 48 px high with the small radius.
- The add button shows the amount in the cart in place of the plus. Its label is "Add Hot Dog to cart", then "2 Hot Dog in cart, add one more".
- On touch screens there is no hover. Tailwind 4 already handles that.

### Inputs

60 px high, `field` background, 2 px `field-line` border, `rounded-control`, 20 px side padding, 19 px text. The label is always visible above it.

| State | What changes |
| --- | --- |
| Hover | Border turns `ink` |
| Focus | Border turns `ring`, plus the outline 2 px away |
| Mistake | 3 px `err` border, and an icon with a short message below |
| Disabled | `tray` background, `muted` text |

- Messages say what to do: "Add your name", "Check this number", "Name already used".
- Link the message with `aria-describedby` and set `aria-invalid`. On submit, move focus to the first mistake.
- Check when the visitor leaves the field or submits, not on every letter.
- Use `autocomplete="name"`, and `type="tel"` with `autocomplete="tel"`.
- **Choice list:** a real `<select>` with the same look and our own arrow.
- **Order number:** 76 px high, 34 px Figtree 800, wide letter spacing, capitals.
- **Amount:** minus, number, plus. At the stock limit the plus is disabled and "Only 3 left" appears.
- **Switch:** 76 by 44 px, green with a tick when on. Use a button with `role="switch"` and `aria-checked`.

### Product card

From top to bottom: tray with the food, name on its own line, then price on the left and stock on the right.

| State | What changes |
| --- | --- |
| Hover | Food moves up 10 px, name is underlined |
| Focus | Ring around the tray |
| In the cart | Plus becomes the amount |
| In the spotlight | Tray turns berry, add button turns honey |
| Running low | "Only 3 left" with a warning icon |
| Sold out | Grey faded food, stamp, "None left today", no add button. The card still opens |
| Picture missing | The fork J, faded, in the tray |
| Loading | Plain `tray` coloured shapes, same size as the real card |

- Names wrap and are never cut. Rows use CSS subgrid, so prices stay level even beside a long name.
- The name is the link; the add button is separate. Never put a button inside a link.
- The picture has an empty `alt`, because the name is right beside it.

### Stock badge

Plain text, no box. Compare with the product's own `low_stock_threshold`.

| Stock | Text | Colour |
| --- | --- | --- |
| Above the threshold | 12 left | `ok` |
| At or below it | Only 3 left, with icon | `warn` |
| 0 | None left today (menu), Sold out with icon (table) | `muted`, `err` |

### Table

A real `<table>` from 768 px up. Columns: product with picture, category, price, in stock, actions. The last heading, "Actions", is there for screen readers only.

- 2 px `tray` line between rows, no outer box. Row hover is `tray` at 45%.
- Lowest stock first. Products off the menu stay in the list with "Off the menu" under the name.
- **Restock** opens inside the row: amount, "Add 10", Cancel. Its label names the food: "Restock Chip Roll". Edit does the same. The number updates without reloading and a message confirms it.
- **On phones:** each row becomes a list item with the picture, name, stock and Restock. Tap the name to edit.

### Message

Icon and words on a soft colour, `rounded-control`, one line, **five words at most**.

| Type | Example |
| --- | --- |
| `ok` | Chip Roll: 10 added |
| `warn` | New price for Hot Dog |
| `err` | Pink Doughnut sold out |

- Shown beside the thing it is about, not in a corner.
- Success and warnings use `role="status"`; problems that stop the visitor use `role="alert"`.
- No message disappears on a timer, because some people need longer to read. Success goes at the next action. Warnings and errors stay until solved.
- Never show a raw server error.

### Smaller parts

- **Tabs:** 48 px high, small radius. Chosen is `action`; hover is `tray`. Show the count: "To pack 4".
- **Order steps:** three bars, Placed, Ready, Collected. Done steps have a filled bar and a tick, the current one a filled bar, later ones an empty outlined bar. So it works without colour. The current step has `aria-current="step"`.
- **Paper slip:** white, round top corners, zigzag bottom edge, dotted line above the total.
- **Dialog:** a real `<dialog>`. Focus moves in, Escape closes it, and focus returns to the button that opened it.

## 7. Screens

### Customer

**Header (all pages):** berry. Logo, Menu, Check my order, cart. It stays at the top while scrolling. The desktop cart button shows the total and the count: "Cart N$66.00 3". Hidden text adds "items" for screen readers.
**Phones:** no cart icon in the header. A honey "View cart" bar with count and total sits at the bottom, only when the cart has something in it.

| Screen | Address | Desktop | Phone |
| --- | --- | --- | --- |
| Menu | `/` | Berry spotlight with the chosen food in front of its giant name, then the grid | The same, stacked, 2 columns |
| Product | `/products/:slug` | The menu page with this product in the spotlight: description, price, stock, add button | The same |
| Cart | Opens over the page | Panel on the right | Sheet from the bottom |
| Checkout | `/checkout` | "Who is collecting?" form on the left, slip on the right | Form, then the order, then the button |
| Receipt | `/orders/:reference` after ordering | Paper slip on berry with the big order number, items, amounts, name and total | The same, full width |
| Check my order | `/orders` and `/orders/:reference` | Order number input, then the three steps | The same |

- **Giant word:** the product name, or only its first word when it does not fit. Decoration, so hide it from screen readers.
- **Choosing a card** changes the spotlight and the address, scrolls to the top and moves focus to the product title.
- **Many products:** 12 at a time, then "Show 8 more". The page number stays in the address, so refresh and Back work.
- **Cart:** items scroll; total and "Check out" stay in view. Opening it never moves or squeezes the page.
- **Words:** it is a "cart" before ordering and an "order" only after.
- **Checkout** has no footer. The button repeats the total: "Place order, N$66.00". The slip folds after 3 lines ("Show all 39 items") and has a Change link back to the cart.
- **Order numbers** have 4 characters and never use O, 0, I or 1.
- **Sauces and extras** come after version 1. Leave room for them between the description and the add button.

**Footer:** Menu, Check my order, Code on GitHub, Dark mode switch, "Order ahead, collect and pay at the counter." and "A portfolio project, not a real shop." No owner link. The owner uses `/owner`.

### Owner

Header: logo, Dashboard, Orders, Inventory, Customer view, Log out. On phones, the three main links sit in a row below the logo.

| Screen | Address | What is on it |
| --- | --- | --- |
| Login | `/owner/login` | Email, password, one button |
| Dashboard | `/owner` | Numbers only. Today: to pack, ready, collected, money taken. Menu: products, categories, in stock, running low, sold out. All orders: received, collected, still open, cancelled. Then a short "Restock soon" list. No charts |
| Orders | `/owner/orders` | Tabs To pack, Ready, Collected, Cancelled. "Mark ready", then mark collected once paid. Oldest first |
| Inventory | `/owner/inventory` | The table, "Add product", Edit and Restock |
| Add or edit | `/owner/products/new`, `/owner/products/:id` | Form on the left, live preview card on the right |

- **Cancelling** asks first: "Cancel order 7KQ4?", "The food goes back in stock.", with "Yes, cancel it" and "Keep it".
- **Product form:** name (40 characters), category, price, description (60 characters at most), picture web address, "Warn me at", "On the menu" switch.
- **Starting stock** appears only when adding. Later changes go through Restock, so the stock history stays true.
- **Off the menu** hides a product. There is no delete button, because old orders still need the product.

## 8. When things go wrong

| Situation | What the visitor sees |
| --- | --- |
| Loading | Shapes the same size as the real content, no jumping |
| Server waking up (over 3 seconds) | "Warming up the kitchen", "This can take a minute." |
| No connection | "No connection", "Your cart is safe.", Try again |
| Cart empty | "Nothing here yet", link to the menu |
| No products at all | "Counter is empty", "Fresh food is on its way." |
| Unknown product address | "Not on the menu", "That product is gone.", link to the menu |
| Sold out while in the cart | Crossed out, left out of the total. Check out still works for the rest |
| Price changed | "New price for Hot Dog", new total shown before ordering |
| Order button pressed twice | Button locks: "Placing your order…". The server also refuses the repeat |
| Unknown order number | "No order with that number" |
| Order cancelled | "Order cancelled.", "Nothing to pay." |
| Wrong login | "Wrong email or password". Never say which one, so nobody can find out which emails exist |
| Login about to run out | "Stay logged in?" 5 minutes before, with one button |
| Login ran out | "Please log in again". The form text is kept and comes back after login |
| Owner has no products | "No products yet", "Add the first one.", Add product |
| Nothing to pack | "All packed", "New orders show here." |
| Inventory did not load | "Stock did not load", "Nothing was changed.", Try again |

## 9. Accessibility

The target is **WCAG 2.2, level AA**, the current web standard. A screen is not finished until it passes this section.

**Already checked on the drawings (25 December):** 75 pictures (every finished light screen and component, and the ones drawn in dark) with the axe checker, plus every colour pair by calculation. All rule failures were fixed: small links, two wrong labels, missing names, step bars that relied on colour, and text under 16 px.
**Not checked yet:** anything that needs a working app, such as keyboard order, screen readers and zoom. Drawings cannot prove those, so they are tested on each real screen.

### Build rules

| Who it helps | Rule |
| --- | --- |
| Keyboard users | Everything works with Tab, Enter, Space and Escape, in the order you see it. A "Skip to menu" link comes first |
| Keyboard users | The focus ring is always visible and never hidden behind the header or the cart bar |
| Keyboard users | The cart and dialogs keep focus inside while open. On closing, focus returns to the button that opened them |
| Screen reader users | Use real `<button>`, `<a>`, `<label>`, `<table>`, `<main>`, `<nav>`. One `<h1>` per page, headings in order |
| Screen reader users | Each page has its own tab title, such as "Checkout, Lunch Já". On a page change, focus moves to the `<h1>` |
| Screen reader users | Changes are spoken: "Hot Dog added, 3 items in cart", a new total, sold out, order ready |
| Screen reader users | The order number is spoken one character at a time: "7 K Q 4" |
| Low vision | Nothing is lost at 200% text size, or at 320 px wide. The grid drops to 1 column and the header may wrap |
| Low vision | High contrast mode in Windows still shows every edge |
| Colour blindness | Colour never carries meaning alone |
| Motor difficulty | Targets of at least 44 px. Nothing needs dragging or swiping |
| Dizziness from movement | Movement stops when the device asks for less |
| Memory and attention | Short words, no time limit for customers, the cart is never lost, and nothing is asked twice |
| Memory and attention | Login fields allow pasting and password managers. No puzzles |
| Everyone | `<html lang="en">`, so a screen reader uses the right voice |

### Test for every screen

1. **Automatic:** axe runs in the browser tests on every pull request. Any failure blocks the merge. It finds only part of the problems, so steps 2 to 5 are not optional.
2. **Keyboard:** put the mouse away and finish the task.
3. **Screen reader:** NVDA on Windows (free), and TalkBack or VoiceOver on a phone.
4. **Zoom:** 200% and 400% in the browser, and 320 px wide.
5. **Settings:** dark mode, less movement, and Windows high contrast.

## 10. What the design added to the shop plan

All of this is in the updated plan of 25 December.

1. Names are 40 characters at most, checked in the form **and** on the server. Descriptions are 60 at most.
2. The server refuses a repeated checkout.
3. If a price changed, the customer sees the new total before ordering.
4. Customers can check an order: a public `GET /api/orders/{reference}`. It returns status, items and total, **never the name or phone**. Limit how often it can be called, because 4 characters give only about a million codes.
5. The orders screen, product form and dashboard are in the first release. Without the orders screen, nobody can mark an order ready.
6. The owner can stay logged in with one button, so the login needs a renewal address in the API.
7. The dashboard needs its numbers from the server, so it needs one more owner-only address in the API.
8. Dark mode.

## 11. Product pictures

All 20 products have one, in `food/menu/`. Copy the folder to `web/public/food/`. Each is a see-through WebP of 20 to 65 KB, named after the product's slug, such as `hot-dog.webp`.

| Hot food | Sweet treats | Drinks | Snacks |
| --- | --- | --- | --- |
| Hot Dog | Pink Doughnut | Orange Soda | Salted Chips |
| Chip Roll | Choc Doughnut | Still Water | Chilli Chips |
| Cheeseburger | Blueberry Muffin | Apple Juice | Popcorn |
| Pizza Slice | Choc Chip Cookie | Iced Tea | Red Apple |
| Cheese Toastie | Ice Lolly | Hot Chocolate | Bananas |

- They are original 3D models made for this shop, so there is no licence to worry about.
- New pictures: see-through background, light from the top left, seen slightly from above.
- Give the `<img>` its `width` and `height`, so nothing jumps while it loads. Use `loading="lazy"` below the first row.
