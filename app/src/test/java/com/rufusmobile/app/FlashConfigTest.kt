package com.rufusmobile.app

import com.rufusmobile.app.model.FilesystemType
import com.rufusmobile.app.model.FlashConfig
import com.rufusmobile.app.model.PartitionScheme
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class FlashConfigTest {
    @Test
    fun rejectsFat32Over4GbWithoutSplit() {
        val cfg = FlashConfig(PartitionScheme.GPT, FilesystemType.FAT32, false, 5_000_000_000L)
        assertFalse(cfg.isValid())
    }

    @Test
    fun allowsFat32WithSplitEnabled() {
        val cfg = FlashConfig(PartitionScheme.GPT, FilesystemType.FAT32, true, 5_000_000_000L)
        assertTrue(cfg.isValid())
    }
}