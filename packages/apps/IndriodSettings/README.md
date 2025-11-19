# Indriod Settings

Custom settings app for Indriod OS-specific features and customization.

## Features

- Status bar customization
- Quick settings configuration
- Navigation options
- Performance settings
- Battery optimization
- Privacy Guard
- System information

## Building

```bash
mmm packages/apps/IndriodSettings
```

## Integration

This app provides Indriod-specific settings that complement the standard Android Settings app. It can be launched from:
- App drawer
- Settings app (Indriod section)
- Intent: `com.indriod.settings.ACTION`

## Structure

```
IndriodSettings/
├── src/
│   └── com/indriod/settings/
│       └── IndriodSettingsActivity.java
├── res/
│   ├── values/
│   ├── layout/
│   └── xml/
└── Android.mk
```

## License

Apache License 2.0
