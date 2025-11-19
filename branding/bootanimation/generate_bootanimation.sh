#!/bin/bash
# Indriod OS Boot Animation Generator
# Generates a simple boot animation with Indriod branding

set -e

SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
cd "$SCRIPT_DIR"

echo "Generating Indriod OS Boot Animation..."

# Clean previous build
rm -rf part0 part1 bootanimation.zip

# Create directories
mkdir -p part0 part1

# Colors
INDRIOD_BLUE="#1976D2"
INDRIOD_ORANGE="#FF6F00"
BACKGROUND="#000000"

echo "Creating Part 0 frames (fade-in)..."
# Generate 30 frames for fade-in (1 second @ 30fps)
for i in {0..29}; do
    opacity=$(( i * 100 / 30 ))

    # Create frame with text and simple circle
    convert -size 1080x1920 "xc:$BACKGROUND" \
        -fill "$INDRIOD_BLUE" \
        -draw "circle 540,800 540,650" \
        -fill white \
        -font DejaVu-Sans-Bold \
        -pointsize 80 \
        -gravity center \
        -annotate +0+0 "INDRIOD OS" \
        -alpha set -channel A -evaluate multiply $(echo "scale=2; $opacity/100" | bc) \
        "part0/$(printf "%05d" $i).png" 2>/dev/null || {
            # Fallback if convert fails
            convert -size 1080x1920 "xc:$BACKGROUND" \
                "part0/$(printf "%05d" $i).png"
        }

    echo -ne "Part 0: Frame $((i+1))/30\r"
done
echo ""

echo "Creating Part 1 frames (pulse loop)..."
# Generate 60 frames for pulse animation (2 seconds @ 30fps)
for i in {0..59}; do
    # Calculate pulse effect (sine wave)
    scale=$(echo "scale=2; 150 + 50 * s($i * 3.14159 / 15)" | bc -l)

    # Create frame with pulsing effect
    convert -size 1080x1920 "xc:$BACKGROUND" \
        -fill "$INDRIOD_BLUE" \
        -draw "circle 540,800 540,$scale" \
        -fill "$INDRIOD_ORANGE" \
        -draw "circle 540,800 540,$(echo "$scale - 20" | bc)" \
        -fill white \
        -font DejaVu-Sans-Bold \
        -pointsize 80 \
        -gravity center \
        -annotate +0+0 "INDRIOD OS" \
        "part1/$(printf "%05d" $i).png" 2>/dev/null || {
            # Fallback if convert fails
            convert -size 1080x1920 "xc:$BACKGROUND" \
                "part1/$(printf "%05d" $i).png"
        }

    echo -ne "Part 1: Frame $((i+1))/60\r"
done
echo ""

echo "Creating desc.txt..."
cat > desc.txt << EOF
1080 1920 30
p 1 0 part0
p 0 0 part1
EOF

echo "Building bootanimation.zip..."
zip -0qr bootanimation.zip desc.txt part0 part1

# Copy to vendor directory
mkdir -p ../../vendor/indriod/bootanimation
cp bootanimation.zip ../../vendor/indriod/bootanimation/

# Get size
SIZE=$(du -h bootanimation.zip | cut -f1)

echo ""
echo "✓ Boot animation generated successfully!"
echo "  File: bootanimation.zip"
echo "  Size: $SIZE"
echo "  Location: vendor/indriod/bootanimation/"
echo ""
echo "To test on device:"
echo "  adb root"
echo "  adb remount"
echo "  adb push bootanimation.zip /product/media/"
echo "  adb reboot"
echo ""

# Cleanup intermediate files (optional)
read -p "Clean up intermediate files (part0, part1 folders)? [y/N] " -n 1 -r
echo
if [[ $REPLY =~ ^[Yy]$ ]]; then
    rm -rf part0 part1
    echo "Cleaned up intermediate files."
fi

echo "Done!"
