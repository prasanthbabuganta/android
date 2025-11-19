# Contributing to Indriod OS

Thank you for your interest in contributing to Indriod OS! This document provides guidelines for contributing to the project.

## Code of Conduct

- Be respectful and inclusive
- Focus on constructive feedback
- Help others learn and grow
- Follow project guidelines

## Ways to Contribute

### 1. Report Bugs

File bug reports on GitHub Issues with:
- Clear description of the issue
- Steps to reproduce
- Expected vs actual behavior
- Device information
- Build version
- Logs (if applicable)

### 2. Suggest Features

Feature requests should include:
- Use case description
- Proposed implementation
- Potential impact
- Alternatives considered

### 3. Submit Code

Follow the development workflow:

#### Setup Development Environment

```bash
git clone https://github.com/your-org/android.git
cd android
./build/scripts/setup_environment.sh
```

#### Create Feature Branch

```bash
git checkout -b feature/my-new-feature
```

#### Make Changes

- Follow code style guidelines
- Add tests for new features
- Update documentation
- Test thoroughly

#### Commit Changes

```bash
git add .
git commit -m "Add: Brief description of changes"
```

Commit message format:
```
Type: Brief description (50 chars or less)

Detailed explanation if needed (wrap at 72 characters).

Fixes #123
```

Types: `Add`, `Fix`, `Update`, `Remove`, `Refactor`, `Docs`, `Test`

#### Push and Create Pull Request

```bash
git push origin feature/my-new-feature
```

Create PR on GitHub with:
- Clear title and description
- Reference related issues
- Screenshots (for UI changes)
- Test results

### 4. Improve Documentation

Documentation contributions are always welcome:
- Fix typos and errors
- Add missing information
- Improve clarity
- Add examples

### 5. Device Porting

Port Indriod OS to new devices:
- Create device tree
- Test thoroughly
- Document known issues
- Provide installation instructions

See `/docs/PORTING.md` for details.

## Development Guidelines

### Code Style

#### Java/Kotlin
- Follow Android AOSP style guide
- Use meaningful variable names
- Add comments for complex logic
- Keep methods focused and small

```java
// Good
public void loadUserPreferences() {
    SharedPreferences prefs = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);
    // ...
}

// Bad
public void x() {
    SharedPreferences p = getSharedPreferences("prefs", 0);
    // ...
}
```

#### XML
- Use consistent indentation (4 spaces)
- Group related attributes
- Add comments for clarity

#### Shell Scripts
- Use shellcheck for linting
- Add error handling
- Include usage documentation

### Testing

- Write unit tests for new code
- Test on multiple devices
- Test different screen sizes
- Test various Android versions
- Performance test critical code

### Security

- Never commit sensitive data
- Validate all inputs
- Use secure APIs
- Follow OWASP guidelines
- Report security issues privately

## Pull Request Process

1. **Fork** the repository
2. **Create** feature branch
3. **Make** changes
4. **Test** thoroughly
5. **Commit** with clear messages
6. **Push** to your fork
7. **Create** pull request
8. **Respond** to review feedback

### PR Requirements

✓ Code compiles without errors
✓ Tests pass
✓ Documentation updated
✓ Code style followed
✓ No merge conflicts
✓ Commits are clean

### Review Process

- Maintainers will review your PR
- Address feedback promptly
- Keep PR scope focused
- Be patient and respectful

## Building and Testing

### Build System

```bash
# Full build
./build/scripts/build.sh

# Build specific module
mmm packages/apps/IndriodLauncher

# Clean build
./build/scripts/build.sh -c
```

### Testing on Device

```bash
# Install app
adb install -r app.apk

# View logs
adb logcat

# Run tests
adb shell am instrument -w com.indriod.app/androidx.test.runner.AndroidJUnitRunner
```

## Project Structure

```
android/
├── vendor/indriod/        # Vendor configuration
├── device/indriod/        # Device configs
├── packages/apps/         # System apps
├── branding/              # Branding assets
├── build/scripts/         # Build scripts
├── docs/                  # Documentation
└── manifests/             # Repo manifests
```

## Communication

- **GitHub Issues**: Bug reports, feature requests
- **Pull Requests**: Code contributions
- **Discussions**: General questions, ideas

## License

By contributing, you agree that your contributions will be licensed under the Apache License 2.0.

## Recognition

Contributors will be recognized in:
- Release notes
- Contributors list
- About screen (for significant contributions)

## Getting Help

- Read documentation in `/docs`
- Check existing issues
- Ask in discussions
- Contact maintainers

## First Time Contributors

New to open source? Look for issues tagged:
- `good first issue`
- `help wanted`
- `documentation`

## Commit Rights

Active contributors may be granted commit rights:
- Consistent quality contributions
- Understanding of project goals
- Helpful to community
- Follows guidelines

## Release Process

1. Code freeze
2. Testing phase
3. Bug fixes only
4. Release candidate
5. Final release
6. Post-release updates

## Versioning

We follow semantic versioning:
- MAJOR: Breaking changes
- MINOR: New features (backward compatible)
- PATCH: Bug fixes

Example: `1.2.3`

## Questions?

Don't hesitate to ask! We're here to help.

---

**Thank you for contributing to Indriod OS!**
