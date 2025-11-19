#!/bin/bash
# Indriod OS Environment Setup Script
# Sets up the build environment for Indriod OS

set -e

# Colors
RED='\033[0;31m'
GREEN='\033[0;32m'
YELLOW='\033[1;33m'
BLUE='\033[0;34m'
NC='\033[0m'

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

print_info() {
    echo -e "${BLUE}ℹ $1${NC}"
}

check_os() {
    print_header "Checking Operating System"

    if [ -f /etc/os-release ]; then
        . /etc/os-release
        echo "OS: $NAME"
        echo "Version: $VERSION"

        if [[ "$ID" != "ubuntu" ]] && [[ "$ID_LIKE" != *"ubuntu"* ]]; then
            print_error "Ubuntu or Ubuntu-based distro recommended"
            print_info "You may encounter compatibility issues"
        else
            print_success "Compatible OS detected"
        fi
    else
        print_error "Could not detect OS"
    fi
    echo ""
}

install_dependencies() {
    print_header "Installing Build Dependencies"

    print_info "Updating package lists..."
    sudo apt-get update -qq

    print_info "Installing required packages..."
    sudo apt-get install -y \
        git-core gnupg flex bison build-essential zip curl \
        zlib1g-dev gcc-multilib g++-multilib libc6-dev-i386 \
        lib32ncurses5-dev x11proto-core-dev libx11-dev lib32z1-dev \
        libgl1-mesa-dev libxml2-utils xsltproc unzip fontconfig \
        python3 python3-pip openjdk-11-jdk ccache \
        bc bison build-essential ccache curl flex \
        g++-multilib gcc-multilib git gnupg gperf \
        imagemagick lib32ncurses5-dev lib32readline-dev \
        lib32z1-dev liblz4-tool libncurses5 libncurses5-dev \
        libsdl1.2-dev libssl-dev libxml2 libxml2-utils \
        lzop pngcrush rsync schedtool squashfs-tools xsltproc \
        zip zlib1g-dev

    print_success "Dependencies installed"
    echo ""
}

setup_repo_tool() {
    print_header "Setting up Repo Tool"

    mkdir -p ~/bin

    if [ ! -f ~/bin/repo ]; then
        print_info "Downloading repo tool..."
        curl https://storage.googleapis.com/git-repo-downloads/repo > ~/bin/repo
        chmod a+x ~/bin/repo
        print_success "Repo tool installed"
    else
        print_info "Repo tool already installed"
    fi

    # Add to PATH if not already there
    if [[ ":$PATH:" != *":$HOME/bin:"* ]]; then
        echo 'export PATH=~/bin:$PATH' >> ~/.bashrc
        export PATH=~/bin:$PATH
        print_info "Added ~/bin to PATH"
    fi

    echo ""
}

setup_git() {
    print_header "Configuring Git"

    # Check if git is configured
    if ! git config --global user.name &> /dev/null; then
        read -p "Enter your name for Git: " git_name
        git config --global user.name "$git_name"
    fi

    if ! git config --global user.email &> /dev/null; then
        read -p "Enter your email for Git: " git_email
        git config --global user.email "$git_email"
    fi

    # Optimize git for large repositories
    git config --global core.compression 0
    git config --global http.postBuffer 1048576000

    print_success "Git configured"
    echo "Name:  $(git config --global user.name)"
    echo "Email: $(git config --global user.email)"
    echo ""
}

setup_ccache() {
    print_header "Configuring ccache"

    export USE_CCACHE=1
    export CCACHE_DIR=$HOME/.ccache

    # Create ccache directory
    mkdir -p $CCACHE_DIR

    # Set ccache size
    ccache -M 50G

    # Add to bashrc
    if ! grep -q "USE_CCACHE" ~/.bashrc; then
        cat >> ~/.bashrc << 'EOF'

# Indriod OS build environment
export USE_CCACHE=1
export CCACHE_DIR=$HOME/.ccache
export CCACHE_EXEC=/usr/bin/ccache
EOF
        print_info "Added ccache config to ~/.bashrc"
    fi

    print_success "ccache configured (50GB)"
    echo ""
}

check_space() {
    print_header "Checking Disk Space"

    AVAILABLE_GB=$(df -BG . | tail -1 | awk '{print $4}' | sed 's/G//')
    REQUIRED_GB=250

    echo "Available space: ${AVAILABLE_GB}GB"
    echo "Required space:  ${REQUIRED_GB}GB"

    if [ "$AVAILABLE_GB" -lt "$REQUIRED_GB" ]; then
        print_error "Insufficient disk space!"
        print_info "Free up space and try again"
        exit 1
    else
        print_success "Sufficient disk space available"
    fi
    echo ""
}

setup_udev_rules() {
    print_header "Setting up USB/ADB udev Rules"

    print_info "This requires sudo access..."

    sudo tee /etc/udev/rules.d/51-android.rules > /dev/null << 'EOF'
# Indriod OS / Android USB rules
SUBSYSTEM=="usb", ATTR{idVendor}=="18d1", MODE="0666", GROUP="plugdev"
SUBSYSTEM=="usb", ATTR{idVendor}=="0bb4", MODE="0666", GROUP="plugdev"
SUBSYSTEM=="usb", ATTR{idVendor}=="04e8", MODE="0666", GROUP="plugdev"
SUBSYSTEM=="usb", ATTR{idVendor}=="22b8", MODE="0666", GROUP="plugdev"
SUBSYSTEM=="usb", ATTR{idVendor}=="2717", MODE="0666", GROUP="plugdev"
EOF

    sudo chmod a+r /etc/udev/rules.d/51-android.rules
    sudo udevadm control --reload-rules

    # Add user to plugdev group
    sudo usermod -aG plugdev $USER

    print_success "USB rules configured"
    print_info "You may need to log out and back in for group changes to take effect"
    echo ""
}

print_summary() {
    print_header "Setup Complete!"

    echo "Your system is now ready to build Indriod OS"
    echo ""
    echo "Next steps:"
    echo "  1. Initialize the repository:"
    echo "     repo init -u https://android.googlesource.com/platform/manifest -b android-13.0.0_r1"
    echo ""
    echo "  2. Sync the source code (this will take a while):"
    echo "     repo sync -c -j\$(nproc --all)"
    echo ""
    echo "  3. Build Indriod OS:"
    echo "     ./build/scripts/build.sh"
    echo ""
    print_info "Restart your terminal or run: source ~/.bashrc"
    echo ""
}

main() {
    print_header "Indriod OS Environment Setup"
    echo ""

    check_os
    install_dependencies
    setup_repo_tool
    setup_git
    setup_ccache
    check_space
    setup_udev_rules
    print_summary

    print_success "All done!"
}

main "$@"
