# Indriod Launcher

The default launcher application for Indriod OS.

## Features

- Clean, modern interface
- App drawer with search
- Widget support
- Customizable home screen
- Gesture navigation support
- Icon pack support
- Wallpaper picker
- Performance optimized

## Building

```bash
mmm packages/apps/IndriodLauncher
```

## Structure

```
IndriodLauncher/
├── src/                      # Java source code
│   └── com/indriod/launcher/
│       ├── LauncherActivity.java
│       ├── IndriodLauncherApplication.java
│       └── SettingsActivity.java
├── res/                      # Resources
│   ├── values/              # Strings, colors, styles
│   ├── layout/              # XML layouts
│   └── mipmap-*/            # App icons
├── Android.mk               # Build configuration
└── AndroidManifest.xml      # App manifest
```

## Development

To modify the launcher:

1. Edit source files in `src/`
2. Update resources in `res/`
3. Rebuild: `mmm packages/apps/IndriodLauncher`
4. Install: `adb install -r out/target/product/generic/system/priv-app/IndriodLauncher/IndriodLauncher.apk`

## Customization

The launcher can be customized through:
- System overlays in `vendor/indriod/overlay/`
- Resource values in `res/values/`
- Build configuration in `Android.mk`

## License

Apache License 2.0
