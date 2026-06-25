package com.pixxxar.echofrombeyond.config;

import net.minecraftforge.common.ForgeConfigSpec;

public class EchoConfig {
    public static final ForgeConfigSpec SPEC;
    public static final ForgeConfigSpec.BooleanValue ENABLE_JUMPSCARES;
    public static final ForgeConfigSpec.DoubleValue ANOMALY_CHANCE;
    public static final ForgeConfigSpec.DoubleValue ECHO_SPAWN_CHANCE;
    public static final ForgeConfigSpec.BooleanValue ENABLE_FAKE_SYSTEM_MESSAGES;
    public static final ForgeConfigSpec.IntValue ARG_DIFFICULTY;
    public static final ForgeConfigSpec.BooleanValue ENABLE_ECHO_SCREENSHOTS;
    public static final ForgeConfigSpec.DoubleValue SCREENSHOT_CHANCE;
    public static final ForgeConfigSpec.BooleanValue SCREENSHOT_ONLY_DURING_ARG_EVENTS;
    public static final ForgeConfigSpec.BooleanValue ENABLE_FAKE_CRASHES;
    public static final ForgeConfigSpec.DoubleValue FAKE_CRASH_CHANCE;
    public static final ForgeConfigSpec.BooleanValue FAKE_CRASH_ONLY_AT_NIGHT;
    public static final ForgeConfigSpec.BooleanValue ENABLE_DEBUG_CRASH_COMMAND;

    static {
        ForgeConfigSpec.Builder b = new ForgeConfigSpec.Builder();
        b.push("Echo From Beyond");
        ENABLE_JUMPSCARES = b.comment("Enable loud ARG stingers / jumpscare-like effects.").define("enableJumpscares", true);
        ANOMALY_CHANCE = b.comment("Per-player random anomaly chance per server tick. Keep low.").defineInRange("anomalyChance", 0.00006D, 0D, 1D);
        ECHO_SPAWN_CHANCE = b.defineInRange("echoSpawnChance", 0.00002D, 0D, 1D);
        ENABLE_FAKE_SYSTEM_MESSAGES = b.define("enableFakeSystemMessages", true);
        ARG_DIFFICULTY = b.comment("1 easy, 2 normal, 3 cryptic.").defineInRange("argDifficulty", 2, 1, 3);
        b.push("safe_screenshots");
        ENABLE_ECHO_SCREENSHOTS = b.comment("Only captures the current Minecraft framebuffer into .minecraft/echo_screenshots. Never captures desktop windows.").define("enableEchoScreenshots", true);
        SCREENSHOT_CHANCE = b.defineInRange("screenshotChance", 0.35D, 0D, 1D);
        SCREENSHOT_ONLY_DURING_ARG_EVENTS = b.define("screenshotOnlyDuringARGEvents", true);
        b.pop();
        b.push("fake_crashes");
        ENABLE_FAKE_CRASHES = b.comment("Shows a fake crash GUI. Does not crash or corrupt Minecraft.").define("enableFakeCrashes", true);
        FAKE_CRASH_CHANCE = b.defineInRange("fakeCrashChance", 0.08D, 0D, 1D);
        FAKE_CRASH_ONLY_AT_NIGHT = b.define("fakeCrashOnlyAtNight", true);
        ENABLE_DEBUG_CRASH_COMMAND = b.comment("DANGEROUS FOR TESTING ONLY. Enables /echo debug_crash controlled real RuntimeException.").define("enableDebugCrashCommand", false);
        b.pop();
        b.pop();
        SPEC = b.build();
    }
}
