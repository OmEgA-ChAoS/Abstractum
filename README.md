<p align="center">
  <img src="app/src/main/res/drawable/abstractum_hero.png" alt="Abstractum Icon Pack Banner" width="100%" />
</p>

# Abstractum

**Minimal geometric Android icon pack** — uniformly balanced (`192×192 RGBA`), recognisable at a glance, tuned for strong contrast on both light and dark wallpapers, paired with **8 original blurred gradient wallpapers**.

[![Latest Release](https://img.shields.io/github/v/release/OmEgA-ChAoS/Abstractum?color=5B4CE0&label=Release)](https://github.com/OmEgA-ChAoS/Abstractum/releases/latest)
[![Licence](https://img.shields.io/badge/Licence-Apache%202.0-70DD96)](LICENSE.md)
[![Package ID](https://img.shields.io/badge/Package%20ID-dev.abstractum.iconpack-2E4A62)](#installation--updates)

---

## Highlights (v1.2.2)

- **Restored Abstractum identity & frameless DNA:** App name, launcher icon, splash screen, banners, and metadata are all **Abstractum**, and key icons (`instagram`, `vivi_music`, `vi_music`, `twitter`, `amazon_prime_video`, `hotstar`, `snapchat`, `revanced`, `threads`, `bluesky`, `jiocinema`) use Abstractum's unboxed geometric + overflowing monoline style.
- **Pack-wide contrast & optical size balance:** **727 icons** (`192×192 RGBA`) tuned for crisp white-stroke-vs-fill contrast (including `termux`, `whatsapp`, `flipkart`, `filemanager`, `alexa`, `kindle`, `spotify`, `camera`, etc.) and perceptually balanced sizes across squares, circles, triangles, and open glyphs.
- **Distinct variant/mod app icons:** Separate icons for `youtube_morphe`, `youtube_vanced`, `youtube_music_vanced`, and `myinsta` alongside stock `youtube`, `youtube_music`, and `instagram`.
- **10 functional categories** (`Abstractum & Generic`, `Google`, `Social & Communication`, `Music & Entertainment`, `Banking & Payments`, `Shopping & Travel`, `Productivity`, `Browsers & Privacy`, `System & Utilities`, `More Apps`) plus an **All** tab.
- **Sharpened recognisability** on core apps: `instagram`, `vivi_music`, `twitter` (`X`), `amazon_prime_video`, `hotstar`, and `snapchat` — preserving the signature flat-geometric + crisp monoline style.
- **25 new essential apps** including `threads`, `bluesky`, `mastodon`, `google_meet`, `google_pay`, `hdfc_bank`, `sbi_yono`, `kotak_811`, `revolut`, `nykaa`, `vi_music`, `jiocinema`, `stremio`, `revanced`, `obsidian`, `todoist`, `microsoft_onenote`, `vivaldi`, `gitlab`, `shizuku`, `obtainium`, `aurora_store`, `tailscale`, `wireguard`, and `mullvad`.
- **16 generic category fallback icons** (`generic_app`, `generic_social`, `generic_browser`, `generic_music`, `generic_video`, `generic_camera`, `generic_gallery`, `generic_files`, `generic_finance`, `generic_shopping`, `generic_productivity`, `generic_chat`, `generic_email`, `generic_game`, `generic_tool`, `generic_system`).
- **Original vs. Themed comparison:** Long-press the **Abstractum** launcher icon → **Compare Icons** to inspect installed apps' real icons (fetched live via `PackageManager` — never bundled) side-by-side with Abstractum themed icons, generic fallbacks, and unthemed apps.
- **8 original blurred gradient wallpapers** (`1080×2400`) across dark, cool blue/purple, warm orange/pink, and neutral muted palettes — preview, apply, and download directly inside the app.
- **Unlimited icon requests** (`enable_icon_request_limit = false`) with email and non-email export options.

---

## Installation & Updates

1. Download the latest APK (`Abstractum-v*.apk`) and optional `.sha256` checksum from [**GitHub Releases**](https://github.com/OmEgA-ChAoS/Abstractum/releases).
2. Install on Android 5.0+ (`minSdk = 21`, `targetSdk = 36`).
3. Apply inside **Abstractum → Apply** (or from your launcher's icon-pack settings).

### Update Continuity & Signing

- **Package ID preserved:** `applicationId = "dev.abstractum.iconpack"` across all releases.
- **Why earlier releases showed "App not installed":** Releases `v1.0.0`, `v1.1.0`, `v1.1.1`, and `v1.2.0` were each built in GitHub Actions without persistent keystore secrets, so Gradle signed each APK with a different throwaway `Android Debug` certificate. Android blocks installing an APK signed with a different key over an existing installation.
- **Persistent CI signing:** Run [`scripts/setup_signing.sh`](scripts/setup_signing.sh) once to generate a private release keystore and store it in GitHub Actions Secrets (`RELEASE_KEYSTORE_BASE64`, `RELEASE_STORE_PASSWORD`, `RELEASE_KEY_ALIAS`, `RELEASE_KEY_PASSWORD`). The workflow now refuses to publish a GitHub Release unless persistent signing secrets are configured. Never commit `.jks` / `.keystore` files.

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

---

## Version History

- **v1.2.2 (`versionCode = 6`) — Abstractum:** Pack-wide internal contrast polish (Termux, WhatsApp, Flipkart, File Manager, Alexa, Kindle, Spotify, Camera & more), restored frameless overflowing-line DNA across key v1.2 icons, optical size balancing (`141–174px` range, median `154px`), and 4 distinct variant/mod app icons (`youtube_morphe`, `youtube_vanced`, `youtube_music_vanced`, `myinsta` — 727 icons total). Seamless in-place update over `v1.2.1`.
- **v1.2.1 (`versionCode = 5`) — Abstractum:** First release signed with the permanent release keystore; restored Abstractum app branding, launcher icon, splash, banners, and repository name while keeping all 723 icons, 6 recognisability upgrades, 16 generic fallbacks, 8 wallpapers, functional categories, and Compare Icons.
- **v1.2.0 (`versionCode = 4`) — *[Superseded]*:** Incorrectly branded as `OmEgA` and signed with an ephemeral debug keystore. Preserved for history only.
- **v1.1.1 (`versionCode = 3`) — Abstractum:** High-contrast `app_manager` & `settings`, refreshed `google_drive`, extra Clone Phone / Phone Manager activity aliases.
- **v1.1.0 (`versionCode = 2`) — Abstractum:** Added final 5 icons and fixed bundled in-app banner drawables.
- **v1.0.0 (`versionCode = 1`) — Abstractum:** Initial custom identity, uniform 192px icon normalization, unlimited icon requests.

---

## Credits & Licensing

Licensed under the **Apache License 2.0** — see [`LICENSE.md`](LICENSE.md), [`NOTICE`](NOTICE), and [`THIRD_PARTY_LICENSES.md`](THIRD_PARTY_LICENSES.md).

- Dashboard powered by [CandyBar FOSS](https://github.com/Donnnno/candybar-foss) (Apache-2.0).
- Select base icons and structure derived from [Appstract](https://github.com/mirrorkeydev/Appstract) / [yangchoo/Appstract](https://github.com/yangchoo/Appstract) (Apache-2.0).
- Activity component mappings supplemented from [Lawnicons](https://github.com/LawnchairLauncher/lawnicons) (Apache-2.0) and [Arcticons](https://github.com/Arcticons-Team/Arcticons) (package/activity identifiers only; no artwork bundled).

*Abstractum is an independent project by `OmEgA-ChAoS` and is not affiliated with Google, Meta, Instagram, Microsoft, or any other app developer. Third-party trademarks belong to their respective owners.*
