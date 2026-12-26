# Doomgate — a names-only reskin of Stargate Journey

Doomgate is a **names-only reskin** of [Stargate Journey](https://github.com/Povstalec/StargateJourney) for Minecraft 1.21.1 (NeoForge). Only human-readable display text has been changed; the mod is Stargate Journey underneath.

## What changed

- Mod display name: `Doomgate` (mod list / `neoforge.mods.toml` displayName).
- Mod description and author credit updated in `gradle.properties`.
- English display text (`en_us.json`, values only) reskinned:
  - Stargate → Doomgate (and plural)
  - DHD / Dial Home Device → Doom Dialer (and plural)
  - Chevron → Rune Locksocket (and plural/possessive forms adjusted)
- README rewritten; version set to `0.6.57-doomgate1`.

## What did NOT change

- Mod ID remains `sgjourney` in this phase, as do all registry IDs, keys, packages, classes, mechanics, recipes, loot, textures, and models.
- Only `en_us.json` was reskinned; other locales (`fr_fr`, `de` etc. that exist) are untouched.
- `LICENSE.txt` and `CREDITS.txt` are preserved untouched.
- No texture rethemes. All gameplay, code, and assets are original Stargate Journey.

## Installation

Drop the built jar into your Minecraft 1.21.1 NeoForge `mods/` folder. It replaces the original Stargate Journey jar (same internal mod ID `sgjourney` in this phase, so do not install both at once). Worlds and configs from Stargate Journey are compatible because identifiers are unchanged.

## Building

Requires JDK 21:

```bash
./gradlew build
```

The jar is produced in `build/libs/`. Run a dev server with `./gradlew runServer`.

## License and credit

Original Stargate Journey © Povstalec (a.k.a. Woldericz_Junior), licensed under **CC BY-NC-SA 4.0** (see `LICENSE.txt`). This reskin fork is distributed under the same license, with credit to the original author. Full original credits are in `CREDITS.txt`.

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
