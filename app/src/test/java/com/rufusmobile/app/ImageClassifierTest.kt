package com.rufusmobile.app

import com.rufusmobile.app.image.ImageClassifier
import com.rufusmobile.app.model.ImageKind
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class ImageClassifierTest {
    private val classifier = ImageClassifier()

    @Test
    fun detectsRawImg() {
        val desc = classifier.classify("sailos.img", 4_000_000_000L, false, false, 0L)
        assertEquals(ImageKind.RAW_IMG, desc.kind)
    }

    @Test
    fun flagsOversizedWindowsWim() {
        val desc = classifier.classify("Win11.iso", 6_000_000_000L, true, true, 5_000_000_000L)
        assertEquals(ImageKind.WINDOWS_ISO, desc.kind)
        assertTrue(desc.requiresWimSplitOrNtfs)
    }
}