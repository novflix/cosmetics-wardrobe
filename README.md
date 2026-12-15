<div align="center">

# Cosmetics Wardrobe

**A small NeoForge mod for Minecraft that adds wearable cosmetic head accessories**

[![Minecraft](https://img.shields.io/badge/Minecraft-1.21.1-62B47A?style=flat-square)](https://www.minecraft.net/)
[![NeoForge](https://img.shields.io/badge/NeoForge-21.1.268-F28C28?style=flat-square)](https://neoforged.net/)
[![Java](https://img.shields.io/badge/Java-21-ED8B00?style=flat-square&logo=openjdk&logoColor=white)](https://adoptium.net/)
[![Version](https://img.shields.io/badge/Version-Alpha%200.4.0-blueviolet?style=flat-square)](#version-history)
[![License](https://img.shields.io/badge/License-All%20Rights%20Reserved-red?style=flat-square)](./TEMPLATE_LICENSE.txt)

</div>

## Overview

**Cosmetics Wardrobe** is a Minecraft 1.21.1 (NeoForge) mod that adds a collection of cosmetic head accessories.  
Each item is wearable in the helmet slot and has a custom 3D item model and a separate 3D model when worn.
The inventory meshes use the same geometry and texture layout as the worn accessories, with a viewpoint and scale set for each item.

## Features

- Wearable cosmetic accessories for the helmet slot
- Custom 3D inventory models loaded from Wavefront OBJ assets by NeoForge
- Custom rendered head models in-game
- Dedicated creative tab: **Cosmetics Wardrobe**
- Lightweight content mod (no extra dependencies)

## Included Cosmetics

| Item | ID |
|------|----|
| Blue Headphones | `blue_headphones` |
| Amethyst Wizard Hat | `wizards_hat` |
| Red-Nose Clown Mask | `simple_clown_mask` |
| Creeper Mask | `creeper_mask` |
| Cardboard Box | `box` |
| Rana's Hat | `ranas_hat` |
| Fur Ushanka | `warm_hat` |
| Chef's Toque | `chefs_hat` |
| Horned Viking Helm | `viking_helmet` |
| Miner's Hard Hat | `miners_helmet` |
| Aviator Cap | `pilots_helmet` |
| Judge's Wig | `judges_wig` |
| Red-Band Top Hat | `top_hat` |
| Straw Hat | `straw_hat` |
| Blue Bobble Hat | `warm_hat_2` |

## Getting Started

### Prerequisites

- **Java 21** (JDK)
- **Minecraft 1.21.1**
- **NeoForge 21.1.268** (for running the built mod)

### Build from Source

Clone the repository and build with the Gradle wrapper:

```bash
git clone https://github.com/novflix/cosmetics-wardrobe.git
cd cosmetics-wardrobe
```

**Windows (PowerShell):**

```powershell
.\gradlew.bat build
```

**Linux / macOS:**

```bash
./gradlew build
```

The built mod JAR will be located in `build/libs/`.

### Run in Development

**Windows (PowerShell):**

```powershell
.\gradlew.bat runClient
```

**Linux / macOS:**

```bash
./gradlew runClient
```

## Usage

1. Launch Minecraft with the mod installed.
2. Open the **Cosmetics Wardrobe** creative tab (or use commands to give yourself an item).
3. Equip a cosmetic item in the **helmet slot**.
4. Enjoy the custom look.

Example command:

```mcfunction
/give @p cosmetics_wardrobe:wizards_hat
```

## Project Structure

```text
src/
├── main/
│   ├── java/com/example/cosmetics_wardrobe/
│   │   ├── CosmeticsWardrobeMod.java      # Mod entrypoint
│   │   ├── ModAccessories.java            # Item/material/tab registration
│   │   ├── CosmeticArmorItem.java         # Cosmetic armor item behavior
│   │   ├── BodyPart.java                  # Body slot mapping
│   │   └── client/
│   │       ├── ClientAccessories.java     # Client model bindings
│   │       ├── AccessoryMesh.java         # Shared model mesh helper
│   │       └── *Model.java                # Per-accessory 3D models
│   ├── resources/assets/cosmetics_wardrobe/
│   │   ├── lang/                          # English, Russian, Spanish, Brazilian Portuguese, German
│   │   ├── models/item/                   # Item model references and OBJ meshes
│   │   └── textures/                      # Item and armor textures
│   └── templates/
│       └── META-INF/neoforge.mods.toml    # Mod metadata template
└── generated/resources/                   # Generated resources (if any)
```

## Tech Stack

- **Java 21**
- **NeoForge ModDevGradle** (`net.neoforged.moddev`)
- **Parchment mappings** (for parameter names/javadocs in development)

## Versioning

**Current version:** `Alpha 0.4.0`

This project uses a simple semantic versioning scheme during alpha development: `Alpha MAJOR.MINOR.PATCH`.

### How version numbers change

| Change type | When to use | Version bump | Example |
|-------------|-------------|--------------|---------|
| `fix` | Bug fix, model/texture adjustment, small tweak | Patch: `Alpha 0.1.0` -> `Alpha 0.1.1` | `fix: lower chef hat model (Alpha 0.1.1)` |
| `feat` | New cosmetic item or new feature | Minor: `Alpha 0.1.1` -> `Alpha 0.2.0` | `feat: add viking helmet (Alpha 0.2.0)` |
| `breaking` | Breaking change, rename/removal, major rework | Major: `Alpha 0.2.0` -> `Alpha 1.0.0` | `breaking: rename accessory IDs (Alpha 1.0.0)` |

### Commit rule

- **Every commit must include a version change.**
- Write the resulting version in **every commit message** (for example: `feat: add chef hat (Alpha 0.2.0)`).
- Bump the project version in the same commit (`README.md` and `gradle.properties` / mod metadata) so the code and commit history stay in sync.
- Do not make commits without specifying the version.

## Version History

### Alpha 0.4.0 (Current)

- Added 2 new head cosmetics:
  - Straw Hat
  - Warm Hat 2
- Updated Top Hat textures with revised version from `to-add`.
- Restored the original Warm Hat and kept the new variant as a separate item.
- Adjusted positioning/rotation for Straw Hat and Warm Hat 2.

### Alpha 0.3.0

- Added 2 new head cosmetics:
  - Judge's Wig
  - Top Hat
- Updated Pilot's Helmet and Judge's Wig models/textures with revised versions from `to-add`.
- Adjusted positioning/rotation for newly added cosmetics.

### Alpha 0.2.0

- Added 2 new head cosmetics:
  - Miner's Helmet
  - Pilot's Helmet
- Adjusted positioning for newly added helmets.

### Alpha 0.1.0

- Initial public alpha release.
- Added the **Cosmetics Wardrobe** creative tab.
- Added 9 wearable head cosmetics:
  - Blue Headphones
  - Wizard's Hat
  - Simple Clown Mask
  - Creeper Mask
  - Box
  - Rana's Hat
  - Warm Hat
  - Chef's Hat
  - Viking Helmet
- Custom 3D item models and in-game head accessory models.

## Notes

- This mod is currently focused on head cosmetics.
- The project is built for Minecraft **1.21.1** and NeoForge **21.1.268**.

## License

**All Rights Reserved.**  
See [`TEMPLATE_LICENSE.txt`](./TEMPLATE_LICENSE.txt) for details.
