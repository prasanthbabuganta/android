# Indriod OS

**A Custom Android-Based Mobile Operating System**

## Overview

Indriod OS is a custom Android-based mobile operating system built on the Android Open Source Project (AOSP). It features enhanced privacy, performance optimizations, and a unique user experience.

## Features

- **Custom UI/UX**: Redesigned interface with Indriod branding
- **Enhanced Privacy**: Built-in privacy controls and security features
- **Performance Optimized**: Streamlined for better battery life and speed
- **Open Source**: Based on AOSP with community-driven development
- **Custom Apps**: Pre-installed Indriod system applications
- **Regular Updates**: Security patches and feature updates

## Project Structure

```
indriod/
├── docs/                  # Documentation
├── vendor/indriod/        # Indriod vendor overlay
├── device/indriod/        # Device configurations
├── packages/apps/         # Custom applications
├── build/                 # Build scripts and tools
├── branding/              # Boot animation, logos, assets
└── manifests/             # Build manifests
```

## System Requirements

### For Building:
- Ubuntu 20.04 or newer (Linux)
- 16GB RAM minimum (32GB recommended)
- 250GB free disk space
- 64-bit CPU with multiple cores

### Software Dependencies:
- Python 3.8+
- Git
- Java JDK 11
- Build essentials

## Quick Start

### 1. Install Dependencies

```bash
sudo apt-get update
sudo apt-get install -y git-core gnupg flex bison build-essential \
  zip curl zlib1g-dev gcc-multilib g++-multilib libc6-dev-i386 \
  lib32ncurses5-dev x11proto-core-dev libx11-dev lib32z1-dev \
  libgl1-mesa-dev libxml2-utils xsltproc unzip fontconfig \
  python3 python3-pip openjdk-11-jdk
```

### 2. Initialize Repo Tool

```bash
mkdir -p ~/bin
curl https://storage.googleapis.com/git-repo-downloads/repo > ~/bin/repo
chmod a+x ~/bin/repo
export PATH=~/bin:$PATH
```

### 3. Initialize Indriod Source

```bash
repo init -u https://android.googlesource.com/platform/manifest -b android-13.0.0_r1
cp manifests/local_manifest.xml .repo/local_manifests/
repo sync -c -j$(nproc --all)
```

### 4. Build Indriod OS

```bash
source build/envsetup.sh
lunch indriod_generic-userdebug
make -j$(nproc --all)
```

## Building for Specific Devices

See `device/indriod/` directory for device-specific configurations.

## Customization

### Branding
- Boot animation: `branding/bootanimation/`
- Logos and icons: `branding/assets/`
- Wallpapers: `branding/wallpapers/`

### System Modifications
- Framework overlays: `vendor/indriod/overlay/`
- Custom apps: `packages/apps/`

## Version

- **Current Version**: 1.0.0 "Genesis"
- **Based on**: Android 13 (AOSP)
- **Release Date**: 2025-11-19

## Contributing

Contributions are welcome! Please read our contributing guidelines before submitting pull requests.

## License

Indriod OS is open-source software licensed under the Apache License 2.0, consistent with AOSP licensing.

## Support

- Documentation: `/docs`
- Issues: GitHub Issues
- Community: Coming soon

## Roadmap

- [x] Initial project setup
- [ ] Custom launcher
- [ ] System apps suite
- [ ] First stable release
- [ ] Device-specific builds
- [ ] OTA update system

---

**Made with ❤️ by the Indriod Team**
