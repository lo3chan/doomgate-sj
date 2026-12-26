# Doomgate

**Doomgate** is a stripped, rebalanced fork of [Stargate Journey](https://github.com/Povstalec/StargateJourney) for **Minecraft 1.21.1 (NeoForge)**. It keeps Stargate Journey's buildable gates, dialing, and travel, drops the planet dimensions, mobs, weapons/armor, and naquadah/trinium tech, and rebalances the remaining recipes around vanilla and common pack materials. Branding uses Doom theme names (Doomgate, Doom Dialer, Rune Locksocket).

SPDX-License-Identifier: CC-BY-NC-SA-4.0 — see [License and credit](#license-and-credit).

## What's in

- **Buildable Doomgates** — the classic Stargate Journey multiblock: a 24-block ring in a vertical 7×7 plane (**14 ring blocks + 9 chevron/Rune Locksocket blocks + 1 base block**), assembled by right-clicking the base with an empty hand. The other cells (aperture and corners) must stay air.
- **Doom Dialer** (Stargate Journey DHD) — right-click its top to open the 39-symbol dialing screen; select 6 symbols plus the Point of Origin (`0`) to encode a 7-chevron address, then press the centre dial button. With the default `randomize_addresses=false`, the known 7-chevron galactic addresses are:

  | Target dimension | Symbols (then PoO `0`) |
  |---|---|
  | Overworld | `27, 25, 4, 35, 10, 28, 0` |
  | Nether | `27, 23, 4, 34, 12, 28, 0` |
  | End (common Milky Way address) | `13, 24, 2, 19, 3, 30, 0` |

  (The End also has the Pegasus address `14, 30, 6, 13, 17, 23, 0`; 8-chevron extragalactic and 9-chevron direct gate addresses also work.) If `randomize_addresses` is enabled, these fixed sequences no longer apply.
- **Kawoosh** — the lethal unstable-vortex surge phase when a gate opens. The Auto Dialer item stores an address with a kawoosh on/off toggle.
- **Irises** — optional per-gate defense; per the rebalance design, the 11 iris variants would be kept with remapped metals (bronze→Create zinc, steel→Galosphere palladium, naquadah→Aether zanite, naquadah_copper→Create brass, naquadah_iron→Create andesite alloy, trinium→BetterEnd thallasium; copper/iron/gold/diamond/netherite unchanged). **PENDING-VERIFY:** which iris variants actually ship in the final stripped jar.
- **Transporters** — transport rings and controllers (`matter_projector`, Go'auld/Ancient rings, ring panel/remote) would be kept and remapped per the rebalance design (brass/andesite/alloy/zanite). **PENDING-VERIFY:** transporter block/recipe survival in the final stripped jar.
- **Gravers** — the 6 vanilla-tier engraving tools (wooden, stone, iron, golden, diamond, netherite) are kept for gate/cartouche engraving.
- **Recipe browsing** — Doomgate ships an EMI plugin for the crystallizing chain with the `crystallizing` and `advanced_crystallizing` categories only (the liquidizing categories were stripped); JEI browsing also works via Stargate Journey's JEI plugin, though its liquidizing category code may be dead post-strip. **PENDING-VERIFY:** final shipped JEI plugin/category state after P2b.

## What's NOT in

- **Planet dimensions** — the 9 Stargate Journey planet dimensions (and their biomes, sky effects, and worldgen) are removed. Surviving gates target the **Overworld, Nether, and End**. Any other loaded dimension (for example from another mod) receives an auto-generated address region through the default fallback path; gates can dial across any loaded dimension that has a region and a gate.
- **Mobs** — all 7 Stargate Journey entity types (Goa'uld, Jaffa, Human, Mastadge, Abydos lizard, and projectiles) are removed, along with their spawners, drops, and capabilities.
- **Weapons and armor** — staff weapons, trinium arrows, swords, and all 19 armor pieces (5 material sets: 4 each of naquadah, trinium, jaffa, and system_lord armor, plus jackal/falcon helmets and the personal shield emitter) are removed. Only the 6 vanilla-tier gravers remain.
- **Ores and materials** — naquadah, naquadria, and trinium ores/items/blocks/fluids, naquadah generators/liquidizers/cables/ZPM tech, and their recipes are removed. Gate-critical recipes use substituted materials:

  | Removed Stargate Journey material | Replacement |
  |---|---|
  | `naquadah_iron_alloy`, `naquadah_copper_alloy` | `create:brass_ingot` |
  | `naquadah_ingot` | `aether:zanite_gemstone` |
  | `naquadah` / `refined_naquadah` | `create:polished_rose_quartz` |
  | `pure_naquadah` (in `crystal_base`) | `minecraft:diamond` |
  | `crafting_crystal` | `aether:ambrosium_shard` |
  | rod/sheet parts | `create:brass_sheet` / `create:copper_sheet` |
  | nuggets | `create:brass_nugget` |
  | `liquid_naquadah` | `minecraft:water` (100 mB in basic crystallizing) |
  | `heavy_liquid_naquadah` | `minecraft:lava` (100 mB in advanced crystallizing) |
  | `trinium_*` | deleted with trinium ore (optional trinium iris → BetterEnd thallasium) |

- **Power grid** — no FE power source or cable chain is included. Gates are meant to dial without an FE grid (`disable_energy_requirements=true`). **PENDING-VERIFY:** that the shipped config default is `true` and gates stay open past kawoosh.

## Crafting costs

Proposed rebalanced first gate pair (2 classic gates + 1 `classic_dhd`), from `SJ-BALANCE.md` §3.2. The classic ring block recipe yields 2, so each gate uses 7 ring crafts, 9 chevron crafts, and 1 base craft. **PENDING-VERIFY:** these figures against the final shipped recipes post-P2b strip.

| Component | Direct items | Diamonds | Water |
|---|---|---|---|
| First pair: 2 gates + 1 Doom Dialer | **465** direct items (~577 raw-harvest decomposed) | **27** | **2,500 mB** |
| Per additional gate | ~225 direct items | 13 | ~1,200 mB marginal |
| Doom Dialer (`classic_dhd`) | ~15 direct items | 1 | 100 mB (comm crystal) |
| One-time crystal works (`reaction_chamber` + `crystallizer`) | 17 items (excluded from pair consumables) | — | 8 zanite + 3 polished rose quartz + 2 water buckets + 1 andesite alloy + 2 redstone + 1 blaze powder |

The 2,500 mB pair total is 25 crystal crafts (2 × 1,200 mB for the gates + 100 mB for the Dialer's comm crystal), i.e. ~1,250 mB/gate pair average; a marginal gate needs 12 crystals = 1,200 mB. The one-time crystallizer works' 2 water buckets are separate and excluded from pair consumables.

The chain is mid-game tier: Create brass/polished rose quartz, Aether ambrosium/zanite, and vanilla diamonds; no End/BetterEnd/Galosphere material is needed for the first pair (only optional late-tier irises use thallasium/palladium).

## Installation

- **Replace** the `sgjourney` jar in your `mods/` folder with the Doomgate jar. The mod ID is `doomgate`; it does not share Stargate Journey's mod ID, so the two can technically coexist, but **do not install both** — the fork has a different content set and design.
- Minecraft **1.21.1**, NeoForge **21.1.248+** (`neo_version=21.1.248`, range `[21.1.248,)` in `gradle.properties` at HEAD; **PENDING-VERIFY:** the strip may raise the floor), Java **21**.
- Stargate Journey worlds/configs are not drop-in compatible: the registry namespace, data identifiers, and config filenames moved to `doomgate` (`doomgate-common.toml`, `doomgate-client.toml`). Start a fresh world or expect orphaned SJ data.
- EMI or JEI is optional and only needed for in-game recipe browsing.
- Other mods: `neoforge.mods.toml` declares only NeoForge and Minecraft as required; CC:Tweaked and Stellar View are optional. `build.gradle` at HEAD also references JEI, EMI, Stellar View, CC:Tweaked, and Mekanism (with runtime-only Mekanism generators/Architectury/Potentials/Stellaris). **PENDING-VERIFY:** final post-strip dependency list (Mekanism/CC/StellarView requirements may have been removed with the stripped content).

## Building from source

Requires **JDK 21**:

```bash
./gradlew build          # jar in build/libs/
./gradlew test           # 2 unit-test classes
./gradlew runServer      # headless dev server smoke (boot to "Done")
```

For manual in-game testing use `./gradlew runClient` with a fresh creative world. Datagen is worldgen-only (`./gradlew runData`); recipes are hand-authored JSON under `src/main/resources/data/doomgate/recipe/`.

## Quick test

Condensed manual smoke checklist (full plan in `vanilla-stargate/docs/SJ-FINAL-VERIFY.md` §3):

1. **Build a gate:** place `classic_stargate_base_block` at bottom-centre and the 23 ring/chevron blocks around it in one vertical plane, keeping the aperture/corners air:

   ```text
   y=6:  .  C  R  C  R  C  .
   y=5:  R  R  .  .  .  R  R
   y=4:  C  .  .  .  .  .  C
   y=3:  R  .  .  .  .  .  R
   y=2:  R  .  .  .  .  .  R
   y=1:  C  R  .  .  .  R  C
   y=0:  .  R  C  B  C  R  .
   ```

   (`R` = ring block, `C` = chevron block, `B` = base, `.` = air.) Right-click the base with an empty hand; a bad or obstructed layout refuses with "Incorrect setup". Place `classic_dhd` in front on the same level, facing the gate, within 16 blocks.
2. **Dial a known address:** right-click the Doom Dialer top, click the 6 Overworld/Nether/End symbols from the table above plus `0` (the screen closes after the 7th click), reopen and press the centre dial button.
3. **Kawoosh and power:** 7 chevrons lock, the kawoosh forms, and the wormhole opens with no `NOT_ENOUGH_POWER`. Build a second gate + Dialer in another dimension and verify travel both ways (Overworld↔Nether, and reverse); return through the wormhole works in creative under default `two_way_wormholes="CREATIVE_ONLY"`.
4. **Cross-dimension:** verify a Nether→Overworld reverse dial, plus a wrong/unknown address (`1,2,3,4,5,6,0`) returning red error feedback with no kawoosh or crash.
5. **Iris:** if iris items survive the strip, install one on a gate, confirm closed blocks travel, then open/close it via a `basic_interface` and redstone; otherwise record N/A (stripped). Same for transport rings if present.
6. **Break test:** while connected (default `can_break_connected_stargate=false`), a gate part refuses to break; disconnect, break one part, and confirm the whole structure is removed and unregisters from `doomgate stargateNetwork getAllStargates <dimension>`.

Server-side smoke commands: `/doomgate stargateNetwork address|extragalacticAddress|getAllStargates|dial|disconnect|version|settings get` and `/doomgate debugInfo` (expected: exactly 3 datapack regions `terra`/`nether`/`end`, zero assignment errors).

## License and credit

SPDX-License-Identifier: CC-BY-NC-SA-4.0

Original **Stargate Journey © Povstalec (a.k.a. Woldericz_Junior)**, licensed under **CC BY-NC-SA 4.0** (Attribution-NonCommercial-ShareAlike 4.0 International; commercial use is not permitted). Upstream shipped a defective BY-SA deed copy as `LICENSE.txt` that omitted the NonCommercial term; this fork's `LICENSE.txt` is the unmodified canonical CC BY-NC-SA 4.0 legal code, which governs the work, and the erratum plus the list of changes made are recorded in `NOTICE`. (CC deeds are summaries and have no legal value; the legal code is the license.) This stripped, rebalanced fork is distributed under the same license, with credit to the original author; it is not endorsed by Povstalec. Full original credits are in `CREDITS.txt`.

- Original repository: https://github.com/Povstalec/StargateJourney
- Fork and strip/rebalance by lo3chan.
