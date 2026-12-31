# SteelWave Microwave

A Fabric mod project targeting Minecraft Java 26.4.1.

## Toolchain
- Minecraft 26.4.1
- Java 25
- Fabric Loader 0.20.1
- Fabric API 0.170.1+26.4.1
- Fabric Loom 1.20-SNAPSHOT

## Current prototype features
- Registered stainless-steel microwave block and placeable item.
- Redstone power state.
- Four selectable effect modes: Normal Cook, Overheat, Power Surge, Defrost.
- Server-side particles and sound effects while powered.
- Crafting recipe and block/item model assets.
- Effects are cosmetic: no entity damage and no block destruction.

## Controls
- Place the microwave.
- Power it with redstone.
- Right-click to cycle modes.
- The selected mode only runs while powered.

## Build
Use a JDK 25 installation and Gradle 9.8 or newer:

```bash
gradle build
```

The remapped mod jar should appear in `build/libs/`.

## Important prototype notes
This is the first playable foundation, not the final polished release. The 26.4.1 Minecraft internals are new and the project has not been compiled or runtime-tested in this environment. The current model is a block-model placeholder using generated pixel textures; the next pass should add a dedicated 3D model, custom screen handler and synchronized GUI, door animation, turntable animation, and sound assets. Check Gradle output before putting the jar into a live world.

## Build online with GitHub Actions (no local Gradle install)
1. Create a new **public or private** GitHub repository.
2. Upload the *contents* of this project folder (including the `.github` folder) to the repository root.
3. Open the repository's **Actions** tab.
4. Select **Build SteelWave Microwave** and click **Run workflow**. (A push to `main` also starts a build.)
5. Open the completed workflow run and download the `steelwave-microwave-jar` artifact.
6. Extract the downloaded artifact ZIP. The `.jar` inside is the mod file to place in your Fabric `mods` folder.

If the workflow fails, open the failed run, expand the **Build mod** step, and share the complete error log. This workflow compiles the current prototype; it does not mean the mod has been runtime-tested in Minecraft.
