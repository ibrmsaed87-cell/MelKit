package com.spinel.melkit.ui;

/** The one primary action shown during game file setup. */
public enum ShizukuSetupAction {
    INSTALL, OPEN, CONNECT, BROWSE;

    public static ShizukuSetupAction resolve(boolean installed, boolean running, boolean connected) {
        if (!installed) return INSTALL;
        if (!running) return OPEN;
        return connected ? BROWSE : CONNECT;
    }
}
