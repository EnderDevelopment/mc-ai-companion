package com.example.aihelper;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.arguments.StringArgumentType;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.network.chat.Component;
import net.minecraft.commands.Commands;

public final class ModCommands {
    private static final String PREFIX = "§b[AI Helper]§r ";

    private ModCommands() {
    }

    public static void init() {
        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) ->
                dispatcher.register(Commands.literal("ai")
                        .then(Commands.literal("ask")
                                .then(Commands.argument("question", StringArgumentType.greedyString())
                                        .executes(context -> {
                                            String question = StringArgumentType.getString(context, "question");
                                            String answer = KnowledgeBase.answer(question);
                                            if (answer == null) {
                                                context.getSource().sendSuccess(() -> Component.literal(PREFIX
                                                        + "I do not know about that yet. Try /ai help to see what I can answer, or /ai tips for topics."), false);
                                            } else {
                                                context.getSource().sendSuccess(() -> Component.literal(PREFIX + answer), false);
                                            }
                                            return Command.SINGLE_SUCCESS;
                                        })))
                        .then(Commands.literal("help")
                                .executes(context -> {
                                    send(context.getSource(), "I am an offline AI assistant. Ask me things like:");
                                    send(context.getSource(), "/ai ask where do I find diamonds");
                                    send(context.getSource(), "/ai ask how do I make a potion");
                                    send(context.getSource(), "/ai ask best food for hunger");
                                    send(context.getSource(), "Other commands: /ai tips, /ai locate, /ai topics.");
                                    return Command.SINGLE_SUCCESS;
                                }))
                        .then(Commands.literal("tips")
                                .executes(context -> {
                                    send(context.getSource(), "Tip of the session: " + ModEvents.randomTip());
                                    return Command.SINGLE_SUCCESS;
                                }))
                        .then(Commands.literal("locate")
                                .executes(context -> {
                                    var source = context.getSource();
                                    var pos = source.getPosition();
                                    var level = source.getLevel();
                                    send(source, String.format("You are at X %.0f, Y %.0f, Z %.0f in %s.",
                                            pos.x, pos.y, pos.z, level.dimension().identifier()));
                                    return Command.SINGLE_SUCCESS;
                                }))
                        .then(Commands.literal("topics")
                                .executes(context -> {
                                    send(context.getSource(), "Topics I know: diamonds, iron, gold, netherite, nether portal, the End, blazes, ender pearls, enchanting, mending, villagers, potions, health, hunger, mobs, creepers, farming, redstone, xp, shields, beds, armor, boats, crafting, smelting, anvils.");
                                    return Command.SINGLE_SUCCESS;
                                }))));
    }

    private static void send(net.minecraft.commands.CommandSourceStack source, String message) {
        source.sendSuccess(() -> Component.literal(PREFIX + message), false);
    }
}
