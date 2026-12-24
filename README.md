<div align="center">

<img width="96" src="src/main/resources/assets/roguelike/icon.png" alt="">

# Roguelike Dungeons

**An old fashioned dungeon crawler hewn into the dirt and stone of the overworld.**

[![Modrinth downloads](https://img.shields.io/modrinth/dt/roguelikedungeons?style=flat&logo=modrinth&logoColor=white&label=downloads&color=5b6b4f)](https://modrinth.com/mod/roguelikedungeons)
[![Latest version](https://img.shields.io/modrinth/v/roguelikedungeons?style=flat&label=version&color=5b6b4f)](https://modrinth.com/mod/roguelikedungeons/versions)
[![Fabric](https://img.shields.io/badge/loader-Fabric-6e6a5e?style=flat)](https://fabricmc.net/use/installer/)
[![Discord](https://img.shields.io/badge/Discord-join-6e6a5e?style=flat&logo=discord&logoColor=white)](https://discord.gg/8pXfCG2vvm)
[![License](https://img.shields.io/badge/license-GPL--3.0-6e6a5e?style=flat)](LICENSE)

[Download](https://modrinth.com/mod/roguelikedungeons/versions) | [Commands](#commands) | [Config](#config) | [FAQ](#faq) | [Discord](https://discord.gg/8pXfCG2vvm)

<img width="100%" src="https://cdn.modrinth.com/data/MFpvbNGE/images/506049a0eddf88bcd619417532490011e4572f67.png" alt="A ruined stone tower on a hill, with a village in the distance">

</div>

This is a mod for Minecraft that adds randomly generated dungeon complexes. A ruined tower near a village marks the entrance, and below it floor after floor of rooms, corridors and stairwells goes down into the dark. Try to enter a dungeon on your first day and don't leave until you've explored the entire structure. The loot and difficulty are designed to make this a rewarding experience.

<table>
  <tr>
    <td width="50%"><img src="https://cdn.modrinth.com/data/MFpvbNGE/images/a8aa6e99e4551730c89dbfd8bb6aa4cfda8c0b84.png" alt="Mobs with dyed and trimmed armor in a stone corridor"></td>
    <td width="50%"><img src="https://cdn.modrinth.com/data/MFpvbNGE/images/a870bf269975801f37432d1a132709cdc6ef11c8.png" alt="Dark stone brick corridors with pillars"></td>
  </tr>
  <tr>
    <td align="center"><sub>Mobs from the dungeon spawners wear random gear</sub></td>
    <td align="center"><sub>Randomized, twisting dark corridors</sub></td>
  </tr>
  <tr>
    <td><img src="https://cdn.modrinth.com/data/MFpvbNGE/images/88946f0602739d8b1161df3bebbde62a80649f22.png" alt="A large flooded hall"></td>
    <td><img src="https://cdn.modrinth.com/data/MFpvbNGE/images/e67baaee302b9a8c79d8e3dfdeeae52b4d44e348.png" alt="A furnished room with a bed, lanterns and flower pots"></td>
  </tr>
  <tr>
    <td align="center"><sub>Large rooms, some of them flooded</sub></td>
    <td align="center"><sub>Cozy ones to make your home</sub></td>
  </tr>
</table>

Among the rooms are a library, a crypt, a prison, a smithy, a kitchen, a banquet hall, a brewing room and a panopticon. The walls change with the theme of the floor, from oak and mossy stone to copper, ice and nether brick.

## Installation

1. Install [Fabric](https://fabricmc.net/use/installer/) and [Fabric API](https://modrinth.com/mod/fabric-api).
2. Download the file for your Minecraft version from [Modrinth](https://modrinth.com/mod/roguelikedungeons/versions) and put it into the `mods` folder.

On a multiplayer server only the server needs the mod. Players can join with a vanilla client.

## Commands

| Command | What it does |
|---|---|
| `/roguelike dungeon here` | Generates a dungeon at your position |
| `/roguelike config reload` | Reads the config file again |
| `/gamerule roguelike:roguelike_dungeons_generate false` | Turns off natural generation, for example after pregenerating a few dungeons |

The `roguelike` commands need admin permissions.

## Config

The file is `config/roguelike-dungeons.json`. It is created on the first start.

| Option | Default | Meaning |
|---|---|---|
| `frequency` | `1.0` | Chance for a dungeon to generate, from 0 to 1 |
| `distance_to_village` | `6` | Distance between a village and its dungeon in chunks, from 1 to 20 |
| `rooms_per_level` | `20` | Number of random rooms, corridor segments included, the layout tries to add per level |
| `below_sea_level` | `true` | Starts the first floor below sea level. If false, it starts just below the surface of the tower |
| `mob_drops` | `true` | If false, mobs drop no equipment when killed |
| `roguelike_loot` | `true` | If false, chests only contain what your own loot tables add |
| `mending_loot` | `true` | If false, no Mending in the dungeon loot |
| `deterministic` | `true` | The same world seed gives the same dungeons. If false, they depend on the time of generation |
| `debug` | `false` | Logs each generated dungeon and saves layout and loot statistics in the world's debug directory |

## FAQ

<details>
<summary>How do I find a dungeon? Does locate work?</summary>
<br>

The locate command does not work because these dungeons are not part of the vanilla structure system. You'll usually find them near villages, so locate those instead.

</details>

<details>
<summary>Can I add this mod to an existing world?</summary>
<br>

Yes. New dungeons spawn in new chunks. To add one to old terrain, use `/roguelike dungeon here`.

</details>

<details>
<summary>What happens if I remove the mod?</summary>
<br>

Nothing breaks. Mob spawners no longer generate fancy equipment, and that's about it.

</details>

<details>
<summary>Can I change the loot?</summary>
<br>

Yes, with a datapack that fills the loot tables of the mod. They are empty by default because the chests are filled procedurally, so whatever you add comes on top. The loot command completes their names:

```
/loot give @s loot roguelike:chests/brewing
```

To use only your own loot, set `roguelike_loot` to `false`.

</details>

<details>
<summary>Can I add my own rooms?</summary>
<br>

No, the dungeon is generated procedurally. New content needs a change in the source code.

</details>

<details>
<summary>Can I put it in a modpack?</summary>
<br>

Yes. Do whatever you like.

</details>

## History

Roguelike Dungeons started in Minecraft 1.6 (2013) as a project to build on the original "box" style dungeons by linking rooms together with corridors and stairwells. The design was inspired by the 404 Challenge and Vechs' Super Hostile maps, the tone by Amnesia: The Dark Descent. There are many forks and derived works today; this repository is the original.

## Building

```
./gradlew build
```

The jar ends up in `build/libs`. The current code needs Java 25.

<div align="center">
<br>
<sub><a href="https://modrinth.com/mod/roguelikedungeons">Modrinth</a> | <a href="https://github.com/Greymerk/minecraft-roguelike/issues">Issues</a> | <a href="LICENSE">GPL-3.0</a></sub>
</div>
