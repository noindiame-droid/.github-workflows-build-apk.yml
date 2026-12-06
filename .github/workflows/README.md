# Minecraft FPS Helper (Android)

A small, standalone Android helper for safe Minecraft performance tuning. It does not patch Minecraft, change game assets, disable particles/animations automatically, or promise a specific FPS gain.

## Build on GitHub from your phone

1. Download and extract this ZIP on your phone.
2. Open GitHub in your browser and create a repository named `Minecraft-FPS-Booster`.
3. In the repository, choose **Add file → Upload files**.
4. Upload the extracted project contents (including the hidden `.github` folder). If your phone's file picker hides dot-folders, enable hidden files or upload `.github/workflows/build-apk.yml` separately using GitHub's web editor.
5. Commit the files to the `main` branch.
6. Open the repository's **Actions** tab. Select **Build Minecraft FPS Helper APK** and tap **Run workflow** if it has not started automatically.
7. Open the completed workflow run, scroll to **Artifacts**, and download `Minecraft-FPS-Helper-debug`.
8. Extract the downloaded artifact ZIP; install `app-debug.apk`. Android may ask you to allow installation from your browser or file manager.

## Notes

- Requires Android 6.0 or newer; designed to build with JDK 17 and Gradle 8.9.
- This is a debug APK, not a Play Store release. For wider distribution, create a signed release build.
- The helper's quick action opens Android's app details for the standard Minecraft package ID. If your Minecraft installation uses a different package ID, that shortcut may not find it.
