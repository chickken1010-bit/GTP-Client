package dev.gtpclient.gui;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

final class ClickGuiLayoutTest {
    @Test
    void narrowViewportsUseOneColumn() {
        assertEquals(1, ClickGuiLayout.columns(519));
        assertEquals(1, ClickGuiLayout.columns(360));
    }

    @Test
    void desktopColumnsStayWithinSupportedRange() {
        assertEquals(2, ClickGuiLayout.columns(520));
        assertEquals(7, ClickGuiLayout.columns(2200));
        assertTrue(ClickGuiLayout.columns(1280) >= 2);
    }

    @Test
    void panelWidthNeverBecomesZeroOrNegative() {
        for (int width = 1; width <= 520; width++) {
            assertTrue(ClickGuiLayout.panelWidth(width, ClickGuiLayout.columns(width)) >= 1,
                "non-positive panel width at viewport " + width);
        }
        assertTrue(ClickGuiLayout.panelWidth(240, 7) >= 1);
    }

    @Test
    void settingControlsSupportTouchMinusAndPlusTargets() {
        assertEquals(-1, ClickGuiLayout.settingDirection(0, 270, 0, 310));
        assertEquals(1, ClickGuiLayout.settingDirection(0, 295, 0, 310));
        assertEquals(1, ClickGuiLayout.settingDirection(0, 120, 0, 310));
        assertEquals(-1, ClickGuiLayout.settingDirection(1, 120, 0, 310));
        assertEquals(0, ClickGuiLayout.settingDirection(2, 120, 0, 310));
    }

    @Test
    void scrollIsClampedToContentBounds() {
        assertEquals(0, ClickGuiLayout.clampScroll(-20, 100));
        assertEquals(60, ClickGuiLayout.clampScroll(60, 100));
        assertEquals(100, ClickGuiLayout.clampScroll(180, 100));
        assertEquals(0, ClickGuiLayout.clampScroll(50, -1));
    }
}
