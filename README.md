# Doomgate — a names-only reskin of Stargate Journey

Doomgate is a **names-only reskin** of [Stargate Journey](https://github.com/Povstalec/StargateJourney) for Minecraft 1.21.1 (NeoForge). Display names and branding have been changed, and the mod ID was renamed to `doomgate`; the mod is Stargate Journey underneath.

## What changed

- Mod ID and Java package renamed: `sgjourney` → `doomgate` / `io.github.lo3chan.doomgate` (commit 76a08b7). Resource paths and translation keys moved to the `doomgate` namespace; registry entry names were kept (e.g. `doomgate:universe_stargate`).
- Mod display name: `Doomgate` (mod list / `neoforge.mods.toml` displayName).
- Mod description and author credit updated in `gradle.properties`.
- English display text (`en_us.json`, values) reskinned:
  - Stargate → Doomgate (and plural)
  - DHD / Dial Home Device → Doom Dialer (and plural)
  - Chevron → Rune Locksocket (and plural/possessive forms adjusted)
- README rewritten; version set to `0.6.57-doomgate1`.

## What did NOT change

- Registry entry names (now under `doomgate:`, e.g. `doomgate:universe_stargate`), mechanics, recipes, loot, textures, and models are otherwise unchanged; only the namespace and package/class names were renamed.
- Only `en_us.json` display values were reskinned; other locales (`fr_fr`, `de` etc. that exist) keep their original values (their keys were renamed to the `doomgate` namespace).
- `CREDITS.txt` is preserved untouched. `LICENSE.txt` is the canonical CC BY-NC-SA 4.0 legal code; the fork erratum is in `NOTICE` (see below).
- No texture rethemes. All gameplay, code, and assets are original Stargate Journey.

## Installation

Drop the built jar into your Minecraft 1.21.1 NeoForge `mods/` folder. Its internal mod ID is now `doomgate`, not `sgjourney`, so it does not share Stargate Journey's mod ID. Stargate Journey worlds and configs are not drop-in compatible because the registry namespace, data identifiers, and config filenames changed to `doomgate` (registry entry names within the namespace are kept).

## Building

Requires JDK 21:

```bash
./gradlew build
```

The jar is produced in `build/libs/`. Run a dev server with `./gradlew runServer`.

## License and credit

SPDX-License-Identifier: CC-BY-NC-SA-4.0

Original Stargate Journey © Povstalec (a.k.a. Woldericz_Junior), licensed under **CC BY-NC-SA 4.0** (Attribution-NonCommercial-ShareAlike 4.0 International; commercial use is not permitted). Upstream shipped a defective BY-SA deed copy as `LICENSE.txt` that omitted the NonCommercial term; this fork's `LICENSE.txt` is the unmodified canonical CC BY-NC-SA 4.0 legal code, which governs the work, and the erratum is recorded in `NOTICE`. (CC deeds are summaries and have no legal value; the legal code is the license.) This reskin fork is distributed under the same license, with credit to the original author. Full original credits are in `CREDITS.txt`.

- Original repository: https://github.com/Povstalec/StargateJourney
- Reskin by lo3chan.

---

## Original Stargate Journey README (reference)

<img alt="Stargate Journey Logo" src="https://povstalec.github.io/StargateJourney/assets/img/logo.png" />

### Stargate Journey

Let's add Stargates to Minecraft... in a different way.
The Stargate is an ancient (pun intended) device, which can't be crafted, but rather must be found in the world.
It allows for instantaneous travel between Planets (Dimensions).

But what's the point of having a Stargate, if you can't craft more?
Well, there isn't just the Stargate, beyond it lie multiple worlds just waiting to be discovered.
And who knows, maybe you'll one day be able to make your own Stargates as well...

If you want to feel like you're actually travelling across the galaxy, check out [Stellar View](https://github.com/Povstalec/StellarView). It allows you to see the Milky Way from different angles depending on which planet you're on.

See the original project page and wiki for documentation: https://github.com/Povstalec/StargateJourney
