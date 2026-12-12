# WorldEdit (Forge Input) — Unofficial ModPorter Port (`26.1.2`)

<!-- modporter-sync:start -->
Current generated source: [ModPorter v0.5.5](https://github.com/CrabMods/modporter/releases/tag/v0.5.5). See [the refresh record](MODPORTER-SYNC.json) for its source pin and validation digest.
<!-- modporter-sync:end -->

This repository hosts automated [ModPorter](https://github.com/CrabMods/modporter)
`0.5.0` migration baselines derived from the **Forge-only WorldEdit input**
([`EngineHub/WorldEdit@b04ab0e267285e51bcc064a25cf429f10f9b4aba`](https://github.com/EngineHub/WorldEdit/tree/b04ab0e267285e51bcc064a25cf429f10f9b4aba)).

> **Important**: For official production WorldEdit builds and support, always use
> **[EngineHub/WorldEdit](https://github.com/EngineHub/WorldEdit)**. This
> repository demonstrates ModPorter's multi-module Gradle / Kotlin DSL, Mixin,
> ShadowJar relocation, and Java 25 migration rules under **GNU GPL v3.0**.

## Available Branches & Targets

| Branch | Target Stack | Generator | Candidate Release |
| --- | --- | --- | --- |
| [`26.1.2`](https://github.com/CrabMods/worldedit-modporter-port/tree/26.1.2) (**default**) | Minecraft `26.1.2` / NeoForge `26.1.2.126` / Java `25` | ModPorter `0.5.0` | [`v7.2.16-26.1.2-modporter.1`](https://github.com/CrabMods/worldedit-modporter-port/releases/tag/v7.2.16-26.1.2-modporter.1) |
| [`1.21.1`](https://github.com/CrabMods/worldedit-modporter-port/tree/1.21.1) | Minecraft `1.21.1` / NeoForge `21.1.230` / Java `21` | ModPorter `0.5.0` (`legacy-all11-e21c723-r2`) | Source branch |

## Current Status (`26.1.2`)

Candidate archive `worldedit-forge-mc26.1.2-7.2.16-SNAPSHOT-dist.jar`
(`sha256: 64bc68e6aefaa3f69a88cb771368edb877dbd8868196c71765634dbc0869a3a2`,
`4,563,426` bytes) passed exact packaged-JAR validation on Minecraft `26.1.2` /
NeoForge `26.1.2.126` / Java `25`:

| Gate | Recorded Result |
| --- | --- |
| Multi-module ShadowJar build (`26.1.2`) | Passed (`2,224` entries, `org.antlr.v4` relocated to `com.sk89q.worldedit.antlr4`) |
| Dedicated server lane | Passed (`1` start, `1` world load, `2` scenarios, `0` unknown log findings) |
| Native GameTest lane | Passed (`1` start, `1` world load, `2` scenarios, `0` unknown log findings) |
| Client saved-world quick-load lane | Passed (`1` start, `1` world load, `4` scenarios, `0` unknown log findings) |

See [VALIDATION.json](VALIDATION.json) and [PORTING.md](PORTING.md) for receipt
hashes and reproduction details.

## Build Locally (Java 25)

```sh
./gradlew :worldedit-forge:shadowJar --no-daemon --console=plain
```

## Reporting Issues

Report ModPorter rule defects or migration findings to
[ModPorter Issues](https://github.com/CrabMods/modporter/issues), including the
upstream commit, ModPorter version (`0.5.0`), route (`neoforge@26.1.2`), and
packaged JAR checksum.

## License

WorldEdit as a whole is distributed under the **GNU General Public License
Version 3**, preserved in [LICENSE.txt](LICENSE.txt). Generated `26.1.2`
compatibility support sources under `com.modporter.generated.worldedit.v2612`
are Apache-2.0 compatible and listed in
[worldedit-forge/MODPORTER-PROVENANCE.json](worldedit-forge/MODPORTER-PROVENANCE.json)
and [worldedit-forge/MODPORTER-LICENSES/neoforge-26.1.2/Apache-2.0.txt](worldedit-forge/MODPORTER-LICENSES/neoforge-26.1.2/Apache-2.0.txt).
