#!/bin/bash
# Indriod OS Build Script
# Automated build script for Indriod OS

set -e

# Colors for output
RED='\033[0;31m'
GREEN='\033[0;32m'
YELLOW='\033[1;33m'
BLUE='\033[0;34m'
NC='\033[0m' # No Color

# Script directory
SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
ROOT_DIR="$(cd "$SCRIPT_DIR/../.." && pwd)"

# Configuration
DEFAULT_DEVICE="generic"
DEFAULT_VARIANT="userdebug"
JOBS=$(nproc --all)

# Functions
print_header() {
    echo -e "${BLUE}============================================${NC}"
    echo -e "${BLUE}$1${NC}"
    echo -e "${BLUE}============================================${NC}"
}

print_success() {
    echo -e "${GREEN}✓ $1${NC}"
}

print_error() {
    echo -e "${RED}✗ $1${NC}"
}

print_warning() {
    echo -e "${YELLOW}⚠ $1${NC}"
}

print_info() {
    echo -e "${BLUE}ℹ $1${NC}"
}

show_usage() {
    cat << EOF
Indriod OS Build Script

Usage: $0 [OPTIONS]

Options:
    -d, --device DEVICE      Device to build for (default: generic)
    -v, --variant VARIANT    Build variant: eng/userdebug/user (default: userdebug)
    -j, --jobs JOBS          Number of parallel jobs (default: CPU count)
    -c, --clean              Clean build
    -s, --sync               Sync source before building
    -h, --help               Show this help message

Examples:
    $0                          # Build for generic device
    $0 -d pixel7 -v user        # Build for Pixel 7, user variant
    $0 -c -s                    # Clean build with source sync

Environment Variables:
    CCACHE_DIR               ccache directory
    OUT_DIR_COMMON_BASE      Output directory base

EOF
}

check_requirements() {
    print_header "Checking Build Requirements"

    # Check if we're in the right directory
    if [ ! -f "$ROOT_DIR/README.md" ]; then
        print_error "Not in Indriod OS root directory"
        exit 1
    fi

    # Check available disk space (need at least 100GB)
    AVAILABLE_SPACE=$(df "$ROOT_DIR" | tail -1 | awk '{print $4}')
    REQUIRED_SPACE=$((100 * 1024 * 1024)) # 100GB in KB

    if [ "$AVAILABLE_SPACE" -lt "$REQUIRED_SPACE" ]; then
        print_warning "Low disk space. Recommended: 250GB, Available: $(( AVAILABLE_SPACE / 1024 / 1024 ))GB"
    else
        print_success "Sufficient disk space available"
    fi

    # Check memory
    TOTAL_RAM=$(free -g | awk '/^Mem:/{print $2}')
    if [ "$TOTAL_RAM" -lt 16 ]; then
        print_warning "Low RAM. Recommended: 16GB+, Available: ${TOTAL_RAM}GB"
    else
        print_success "Sufficient RAM available: ${TOTAL_RAM}GB"
    fi

    print_success "Requirements check completed"
    echo ""
}

setup_ccache() {
    print_header "Setting up ccache"

    if command -v ccache &> /dev/null; then
        export USE_CCACHE=1
        export CCACHE_EXEC=$(which ccache)
        export CCACHE_DIR=${CCACHE_DIR:-$HOME/.ccache}

        # Set ccache size to 50GB
        ccache -M 50G &> /dev/null

        print_success "ccache enabled (50GB)"
        ccache -s | grep "cache size" || true
    else
        print_warning "ccache not found. Install for faster builds: sudo apt-get install ccache"
    fi
    echo ""
}

sync_source() {
    print_header "Syncing Source Code"

    if [ ! -d "$ROOT_DIR/.repo" ]; then
        print_error "Repository not initialized. Please run repo init first."
        exit 1
    fi

    cd "$ROOT_DIR"
    repo sync -c -j"$JOBS" --force-sync --no-clone-bundle --no-tags

    print_success "Source sync completed"
    echo ""
}

clean_build() {
    print_header "Cleaning Build Environment"

    cd "$ROOT_DIR"

    if [ -d "out" ]; then
        print_info "Removing out/ directory..."
        rm -rf out/
        print_success "Clean completed"
    else
        print_info "Nothing to clean"
    fi
    echo ""
}

build_indriod() {
    local device=$1
    local variant=$2

    print_header "Building Indriod OS"

    cd "$ROOT_DIR"

    # Source build environment
    print_info "Setting up build environment..."
    source build/envsetup.sh

    # Select lunch combo
    local lunch_combo="indriod_${device}-${variant}"
    print_info "Lunch combo: $lunch_combo"
    lunch "$lunch_combo"

    # Start build
    print_info "Starting build with $JOBS parallel jobs..."
    print_info "This may take several hours depending on your hardware..."
    echo ""

    local start_time=$(date +%s)

    # Build
    make -j"$JOBS" 2>&1 | tee build.log

    local end_time=$(date +%s)
    local duration=$((end_time - start_time))
    local hours=$((duration / 3600))
    local minutes=$(((duration % 3600) / 60))

    echo ""
    print_success "Build completed in ${hours}h ${minutes}m"
    print_info "Build artifacts are in: out/target/product/$device/"

    # List important files
    print_header "Build Artifacts"
    ls -lh "out/target/product/$device/"*.img 2>/dev/null || true
    ls -lh "out/target/product/$device/"*.zip 2>/dev/null || true
    echo ""
}

generate_flashable_zip() {
    print_header "Generating Flashable ZIP"

    # This would typically be handled by the build system
    print_info "Flashable ZIP generation is integrated into the build process"
    print_info "Look for indriod_*-ota-*.zip in the output directory"
    echo ""
}

print_build_summary() {
    print_header "Build Summary"

    echo "Device:     $DEVICE"
    echo "Variant:    $VARIANT"
    echo "Jobs:       $JOBS"
    echo "Build Date: $(date)"
    echo ""

    if [ -f "$ROOT_DIR/out/target/product/$DEVICE/system.img" ]; then
        print_success "Build successful!"
        echo ""
        print_info "Flash instructions:"
        echo "  1. Boot device into fastboot mode"
        echo "  2. Run: fastboot flashall -w"
        echo "  3. Or use: fastboot flash system system.img"
    else
        print_error "Build failed! Check build.log for details"
    fi
    echo ""
}

# Main script
main() {
    # Parse arguments
    DEVICE="$DEFAULT_DEVICE"
    VARIANT="$DEFAULT_VARIANT"
    CLEAN_BUILD=false
    SYNC_SOURCE=false

    while [[ $# -gt 0 ]]; do
        case $1 in
            -d|--device)
                DEVICE="$2"
                shift 2
                ;;
            -v|--variant)
                VARIANT="$2"
                shift 2
                ;;
            -j|--jobs)
                JOBS="$2"
                shift 2
                ;;
            -c|--clean)
                CLEAN_BUILD=true
                shift
                ;;
            -s|--sync)
                SYNC_SOURCE=true
                shift
                ;;
            -h|--help)
                show_usage
                exit 0
                ;;
            *)
                print_error "Unknown option: $1"
                show_usage
                exit 1
                ;;
        esac
    done

    # Print banner
    echo ""
    print_header "Indriod OS Build System v1.0"
    echo ""

    # Run build steps
    check_requirements
    setup_ccache

    if [ "$SYNC_SOURCE" = true ]; then
        sync_source
    fi

    if [ "$CLEAN_BUILD" = true ]; then
        clean_build
    fi

    build_indriod "$DEVICE" "$VARIANT"
    generate_flashable_zip
    print_build_summary

    print_success "All done!"
}

# Run main function
main "$@"
