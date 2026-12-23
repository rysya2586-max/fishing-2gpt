# Chub Fishing Expansion

Minecraft 1.12.2 Forge mod.

## Build

Use Java 8 and Gradle 4.10.3 with network access to the MinecraftForge Maven repository:

```bash
gradle build --no-daemon
```

The build uses ForgeGradle 2.3 with the Forge 1.12.2-14.23.5.2847 development environment, remaps recovered SRG-named sources using stable MCP mappings, and writes the reobfuscated mod JAR to `build/libs/`. The resulting mod targets Minecraft 1.12.2 and can be used with later 1.12.2 Forge releases.

The result is written to `build/libs/ChubFishingExpansion_2.2-2.2.jar`.
