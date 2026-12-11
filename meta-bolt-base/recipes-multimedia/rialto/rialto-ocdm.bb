SUMMARY = "Rialto-ocdm"
LICENSE  = "Apache-2.0"
LIC_FILES_CHKSUM = "file://LICENSE;md5=1fa88b316b1ce25ab7d95ae4d854ec8f"

SRC_URI = "git://github.com/rdkcentral/rialto-ocdm;protocol=https;nobranch=1"

# SRCREV for v0.10.0-r2
SRCREV = "bbdc66c8a9817e344812c586238ec4abf1d6fa53"

DEPENDS = "rialto-client gstreamer1.0 gstreamer1.0-plugins-base ocdm-headers"

S = "${WORKDIR}/git"

inherit pkgconfig cmake


