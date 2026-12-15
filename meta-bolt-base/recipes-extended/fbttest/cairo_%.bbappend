# Remove unnecessary packages and trim features to the bare minimum
PACKAGECONFIG = ""

# Force high performance release optimizations for Cairo's internal pixel loop
EXTRA_OECONF = " \
    ${@bb.utils.contains('TARGET_FPU', 'soft', '--disable-some-floating-point', '', d)} \
    --disable-tee \
"

# Match the cross-platform mixed-mode compiler optimizations
TARGET_CFLAGS:append = " -O3 -march=armv7-a -mfpu=neon -mfloat-abi=hard -ffast-math"
