# Indriod OS Manifests

This directory contains XML manifest files used by the `repo` tool to synchronize Indriod OS source code.

## Files

### indriod.xml
Local manifest that adds Indriod-specific repositories to the AOSP source tree.

**Usage:**
```bash
mkdir -p .repo/local_manifests
cp manifests/indriod.xml .repo/local_manifests/
repo sync
```

## Manifest Structure

The manifest defines:
- **Remote repositories**: Where to fetch code from
- **Project paths**: Where to place code in the source tree
- **Revisions**: Which branch/tag to use
- **Remove projects**: AOSP apps to replace

## Custom Repositories

When you host Indriod code in your own repositories, update the manifest with your repository URLs:

```xml
<project path="vendor/indriod"
         name="your-org/indriod-vendor"
         remote="github"
         revision="main" />
```

## Repository Structure

Expected repository organization:

```
your-org/
├── indriod-vendor/          # Vendor overlay and config
├── indriod-device-generic/  # Generic device config
├── indriod-launcher/        # Launcher app
├── indriod-settings/        # Settings app
└── indriod-manifest/        # This manifest repository
```

## Creating Manifest Repository

1. Create a new repository for the manifest:
```bash
git init indriod-manifest
cd indriod-manifest
```

2. Add the default manifest:
```bash
cp /path/to/indriod/manifests/indriod.xml default.xml
git add default.xml
git commit -m "Initial Indriod manifest"
```

3. Push to remote:
```bash
git remote add origin https://github.com/your-org/indriod-manifest.git
git push -u origin main
```

4. Initialize repo with your manifest:
```bash
repo init -u https://github.com/your-org/indriod-manifest.git -b main
```

## Advanced Configuration

### Multiple Devices

Create device-specific manifests:

```xml
<!-- indriod-pixel7.xml -->
<manifest>
  <include name="indriod.xml"/>
  <project path="device/google/pixel7"
           name="indriod-device-pixel7"
           revision="main" />
</manifest>
```

### Development vs Release

Use different branches for stability:

```xml
<!-- Development -->
<project revision="dev" />

<!-- Release -->
<project revision="stable" />
```

### Private Repositories

For private repos, use SSH:

```xml
<remote name="private"
        fetch="git@github.com:your-org" />

<project path="vendor/indriod"
         name="indriod-vendor-private"
         remote="private"
         revision="main" />
```

## Syncing

### Initial sync:
```bash
repo init -u https://android.googlesource.com/platform/manifest -b android-13.0.0_r1
mkdir -p .repo/local_manifests
cp manifests/indriod.xml .repo/local_manifests/
repo sync -c -j$(nproc)
```

### Update:
```bash
repo sync -c -j$(nproc)
```

### Force sync:
```bash
repo sync -c -j$(nproc) --force-sync
```

## Troubleshooting

### Sync Conflicts

If you encounter conflicts:
```bash
repo forall -c 'git reset --hard'
repo sync --force-sync
```

### Missing Projects

Ensure all repositories exist and are accessible:
```bash
repo list
```

### Authentication Issues

For private repos, set up SSH keys:
```bash
ssh-keygen -t ed25519 -C "your-email@example.com"
cat ~/.ssh/id_ed25519.pub  # Add to GitHub
```

## References

- [Repo Command Reference](https://source.android.com/docs/setup/download#repo)
- [Manifest Format](https://gerrit.googlesource.com/git-repo/+/master/docs/manifest-format.md)

---

**Note:** Before using this manifest, ensure all referenced repositories are created and populated with the appropriate code from the Indriod OS source tree.
