<p align="center">
  <img src="app/src/main/res/drawable/omega_hero.png" alt="OmEgA Icon Pack Banner" width="100%" />
</p>

# OmEgA

**Minimal geometric Android icon pack** — uniformly balanced (`192×192 RGBA`), recognisable at a glance, tuned for strong contrast on both light and dark wallpapers, paired with **8 original blurred gradient wallpapers**.

[![Latest Release](https://img.shields.io/github/v/release/OmEgA-ChAoS/OmEgA?color=5B4CE0&label=Release)](https://github.com/OmEgA-ChAoS/OmEgA/releases/latest)
[![Licence](https://img.shields.io/badge/Licence-Apache%202.0-70DD96)](LICENSE.md)
[![Package ID](https://img.shields.io/badge/Package%20ID-dev.abstractum.iconpack-2E4A62)](#installation--updates)

---

## Highlights (v1.2.0)

- **724 uniformly balanced icons** (`192×192 RGBA`) organized across **10 functional categories** (`OmEgA & Generic`, `Google`, `Social & Communication`, `Music & Entertainment`, `Banking & Payments`, `Shopping & Travel`, `Productivity`, `Browsers & Privacy`, `System & Utilities`, `More Apps`) plus an **All** tab.
- **Sharpened recognisability** on core apps that were previously overly abstract: `instagram`, `vivi_music`, `twitter` (`X`), `amazon_prime_video`, `hotstar`, and `snapchat` — preserving the signature flat-geometric + crisp monoline identity.
- **25 new essential apps** including `threads`, `bluesky`, `mastodon`, `google_meet`, `google_pay`, `hdfc_bank`, `sbi_yono`, `kotak_811`, `revolut`, `nykaa`, `vi_music`, `jiocinema`, `stremio`, `revanced`, `obsidian`, `todoist`, `microsoft_onenote`, `vivaldi`, `gitlab`, `shizuku`, `obtainium`, `aurora_store`, `tailscale`, `wireguard`, and `mullvad`.
- **16 generic category fallback icons** (`generic_app`, `generic_social`, `generic_browser`, `generic_music`, `generic_video`, `generic_camera`, `generic_gallery`, `generic_files`, `generic_finance`, `generic_shopping`, `generic_productivity`, `generic_chat`, `generic_email`, `generic_game`, `generic_tool`, `generic_system`).
- **Original vs. Themed comparison:** Long-press the **OmEgA** launcher icon → **Compare Icons** to inspect installed apps' real icons (fetched live via `PackageManager` — never bundled) side-by-side with OmEgA themed icons, generic fallbacks, and unthemed apps.
- **8 original blurred gradient wallpapers** (`1080×2400`) across dark, cool blue/purple, warm orange/pink, and neutral muted palettes — preview, apply, and download directly inside the app.
- **Unlimited icon requests** (`enable_icon_request_limit = false`) with email and non-email export options.

---

## Installation & Updates

1. Download the latest APK (`OmEgA-v1.2.0.apk`) and optional `.sha256` checksum from [**GitHub Releases**](https://github.com/OmEgA-ChAoS/OmEgA/releases/latest).
2. Install on Android 5.0+ (`minSdk = 21`, `targetSdk = 36`).
3. Apply inside **OmEgA → Apply** (or from your launcher's icon-pack settings).

### Update Continuity & Signing

- **Package ID preserved:** `applicationId = "dev.abstractum.iconpack"` (unchanged from Abstractum `v1.0.0–v1.1.1`) so future updates target the exact same app.
- **Version:** `versionCode = 4`, `versionName = "1.2.0"`.
- **Persistent CI signing:** Android only allows in-place updates when two APKs are signed with the **same signing key**. Run [`scripts/setup_signing.sh`](scripts/setup_signing.sh) once to generate a private release keystore and store it in GitHub Actions Secrets (`RELEASE_KEYSTORE_BASE64`, `RELEASE_STORE_PASSWORD`, `RELEASE_KEY_ALIAS`, `RELEASE_KEY_PASSWORD`). Never commit `.jks` / `.keystore` files.
- **Note:** If previous builds were signed with an ephemeral GitHub Actions debug keystore, the first upgrade after configuring a persistent keystore requires a one-time reinstall; every release after that updates seamlessly in place.

---

## Launcher Compatibility & Known Limitations

| Launcher | Status | Notes |
| --- | --- | --- |
| **Nova / Lawnchair / Smart / Hyperion / Niagara / Action** | Full support | Supports `appfilter.xml`, apply intents, icon search, and custom icon picker. |
| **OnePlus / OxygenOS (OnePlus 13 stock launcher)** | Partial support | Stock OxygenOS Launcher supports third-party icon packs, but caches icons aggressively and may retain default icons for certain OEM system apps until re-applied or manually edited. |
| **Android Notification Icons** | Not supported (OS limit) | No third-party icon pack on Android can replace notification/status-bar icons. Android System UI renders monochrome `setSmallIcon()` drawables supplied by each app for privacy/readability. |
| **Unsupported / Unthemed Apps** | Graceful fallback | Unthemed apps keep their original icon on your home screen/launcher rather than displaying blank or broken images. |

---

## Adding New Icons (Maintenance)

Use the helper script to normalize and validate new `192×192 RGBA` icons:

```bash
python3 scripts/add_icon.py path/to/my_app.svg --dark path/to/my_app_dark.svg
python3 scripts/add_icon.py --validate
```

- Keep all filenames in `lowercase_snake_case` matching `icons/svgs/`, `icons/light/`, and `icons/dark/`.
- Register real `ComponentInfo{package/activity}` entries in `app/src/main/res/xml/appfilter.xml` and add the drawable name to its functional category in `app/src/main/res/xml/drawable.xml`.
- Update `versionCode` and `versionName` in `app/build.gradle.kts` and `app/src/main/res/xml/themeinfo.xml`.

---

## Version History

- **v1.2.0 (`versionCode = 4`) — OmEgA:** Rebranded to OmEgA, 724 icons (+25 essentials, +16 generic fallbacks, +`omega`), 6 recognisability upgrades, 8 original gradient wallpapers, functional categories, `Compare Icons` shortcut, `THIRD_PARTY_LICENSES.md`, and persistent signing secret support.
- **v1.1.1 (`versionCode = 3`) — Abstractum:** High-contrast `app_manager` & `settings`, refreshed `google_drive`, extra Clone Phone / Phone Manager activity aliases.
- **v1.1.0 (`versionCode = 2`) — Abstractum:** Added final 5 icons and fixed bundled in-app banner drawables.
- **v1.0.0 (`versionCode = 1`) — Abstractum:** Initial custom identity, uniform 192px icon normalization, unlimited icon requests.

---

## Credits & Licensing

Licensed under the **Apache License 2.0** — see [`LICENSE.md`](LICENSE.md), [`NOTICE`](NOTICE), and [`THIRD_PARTY_LICENSES.md`](THIRD_PARTY_LICENSES.md).

- Dashboard powered by [CandyBar FOSS](https://github.com/Donnnno/candybar-foss) (Apache-2.0).
- Select base icons and structure derived from [Appstract](https://github.com/mirrorkeydev/Appstract) / [yangchoo/Appstract](https://github.com/yangchoo/Appstract) (Apache-2.0).
- Activity component mappings supplemented from [Lawnicons](https://github.com/LawnchairLauncher/lawnicons) (Apache-2.0) and [Arcticons](https://github.com/Arcticons-Team/Arcticons) (package/activity identifiers only; no artwork bundled).

*OmEgA is an independent project and is not affiliated with Google, Meta, Instagram, Microsoft, or any other app developer. Third-party trademarks belong to their respective owners.*
