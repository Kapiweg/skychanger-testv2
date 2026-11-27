package dev.skychanger;

public enum SkyPreset {
    SATURN("Saturn", 0xFF05060F, 0xFF141B3A, true),
    AURORA("Aurora", 0xFF04141A, 0xFF1F7A5C, true),
    GALAXY("Galaxy", 0xFF0A0614, 0xFF3B2A5E, true),
    NEBULA("Nebula", 0xFF14062B, 0xFF7A2E9E, true),
    METEORS("Meteors", 0xFF07070F, 0xFF2A2347, true),
    STAR_TRAILS("Star Trails", 0xFF03050C, 0xFF111A33, true),
    COMET("Comet", 0xFF050A18, 0xFF1D3B6B, true),
    HYPERSPACE("Hyperspace", 0xFF000008, 0xFF0B1230, true),
    SUNSET("Sunset", 0xFFE8607A, 0xFFF2A872, false),
    GOLDEN_SUNSET("Golden Sunset", 0xFFE9A25F, 0xFFF6D08A, false),
    PINK_SUNSET("Pink Sunset", 0xFFD65DB1, 0xFFF9B2C9, false),
    DAWN("Dawn", 0xFF6E8BD6, 0xFFFFC8A2, false),
    CLEAR_DAY("Clear Day", 0xFF4A90E2, 0xFFBEE3FF, false),
    TWILIGHT("Twilight", 0xFF2D2A6E, 0xFFB46FA8, true),
    MIDNIGHT("Midnight", 0xFF02030A, 0xFF0A1024, true),
    BLOOD_MOON("Blood Moon", 0xFF2A0508, 0xFF8A1A1F, true),
    OVERCAST("Overcast", 0xFF6B7280, 0xFFB5BCC6, false),
    DEEP_SPACE("Deep Space", 0xFF000000, 0xFF06060E, true),
    COTTON_CANDY("Cotton Candy", 0xFF9ED8FF, 0xFFFFB7E1, false),
    OCEAN_DUSK("Ocean Dusk", 0xFF123A63, 0xFF3FA7B8, true);

    public final String label;
    /** Kolor nieba na gorze (ARGB). */
    public final int top;
    /** Kolor nieba przy horyzoncie (ARGB). */
    public final int horizon;
    public final boolean stars;

    SkyPreset(String label, int top, int horizon, boolean stars) {
        this.label = label;
        this.top = top;
        this.horizon = horizon;
        this.stars = stars;
    }
}
