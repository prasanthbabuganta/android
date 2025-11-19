# Indriod OS Boot Animation

The boot animation is displayed when the device powers on, providing visual feedback during system startup.

## Structure

```
bootanimation/
├── desc.txt           # Animation descriptor
├── part0/            # Initial animation loop (logo fade-in)
│   └── *.png         # Frame images
├── part1/            # Main animation loop
│   └── *.png         # Frame images
└── README.md         # This file
```

## Description File Format

The `desc.txt` file defines the animation:

```
WIDTH HEIGHT FRAMERATE
p COUNT PAUSE FOLDER
p COUNT PAUSE FOLDER
...
```

### Parameters:
- **WIDTH HEIGHT**: Resolution (e.g., 1080 1920)
- **FRAMERATE**: Frames per second (typically 30)
- **p**: Part definition
- **COUNT**: Loop count (0 = infinite, 1 = play once)
- **PAUSE**: Frames to pause after loop
- **FOLDER**: Directory containing frames (part0, part1, etc.)

## Current Configuration

```
1080 1920 30
p 1 0 part0      # Play once: Logo fade-in
p 0 0 part1      # Loop infinite: Animated logo
```

## Creating Boot Animation

### 1. Design Frames

Create PNG images for each frame:
- Resolution: 1080x1920 (Full HD portrait)
- Format: PNG with alpha channel
- Naming: Sequential (00000.png, 00001.png, etc.)
- Color: Indriod Blue (#1976D2) and Orange (#FF6F00)

### 2. Animation Sequence

**Part 0 (Intro - 30 frames, 1 second):**
- Frames 0-30: Indriod logo fade-in
- Duration: 1 second @ 30fps

**Part 1 (Loop - 60 frames, 2 seconds):**
- Frames 0-60: Logo pulse/glow animation
- Duration: 2 seconds @ 30fps, loops infinitely

### 3. Frame Guidelines

- Keep files under 200KB each for faster loading
- Use transparency for non-logo areas
- Smooth transitions between frames
- Optimize PNG files for size

### 4. Build Boot Animation

```bash
cd branding/bootanimation
zip -0 -r ../../vendor/indriod/bootanimation/bootanimation.zip desc.txt part0 part1
```

## Design Specifications

### Logo Animation

**Concept**: Clean, modern animation representing Indriod identity

**Elements**:
1. Indriod "I" logo
2. Circular progress indicator
3. "Indriod OS" wordmark
4. Gradient effects (Blue to Orange)

**Timing**:
- Fade in: 0.5s
- Hold: 0.5s
- Pulse loop: 2s (repeating)

### Colors

Primary: `#1976D2` (Indriod Blue)
Secondary: `#FF6F00` (Indriod Orange)
Background: `#000000` (Black)

### Resolution Variants

Create multiple resolution versions:
- 1080p: 1080x1920 (Full HD)
- 720p: 720x1280 (HD)
- 1440p: 1440x2560 (QHD)

## Testing

Test on device or emulator:
```bash
adb root
adb remount
adb push bootanimation.zip /product/media/
adb reboot
```

## Tools

Recommended tools for creating animations:
- **After Effects**: Professional animation
- **GIMP**: Frame editing
- **ImageMagick**: Batch processing
- **OptiPNG**: PNG optimization

## Example Script

Generate test frames with gradient:
```bash
#!/bin/bash
mkdir -p part0 part1

# Generate 30 fade-in frames for part0
for i in {0..29}; do
  convert -size 1080x1920 xc:black \
    -fill "#1976D2" \
    -draw "circle 540,960 540,760" \
    -alpha set -channel A -evaluate set $(( i * 100 / 30 ))% \
    part0/$(printf "%05d" $i).png
done

# Generate 60 pulse frames for part1
for i in {0..59}; do
  scale=$(echo "200 + 60 * s($i * 3.14159 / 30)" | bc -l)
  convert -size 1080x1920 xc:black \
    -fill "#1976D2" \
    -draw "circle 540,960 540,$scale" \
    part1/$(printf "%05d" $i).png
done

echo "1080 1920 30" > desc.txt
echo "p 1 0 part0" >> desc.txt
echo "p 0 0 part1" >> desc.txt

zip -0 -r bootanimation.zip desc.txt part0 part1
```

## Notes

- Boot animation plays until Android system boots completely
- Keep file size reasonable (< 5MB) for faster boot
- Test on actual hardware for timing accuracy
- Ensure smooth loop transitions

---

**Version:** 1.0
**Last Updated:** 2025-11-19
