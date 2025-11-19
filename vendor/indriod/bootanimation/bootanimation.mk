# Indriod OS Boot Animation

# Boot animation resolution
TARGET_BOOT_ANIMATION_RES := 1080

# Boot animation path
PRODUCT_COPY_FILES += \
    vendor/indriod/bootanimation/bootanimation.zip:$(TARGET_COPY_OUT_PRODUCT)/media/bootanimation.zip
