#!/usr/bin/env python3
"""
Simple boot animation frame generator for Indriod OS
Creates placeholder PNG files without external dependencies
"""

import struct
import zlib
import os

def create_simple_png(filename, width, height, color=(0, 0, 0)):
    """Create a simple solid color PNG file without PIL"""
    # PNG file structure
    def png_chunk(chunk_type, data):
        chunk = chunk_type + data
        crc = zlib.crc32(chunk) & 0xffffffff
        return struct.pack('>I', len(data)) + chunk + struct.pack('>I', crc)

    # IHDR chunk
    ihdr = struct.pack('>IIBBBBB', width, height, 8, 2, 0, 0, 0)

    # IDAT chunk - create image data
    raw_data = bytearray()
    for y in range(height):
        raw_data.append(0)  # Filter type
        for x in range(width):
            raw_data.extend(color)  # RGB

    compressed = zlib.compress(bytes(raw_data), 9)

    # Write PNG file
    with open(filename, 'wb') as f:
        f.write(b'\x89PNG\r\n\x1a\n')  # PNG signature
        f.write(png_chunk(b'IHDR', ihdr))
        f.write(png_chunk(b'IDAT', compressed))
        f.write(png_chunk(b'IEND', b''))

def main():
    print("Generating Indriod OS Boot Animation Frames...")

    script_dir = os.path.dirname(os.path.abspath(__file__))
    os.chdir(script_dir)

    # Create directories
    os.makedirs('part0', exist_ok=True)
    os.makedirs('part1', exist_ok=True)

    # Define colors (RGB)
    indriod_blue = (25, 118, 210)
    black = (0, 0, 0)

    # Small resolution for placeholders
    width, height = 1080, 1920

    print("Creating Part 0 frames (30 frames)...")
    for i in range(30):
        filename = f'part0/{i:05d}.png'
        # Gradually transition from black to blue
        progress = i / 30.0
        color = tuple(int(c * progress) for c in indriod_blue)
        create_simple_png(filename, width, height, color)
        if (i + 1) % 10 == 0:
            print(f"  Created {i + 1}/30 frames")

    print("Creating Part 1 frames (60 frames)...")
    for i in range(60):
        filename = f'part1/{i:05d}.png'
        # Pulse between blue and darker blue
        progress = abs((i % 20) - 10) / 10.0
        color = tuple(int(c * (0.5 + 0.5 * progress)) for c in indriod_blue)
        create_simple_png(filename, width, height, color)
        if (i + 1) % 20 == 0:
            print(f"  Created {i + 1}/60 frames")

    print("\nBoot animation frames created successfully!")
    print(f"  part0/: 30 frames")
    print(f"  part1/: 60 frames")
    print("\nNote: These are simple placeholder frames.")
    print("For production, use the generate_bootanimation.sh script with ImageMagick.")

if __name__ == '__main__':
    main()
