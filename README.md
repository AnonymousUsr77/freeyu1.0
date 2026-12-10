<!--
# SPDX-FileCopyrightText: Copyright 2025 Eden Emulator Project
# SPDX-License-Identifier: GPL-3.0-or-later

# SPDX-FileCopyrightText: 2018 yuzu Emulator Project
# SPDX-License-Identifier: GPL-2.0-or-later

# SPDX-FileCopyrightText: 2026 freeyu contributors
# SPDX-License-Identifier: GPL-3.0-or-later
-->

<h1 align="center">
  <br>
  <img src="./dist/qt_themes/default/icons/256x256/freeyu.png" alt="freeyu" width="200">
  <br>
  <b>freeyu</b>
  <br>
</h1>

<h4 align="center"><b>freeyu</b> is a free and open-source Nintendo Switch emulator written in C++,
for Android, Linux, Windows and macOS.
<br>
It is built on <a href="https://github.com/eden-emulator/mirror">Eden</a>, the most active continuation of
<a href="https://web.archive.org/web/20240303155638/https://yuzu-emu.org/">yuzu</a>.
</h4>

<p align="center">
  <a href="#download">Download</a> |
  <a href="#whats-different-from-eden">Differences from Eden</a> |
  <a href="#building">Building</a> |
  <a href="#iphone-and-ipad">iPhone and iPad</a> |
  <a href="#legal">Legal</a> |
  <a href="#license">License</a>
</p>

## Download

Every push to `master` is built by GitHub Actions (`.github/workflows/build.yml`).
Open the latest successful run on the **Actions** tab and download:

* `freeyu-android-arm64`: the Android APK (64-bit ARM, Android 13 or later).
  Unzip it and open `freeyu-android-arm64.apk` on your phone. It installs over
  an earlier freeyu APK and keeps your games and settings.
* `freeyu-linux-x86_64`: Linux binaries.

## What's different from Eden

freeyu tracks Eden's code closely so that Eden's improvements, many of them for
Android performance, can keep being merged in. The changes are:

* **Name and logo.** The apps, binaries (`freeyu`, `freeyu-cli`, `freeyu-room`),
  Android package (`org.freeyu.freeyu_emu`) and data folder (`freeyu`) are renamed,
  with a new logo. Data from Eden's predecessors (yuzu, suyu, citron, sudachi) is
  still offered for migration on first start.
* **Builds on GitHub.** freeyu's CI builds the Android APK and the Linux build.
* **No "Optimized" (Genshin spoof) Android flavour.** It pretended to be another
  company's app; freeyu does not ship it.

Eden's documentation, which mostly applies to freeyu as well, is in [docs](./docs);
the [user handbook](./docs/user/README.md) is a good start.

## Building

See the [General Build Guide](docs/Build.md) and the [Android guide](docs/build/Android.md).
A desktop build needs Clang 19+ or GCC 16+ and CMake 3.31+. Dependencies are
downloaded during configuration; `.github/workflows/build.yml` shows a working
setup for Ubuntu 24.04.

## iPhone and iPad

iOS support is planned but not started. [docs/IOS.md](docs/IOS.md) explains what
a port involves (JIT, memory limits, MoltenVK) and lays out the steps, beginning
with the macOS build on Apple Silicon.

## Legal

freeyu does not come with any games, keys or firmware, and does not help you get
them. Use it only with games and system files you dumped from your own console.
freeyu is not affiliated with Nintendo, Eden or yuzu; "Nintendo Switch" is a
trademark of Nintendo.

## License

freeyu is licensed under the GPLv3 (or any later version). See [LICENSE.txt](LICENSE.txt).

## Special thanks

freeyu exists because of the [Eden](https://github.com/eden-emulator/mirror) and
yuzu developers, and the projects Eden thanks: Ryujinx, Sudachi, Citron, Torzu,
Suyu and Ryubing. Their copyright notices are kept in the source files.
