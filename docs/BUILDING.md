# Building Indriod OS

This guide will walk you through building Indriod OS from source.

## Prerequisites

### Hardware Requirements

- **CPU**: 64-bit multi-core processor (8+ cores recommended)
- **RAM**: 16GB minimum, 32GB recommended
- **Storage**: 250GB free space minimum
- **OS**: Ubuntu 20.04 LTS or newer (or Ubuntu-based distro)

### Software Requirements

The setup script will install all necessary dependencies, but you'll need:
- Git
- Python 3.8+
- Java JDK 11
- Build tools and libraries

## Quick Start

### 1. Setup Build Environment

Run the automated setup script:

```bash
./build/scripts/setup_environment.sh
```

This will:
- Install all required dependencies
- Configure Git and repo tool
- Set up ccache for faster builds
- Configure USB/ADB rules

### 2. Initialize Repository

```bash
repo init -u https://android.googlesource.com/platform/manifest -b android-13.0.0_r1
```

Copy the local manifest:

```bash
mkdir -p .repo/local_manifests
cp manifests/indriod.xml .repo/local_manifests/
```

### 3. Sync Source Code

**Warning**: This will download ~100GB of data

```bash
repo sync -c -j$(nproc --all)
```

This can take several hours depending on your internet connection.

### 4. Build Indriod OS

#### Using the build script:

```bash
./build/scripts/build.sh
```

Options:
- `-d, --device DEVICE`: Device to build (default: generic)
- `-v, --variant VARIANT`: Build variant (eng/userdebug/user)
- `-j, --jobs JOBS`: Parallel jobs (default: CPU count)
- `-c, --clean`: Clean build
- `-s, --sync`: Sync before building

#### Manual build:

```bash
source build/envsetup.sh
lunch indriod_generic-userdebug
make -j$(nproc --all)
```

### 5. Build Output

Build artifacts will be in:
```
out/target/product/[device]/
```

Key files:
- `system.img` - System partition image
- `boot.img` - Boot image
- `recovery.img` - Recovery image
- `indriod_*.zip` - Flashable OTA package

## Build Variants

### eng (Engineering)
- Debug builds
- Root access by default
- Additional debugging tools
- **Use for**: Development only

### userdebug (User Debug)
- Production-like build
- ADB enabled
- Can be rooted
- **Use for**: Testing and debugging

### user (Production)
- Production build
- No root access
- ADB disabled by default
- Optimized for performance
- **Use for**: Release builds

## Building for Specific Devices

### Generic (Emulator/Testing)

```bash
lunch indriod_generic-userdebug
make -j$(nproc)
```

### Adding Device Support

1. Create device configuration in `device/indriod/[device]/`
2. Add device makefiles
3. Configure BoardConfig.mk
4. Build:

```bash
lunch indriod_[device]-userdebug
make -j$(nproc)
```

See `/device/indriod/README.md` for porting guide.

## Optimization Tips

### Use ccache

ccache is configured automatically by the setup script. It caches compilation results for faster rebuilds.

```bash
ccache -s  # Show cache statistics
ccache -M 50G  # Set cache size
```

### Parallel Jobs

Use `-j` flag to control parallel jobs:

```bash
make -j$(nproc)  # Use all CPU cores
make -j8  # Use 8 cores
```

Don't set `-j` too high if you have limited RAM.

### Incremental Builds

If you've already built once, subsequent builds are much faster:

```bash
# Clean specific module
make clean-[module]

# Rebuild specific module
mmm [path/to/module]
```

### Disk Space Management

Monitor disk usage:

```bash
df -h out/
```

Clean intermediate files:

```bash
make clean  # Clean build output
make clobber  # Deep clean
```

## Troubleshooting

### Out of Memory

If build fails with memory errors:
- Reduce parallel jobs: `make -j4`
- Close other applications
- Add swap space

### Disk Space

If you run out of space:
- Remove old builds: `rm -rf out/`
- Clean ccache: `ccache -C`
- Ensure 250GB+ free space

### Sync Issues

If repo sync fails:
- Check internet connection
- Retry: `repo sync --force-sync`
- Use fewer jobs: `repo sync -j4`

### Build Errors

1. Check build.log for errors
2. Clean and rebuild:
   ```bash
   make clean
   make -j$(nproc)
   ```
3. Try with fewer jobs: `make -j4`
4. Check for missing dependencies

### Common Errors

**Error**: `ld: cannot find -l[library]`
**Solution**: Install missing library via apt

**Error**: `Out of memory`
**Solution**: Reduce parallel jobs or add swap

**Error**: `Permission denied`
**Solution**: Check file permissions, don't build as root

## Building Individual Modules

Build specific modules faster:

```bash
# Setup environment
source build/envsetup.sh
lunch indriod_generic-userdebug

# Build module
mmm packages/apps/Settings
mmm frameworks/base/services

# Build and push to device
mmm packages/apps/Settings -B
adb sync system
adb reboot
```

## Customization

### Modifying System Apps

1. Edit source in `packages/apps/[app]/`
2. Rebuild module: `mmm packages/apps/[app]`
3. Flash or sync to device

### Changing Branding

- Edit: `vendor/indriod/config.mk`
- Modify overlays: `vendor/indriod/overlay/`
- Update boot animation: `branding/bootanimation/`

### Adding Features

1. Modify framework: `frameworks/base/`
2. Add overlays: `vendor/indriod/overlay/`
3. Update device config: `device/indriod/[device]/`

## Continuous Integration

For automated builds, use:

```bash
./build/scripts/build.sh -s -c -d generic -v userdebug
```

## Additional Resources

- [AOSP Build System](https://source.android.com/setup/build/building)
- [Soong Build System](https://source.android.com/setup/build)
- [Device Porting Guide](/docs/PORTING.md)
- [Contributing Guide](/docs/CONTRIBUTING.md)

## Support

- Build issues: Check build.log
- Device issues: See device-specific docs
- General help: Community forums

---

**Happy Building!**
