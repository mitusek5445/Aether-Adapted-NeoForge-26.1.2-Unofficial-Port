# LGPL-3.0 Modification Notice (The Aether - NeoForge 26.1.2.109Port)

## 1. Original Work & Copyright Holders
- **Original Project:** The Aether (`com.aetherteam.aether`)
- **Upstream Repository:** https://github.com/The-Aether-Team/The-Aether
- **Original Authors & Copyright Holders:** The Aether Team & Gilded Games (AlphaMode, baguchi, bconlon, Blodhgarm, Burning Cactus, Drullkus, Hugo Payn, Jaryt, Katie 'Oz' Payn, quek, Raptor, reetam, RENREN, sunsette, and contributors).
- **Source Code License:** GNU Lesser General Public License v3.0 (`LGPL-3.0-only` / `LGPL-3.0-or-later`). Full license texts are provided in `LICENSE.txt` (LGPL-3.0) and `COPYING.GPL3.txt` (GPL-3.0).
- **Assets License:** All original visual assets, textures (`.png`), audio/music (`.ogg`), 3D models, translations, and structure templates (`.nbt`) of The Aether are **All Rights Reserved (ARR)** by The Aether Team and their respective authors.
  - **Zero `.png`, `.ogg`, `.nbt`, `packs/`, or unmodified 1.21.1 `assets/aether/` files are bundled in this compiled JAR or source archive.**
  - The JSON descriptors remaining in this build (`assets/aether/items/`, `assets/aether/equipment/`, `assets/aether/models/equipment/`, `assets/minecraft/atlases/`, and `data/aether/`) consist of new 26.1.2 compatibility definitions created for this port and outputs of the LGPL-3.0 Java data generators (`com.aetherteam.aether.data.generators.*`) adapted to the 26.1.2 registry schema.

---

## 2. Notice of Modifications (Pursuant to LGPL-3.0 Section 4 & GPL-3.0 Section 5)
This software contains modified versions of The Aether's LGPL-3.0 source code, adapted to run on **Minecraft 26.1.2 (1.21.4+) / NeoForge 26.1.2.109** (Java 25 toolchain) for the Kwadratowa Przygoda non-commercial server project.

- **Date of Modifications:** October – November 2026
- **Nature & Summary of Modifications:**
  1. **Engine & Registry Port to NeoForge 26.1.2.109 (Java 25):**
     - Migrated `ResourceLocation` references to `Identifier` and updated `CompoundTag` / `ValueInput` / `ValueOutput` serialization APIs.
     - Migrated item properties, armor attributes, and recipes (`ItemStackTemplate`, `Recipe.CommonInfo`, `CookingBookInfo`) to the modern Data Components architecture.
     - Adapted dimension definitions (`the_aether.json`) and time synchronization (`SunAltarUpdatePacket`) to the `WorldClock`, `Timeline`, and `EnvironmentAttributes` systems.
  2. **Client Rendering & UI Pipeline:**
     - Updated entity and block entity renderers, particle layers, boss health overlays, and screens (`Book of Lore`, `Sun Altar`, `Incubator`) to `EntityRenderState`, `RenderPipelines`, and `GuiGraphicsExtractor`.
     - Added 26.1.2 `EquipmentAsset` definitions (`assets/aether/equipment/*.json`) and item model definitions (`assets/aether/items/*.json`).
  3. **Autonomous Aether Accessories Subsystem:**
     - Replaced external `owo-lib` / `accessories-neoforge` dependency with an internal NeoForge `AttachmentType` implementation (`AetherAccessoryAttachment`, `AetherAccessoriesMenu`, `AetherAccessoryPlayerLayer`) supporting all 8 dedicated Aether accessory slots.
  4. **External Official Asset & Structure Bridge (`AetherAssetBridge.java`):**
     - Added runtime mounting of textures, sounds, models, blockstates, language files, and the 34 `.nbt` dungeon structure templates directly from the unmodified official `aether-1.21.1-1.5.10-neoforge.jar` archive stored in `config/aether-adapted/` (automatically fetched on first startup from the official Modrinth CDN / The Aether Team Maven with SHA-512 verification).
     - Excluded all `.png`, `.ogg`, `.nbt`, `packs/`, and unmodified 1.21.1 client asset files from both the compiled JAR and this source distribution.
