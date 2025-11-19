# Indriod OS Wallpapers

Default wallpaper collection for Indriod OS.

## Structure

```
wallpapers/
├── default.png         # Default wallpaper (1080x1920 or higher)
├── wallpaper_01.png   # Additional wallpaper option
├── wallpaper_02.png   # Additional wallpaper option
└── README.md          # This file
```

## Specifications

- **Resolution:** 1080x1920 minimum (portrait), 2560x1440 (landscape)
- **Format:** PNG or JPEG
- **Color Space:** sRGB
- **File Size:** < 5MB per wallpaper for optimal performance

## Design Guidelines

1. Use Indriod brand colors as accents
2. Ensure good contrast for icon visibility
3. Avoid busy patterns in icon placement areas
4. Test on both light and dark icon themes

## Adding Wallpapers

To add wallpapers to the system build:

1. Place wallpaper files in this directory
2. Update `vendor/indriod/config.mk` to include them
3. Reference in IndriodWallpapers app

## Current Status

Placeholder - wallpapers to be designed and added.
