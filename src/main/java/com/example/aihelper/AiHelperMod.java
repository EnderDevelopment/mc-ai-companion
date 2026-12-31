package com.example.aihelper;

import net.fabricmc.api.ModInitializer;

public final class AiHelperMod implements ModInitializer {
    public static final String MOD_ID = "aihelper";

    @Override
    public void onInitialize() {
        ModCommands.init();
        ModEvents.init();
    }
}
