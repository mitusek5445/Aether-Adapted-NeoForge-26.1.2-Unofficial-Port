# The Aether — unofficial NeoForge 26.1.2 port

This repository contains an unofficial downstream port and engine adaptation of
**The Aether** (1.5.8) for Minecraft 26.1.2 and NeoForge 26.1.2.109.

This project is not affiliated with, endorsed by, or supported by Mojang,
Microsoft, The Aether Team, or Gilded Games. Do not report issues specific to
this 26.1.2 port to the upstream maintainers.

## Requirements

- Minecraft 26.1.2
- NeoForge 26.1.2.109 or a compatible 26.1.2 build
- Java 25
- Nitrogen Internals `26.1.2-1.3.5-neoforge` (bundled via Jar-in-Jar)
- Cumulus Menus `26.1.2-2.0.15-neoforge` (bundled via Jar-in-Jar)

The same JAR must be installed on the server and on each client.

## External assets (All Rights Reserved)

This source repository and the compiled `-adapted` JAR contain **0 `.png`
textures and 0 `.ogg` audio files** from The Aether. All original visual,
audio, and structure assets remain **All Rights Reserved** by The Aether Team
(see `LICENSE-ASSETS.txt`).

At runtime, `AetherAssetBridge.java` mounts the original textures, sounds,
models, translations, and dungeon structure templates directly from the
unmodified official `aether-1.21.1-1.5.10-neoforge.jar` archive stored in
`config/aether-adapted/` (automatically fetched from the official Modrinth CDN
with SHA-512 verification on first launch).

## Build

```powershell
.\gradlew.bat clean build
```

The compiled JAR is written to `build/libs`.

## License and source

The original mod source code and this downstream adaptation are distributed
under the GNU Lesser General Public License v3.0 (`LGPL-3.0`). Both required
license texts are included: `LICENSE.txt` (GNU LGPL v3.0) and
`COPYING.GPL3.txt` (GNU GPL v3.0).

Modification details and attribution are documented in `NOTICE.md`. Asset
licensing terms are documented in `LICENSE-ASSETS.txt`.

Anyone distributing a compiled version of this port must also provide the
corresponding LGPL-3.0 source and preserve the license and notices. This
repository does not contain Minecraft game binaries or All Rights Reserved
media assets.

## Upstream project

- The Aether (The Aether Team): https://github.com/The-Aether-Team/The-Aether

## Public servers and modpacks

The LGPL-3.0 license permits use of the adapted code on public servers and
inclusion in modpacks, provided that recipients receive access to the matching
source code and license notices and that no All Rights Reserved assets are
redistributed without permission from their copyright holders.
