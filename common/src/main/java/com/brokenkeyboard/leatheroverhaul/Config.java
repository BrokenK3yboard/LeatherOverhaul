package com.brokenkeyboard.leatheroverhaul;

import net.neoforged.neoforge.common.ModConfigSpec;

public class Config {

    public static final ModConfigSpec SPEC;
    public static ModConfigSpec.DoubleValue KIT_BONUS_DURABILITY_MULTIPLIER;

    static {
        ModConfigSpec.Builder configBuilder = new ModConfigSpec.Builder();
        registerConfig(configBuilder);
        SPEC = configBuilder.build();
    }

    public static void registerConfig(ModConfigSpec.Builder builder) {
        KIT_BONUS_DURABILITY_MULTIPLIER = builder
                .comment("The amount of bonus durability provided by an armor kit as a multiplier of the armor's base durability.")
                .defineInRange("Armor kit bonus durability multiplier", 1.4, 1, 2);
    }
}
