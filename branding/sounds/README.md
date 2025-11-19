# Indriod OS System Sounds

System sounds and audio assets for Indriod OS.

## Structure

```
sounds/
├── notifications/      # Notification sounds
│   ├── default.ogg
│   └── ...
├── ringtones/         # Ringtone sounds
│   ├── default.ogg
│   └── ...
├── alarms/            # Alarm sounds
│   ├── default.ogg
│   └── ...
└── ui/                # UI interaction sounds
    ├── lock.ogg
    ├── unlock.ogg
    └── ...
```

## Audio Specifications

### Format
- **Primary Format:** OGG Vorbis
- **Fallback:** MP3 (for compatibility)
- **Sample Rate:** 44.1 kHz or 48 kHz
- **Bit Depth:** 16-bit minimum
- **Channels:** Stereo or Mono

### File Size Guidelines
- **Notification sounds:** < 100KB
- **Ringtones:** < 500KB
- **Alarms:** < 300KB
- **UI sounds:** < 50KB

## Design Guidelines

1. **Duration:**
   - Notifications: 0.5-2 seconds
   - Ringtones: 15-30 seconds (loopable)
   - Alarms: 15-30 seconds (loopable)
   - UI sounds: 0.1-0.5 seconds

2. **Volume:**
   - Normalize to -3dB to -6dB
   - Leave headroom for system volume control
   - Avoid clipping

3. **Style:**
   - Modern, clean tones
   - Consistent audio signature across sounds
   - Not jarring or unpleasant
   - Professional quality

## Adding Sounds

To include custom sounds in the build:

1. Create subdirectories as needed
2. Add audio files in OGG format
3. Update `vendor/indriod/config.mk`
4. Configure in system audio settings

## Current Status

Placeholder - system sounds to be created and added.
For now, Indriod OS will use default AOSP system sounds.
