#!/usr/bin/env python3
"""
Generate PNG branding assets for Indriod OS
Creates logo and icon files without external dependencies
"""

import struct
import zlib
import os
import math

def create_png(filename, width, height, draw_func):
    """Create a PNG file with custom drawing function"""

    # Create pixel data
    pixels = [[[(0, 0, 0, 255) for x in range(width)] for y in range(height)]]

    # Apply drawing function
    draw_func(pixels[0], width, height)

    # PNG file structure
    def png_chunk(chunk_type, data):
        chunk = chunk_type + data
        crc = zlib.crc32(chunk) & 0xffffffff
        return struct.pack('>I', len(data)) + chunk + struct.pack('>I', crc)

    # IHDR chunk (with alpha channel)
    ihdr = struct.pack('>IIBBBBB', width, height, 8, 6, 0, 0, 0)

    # IDAT chunk - create image data
    raw_data = bytearray()
    for y in range(height):
        raw_data.append(0)  # Filter type
        for x in range(width):
            r, g, b, a = pixels[0][y][x]
            raw_data.extend([r, g, b, a])  # RGBA

    compressed = zlib.compress(bytes(raw_data), 9)

    # Write PNG file
    with open(filename, 'wb') as f:
        f.write(b'\x89PNG\r\n\x1a\n')  # PNG signature
        f.write(png_chunk(b'IHDR', ihdr))
        f.write(png_chunk(b'IDAT', compressed))
        f.write(png_chunk(b'IEND', b''))

def draw_indriod_logo(pixels, width, height):
    """Draw Indriod logo"""
    indriod_blue = (25, 118, 210, 255)
    indriod_orange = (255, 111, 0, 255)
    white = (255, 255, 255, 255)
    transparent = (0, 0, 0, 0)

    cx, cy = width // 2, height // 2

    # Background circle
    for y in range(height):
        for x in range(width):
            dx = x - cx
            dy = y - cy
            dist = math.sqrt(dx*dx + dy*dy)

            # Background circle with gradient
            if dist <= width * 0.47:
                # Gradient based on position
                gradient_factor = (y / height)
                r = int(25 + (13 - 25) * gradient_factor)
                g = int(118 + (71 - 118) * gradient_factor)
                b = int(210 + (161 - 210) * gradient_factor)
                pixels[y][x] = (r, g, b, 255)
            else:
                pixels[y][x] = transparent

    # Main vertical bar (I letter)
    bar_width = width // 7
    bar_height = height // 2.2
    bar_x = cx - bar_width // 2
    bar_y = int(cy - bar_height // 2)

    for y in range(height):
        for x in range(width):
            # Main white bar
            if (bar_x <= x < bar_x + bar_width and
                bar_y <= y < bar_y + bar_height):
                pixels[y][x] = white

            # Inner orange accent
            inner_bar_width = bar_width // 1.8
            inner_bar_x = cx - int(inner_bar_width // 2)
            inner_bar_y = bar_y + height // 25
            inner_bar_height = bar_height - height // 12

            if (inner_bar_x <= x < inner_bar_x + inner_bar_width and
                inner_bar_y <= y < inner_bar_y + inner_bar_height):
                pixels[y][x] = indriod_orange

    # Top and bottom decorative circles
    top_circle_y = bar_y - height // 20
    bottom_circle_y = bar_y + bar_height + height // 20
    circle_radius = width // 25

    for y in range(height):
        for x in range(width):
            # Top circle
            dist_top = math.sqrt((x - cx)**2 + (y - top_circle_y)**2)
            if dist_top <= circle_radius:
                pixels[y][x] = indriod_orange
            if dist_top <= circle_radius * 0.6:
                pixels[y][x] = white

            # Bottom circle
            dist_bottom = math.sqrt((x - cx)**2 + (y - bottom_circle_y)**2)
            if dist_bottom <= circle_radius:
                pixels[y][x] = indriod_orange
            if dist_bottom <= circle_radius * 0.6:
                pixels[y][x] = white

def draw_simple_icon(pixels, width, height):
    """Draw simplified icon version"""
    indriod_blue = (25, 118, 210, 255)
    indriod_orange = (255, 111, 0, 255)
    white = (255, 255, 255, 255)
    transparent = (0, 0, 0, 0)

    cx, cy = width // 2, height // 2

    # Fill with transparent
    for y in range(height):
        for x in range(width):
            pixels[y][x] = transparent

    # Background circle
    for y in range(height):
        for x in range(width):
            dx = x - cx
            dy = y - cy
            dist = math.sqrt(dx*dx + dy*dy)

            if dist <= width * 0.47:
                pixels[y][x] = indriod_blue

    # Simple "I" shape
    bar_width = width // 4
    bar_height = height // 2
    bar_x = cx - bar_width // 2
    bar_y = cy - bar_height // 2

    for y in range(bar_y, bar_y + bar_height):
        for x in range(bar_x, bar_x + bar_width):
            if 0 <= x < width and 0 <= y < height:
                pixels[y][x] = white

def main():
    print("Generating Indriod OS Branding Assets...")

    script_dir = os.path.dirname(os.path.abspath(__file__))
    logos_dir = os.path.join(script_dir, 'logos')
    os.makedirs(logos_dir, exist_ok=True)

    # Generate primary logo
    print("Creating logo.png (1024x1024)...")
    create_png(os.path.join(logos_dir, 'logo.png'), 1024, 1024, draw_indriod_logo)

    # Generate dark variant (same for now)
    print("Creating logo_dark.png (1024x1024)...")
    create_png(os.path.join(logos_dir, 'logo_dark.png'), 1024, 1024, draw_indriod_logo)

    # Generate icon
    print("Creating icon.png (512x512)...")
    create_png(os.path.join(logos_dir, 'icon.png'), 512, 512, draw_simple_icon)

    print("\nBranding assets created successfully!")
    print(f"  {logos_dir}/logo.png")
    print(f"  {logos_dir}/logo_dark.png")
    print(f"  {logos_dir}/icon.png")

if __name__ == '__main__':
    main()
