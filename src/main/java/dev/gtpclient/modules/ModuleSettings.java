package dev.gtpclient.modules;

/** Persisted controls shared by module implementations and the ClickGUI. */
public final class ModuleSettings {
    public static int aimRange = 5;
    public static int aimStrength = 12;
    public static int triggerRange = 4;
    public static int speedBoost = 25;
    public static int elytraBoost = 35;
    public static int zoomDivisor = 3;
    public static int autoShieldRange = 4;
    public static int espRange = 64;
    public static int chunkBorderRadius = 1;
    public static int durabilityPercent = 20;

    public static int autoMineDelay = 1;
    public static int autoMineMaxPerMinute = 60;
    public static int nukerRadius = 1;
    public static int nukerDelay = 2;
    public static int nukerMaxPerMinute = 30;
    public static int inventorySortDelay = 2;
    public static boolean inventorySortHotbar = false;
    public static double autoFireworkMinSpeed = 0.7;
    public static int autoFireworkCooldown = 40;
    public static int autoFireworkMaxPerMinute = 12;
    public static String autoTpaWhitelist = "";
    public static int autoTpaMaxPerMinute = 6;
    public static String autoSellCommand = "";
    public static int antiTrapThreshold = 3;
    public static boolean antiTrapAutoPearl = false;
    public static int antiTrapCooldown = 40;
    public static boolean noRenderParticlesMinimal = true;
    public static int entityCullPercent = 70;

    private ModuleSettings() {}
}
