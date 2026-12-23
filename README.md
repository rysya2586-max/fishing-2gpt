# Chub Fishing Expansion

Minecraft 1.12.2 Forge mod.

## Build

Use Java 8 and Gradle 4.10.3 with network access to the MinecraftForge Maven repository:

```bash
gradle build --no-daemon
```

The build remaps the recovered SRG-named Java sources using the MCP snapshot, compiles them against Forge 1.12.2, and writes the reobfuscated mod JAR to `build/libs/`.

The result is written to `build/libs/ChubFishingExpansion_2.2-2.2.jar`.
