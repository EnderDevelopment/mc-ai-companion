# AI Helper — Minecraft Mod

AI Helper is a Minecraft mod that adds an offline AI assistant to your game: a friendly helper that answers your Minecraft questions directly in the chat using a keyword-based, fully local knowledge base. It covers diamonds and other ores, the Nether, the End, enchanting, villagers, potions, farming, redstone, crafting, smelting and many more survival topics. No external services, accounts or API keys are used — everything runs locally on your machine.

## Install

1. Install the Fabric loader for Minecraft 1.21.11 and Fabric API. (The original request asked for 1.12.2, but this platform does not support 1.12.2, so the newest target version is used instead.)
2. Copy the built mod jar (`aihelper-1.0.0.jar`, available from the Export section) into your `mods` folder.
3. Launch the game. When you join a world or server you will see a welcome message from the assistant.

## Use

- `/ai ask <question>` — ask the assistant anything it knows, for example:
  - `/ai ask where do I find diamonds`
  - `/ai ask how do I make a potion`
  - `/ai ask best food for hunger`
- `/ai help` — shows usage help with example questions.
- `/ai topics` — lists every topic the knowledge base covers.
- `/ai tips` — gives you a random survival tip.
- `/ai locate` — tells you your current coordinates and dimension.

If the assistant does not recognize your question, it will tell you so and point you to `/ai help` and `/ai topics`.

---

More Minecraft mod projects by EnderDevelopment: https://github.com/EnderDevelopment

Project page: https://dash.enderdevelopment.com/community/4df49bc4-6472-4484-b2eb-fa6af0c25995?utm_source=github&utm_medium=readme&utm_campaign=auto_publish&utm_content=4df49bc4-6472-4484-b2eb-fa6af0c25995
