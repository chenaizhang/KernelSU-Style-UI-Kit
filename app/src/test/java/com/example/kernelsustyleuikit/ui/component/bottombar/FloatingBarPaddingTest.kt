package com.example.kernelsustyleuikit.ui.component.bottombar

import androidx.compose.ui.unit.dp
import org.junit.Assert.assertEquals
import org.junit.Test

class FloatingBarPaddingTest {
    @Test
    fun hiddenGestureHandleKeepsClearance() {
        assertEquals(28.dp, floatingBarBottomPadding(0.dp))
    }

    @Test
    fun visibleNavigationBarAddsEightDpAboveTheInset() {
        assertEquals(24.dp, floatingBarBottomPadding(16.dp))
        assertEquals(32.dp, floatingBarBottomPadding(24.dp))
        assertEquals(56.dp, floatingBarBottomPadding(48.dp))
    }
}
