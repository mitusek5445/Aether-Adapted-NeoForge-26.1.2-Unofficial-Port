# The Aether (NeoForge 26.1.2.109 Port)

[![License: LGPL v3](https://img.shields.io/badge/License-LGPL_v3-blue.svg)](LICENSE.txt)
[![Assets: ARR](https://img.shields.io/badge/Assets-All_Rights_Reserved-red.svg)](LICENSE-ASSETS.txt)
[![Minecraft Version](https://img.shields.io/badge/Minecraft-26.1.2-brightgreen.svg)]()
[![NeoForge Version](https://img.shields.io/badge/NeoForge-26.1.2.109-orange.svg)]()

> **Disclaimer:** This is an unofficial community port and engine adaptation of **The Aether** for **Minecraft 26.1.2 (1.21.4+)** running on **NeoForge 26.1.2.109**. All original mod design, lore, and visual/audio/structure assets are the property of **The Aether Team** and **Gilded Games**.

---

## 🌟 Overview

This source distribution contains the ported and adapted **LGPL-3.0** source code of The Aether for **NeoForge 26.1.2.109**.

- **0 `.png` textures, 0 `.ogg` audio files, 0 `.nbt` structure templates, and 0 unmodified 1.21.1 client asset files** are bundled in this source archive or the compiled JAR.
- At runtime, `AetherAssetBridge.java` mounts all original textures, sounds, models, translations, and the 34 `.nbt` dungeon structure templates directly from the unmodified official `aether-1.21.1-1.5.10-neoforge.jar` release placed in `config/aether-adapted/` (automatically fetched from the official Modrinth CDN with SHA-512 verification on first launch).
- The JSON files present in this project consist solely of 26.1.2 compatibility descriptors (`items/`, `equipment/`, `models/equipment/`, `atlases/`) and outputs of The Aether's LGPL-3.0 Java data generators adapted to the 26.1.2 registry schema.

---

## 🛠️ Building from Source

### Prerequisites:
- **Java 25 JDK** installed (configured in `build.gradle` via `JavaLanguageVersion.of(25)`).
- Internet connection (for Gradle to fetch NeoForge 26.1.2.109 dependencies).

### Build Command:
```powershell
.\gradlew.bat build
```

---

## 📜 Licensing & Legal Notice

1. **Source Code:** Licensed under the **GNU Lesser General Public License v3.0 (LGPL-3.0)**. See [`LICENSE.txt`](LICENSE.txt), [`COPYING.GPL3.txt`](COPYING.GPL3.txt), and [`NOTICE.md`](NOTICE.md) for full terms and modification notices.
2. **External Assets:** All original graphic assets, sound effects, music, and structure templates remain **All Rights Reserved (ARR)** by **The Aether Team** ([`LICENSE-ASSETS.txt`](LICENSE-ASSETS.txt)) and are loaded externally at runtime from the official 1.21.1 release.
