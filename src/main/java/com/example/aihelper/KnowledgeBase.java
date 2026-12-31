package com.example.aihelper;

import java.util.ArrayList;
import java.util.List;

/**
 * Offline rule-based AI: matches keywords in the player's question
 * and returns the best matching answer. No external services needed.
 */
public final class KnowledgeBase {
    private record Entry(String[] keywords, String answer) {
    }

    private static final List<Entry> ENTRIES = new ArrayList<>();

    static {
        add(new String[]{"diamond"}, "Diamonds are found between Y -64 and 16, most common around Y -59. Mine with an iron pickaxe or better, and bring a water bucket for lava!");
        add(new String[]{"iron"}, "Iron ore generates between Y -24 and 56, with a peak around Y 15. You need a stone pickaxe to mine it.");
        add(new String[]{"gold"}, "Gold ore is common in badlands biomes and below Y -16. Use an iron pickaxe or better.");
        add(new String[]{"netherite", "ancient debris"}, "Ancient debris generates between Y 8 and 22 in the Nether, most common at Y 15. Smelt it into netherite scrap, combine 4 scrap + 4 gold ingots for a netherite ingot.");
        add(new String[]{"nether", "portal"}, "Build a nether portal with 10-14 obsidian blocks and light it with flint and steel. The Nether is great for netherite, blaze rods and ender pearls.");
        add(new String[]{"end", "ender dragon", "dragon"}, "To reach the End: craft an ender eye (blaze powder + ender pearl), throw them to find the stronghold, fill the end portal frame with 12 eyes, then jump in!");
        add(new String[]{"blaze"}, "Blazes spawn in nether fortresses. Kill them for blaze rods, which you need for brewing stands and eyes of ender.");
        add(new String[]{"ender pearl"}, "Ender pearls drop from endermen. Hit an enderman in the legs so it cannot teleport away, or trade with cleric villagers.");
        add(new String[]{"enchant", "enchantment"}, "Enchant at an enchanting table surrounded by 15 bookshelves, or combine items in an anvil. Mending and Fortune are among the best enchantments.");
        add(new String[]{"mending"}, "Mending repairs your gear with collected XP. Get it from fishing, villager trades or loot chests.");
        add(new String[]{"villager", "trade"}, "Villagers offer better trades the more you trade with them. Protect them with beds, workstations and a lit area to breed them.");
        add(new String[]{"brew", "potion"}, "Brew potions at a brewing stand with blaze powder as fuel. Start with awkward potions (water bottle + nether wart), then add the main ingredient.");
        add(new String[]{"health", "heal", "heart"}, "Regenerate health by keeping your hunger bar above 18 (9 drumsticks). Golden apples and potions of healing heal instantly.");
        add(new String[]{"hunger", "food", "eat"}, "Best early food: bread from wheat or cooked meat. Golden carrots are the best saturation food. Cook food in a furnace or smoker.");
        add(new String[]{"mob", "spawn", "spawner"}, "Hostile mobs spawn in light levels of 0. Light up caves and your base with torches to stop spawns.");
        add(new String[]{"creeper"}, "Creepers explode when they get within 3 blocks. Hit them and back away, or use a bow. Cats make creepers flee!");
        add(new String[]{"farm", "crop", "wheat", "carrot", "potato"}, "Crops need light and hydrated farmland. Plant near water (within 4 blocks) and use bone meal to speed growth.");
        add(new String[]{"redstone"}, "Redstone dust carries a signal up to 15 blocks. Repeaters refresh and delay the signal; comparators compare or measure containers.");
        add(new String[]{"xp", "experience", "level"}, "Get XP from mining ores, smelting, breeding animals and killing mobs. A mob farm or a kelp farm gives steady XP.");
        add(new String[]{"shield"}, "Craft a shield with 6 planks and 1 iron ingot. Hold right-click to block attacks, and use it against creeper explosions.");
        add(new String[]{"sleep", "bed", "phantom"}, "Sleep in a bed at night to set your spawn and skip to morning. Skipping 3 nights spawns phantoms!");
        add(new String[]{"armor", "helmet", "chestplate"}, "Full diamond armor needs 24 diamonds. Enchant with Protection IV on all pieces for the best defense.");
        add(new String[]{"boat", "mount", "ride"}, "Boats are the fastest way on water; minecarts on rails are reliable over land. Saddle a horse and tame it with an empty hand.");
        add(new String[]{"craft", "recipe", "crafting"}, "Crafting basics: planks from logs, sticks from planks, a crafting table from 4 planks. Most tools use 3 of a material on top and 2 sticks below.");
        add(new String[]{"smelt", "furnace", "smoker"}, "A furnace smelts with coal or wood. A smoker cooks food twice as fast; a blast furnace smelts ores twice as fast.");
        add(new String[]{"anvil"}, "An anvil (3 iron blocks + 4 iron ingots) repairs and combines enchanted items, but costs XP levels.");
    }

    private KnowledgeBase() {
    }

    private static void add(String[] keywords, String answer) {
        ENTRIES.add(new Entry(keywords, answer));
    }

    /** Returns the best answer for the question, or null when nothing matches. */
    public static String answer(String question) {
        String q = question.toLowerCase();
        Entry best = null;
        int bestScore = 0;
        for (Entry entry : ENTRIES) {
            int score = 0;
            for (String keyword : entry.keywords()) {
                if (q.contains(keyword)) {
                    score += keyword.length();
                }
            }
            if (score > bestScore) {
                bestScore = score;
                best = entry;
            }
        }
        return best == null ? null : best.answer();
    }
}
