package com.rufusmobile.app.usb

class NativeScsiClient {
    init {
        System.loadLibrary("rufus_scsi")
    }
    external fun nativeProbe(fd: Int): Long
    external fun nativeWriteChunk(fd: Int, lba: Long, data: ByteArray, length: Int): Int
}