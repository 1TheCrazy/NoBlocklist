# NoBlocklist

Disables Mojang's Server-Blocklist

Author: **1TheCrazy**

Supports Fabric and NeoForge on Minecraft 26.4. The mod uses a shared mixin to replace Mojang's server blocklist with a predicate that never blocks an address.

## Installation

Place the JAR for your mod loader in your Minecraft client's `mods` folder. Fabric API is not required.

## Building

Requires JDK 25.

```powershell
.\gradlew.bat build
```

On Linux or macOS, use `./gradlew build`. The loader JARs are written to `fabric/build/libs` and `neoforge/build/libs`.

Licensed under CC0-1.0; see [LICENSE](LICENSE).
