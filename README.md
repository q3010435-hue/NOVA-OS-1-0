# NOVA — iPhone-style Android launcher

A native Android launcher starter for Huawei Y7 Prime 2019 (DUB-LX1, Android 8.1 / API 27). It keeps Android as the operating system and provides a clean iPhone-inspired home screen and app library.

## Build the APK on GitHub (no Android Studio required)
1. Create a new **public or private** repository on GitHub named `NOVA`.
2. Upload the contents of this folder to the repository root (make sure `.github/workflows/build-apk.yml` is included).
3. Open the repository's **Actions** tab and select **Build NOVA APK**.
4. Press **Run workflow**. Wait for the run to finish with a green check.
5. Open that run, scroll to **Artifacts**, and download `NOVA-debug-APK`.
6. Extract the downloaded ZIP; install `app-debug.apk` on the Huawei phone. Android may ask you to allow installation from the browser/file manager you used. Only install the APK you built from your own repository.

A build also runs automatically after pushing commits to `main` or `master`.

## Included
- Home screen with clock/date and simple neutral styling
- App shortcuts and app library
- Search installed apps
- Launch installed apps and Android system settings
- GitHub Actions workflow that builds and uploads a debug APK

## Important limitations
- This is a launcher, not a replacement operating system or iOS port.
- Android's lock screen, notification shade, incoming-call UI and system control center remain Android-owned; an ordinary launcher cannot fully replace them.
- Dynamic Island shown here is a visual NOVA label only, not a system-level live activity feature.
- The project is configured for Android 8.0+ (min API 26), including the target Huawei device. It has not been tested on the physical phone in this workspace.
- GitHub Actions produces a **debug APK**. Do not distribute it as a signed release build without setting up a proper release signing key.
