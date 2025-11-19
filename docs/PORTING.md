# Porting Guide: Indriod OS

This guide explains how to port Indriod OS to new devices.

## Prerequisites

Before starting:
- Familiarity with Android build system
- Access to device specifications
- Kernel source code (if available)
- Working Android device tree (optional but helpful)
- Linux development environment
- Patience and debugging skills

## Overview

Porting involves:
1. Creating device configuration
2. Kernel setup
3. Hardware drivers
4. Proprietary blobs (if needed)
5. Testing and debugging

## Step 1: Gather Information

Collect device information:

### Hardware Specs
- Chipset (SoC)
- CPU architecture
- RAM
- Storage
- Display resolution
- Camera sensors
- Other hardware components

### Software
- Current Android version
- Kernel version
- Device codename
- Manufacturer

### Resources
- Stock ROM
- Kernel source
- Existing device trees (LineageOS, AOSP)
- Vendor/hardware documentation

## Step 2: Create Device Tree

### Directory Structure

```bash
mkdir -p device/indriod/[device-codename]
cd device/indriod/[device-codename]
```

Create files:
- `AndroidProducts.mk`
- `BoardConfig.mk`
- `device.mk`
- `indriod_[device].mk`
- `rootdir/etc/fstab.[device]`
- `rootdir/etc/init.[device].rc`

### Example: device.mk

```makefile
# Device identifier
PRODUCT_NAME := indriod_[device]
PRODUCT_DEVICE := [device]
PRODUCT_BRAND := [manufacturer]
PRODUCT_MODEL := [model]
PRODUCT_MANUFACTURER := [manufacturer]

# Inherit from Indriod
$(call inherit-product, vendor/indriod/indriod.mk)

# Architecture
TARGET_ARCH := arm64
TARGET_ARCH_VARIANT := armv8-a
TARGET_CPU_ABI := arm64-v8a

# Display
TARGET_SCREEN_HEIGHT := 1920
TARGET_SCREEN_WIDTH := 1080

# Kernel
BOARD_KERNEL_CMDLINE := [kernel cmdline]
BOARD_KERNEL_BASE := 0x80000000
BOARD_KERNEL_PAGESIZE := 4096

# Partitions
BOARD_SYSTEMIMAGE_PARTITION_SIZE := 3221225472
BOARD_USERDATAIMAGE_PARTITION_SIZE := 10737418240

# File systems
TARGET_USERIMAGES_USE_EXT4 := true
```

### BoardConfig.mk

```makefile
# Platform
TARGET_BOARD_PLATFORM := [platform]
TARGET_BOOTLOADER_BOARD_NAME := [device]

# Architecture
TARGET_ARCH := arm64
TARGET_ARCH_VARIANT := armv8-a
TARGET_CPU_ABI := arm64-v8a

# Kernel
TARGET_KERNEL_SOURCE := kernel/[manufacturer]/[device]
TARGET_KERNEL_CONFIG := [device]_defconfig

# Recovery
TARGET_RECOVERY_FSTAB := device/indriod/[device]/rootdir/etc/fstab.[device]

# SELinux
include device/indriod/sepolicy/sepolicy.mk
```

## Step 3: Kernel Configuration

### Option A: Use Prebuilt Kernel

```makefile
# In BoardConfig.mk
TARGET_PREBUILT_KERNEL := device/indriod/[device]/kernel
BOARD_MKBOOTIMG_ARGS := --kernel_offset 0x00008000
```

### Option B: Build from Source

```makefile
# In BoardConfig.mk
TARGET_KERNEL_SOURCE := kernel/[manufacturer]/[device]
TARGET_KERNEL_CONFIG := [device]_defconfig
BOARD_KERNEL_IMAGE_NAME := Image.gz-dtb
```

## Step 4: Hardware Abstraction Layer (HAL)

Configure hardware support:

### Audio

```makefile
# device.mk
PRODUCT_PACKAGES += \
    android.hardware.audio@6.0-impl \
    android.hardware.audio.effect@6.0-impl
```

### Camera

```makefile
PRODUCT_PACKAGES += \
    android.hardware.camera.provider@2.4-impl \
    camera.device@3.2-impl
```

