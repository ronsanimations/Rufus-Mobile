package com.rufusmobile.app.image

import android.os.ParcelFileDescriptor
import java.io.FileInputStream

class IsoUdfInspector {
    fun hasIso9660Signature(pfd: ParcelFileDescriptor): Boolean {
        FileInputStream(pfd.fileDescriptor).use { input ->
            val skipped = input.skip(32769L)
            if (skipped < 32769L) return false
            val buf = ByteArray(5)
            return input.read(buf) == 5 && String(buf, Charsets.US_ASCII) == "CD001"
        }
    }
}