<!--
SPDX-FileCopyrightText: 2018 yuzu Emulator Project
SPDX-FileCopyrightText: 2026 freeyu contributors
SPDX-License-Identifier: GPL-2.0-or-later
-->

<h1 align="center">
  <br>
  <img src="dist/freeyu.svg" alt="freeyu" width="200">
  <br>
  <b>freeyu</b>
  <br>
</h1>

<h4 align="center"><b>freeyu</b> is a free, open-source Nintendo Switch emulator written in C++.
<br>
It is a community continuation of the <a href="https://web.archive.org/web/20240303155638/https://yuzu-emu.org/">yuzu</a> emulator, whose development ended in March 2024.
</h4>

<p align="center">
  <a href="#status">Status</a> |
  <a href="#building">Building</a> |
  <a href="#iphone-and-ipad">iPhone and iPad</a> |
  <a href="#legal">Legal</a> |
  <a href="#license">License</a>
</p>

## Status

freeyu starts from the last public yuzu source code. The work so far:

* **Rebrand.** The project, apps, binaries (`freeyu`, `freeyu-cmd`, `freeyu-room`),
  CMake options (`FREEYU_*`), Android package (`org.freeyu.freeyu_emu`) and logo
  are now freeyu.
* **Builds again** on current Linux distributions with Qt 6, and has a working
  GitHub Actions build (`.github/workflows/build.yml`).
* **Existing yuzu data is picked up.** If you have no freeyu data folder yet but
  do have a yuzu one, freeyu uses the yuzu folder, so your keys, saves and
  installed content keep working.
* **yuzu's online services are gone**, so telemetry is off by default and the
  public multiplayer lobby does not work. Direct-connect multiplayer and
  self-hosted rooms (`freeyu-room`) still work.

Supported platforms are Linux and Windows on the desktop, and Android. macOS
builds are possible but untested.

## Building

You need the git submodules:

```sh
git clone --recursive <this repository's URL>
# or, in an existing checkout:
git submodule update --init --recursive
```

### Linux (tested on Ubuntu 24.04)

```sh
sudo apt-get install build-essential cmake ninja-build pkg-config nasm glslang-tools \
  libboost-context-dev libboost-dev libfmt-dev liblz4-dev libzstd-dev nlohmann-json3-dev \
  libopus-dev libssl-dev libusb-1.0-0-dev catch2 libavcodec-dev libavfilter-dev \
  libavutil-dev libswscale-dev libva-dev libsdl2-dev libgl-dev libxkbcommon-dev zlib1g-dev \
  libenet-dev libsimpleini-dev qt6-base-dev qt6-base-private-dev qt6-tools-dev qt6-tools-dev-tools

cmake -S . -B build -G Ninja -DCMAKE_BUILD_TYPE=Release \
  -DENABLE_QT6=ON -DENABLE_QT_TRANSLATION=ON -DFREEYU_USE_BUNDLED_FFMPEG=OFF
cmake --build build
./build/bin/freeyu
```

### Windows, macOS, Android

The upstream guides still apply. Where they mention a `YUZU_*` CMake option, use
the `FREEYU_*` one instead (for example `-DFREEYU_USE_BUNDLED_VCPKG=ON`).

* [Building for Windows](https://github.com/yuzu-mirror/yuzu/wiki/Building-For-Windows)
* [Building for Linux](https://github.com/yuzu-mirror/yuzu/wiki/Building-For-Linux)
* Android: open `src/android` in Android Studio, or run `./gradlew assembleMainlineRelease` there.

### Downloads

Every GitHub Actions run of the `build` workflow uploads a Linux tarball and an
Android APK (`freeyu-android-arm64`). Open the run on the repository's
**Actions** tab and download them under **Artifacts**. On Android, unzip the
download and install the APK (allow installing from unknown sources).

## iPhone and iPad

iOS support is planned but not started. [docs/IOS.md](docs/IOS.md) explains what
a port involves (JIT, memory limits, MoltenVK) and lays out the steps, beginning
with an Apple Silicon macOS build.

## Legal

freeyu does not come with any games, keys or firmware, and does not help you get
them. Use it only with games and system files you dumped from your own console.
freeyu is not affiliated with Nintendo; "Nintendo Switch" is a trademark of Nintendo.

## License

freeyu is licensed under the GPLv3 (or any later version). See [LICENSE.txt](LICENSE.txt).
It is based on yuzu, © yuzu Emulator Project and contributors. Their copyright
notices are kept in the source files.
