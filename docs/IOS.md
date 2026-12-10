<!--
SPDX-FileCopyrightText: 2026 freeyu contributors
SPDX-License-Identifier: GPL-3.0-or-later
-->

# iPhone / iPad support: roadmap

freeyu does **not** run on iOS yet. This page records what a port needs, in the
order it should be done, so work can start in small, testable steps.

## Why it is feasible

Most of the hard parts already exist in this codebase, because the Android port
runs on similar hardware:

| Need on iOS                 | What freeyu already has                                        |
|-----------------------------|----------------------------------------------------------------|
| ARM64 CPU recompiler        | dynarmic's arm64 backend (`src/dynarmic`), used on Android   |
| Vulkan on Apple GPUs        | MoltenVK support, already used by the macOS build (`YUZU_USE_BUNDLED_MOLTENVK`) |
| A non-Qt, touch frontend    | The Android app shows the shape: a thin native layer (`src/android/app/src/main/jni`) driving the shared core |
| Touch overlay, controllers  | Android overlay logic and the SDL / input_common drivers       |

## What makes it hard

1. **JIT.** dynarmic generates machine code at run time. iOS forbids that for
   normal apps: memory can't be both writable and executable unless the
   process is being debugged. In practice an iOS build has to be sideloaded
   (AltStore, SideStore, a developer certificate) and JIT switched on by a
   debugger-attach tool. Which tools work depends on the iOS version and the
   device, and changes often. The App Store accepts emulators but not JIT, and
   a pure interpreter is far too slow for Switch games.
2. **Memory.** Switch games expect 4–8 GB of guest memory, and fastmem reserves
   a very large virtual address range. That needs the
   `com.apple.developer.kernel.increased-memory-limit` and
   `com.apple.developer.kernel.extended-virtual-addressing` entitlements, and in
   practice a device with 8 GB of RAM or more.
3. **GPU features.** MoltenVK translates Vulkan to Metal but lacks some
   features games use (for example geometry shaders and transform feedback),
   so some games will render incorrectly until workarounds are added.
4. **Tooling.** iOS builds need Xcode on a Mac. None of this can be built or
   tested from Linux or Windows.

## Plan

### Phase 1: macOS on Apple Silicon (closest stepping stone)
- Eden, which freeyu is built on, already builds for macOS (Homebrew Clang,
  bundled MoltenVK). Confirm the freeyu build boots games on an M-series Mac.
- Add a macOS job to `.github/workflows/build.yml`.
- This proves the CPU and GPU path that iOS will reuse, with none of the
  iOS restrictions.

### Phase 2: the core as an iOS library
- Add an iOS configuration to CMake (`CMAKE_SYSTEM_NAME=iOS`, arm64): build the
  core, video_core, audio_core, input_common, hid_core and shader_recompiler as
  static libraries; switch off Qt, the SDL frontend, libusb, the web service and
  the room server.
- Build the dependencies for iOS through CPMUtil (`cpmfile.json`), the way the
  Android build bundles them, and bundle MoltenVK as an xcframework.
- Add an iOS build to CI that only compiles, to stop regressions.

### Phase 3: a minimal app
- A small SwiftUI/UIKit app, written in the spirit of the Android frontend:
  a C or Objective-C++ bridge exposing boot / pause / stop / input to Swift.
- Rendering through a `CAMetalLayer` handed to MoltenVK via `VK_EXT_metal_surface`.
- Game import with the Files app (`UIDocumentPickerViewController`); keys and
  firmware import.
- Input: the Game Controller framework for MFi, Xbox and PlayStation pads,
  plus a touch overlay based on the Android one.
- Audio through cubeb's Core Audio / AudioUnit backend.

### Phase 4: performance and limits
- JIT detection at start-up, with a clear message when JIT is unavailable.
- Memory entitlements; turn on fastmem only when the address-space reservation succeeds.
- Shader cache and pipeline cache tuning for Metal through MoltenVK.

### Phase 5: polish
- Settings UI, per-game settings, save import/export, thermal and battery
  options, iPad layout.

## Where to start

Phase 1 needs a Mac with Apple Silicon and Xcode. Once one is available, the
first concrete tasks are:

1. Build on macOS following [docs/Build.md](Build.md) and fix whatever breaks.
2. Boot a homebrew title, then a commercial game you have dumped yourself.
3. Commit the macOS CI job.
