# SPDX-FileCopyrightText: 2017 Citra Emulator Project
# SPDX-License-Identifier: GPL-2.0-or-later

add_executable(freeyu-room
    precompiled_headers.h
    freeyu_room.cpp
    freeyu_room.rc
)

target_link_libraries(freeyu-room PRIVATE common network)
if (ENABLE_WEB_SERVICE)
    target_compile_definitions(freeyu-room PRIVATE -DENABLE_WEB_SERVICE)
    target_link_libraries(freeyu-room PRIVATE web_service)
endif()

target_link_libraries(freeyu-room PRIVATE mbedtls mbedcrypto)
if (MSVC)
    target_link_libraries(freeyu-room PRIVATE getopt)
endif()
target_link_libraries(freeyu-room PRIVATE ${PLATFORM_LIBRARIES} Threads::Threads)

if(UNIX AND NOT APPLE)
    install(TARGETS freeyu-room)
endif()

if (FREEYU_USE_PRECOMPILED_HEADERS)
    target_precompile_headers(freeyu-room PRIVATE precompiled_headers.h)
endif()

create_target_directory_groups(freeyu-room)
