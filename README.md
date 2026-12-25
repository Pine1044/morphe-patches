# Pine1044 Patches

> **Note:** This project is entirely vibe coded.

[![Add to Morphe](https://img.shields.io/badge/Add%20to-Morphe%20Manager-4285f4?logo=android)](https://morphe.software/add-source?github=Pine1044/morphe-patches)

Ente Photos fork of [Johnnyboy's Morphe Patches](https://github.com/0xJohnnyboy/morphe-patches). This source contains two independent patches:

- **Replace Google Photos with Ente Photos** for Pixel Camera.
- **Browse artist albums in Android Auto** for Apple Music.

Select only the patch for the app you are patching.

## Pixel Camera

Open the last photo from the Pixel Camera thumbnail in [Ente Photos](https://ente.io), using the F-Droid build of Ente Photos (`io.ente.photos.fdroid`).

The **Replace Google Photos with Ente Photos** switch is at the end of **Settings → General**. It is off by default. The standard patch provides English and French labels. When enabled, tapping the thumbnail sends the media directly to Ente Photos. Pixel Camera uses its original review flow when the switch is off, on the lock screen, or when Ente Photos cannot open the media. Ente Photos may briefly show its home screen before its viewer opens.

## Compatibility

- Morphe Manager `2.6.0` or later (bundle built with Morphe Patcher `2.9.0` stable).
- Supported builds: Pixel Camera `11.1.040.982810059.19` (version code `69703284`) and `11.3.038.1025013078.20` (version code `69858628`).
- The Ente Photos patch keeps Pixel Camera’s name and package ID (`com.google.android.GoogleCamera`). It adds a package-visibility entry for Ente Photos (`io.ente.photos.fdroid`, F-Droid build) so Android can find its viewer.
- The original Immich patch was tested in a cloned build on a Pixel 10 Pro. This Ente Photos adaptation changes the target package to `io.ente.photos.fdroid` and updates the labels; it has not been device-tested yet.
- Pixel Camera `11.3.038.1025013078.20` with Custom Looks was confirmed working with the upstream patch. The unified patch was verified locally on the original APKs. With Custom Looks enabled, the Ente Photos switch uses English labels.
- If you use the Google Play build of Ente Photos (`io.ente.photos`), change `entePhotosPackage` in `GalleryTargetPatch.kt` to that package name before building.

## Use with Morphe

1. On your phone, tap [**Add to Morphe**](https://morphe.software/add-source?github=Pine1044/morphe-patches) and confirm the source in [Morphe Manager](https://github.com/MorpheApp/morphe-manager).
2. In Morphe, enable **Expert mode**, select **Pixel Camera**, and choose an original APK or APKM for one of the supported versions above.
3. Enable **Replace Google Photos with Ente Photos**. If you want to install it alongside the Google-signed Pixel Camera, also enable the clone patch described below.
4. Apply the selected patches and install the resulting app. In Pixel Camera, open **Settings → General** and turn on **Replace Google Photos with Ente Photos**.

For **Pixel Camera 11.3 Custom Looks Beta** from the upstream `1.1.6` bundle, select **Replace Google Photos with Ente Photos** alongside Custom Looks. Custom Looks already sets the package ID to `com.google.android.GoogleCamera.morphe`. With Custom Looks enabled, the Ente Photos switch uses English labels.

### Pixel 10 photo saving and optional cloning

[Add Akshayykadam’s Pixel Camera patches to Morphe](https://morphe.software/add-source?github=Akshayykadam/Pixel-Camera)

**Pixel 10 Photo Saving Fix** is a separate upstream patch from [Akshayykadam/Pixel-Camera](https://github.com/Akshayykadam/Pixel-Camera/releases). Select it from that source if this Pixel Camera build fails to save captures on your Pixel 10 or 10 Pro. The Ente Photos patch works independently and does not bundle the fix.

On the Pixel 10 Pro used for testing, photos failed to save with only the clone patch applied. Captures saved successfully with **Pixel 10 Photo Saving Fix** and the upstream gallery patch enabled.

**Pixel Camera Clone (Non-Root)** is another optional patch from the upstream source. It changes the package to `com.google.android.GoogleCamera.morphe` so the patched APK can be installed alongside the Google-signed app. Enable it only for a side-by-side install.

To reproduce the tested setup in Morphe Manager, enable [Expert mode](https://github.com/MorpheApp/morphe-manager/blob/main/docs/patching-expert-mode.md), add both sources, and select **Replace Google Photos with Ente Photos**, **Pixel 10 Photo Saving Fix**, and **Pixel Camera Clone (Non-Root)**. The tested upstream bundle version was `1.1.3`.

## Apple Music

**Browse artist albums in Android Auto** opens the artist’s library albums from **Library → Artists**. Open an album to see its tracks in a list. Select **Play album** to play the album or tap a track to start there. The album action is localized in English and French.

Compatible Apple Music builds:

- `7.0.1` (version code `1622`)
- `7.0.2` (version code `1624`)

In Morphe Manager, add this source, choose **Apple Music**, select an original APK or APKM matching one of the compatible builds, and apply **Browse artist albums in Android Auto**. The patch was tested with Apple Music `7.0.2` on Android 17 using the Android Auto Desktop Head Unit.

## Development

Use JDK 21. No GitHub token is required; Gradle resolves the Morphe Patches plugin from the Gradle Plugin Portal and Morphe Patcher from Maven Central.

```sh
./gradlew :patches:buildAndroid
```

The build produces the Morphe patch bundle in `patches/build/libs/`. On Windows, use `gradlew.bat` instead of `./gradlew`.

Releases are built and published automatically by GitHub Actions when a `feat:` or `fix:` commit is pushed to `main`.

## License

Licensed under the GNU General Public License v3.0. See [LICENSE](LICENSE) and [NOTICE](NOTICE).

## Credits

- [0xJohnnyboy/morphe-patches](https://github.com/0xJohnnyboy/morphe-patches) is the upstream project this fork is based on.
- [Akshayykadam/Pixel-Camera](https://github.com/Akshayykadam/Pixel-Camera) provided a reference for settings injection and the optional patches used on the test device.
- [Paresh-Maheshwari/morphe-ai](https://github.com/Paresh-Maheshwari/morphe-ai) provided the APK analysis and patch development workflow.
- [Morphe Patcher](https://github.com/MorpheApp/morphe-patcher), [Morphe Manager](https://github.com/MorpheApp/morphe-manager), and [Morphe Desktop](https://github.com/MorpheApp/morphe-desktop) provide the patching toolchain.
- [google-pixel-camera-to-immich](https://github.com/skyracer2012/google-pixel-camera-to-immich) documented the Pixel Camera review intent and the gallery viewer entry point.
