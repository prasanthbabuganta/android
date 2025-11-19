# Indriod OS Vendor Configuration

# Branding
PRODUCT_BRAND := Indriod
PRODUCT_MANUFACTURER := IndriodTeam
PRODUCT_MODEL := Indriod OS
PRODUCT_NAME := indriod

# Version Information
INDRIOD_VERSION_MAJOR := 1
INDRIOD_VERSION_MINOR := 0
INDRIOD_VERSION_PATCH := 0
INDRIOD_VERSION_CODENAME := Genesis
INDRIOD_BUILD_TYPE := RELEASE

# Build Fingerprint
INDRIOD_VERSION := $(INDRIOD_VERSION_MAJOR).$(INDRIOD_VERSION_MINOR).$(INDRIOD_VERSION_PATCH)
INDRIOD_DISPLAY_VERSION := Indriod OS $(INDRIOD_VERSION) $(INDRIOD_VERSION_CODENAME)

# System Properties
PRODUCT_PROPERTY_OVERRIDES += \
    ro.indriod.version=$(INDRIOD_VERSION) \
    ro.indriod.codename=$(INDRIOD_VERSION_CODENAME) \
    ro.indriod.display.version=$(INDRIOD_DISPLAY_VERSION) \
    ro.indriod.build.type=$(INDRIOD_BUILD_TYPE) \
    ro.modversion=$(INDRIOD_DISPLAY_VERSION)

# Build Properties
PRODUCT_BUILD_PROP_OVERRIDES += \
    PRODUCT_BRAND=$(PRODUCT_BRAND) \
    PRODUCT_MANUFACTURER=$(PRODUCT_MANUFACTURER) \
    PRODUCT_MODEL=$(PRODUCT_MODEL)

# Overlays
PRODUCT_PACKAGE_OVERLAYS += \
    vendor/indriod/overlay/common

# Include vendor apps
$(call inherit-product-if-exists, vendor/indriod/apps/apps.mk)

# Include bootanimation
$(call inherit-product-if-exists, vendor/indriod/bootanimation/bootanimation.mk)

# Custom packages
PRODUCT_PACKAGES += \
    IndriodLauncher \
    IndriodSettings \
    IndriodWallpapers

# Permissions
PRODUCT_COPY_FILES += \
    vendor/indriod/config/permissions/privapp-permissions-indriod.xml:$(TARGET_COPY_OUT_SYSTEM)/etc/permissions/privapp-permissions-indriod.xml

# Additional build flags
TARGET_BOOTANIMATION_PRELOAD := true
TARGET_BOOTANIMATION_TEXTURE_CACHE := true
