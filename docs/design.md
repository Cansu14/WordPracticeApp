# Word Practice — design tokens (v1.0)

Source references (local): `design-import/foundations/Tokens.dc.html`, `design-import/components/Components.dc.html`.

## Colour tokens

Read in UI via `WordPracticeTheme.colors.<token>`. Hex values live only in `presentation/theme/WordPracticeColors.kt`.

| Token | Light | Dark | Usage |
| --- | --- | --- | --- |
| bg | `#FFF7F2` | `#1B1426` | Screen background |
| surface | `#FFFFFF` | `#261C35` | Cards, inputs, tab bar |
| surface-alt | `#F8EDF3` | `#32264A` | Disabled fills, pressed |
| border | `#F3DDE6` | `#3A2D52` | 1–1.5 px outlines |
| text-1 | `#3B2A4A` | `#FFF3F7` | Titles, headwords |
| text-2 | `#6E5A7E` | `#CDBFE0` | Labels, placeholders |
| primary | `#6C47D9` | `#B9A2FF` | Links, active tab |
| hero-button | `#FFE08A` | `#FFE08A` | Butter CTA |
| favorite | `#E8457C` | `#FF8AAE` | Hearts, errors |

Full palette includes `hero-*`, `inv-*`, `goal-*`, and `success` — see `WordPracticeColorTokens`.

## Typography

- **Fredoka SemiBold** — word hero, screen titles, card headwords (`MaterialTheme.typography.headline*`).
- **Nunito** — UI body, labels, buttons (`WordPracticeTypography`, `MaterialTheme.typography.body*` / `label*`).

Fonts: `shared/src/commonMain/composeResources/font/`.

## Spacing & radius

`WordPracticeSpacing` (4–40 dp) and `WordPracticeRadii` (`xl` 28, `pill` 26, `chip` 18). Screen side margin: **20 dp** (`WordPracticeDimens.screenHorizontal`).

## Foundation components

Use `presentation/components/foundation/` for product UI — do not restyle Material buttons/fields on auth and forms.

| Component | Use |
| --- | --- |
| `WordPracticeScreenScaffold` | Cream/plum screen background + horizontal inset |
| `WordPracticeTextField` + `WordPracticeFieldLabel` | Login/register and forms (52 dp pill, focus ring) |
| `WordPracticePrimaryButton` | Grape filled actions (52 dp) |
| `WordPracticeButterButton` | Primary save / hero CTA (56 dp butter) |
| `WordPracticeTextLink` | Inline primary links |
| `WordPracticeCircleIconButton` | Circular icon actions (back, filter, row delete) |