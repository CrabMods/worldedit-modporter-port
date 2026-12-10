# WorldEdit (Forge Input) — Unofficial ModPorter Port (`1.21.1`)

<!-- modporter-sync:start -->
Current generated source: [ModPorter v0.5.4](https://github.com/CrabMods/modporter/releases/tag/v0.5.4). See [the refresh record](MODPORTER-SYNC.json) for its source pin and validation digest.
<!-- modporter-sync:end -->

This branch holds an automated [ModPorter](https://github.com/CrabMods/modporter)
`0.5.0` migration benchmark output of the **Forge-only WorldEdit input**
(derived from [`EngineHub/WorldEdit@b04ab0e267285e51bcc064a25cf429f10f9b4aba`](https://github.com/EngineHub/WorldEdit/tree/b04ab0e267285e51bcc064a25cf429f10f9b4aba))
targeting **Minecraft `1.21.1` / NeoForge `21.1.230` / Java `21`**.

> **Important**: For official production WorldEdit downloads and support across
> NeoForge / Fabric / Bukkit / Sponge, always use the upstream
> **[EngineHub/WorldEdit](https://github.com/EngineHub/WorldEdit)** project.
> This repository exists purely as a reproducible rule-based migration benchmark
> under the original **GNU GPL v3.0** license.

## Available Branches & Targets

| Branch | Target Stack | Generator | Candidate Release |
| --- | --- | --- | --- |
| [`26.1.2`](https://github.com/CrabMods/worldedit-modporter-port/tree/26.1.2) (**default**) | Minecraft `26.1.2` / NeoForge `26.1.2.126` / Java `25` | ModPorter `0.5.0` | [`v7.2.16-26.1.2-modporter.1`](https://github.com/CrabMods/worldedit-modporter-port/releases/tag/v7.2.16-26.1.2-modporter.1) |
| [`1.21.1`](https://github.com/CrabMods/worldedit-modporter-port/tree/1.21.1) | Minecraft `1.21.1` / NeoForge `21.1.230` / Java `21` | ModPorter `0.5.0` (`legacy-all11-e21c723-r2`) | Source branch |

## Validation Status (`1.21.1`)

Verified in ModPorter `0.5.0`'s strict `11/11` regression run (`legacy-all11-e21c723-r2`):

- Clean compilation (`:worldedit-forge:shadowJar`)
- Dedicated server startup/shutdown
- GameTest runner (`1/1` passed)
- Client boot, saved-world load, and creative inventory browsing
- Strict runtime log audit (`0` unexplained warnings or errors)

## Build Locally (Java 21)

```sh
./gradlew :worldedit-forge:jar --no-daemon --console=plain
```

## License

WorldEdit as a whole is licensed under the **GNU General Public License Version 3**
preserved in [LICENSE.txt](LICENSE.txt). Report ModPorter rule defects to
[ModPorter Issues](https://github.com/CrabMods/modporter/issues).
