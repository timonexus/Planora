package de.timonexus.planora.utils.enums;

import java.awt.Color;

public enum Colors {

    BASE(18, 18, 18),
    CARDS(30, 30, 30),
    APP_BAR(39, 39, 39),
    MENUES(46, 46, 46),
    DIALOGS(56, 56, 56),
    TEXT(224, 224, 224),
    TEXT_SECONDARY(160, 160, 160),
    TEXT_DISABLED(108, 108, 108),
    PRIMARY(187, 134, 252),
    ERROR(179, 38, 30),
    SUCCESS(129, 199, 132),
    APPLE_CLOSE(255, 95, 87),
    APPLE_MINIMIZE(254, 188, 46),
    APPLE_MAXIMIZE(40, 200, 64);

    private final Color color;

    Colors(int r, int g, int b) {
        this.color = new Color(r, g, b);
    }

    public Color getColor() {
        return color;
    }
}