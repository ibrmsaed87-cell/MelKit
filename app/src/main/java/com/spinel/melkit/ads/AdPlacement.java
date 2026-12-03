package com.spinel.melkit.ads;

/** Each completed task is eligible only from an appropriate in-app screen. */
public enum AdPlacement {
    BACKUP("library", "share"),
    DOWNLOAD_EXPORT("bundles", "share"),
    RESTORE("backups", "bundles", "share"),
    BUNDLE("bundles", "share"),
    PROFILE("profiles"),
    MOD("toggles"),
    CLEAN("scanner"),
    SCAN("scanner");

    private final String[] routes;

    AdPlacement(String... routes) { this.routes = routes; }

    public boolean allows(String route) {
        for (String allowed : routes) if (allowed.equals(route)) return true;
        return false;
    }
}
