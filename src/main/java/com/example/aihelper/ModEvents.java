package com.example.aihelper;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.minecraft.network.chat.Component;
import net.minecraft.util.RandomSource;

import java.util.List;

public final class ModEvents {
    private static final List<String> TIPS = List.of(
            "Never dig straight down.",
            "Always carry a water bucket to MLG your falls and break lava landings.",
            "A bed explodes in the Nether and the End - never sleep there.",
            "Mark your base path with torches so you can find your way home.",
            "Crouch (shift) when building near edges so you cannot fall.",
            "Cats scare creepers away - bring one to your base entrance.",
            "Fortune III on diamonds gives up to 4 gems per ore block.",
            "Keep a spare set of tools in an ender chest for emergencies."
    );

    private static final RandomSource RANDOM = RandomSource.create();

    private ModEvents() {
    }

    public static String randomTip() {
        return TIPS.get(RANDOM.nextInt(TIPS.size()));
    }

    public static void init() {
        ServerPlayConnectionEvents.JOIN.register((handler, sender, server) ->
                handler.getPlayer().sendSystemMessage(Component.literal(
                        "§b[AI Helper]§r Welcome! Type /ai ask <your question> and I will help you. Try /ai help.")));
    }
}
