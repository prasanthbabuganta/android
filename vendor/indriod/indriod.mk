# Indriod OS Main Configuration

# Inherit from AOSP
$(call inherit-product, $(SRC_TARGET_DIR)/product/core_64_bit.mk)
$(call inherit-product, $(SRC_TARGET_DIR)/product/aosp_base_telephony.mk)

# Indriod Configuration
$(call inherit-product, vendor/indriod/config.mk)

# Product Details
PRODUCT_NAME := indriod
PRODUCT_DEVICE := generic
PRODUCT_BRAND := Indriod
PRODUCT_MODEL := Indriod OS
PRODUCT_MANUFACTURER := IndriodTeam

# Indriod branding
PRODUCT_SYSTEM_DEFAULT_PROPERTIES += \
    ro.com.android.dateformat=dd-MM-yyyy \
    ro.build.selinux=1

# Enable ADB by default
PRODUCT_SYSTEM_DEFAULT_PROPERTIES += \
    persist.sys.usb.config=adb \
    ro.adb.secure=0 \
    ro.secure=0 \
    ro.debuggable=1

# UI/UX Enhancements
PRODUCT_PROPERTY_OVERRIDES += \
    ro.config.ringtone=Indriod_Tone.ogg \
    ro.config.notification_sound=Indriod_Notify.ogg \
    ro.config.alarm_alert=Indriod_Alarm.ogg

# Performance Optimizations
PRODUCT_PROPERTY_OVERRIDES += \
    ro.vendor.qti.sys.fw.bservice_enable=true \
    persist.vendor.qti.inputopts.enable=true \
    persist.vendor.qti.inputopts.movetouchslop=0.6 \
    ro.hardware.vulkan=adreno

# Privacy & Security
PRODUCT_PROPERTY_OVERRIDES += \
    ro.indriod.privacy_guard=true \
    ro.indriod.app_ops=true
