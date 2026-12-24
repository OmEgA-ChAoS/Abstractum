# Third-Party Licences & Asset Audit

This document audits all third-party libraries, derived base assets, reference mappings, and original **Abstractum** artwork included in **Abstractum** (`dev.abstractum.iconpack`).

## 1. Original Abstractum Artwork

The following assets were created specifically for **Abstractum** and are licensed under the **Apache License 2.0** (see [`LICENSE.md`](LICENSE.md)):

- **Abstractum Brand Assets:** `abstractum` icon, `app/src/main/res/mipmap-*/ic_launcher.png`, `icons/*/ic_splash_screen.png`, `app/src/main/res/drawable/abstractum_hero.png`, `abstractum_drawer.png`, and `abstractum_about.png`.
- **Original Blurred Gradient Wallpapers (`wallpapers/`):**
  - `midnight_obsidian.jpg`, `deep_indigo_mist.jpg`, `aurora_dusk.jpg`, `arctic_lavender.jpg`, `amber_horizon.jpg`, `peach_velvet.jpg`, `slate_silence.jpg`, `warm_stone.jpg` (plus thumbnails in `wallpapers/thumbs/`).
  - Programmatically generated from smooth radial colour fields, Gaussian blurs, and subtle grain — zero third-party stock images, textures, or logos.
- **Generic Category Fallback Icons (`icons/*/generic_*.png` / `icons/svgs/generic_*.svg`):** 16 original geometric category icons (`generic_app`, `generic_social`, `generic_browser`, `generic_music`, `generic_video`, `generic_camera`, `generic_gallery`, `generic_files`, `generic_finance`, `generic_shopping`, `generic_productivity`, `generic_chat`, `generic_email`, `generic_game`, `generic_tool`, `generic_system`).
- **Custom & Redesigned App Icons (115+ icons across v1.0.0–v1.2.1):** Including the 25 essential icons added in v1.2.0, the 6 recognisability upgrades (`instagram`, `vivi_music`, `twitter`, `amazon_prime_video`, `hotstar`, `snapchat`), earlier custom additions, and the high-contrast `app_manager`, `settings`, and `google_drive` redraws.

## 2. Third-Party Derived Artwork & Libraries

| Component | Source | Licence | Usage in Abstractum |
| --- | --- | --- | --- |
| **CandyBar FOSS (`3.23.0`)** | [`Donnnno/candybar-foss`](https://github.com/Donnnno/candybar-foss) | Apache-2.0 | Android icon-pack dashboard, launcher apply intents, wallpaper viewer/downloader, icon request UI, and Muzei provider. |
| **Appstract (Base Structure & Select Icons)** | [`mirrorkeydev/Appstract`](https://github.com/mirrorkeydev/Appstract), [`yangchoo/Appstract`](https://github.com/yangchoo/Appstract) | Apache-2.0 | Inherited project scaffolding, legacy `appfilter.xml` base, and select pre-existing base icons (normalized to `192×192 RGBA` for visual consistency). |
| **Lawnicons (Component Mappings Only)** | [`LawnchairLauncher/lawnicons`](https://github.com/LawnchairLauncher/lawnicons) | Apache-2.0 | Referenced solely for factual Android `ComponentInfo{package/activity}` names in `appfilter.xml`. No Lawnicons artwork is bundled. |
| **Arcticons (Component Mappings Only)** | [`Arcticons-Team/Arcticons`](https://github.com/Arcticons-Team/Arcticons) | GPL-3.0 | Referenced solely for factual Android `ComponentInfo{package/activity}` names (public package/activity identifiers). No Arcticons SVG/PNG artwork or source code is bundled. |
| **DejaVu Sans Font (Build-time Only)** | DejaVu Fonts (bundled on Linux build host) | Bitstream Vera / Public Domain | Used *only* by offline Python banner-generation scripts to rasterise text into banner PNGs; no font `.ttf` file is bundled in the APK. |

## 3. Original Application Icons (Dynamic Only — Not Bundled)

The **Compare Icons** screen (`CompareIconsActivity`) and the **Icon Request** tab retrieve original application icons dynamically from the user's device via Android `PackageManager`. **Zero** third-party copyrighted original app icons are bundled inside the repository or APK.

## 4. Legacy Upstream Files Flagged During Audit

- **11 legacy SVG↔PNG filename mismatches** inherited from upstream `Appstract` remain preserved for compatibility so no existing user icon breaks:
  - In `icons/dark` without matching SVG basename: `android_pay`, `app_logo`, `apple_music`, `candy_crush`, `google_docs`, `google_sheets`, `google_translate`, `play_newsstand`, `play_store`, `vikingnation` (plus `ic_splash_screen`).
  - Legacy SVG names without matching dark PNG basename: `androidpay`, `applemusic`, `candycrushsaga`, `docs`, `drive`, `googletranslate`, `melon`, `newsstand`, `playstore`, `sheets`.
- A stray timestamped backup SVG (`icons/svgs/lawnchair.svg.2019_10_02_15_23_54.0.svg`) was removed in v1.2.0.
- All newly added or redesigned icons follow strict `lowercase_snake_case` naming across `icons/svgs/`, `icons/light/`, and `icons/dark/`.

## 5. Trademark Disclaimer

Abstractum is an independent project by `OmEgA-ChAoS` and is **not** affiliated with, endorsed by, sponsored by, or officially connected to Google, Meta, Instagram, X, Microsoft, Amazon, Disney/JioHotstar, Spotify, Snapchat, or any other application developer or brand.

All third-party product names, company names, and trademarks belong to their respective owners and are used strictly for identification, search, and Android launcher mapping compatibility. Abstractum makes no claim of ownership over third-party trademarks and does not assert that referenced brand identities are copyright-free.
