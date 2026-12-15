# Force it to activate its low-overhead NEON vector pipelines.
EXTRA_OECONF:append = " --enable-arm-neon"

# Match the cross-platform mixed-mode compiler optimizations
TARGET_CFLAGS:append = " -O3 -march=armv7-a -mfpu=neon -mfloat-abi=hard -ffast-math"