### Graphics

```makefile
PRODUCT_PACKAGES += \
    android.hardware.graphics.composer@2.4-service \
    android.hardware.graphics.mapper@3.0-impl
```

### Sensors

```makefile
PRODUCT_PACKAGES += \
    android.hardware.sensors@2.0-service.multihal
```

## Step 5: Proprietary Blobs

Extract proprietary files from stock ROM:

### Create extract script

```bash
#!/bin/bash
# extract-files.sh

DEVICE=[device]
VENDOR=[manufacturer]

# List of files to extract
FILES=(
    "vendor/lib/libexample.so"
    "vendor/bin/hw/vendor.hardware.service@1.0"
    # Add all required files
)

# Extract files
for FILE in "${FILES[@]}"; do
    adb pull /system/$FILE vendor/$VENDOR/$DEVICE/proprietary/
done
```

### Create vendor makefiles

```makefile
# vendor/[manufacturer]/[device]/device-vendor.mk
PRODUCT_COPY_FILES += \
    vendor/[manufacturer]/[device]/proprietary/lib/libexample.so:$(TARGET_COPY_OUT_VENDOR)/lib/libexample.so
```

## Step 6: SELinux Policies

Create SELinux policies:

```bash
mkdir -p device/indriod/[device]/sepolicy
```

Add policy files:
- `file_contexts`
- `service_contexts`
- `[device].te`

Example policy:

```
# device.te
type [device]_device, dev_type;
allow [device]_device sysfs:file rw_file_perms;
```

## Step 7: Testing

### Build

```bash
source build/envsetup.sh
lunch indriod_[device]-userdebug
make -j$(nproc)
```

### Flash

```bash
# Boot to fastboot
adb reboot bootloader

# Flash images
fastboot flash boot out/target/product/[device]/boot.img
fastboot flash system out/target/product/[device]/system.img
fastboot flash vendor out/target/product/[device]/vendor.img
fastboot reboot
```

### Debug

```bash
# View logs
adb logcat

# Check SELinux denials
adb shell dmesg | grep avc

# Check hardware
adb shell getprop
```

## Common Issues

### Boot Loop

**Symptoms:** Device continuously reboots

**Solutions:**
- Check kernel compatibility
- Verify fstab entries
- Check SELinux denials
- Test with permissive SELinux

### Hardware Not Working

**Symptoms:** Camera, WiFi, or other hardware fails

**Solutions:**
- Verify HAL implementations
- Check proprietary blobs
- Review hardware permissions
- Check kernel drivers

### Display Issues

**Symptoms:** No display or graphical glitches

**Solutions:**
- Verify display resolution in device.mk
- Check graphics HAL
- Test different kernel versions
- Verify framebuffer settings

## Advanced Topics

### Custom Hardware Support

For unique hardware:
1. Write custom HAL
2. Add kernel driver support
3. Create SELinux policies
4. Test extensively

### Performance Tuning

Optimize for your device:
- Adjust CPU governor
- Configure thermal management
- Optimize memory settings
- Tune I/O scheduler

## Device Maintainer Responsibilities

As a device maintainer:
- Keep device tree updated
- Fix device-specific bugs
- Test new Indriod releases
- Provide user support
- Maintain documentation

## Submitting Your Port

Once stable:

1. Clean up code
2. Test thoroughly
3. Document known issues
4. Create pull request
5. Provide:
   - Device specifications
   - Installation instructions
   - Known issues
   - Test results

## Resources

- [LineageOS Device Support](https://wiki.lineageos.org/devices/)
- [AOSP Source](https://source.android.com)
- [XDA Developers](https://xdaforums.com)
- [Android Hardware HAL](https://source.android.com/devices/architecture/hal)

## Getting Help

- Check existing device trees
- Ask in XDA forums
- Consult Indriod community
- Review similar devices

## Example Devices

Study these examples:
- `device/indriod/generic/` - Generic template
- Look for LineageOS device trees
- Check AOSP supported devices

---

**Good luck with your port!**

Need help? Open an issue on GitHub.
