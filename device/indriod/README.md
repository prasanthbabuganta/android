# Indriod Device Configurations

This directory contains device-specific configurations for building Indriod OS on different hardware.

## Structure

```
device/indriod/
├── generic/          # Generic x86_64/ARM64 configuration
└── [device-name]/    # Device-specific configurations
```

## Generic Build

The generic configuration is suitable for:
- Emulators (Android Virtual Device)
- Generic ARM64 devices
- Development and testing

## Adding New Device Support

To add support for a new device:

1. Create a new directory: `device/indriod/[device-codename]/`

2. Required files:
   - `AndroidProducts.mk` - Product definitions
   - `BoardConfig.mk` - Board-specific configurations
   - `device.mk` - Device feature configuration
   - `indriod_[device].mk` - Product configuration
   - `rootdir/etc/fstab.[device]` - Filesystem table

3. Include device-specific:
   - Kernel configuration
   - Hardware drivers
   - Proprietary blobs (if needed)
   - SELinux policies

## Device Categories

### Officially Supported
Devices with full Indriod OS support and regular updates.

### Community Supported
Devices maintained by community contributors.

### Experimental
Devices in early development stage.

## Building for Specific Device

```bash
source build/envsetup.sh
lunch indriod_[device]-userdebug
make -j$(nproc)
```

## Device Requirements

Minimum hardware specifications:
- **RAM:** 2GB minimum, 4GB recommended
- **Storage:** 16GB minimum, 32GB recommended
- **Architecture:** ARM64 or x86_64
- **Android Version:** Compatible with Android 13 base

## Porting Guide

See `/docs/PORTING.md` for detailed instructions on porting Indriod OS to new devices.

## Maintainers

Device maintainers are responsible for:
- Testing builds on physical hardware
- Fixing device-specific bugs
- Updating kernel and drivers
- Providing feedback to core team

## Contributing

To contribute device support:
1. Fork the repository
2. Add device configuration
3. Test thoroughly on hardware
4. Submit pull request with:
   - Device specifications
   - Test results
   - Known issues

## Support

- Device-specific issues: GitHub Issues
- Porting help: Community forums
- Maintainer applications: Contact core team
