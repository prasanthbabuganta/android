# Indriod Generic Product Configuration

$(call inherit-product, device/indriod/generic/device.mk)
$(call inherit-product, vendor/indriod/indriod.mk)

# Product properties
PRODUCT_NAME := indriod_generic
PRODUCT_DEVICE := generic
PRODUCT_BRAND := Indriod
PRODUCT_MODEL := Indriod OS
PRODUCT_MANUFACTURER := IndriodTeam

# Build fingerprint
PRODUCT_BUILD_PROP_OVERRIDES += \
    PRIVATE_BUILD_DESC="indriod_generic-userdebug 13 TQ1A.230105.002 eng.$(USER).$(shell date +%Y%m%d.%H%M%S) test-keys"

BUILD_FINGERPRINT := Indriod/indriod_generic/generic:13/TQ1A.230105.002/$(shell date +%Y%m%d):userdebug/test-keys
