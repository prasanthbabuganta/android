# Indriod OS System Applications

This directory contains custom applications built specifically for Indriod OS.

## Core Applications

### IndriodLauncher
The default launcher for Indriod OS featuring a clean, modern interface with extensive customization options.

**Features:**
- App drawer with search
- Widget support
- Gesture navigation
- Icon pack support
- Customizable grid size

**Location:** `packages/apps/IndriodLauncher/`

### IndriodSettings
Custom settings application for Indriod-specific features and system customization.

**Features:**
- Interface customization
- Performance tuning
- Privacy controls
- System information

**Location:** `packages/apps/IndriodSettings/`

### IndriodWallpapers
Wallpaper picker with curated Indriod-themed wallpapers.

**Location:** `packages/apps/IndriodWallpapers/`

## Planned Applications

### IndriodBrowser
Privacy-focused web browser with ad-blocking and tracking protection.

### IndriodGallery
Photo gallery app with editor integration.

### IndriodMessaging
SMS/MMS messaging application.

### IndriodDialer
Phone dialer with smart features.

### IndriodFiles
File manager application.

### IndriodCamera
Camera application with advanced features.

## Building Applications

### Build single app:
```bash
mmm packages/apps/IndriodLauncher
```

### Build all Indriod apps:
```bash
mmm packages/apps/Indriod*
```

### Install to device:
```bash
adb install -r out/target/product/generic/system/priv-app/IndriodLauncher/IndriodLauncher.apk
```

## Development

### Creating a New App

1. Create directory structure:
```bash
mkdir -p packages/apps/IndriodAppName/src/com/indriod/appname
mkdir -p packages/apps/IndriodAppName/res/values
```

2. Create `Android.mk` build file

3. Create `AndroidManifest.xml`

4. Add to `vendor/indriod/apps/apps.mk`:
```makefile
PRODUCT_PACKAGES += IndriodAppName
```

5. Build:
```bash
mmm packages/apps/IndriodAppName
```

### Code Style

Follow Android AOSP code style guidelines:
- Use 4 spaces for indentation
- Opening braces on same line
- Use meaningful variable names
- Comment complex logic

### Testing

Test apps on:
- Emulator (various screen sizes)
- Physical devices
- Different Android versions

## Integration

All Indriod apps are integrated into the build system via:
```
vendor/indriod/apps/apps.mk
```

Apps are included in system image as privileged applications.

## Permissions

Privileged apps have elevated permissions defined in:
```
vendor/indriod/config/permissions/privapp-permissions-indriod.xml
```

## Resources

- Android Developer Guide: https://developer.android.com
- AOSP Source: https://source.android.com
- Material Design: https://material.io

## License

All Indriod applications are licensed under Apache License 2.0, consistent with AOSP licensing.

---

For questions or contributions, see `/docs/CONTRIBUTING.md`
