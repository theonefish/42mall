# Design System Documentation: The Precision Merchant

## 1. Overview & Creative North Star
**Creative North Star: "The Architectural Atelier"**

This design system rejects the "template-heavy" clutter of traditional e-commerce. Instead, it adopts the logic of a high-end physical gallery: expansive white space, intentional asymmetry, and a focus on the "object" as the hero. We move beyond "Modern" into "Architectural" by using structural depth rather than decorative lines. 

The aesthetic is built on three pillars:
*   **Structural Clarity:** Using typography as a spatial anchor rather than just a way to deliver information.
*   **Atmospheric Depth:** Replacing borders with tonal shifts to create a sense of physical layering.
*   **Editorial Authority:** Leveraging dramatic typographic scales to guide the eye through product narratives.

By supporting both Latin and Chinese characters with equal weight, the system ensures a seamless, premium experience for a global audience, maintaining a "Clean & Professional" soul without falling into "Generic & Flat."

---

## 2. Colors: Tonal Architecture
The palette is rooted in a deep, sophisticated Blue (`primary: #0041c8`) contrasted against a palette of cool neutrals.

### The "No-Line" Rule
**Explicit Instruction:** You are prohibited from using 1px solid borders to define sections or product grids. Boundaries are established through:
1.  **Background Shifts:** Transitions between `surface` (#faf8ff) and `surface-container-low` (#f3f2ff).
2.  **Negative Space:** Using the spacing scale to create invisible boundaries.
3.  **Tonal Stacking:** Placing a `surface-container-lowest` (#ffffff) card on a `surface-container` (#ededfb) background.

### Surface Hierarchy & Nesting
Treat the UI as a series of nested "Plates." 
*   **Base:** `surface` (#faf8ff)
*   **Sectioning:** `surface-container-low` (#f3f2ff)
*   **Interactions/Cards:** `surface-container-lowest` (#ffffff)
*   **Global Navigation:** Semi-transparent `surface` with `backdrop-blur` (20px).

### The "Glass & Gradient" Rule
To elevate the experience, use **Glassmorphism** for floating UI elements (like persistent shopping carts or quick-filters). Use `surface` at 80% opacity with a blur. 
*   **Signature Polish:** For Hero CTAs and high-impact states, use a subtle linear gradient from `primary` (#0041c8) to `primary-container` (#0055ff) at a 135-degree angle. This adds "soul" and depth to an otherwise flat digital canvas.

---

## 3. Typography: Editorial Rhythm
The system uses **Plus Jakarta Sans** for high-impact display moments and **Inter** for transactional clarity. 

*   **Display & Headline (Plus Jakarta Sans):** These are the "hooks." Use `display-lg` (3.5rem) for hero sections and brand statements. The generous kerning and geometric nature of Jakarta convey a "Contemporary & Trustworthy" vibe.
*   **Body & Labels (Inter):** Inter is optimized for the high information density of e-commerce. It provides exceptional legibility for Chinese character support, ensuring that complex glyphs remain clear even at `body-sm` (0.75rem).
*   **The Hierarchy Lens:**
    *   **Product Names:** `title-lg` (#191b25).
    *   **Price Points:** `headline-sm` (#0041c8) – The blue primary color is used sparingly here to draw the eye to the conversion point.
    *   **Chinese Characters:** When rendering Chinese, increase line-height by 15% compared to Latin text to account for character density.

---

## 4. Elevation & Depth: Tonal Layering
Traditional drop shadows are often "dirty." We use **Ambient Depth**.

*   **The Layering Principle:** Avoid `elevation-1` shadows. Instead, "stack" tiers. A product card should be `surface-container-lowest` (#ffffff) resting on a `surface-container` (#ededfb) page section. This creates a soft, architectural lift.
*   **Ambient Shadows:** If a floating element (like a modal) requires a shadow, use: `0 24px 48px rgba(25, 27, 37, 0.06)`. The shadow color is a tint of the `on-surface` token, not pure black.
*   **The "Ghost Border" Fallback:** If a divider is mandatory for accessibility (e.g., in a complex data table), use `outline-variant` (#c3c5d9) at 20% opacity. It should be felt, not seen.
*   **Glassmorphism:** Use for "Quick View" overlays. Apply `surface_variant` at 70% opacity with a 16px blur to allow product colors to bleed through, making the interface feel integrated.

---

## 5. Components

### Buttons
*   **Primary:** Solid `primary` (#0041c8) with `on-primary` (#ffffff) text. Use `rounded-md` (0.375rem).
*   **Secondary:** `primary-fixed` (#dce1ff) background with `on-primary-fixed-variant` (#0039b3) text. No border.
*   **Tertiary:** Transparent background, `primary` text. Use for low-priority actions like "Learn More."

### Input Fields
*   **Styling:** Instead of a four-sided box, use a `surface-container-high` (#e7e7f5) background with a 2px bottom-only accent in `outline-variant` (#c3c5d9).
*   **States:** On focus, the bottom accent transitions to `primary` (#0041c8).

### Cards & Lists
*   **The Card Rule:** **Absolutely no divider lines.** Separate product attributes (size, color, price) using vertical rhythm and `label-md` tags.
*   **Image Handling:** Product images must have a `0.25rem` (default) corner radius to soften the "tech" feel and make it "lifestyle" friendly.

### Additional Signature Component: The "Progressive Discovery" Drawer
For Chinese language support, where information density can feel overwhelming, use side-drawers (using `surface-container-lowest`) for technical specifications. This keeps the main product page clean and editorial while providing "Professional" depth on demand.

---

## 6. Do's and Don'ts

### Do:
*   **Embrace Asymmetry:** Place product images slightly off-center in the grid to create a bespoke, high-fashion layout.
*   **Use White Space as a Tool:** Treat empty space as a "component" that provides breathing room for premium products.
*   **Prioritize Hierarchy:** Use `tertiary` (#972500) only for urgent alerts or "Limited Edition" tags to maintain the professional blue-dominant aesthetic.

### Don't:
*   **Don't use 100% Black:** Never use #000000. Use `on-surface` (#191b25) for high-contrast text.
*   **Don't use default "Drop Shadows":** They make the site look like a 2015-era template. Stick to tonal stacking.
*   **Don't crowd Chinese text:** Ensure `letter-spacing: normal` for Chinese characters; do not use the tight kerning often applied to Latin display type.