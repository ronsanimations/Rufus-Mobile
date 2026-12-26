cmake_minimum_required(VERSION 3.22.1)
project(rufus_scsi LANGUAGES C CXX)

add_library(rufus_scsi SHARED
    scsi_bridge.cpp
    scsi_bot.c
    mbr_gpt_writer.c
    fat32_exfat_fmt.c
    wim_splitter.c
)

find_library(log-lib log)
target_include_directories(rufus_scsi PRIVATE ${CMAKE_CURRENT_SOURCE_DIR})
target_link_libraries(rufus_scsi ${log-lib})