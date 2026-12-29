package dev.gtpclient.gui;

/** Pure layout math shared by ClickGUI rendering and automated tests. */
final class ClickGuiLayout {
    private static final int OUTER_PADDING = 12;
    private static final int COLUMN_GAP = 7;
    private static final int MIN_DESKTOP_PANEL_WIDTH = 225;

    private ClickGuiLayout() {
    }

    static int columns(int viewportWidth) {
        if (viewportWidth < 520) return 1;
        int availableWidth = Math.max(0, viewportWidth - OUTER_PADDING * 2);
        int fit = (availableWidth + COLUMN_GAP) / (MIN_DESKTOP_PANEL_WIDTH + COLUMN_GAP);
        return Math.max(2, Math.min(7, fit));
    }

    static int panelWidth(int viewportWidth, int requestedColumns) {
        int safeColumns = Math.max(1, requestedColumns);
        int gaps = COLUMN_GAP * (safeColumns - 1);
        int availableWidth = viewportWidth - OUTER_PADDING * 2 - gaps;
        return Math.max(1, availableWidth / safeColumns);
    }

    static int clampScroll(int requestedScroll, int maxScroll) {
        return Math.max(0, Math.min(Math.max(0, maxScroll), requestedScroll));
    }
}
