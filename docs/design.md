# Word Practice — design tokens

## §7 Colour tokens

| Token | Light | Dark | Usage |
| --- | --- | --- | --- |
| page | `#F6F7FB` | `#0E1016` | Screen background |
| card | `#FFFFFF` | `#181B24` | Raised surfaces |
| ink | `#12131A` | `#F2F3F7` | Primary text |
| ink2 | `#5C6070` | `#A8ADBD` | Secondary text |
| accent | `#3D6BF5` | `#3D6BF5` | Primary actions |
| accentText | `#3D6BF5` | `#8FAEFF` | Links, emphasis |
| onAccent | `#FFFFFF` | `#0E1016` | Text on accent fill |
| outline | `#E2E5EE` | `#2A2F3D` | Dividers, borders |
| danger | `#D23B3B` | `#FF6B6B` | Errors |

Read tokens in UI via `WordPracticeTheme.colors.<token>`. Hex lives only in `presentation/theme/WordPracticeColors.kt`.