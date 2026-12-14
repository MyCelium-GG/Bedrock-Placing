![BedrockPlacing](docs/img/page/title.png)

<p align="center">
  <a href="https://www.curseforge.com/minecraft/mc-mods/bedrock-placing"><img src="https://img.shields.io/curseforge/dt/1736631?style=flat-square&logo=curseforge&logoColor=white&label=downloads&color=F16436" alt="CurseForge downloads"></a>
  <a href="https://www.curseforge.com/minecraft/mc-mods/bedrock-placing/files"><img src="https://img.shields.io/badge/Minecraft-26.1%20--%2026.4-62B47A?style=flat-square" alt="Minecraft 26.1 to 26.4"></a>
  <img src="https://img.shields.io/badge/loaders-Fabric%2C%20Forge%2C%20NeoForge-1E88E5?style=flat-square" alt="Fabric, Forge, NeoForge">
  <img src="https://img.shields.io/badge/side-server%20only-8E44AD?style=flat-square" alt="Server only">
  <img src="https://img.shields.io/badge/Java-25-E76F00?style=flat-square&logo=openjdk&logoColor=white" alt="Java 25">
  <a href="https://www.curseforge.com/minecraft/mc-mods/mycel"><img src="https://img.shields.io/badge/requires-Mycel-F16436?style=flat-square&logo=curseforge&logoColor=white" alt="Requires Mycel"></a>
  <a href="https://wiki.mycelium-gg.org/bedrockplacing/"><img src="https://img.shields.io/badge/docs-wiki-0A7BBB?style=flat-square" alt="Docs on the wiki"></a>
  <a href="https://github.com/MyCelium-GG/Bedrock-Placing/blob/main/LICENSE"><img src="https://img.shields.io/github/license/MyCelium-GG/Bedrock-Placing?style=flat-square&color=F2C14E" alt="License"></a>
</p>

<p align="center">
  <a href="https://wiki.mycelium-gg.org/bedrockplacing/"><img src="docs/img/page/b-wiki.png" alt="Wiki" height="45"></a>
  <a href="https://www.curseforge.com/minecraft/mc-mods/mycel"><img src="docs/img/page/b-mycel.png" alt="Get Mycel" height="45"></a>
</p>

![A long cobblestone bridge built straight out over open ground](docs/img/page/bridge.png)

![What it does](docs/img/page/h-what-it-does.png)

In Bedrock Edition you build a bridge by simply looking ahead and placing blocks. In Java you have to sneak to the edge and aim at the side of the block below you. This mod brings the Bedrock way to Java.

Stand on a block, look straight ahead and right-click the air. The new block lands next to the floor you stand on, in the direction you're facing.

![See it before you place it](docs/img/page/h-see-it-before-you-place-it.png)

A white outline shows exactly where the next block goes, so you never have to guess.

![The white outline previews the next block next to the floor](docs/img/page/preview.png)

![Fast bridging](docs/img/page/h-fast-bridging.png)

Hold right-click and walk. Blocks follow quickly, without the slow repeat delay of the normal game. The height is locked to the floor you started on, so jumping or falling doesn't leave a block hanging in the wrong row.

Want to place normally for a moment? Sneak, and the mod stays out of the way. Reach, speed, preview and the sneak rule are all settings.

![On servers](docs/img/page/h-on-servers.png)

The server checks every placement, so it stays fair. Players without the mod can still join and place blocks the normal way.

![How to install](docs/img/page/h-how-to-install.png)

Put BedrockPlacing and Mycel, the small library all our mods use, into your mods folder. On Fabric you also need Fabric API. On a server, install it there and in your own game. Players without it can still join.

- **Minecraft**: 26.1 to 26.4
- **Loaders**: Fabric, Forge and NeoForge
- **Java**: 25
- **Languages**: English, German, Spanish, French, Dutch, Brazilian Portuguese, Russian, Polish, Italian, Japanese, Simplified Chinese

![Settings](docs/img/page/h-settings.png)

The settings are in `config/bedrockplacing.json`. You can also change them in game: from the mod list, on Fabric with Mod Menu, or with `/mycel set bedrockplacing`.

| Key | Default | What it does |
| --- | --- | --- |
| `enabled` | `true` | Master switch. Set it to `false` and right-clicking the air behaves like vanilla again. |
| `sneakDisables` | `true` | Hold sneak to skip the assist and right-click the air normally (handy for items that do something on air-click). |
| `requireSupport` | `true` | The block under you must have a sturdy side face in the direction you face. Turn it off to also extend from slabs, fences, and other partial blocks. |
| `reach` | `4.5` | Maximum distance in blocks from your eyes to the target cell, from 2 to 6. |
| `preview` | `true` | Show the white outline on the cell the next click would fill. Client side. |
| `repeatTicks` | `2` | Client ticks between placements while you hold right-click, from 1 to 4. Vanilla uses 4; lower is faster. |

![Anonymous stats](docs/img/page/h-anonymous-stats.png)

BedrockPlacing can send anonymous stats and errors in its own code. In your own game a screen asks you first, and nothing is sent before you agree. On servers it is on unless the owner sets `shareStats` and `shareErrors` to `false` in `config/mycel.json`. Nothing is sent on the very first start. [What is sent](https://wiki.mycelium-gg.org/privacy#stats-bedrockplacing)

Every detail is on the wiki.

<p align="center">
  <a href="https://wiki.mycelium-gg.org/bedrockplacing/"><img src="docs/img/page/b-wiki.png" alt="Wiki" height="45"></a>
  <a href="https://www.curseforge.com/minecraft/mc-mods/mycel"><img src="docs/img/page/b-mycel.png" alt="Get Mycel" height="45"></a>
</p>

![More from MyCelium](docs/img/page/h-more-from-mycelium.png)

<p align="center">
  <a href="https://www.curseforge.com/minecraft/mc-mods/auto-block-refiller"><img src="docs/img/page/b-autoblockrefiller.png" alt="AutoBlockRefiller" height="45"></a>
  <a href="https://www.curseforge.com/minecraft/mc-mods/item-highlighter-mod"><img src="docs/img/page/b-itemhighlighter.png" alt="ItemHighlighter" height="45"></a>
  <a href="https://www.curseforge.com/minecraft/mc-mods/instant-xp-pickup"><img src="docs/img/page/b-instantxp.png" alt="InstantXP" height="45"></a>
</p>
