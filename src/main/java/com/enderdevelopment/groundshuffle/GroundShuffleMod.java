package com.enderdevelopment.groundshuffle;

import net.fabricmc.api.ModInitializer;

public final class GroundShuffleMod implements ModInitializer {
    public static final String MOD_ID = "groundshuffle";

    @Override
    public void onInitialize() {
        GroundRandomizer.initialize();
    }
}
