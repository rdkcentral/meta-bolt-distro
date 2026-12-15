SUMMARY = "Firebolt C++ Test Application"
DESCRIPTION = "Native C++ test application for exercising firebolt-cpp-client APIs and events"
LICENSE = "CLOSED"
#LIC_FILES_CHKSUM = "file://../../LICENSE;md5=3b83ef96387f14655fc854ddc3c6bd57"

inherit cmake pkgconfig

SRC_URI = "git://github.com/rdkcentral/feature-test-tools;protocol=https;nobranch=1"
SRCREV = "bae4b894a9c8ea9e418b1219c6f8ac9c37151138"
SRC_URI[sha256sum] = "781a1c535ac54533365d56b41200e2abf8b93417cb1d4fba82cfd32e1e0ee8b3"
PV = "3.0.1"
PR = "r0"

S = "${WORKDIR}/git/firebolt-test-app/native"

DEPENDS = "firebolt-cpp-client nlohmann-json cairo virtual/egl virtual/libgles2 freetype westeros-simpleshell libxkbcommon websocketpp asio openssl"
RDEPENDS:${PN} += "firebolt-cpp-client firebolt-cpp-transport cairo westeros-simpleshell libxkbcommon xkeyboard-config openssl"

EXTRA_OECMAKE:append = " \
    -DBUILD_FIREBOLT_APP=ON \
    -DGL_MODULE_SHARED=ON \
    "

FILES:${PN} += " /usr/share/fonts"
