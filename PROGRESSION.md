# Sundered Sea progression

## Opening a country

A new country starts in Stone. Use `/country era` to see its reserve caps and `/country era next` to see funded costs and activity. Each row below requires every listed category. Within a category, one fully funded regional option pays. Path discounts apply to materials. Existing countries keep their named era and claims.

An era unlocks **crafting**: until a country reaches it, its members can't craft or smith what it lists. Gear they loot, find or take from a fallen enemy works for anyone. Redstone parts are the exception: dust, torches, repeaters, comparators, pistons, observers, hoppers, droppers, dispensers, crafters, levers, lamps, note blocks, tripwire hooks, powered, detector and activator rails, and sculk sensors can't be placed or used before the Age of Mechanisms either. The list is `settings.gate.use-and-place` in `eras.yml`.

| Era | Unlocks crafting of | Earliest from the previous era | Work in the previous era |
|---|---|---:|---|
| Settlement | Bows, arrows, fishing rods, leads, bundles, barrels, smokers, campfires, looms, composters, leather horse armour, waterskins, summer and winter clothes, umbrellas | 30 active minutes | Building stone or gravel, cooked or farmed food, and six animals bred |
| Copper | Copper ingots, blocks, tools, armour and spears, copper lanterns, chests, bars and chains, lightning rods, spyglasses, brushes, the copper rod, weather vanes, thermometers | 60 active minutes and 1 hour | Six furnaces, a fuel shipment, and raw copper, fired brick, or glass |
| Foundry | Blast furnaces, stonecutters, smithing tables, grindstones, bells, the blacksmith hammer, storm glasses | 120 active minutes and 3 hours | Fuel and a batch of copper ingots, fired brick, or smooth stone |
| Iron | Iron and chainmail gear, shields, anvils, buckets, shears, flint and steel, cauldrons, iron bars, doors and chains, lanterns, saddles, harnesses, wolf armour, the iron rod, lockpicks, hobnail boots, ice skates, hand warmers | 120 active minutes and 3 hours | A construction shipment, raw iron, leather, or cooked cod, a fuel shipment, and 100 mob kills |
| Mechanisms | Redstone, rails and minecarts, crossbows, compasses, trapped chests | 150 active minutes and 4 hours | Redstone, copper blocks, or amethyst, a shipment of iron, leather, or cod, and 64 string |
| Golden | Gold gear, golden apples and carrots, glistering melon, clocks, brewing stands, powered rails, rose gold, obsidian (mined with a rose gold pickaxe), the gilded rod | 180 active minutes and 12 hours | Iron, cod, or leather, raw gold, emeralds, or amethyst, 64 paper, and 100 fish caught |
| Letters | Books, book and quill, bookshelves, lecterns, enchanting tables, cartography tables, maps, name tags, bottles o' enchanting, almanacs, sea charts | 210 active minutes and 12 hours | 192 paper, lapis, amethyst, or gold, and leather or rabbit hide |
| Gunpowder | TNT and TNT minecarts, fireworks, fire charges (and breach charges) | 240 active minutes and 18 hours | 128 gunpowder, sand or gravel, and 25 creepers killed |
| Diamond | Diamond gear, ender chests, eyes of ender, jukeboxes, the deep-sea rod, shimmer buckets | 300 active minutes and 24 hours | 160 gold, 320 lapis, 320 amethyst, or 96 bone blocks; 256 glass, 32 iron blocks and 32 obsidian; trophies from common beasts, such as 8 golem cores or 12 shark teeth; an **Armoury** |
| Relics | Maces, heavy cores, wind charges, tridents, conduits, totems, enchanted golden apples, recovery compasses, trial keys, sculk sensors | 360 active minutes and 36 hours | 64 diamonds, 192 emeralds, 128 amethyst blocks, or 24 gold blocks; a sea or trial relic: prismarine, nautilus shells, echo shards, breeze rods, or a heart of the sea; 48 copper and 24 lapis blocks; trophies such as 3 gale or flame essences or 6 meteoric iron; an **Observatory** |
| Netherite | Netherite gear, beacons, elytra, end crystals, respawn anchors, lodestones, shulker boxes | 480 active minutes and 48 hours | 128 diamonds, 320 emeralds, 192 amethyst blocks, or 48 gold blocks; 48 blaze rods, 128 obsidian and 64 iron blocks; two trophies, such as 4 serpent scales or herald's sigils and 6 essences; a **Sanctum** and a **Citadel** |

Hours count real time since the country entered the previous era.

The activity clock samples each minute. It credits the country once if at least one online member is outside spectator mode and has had input within the last minute. Multiple members can gather simultaneously. Their time does not stack. A fully funded and timed era advances automatically. The next era starts its own clock.

For example, Foundry can reach Iron by depositing **384 stone bricks, 128 cooked cod and 128 charcoal**, with 100 mob kills, 120 active minutes and three hours in Foundry. A copper-rich settlement can substitute 32 copper blocks for the masonry, and a mining settlement can supply 48 raw iron in place of the fish. [Full payment table](../ucucraft-countries/src/main/resources/eras.yml) · [Ore province table](mod/src/main/java/sea/OreProvinces.java)

| Current era | Copper | Iron | Gold | Diamonds |
|---|---:|---:|---:|---:|
| Stone | 32 | 8 | 4 | 2 |
| Settlement | 64 | 16 | 8 | 4 |
| Copper | 128 | 32 | 16 | 8 |
| Foundry | 192 | 64 | 24 | 12 |
| Iron | 256 | 192 | 48 | 16 |
| Mechanisms | 320 | 256 | 64 | 24 |
| Golden | 384 | 384 | 128 | 32 |
| Letters | 448 | 448 | 192 | 48 |
| Gunpowder | 512 | 512 | 224 | 64 |
| Diamond | 576 | 576 | 256 | 96 |
| Relics | 768 | 768 | 384 | 160 |
| Netherite | Unlimited | Unlimited | Unlimited | Unlimited |

These caps cover new deposits into the shared country vault. A raw item, ore block, ingot, or gem counts as one unit, a storage block counts as nine, and nine nuggets count as one. Vaults already over cap can be withdrawn from. Personal inventories, ordinary chests and finished equipment are outside the reserve system.

The Age of Letters also has a local enchanting-table recipe. Place a book at the top center, a stone brick between two gems in the middle, and three stone bricks across the bottom. Each gem slot accepts lapis, gold ingot, or amethyst shard. Obtaining a book reveals the recipe. [Recipe](../ucucraft-countries/datapack/data/ucucraft/recipe/regional_enchanting_table.json)

The [post-Iron trade proposal](TRADE_ERAS.md) specifies foreign consignments, outpost limits and finite endgame reserves for a future preset.

## Ships on the current ladder

With the UCUCraft BlockShips fork and DefCoreLib installed, Iron unlocks the small cargo ship, the wheel and custom hulls, and Golden the large cargo ship. A custom hull may have 100 blocks at Iron, 200 at Mechanisms, 300 at Golden, 400 at Letters, 550 at Gunpowder, 700 at Diamond, 1000 at Relics and 1500 at Netherite (`blockships.custom-max-blocks`). It can also fly through block density or thrust. Passengers can travel with an eligible captain at any era. Ordinary boats remain available from Stone. Crafting, including claimed automated crafters, uses the country era. Launching a traded kit and taking the helm check the operator’s current country.

The ship rules use named eras under `blockships.eras` in Countries config. The late reward works independently of any future restriction on netherite armor. [Fork setup](../BlockShips/README.md) · [Ship policy](../ucucraft-countries/src/main/java/com/ucucraft/countries/era/BlockShipsGate.java)

## Encounters and regional finds

Natural hostile mobs and BetterMob encounters use the average score of players within 80 blocks when they spawn. A country contributes up to 40 points across its twelve eras. Equipped gear contributes up to 60, split evenly between the stronger held weapon and the average of four armor slots. Empty slots count as zero. Rose gold sits between iron and diamond. Playtime has zero weight in the default preset.

| Spawn score | Maximum health | Melee attack attribute | Movement speed |
|---|---:|---:|---:|
| Under 32 | ×1.00 | ×1.00 | ×1.00 |
| 32–59 | ×1.12 | ×1.06 | ×1.02 |
| 60–85 | ×1.28 | ×1.14 | ×1.04 |
| 86–100 | ×1.45 | ×1.22 | ×1.06 |

An Iron Age player in full iron with an iron sword scores about 51. A Diamond Age player in full diamond scores about 80. A fresh country with wooden gear and leather armor scores 12. The score stays on the mob after spawn.

On a player kill, a regional variant rolls at most one bonus find. At score 0 the chances are 12% for 1–3 local supplies, 2.5% for a trim template, 1% for an enchanted book (Mending 0.4%), and 0.8% for a profession scroll. Odds increase linearly to twice those rates at score 100. These are rates **per variant**. By default 18% of eligible natural spawns receive a variant. A spawner kill does not roll the regional table. Swarm kills use their own reward table and the same difficulty multiplier. [Mob settings](../ucucraft-mobs/src/main/resources/config.yml)

Glacier has sparse copper, so its variants can drop raw copper. Wreckers and Heartland have no base lapis deposits, so their variants can carry lapis. Each land also has its own trim and one book the enchanting table never gives, so countries have something to trade. Vault alternatives provide a predictable progression route even when a rare drop never appears. For the mob pools and all regional finds, see the [field guide](../ucucraft-mobs/REGIONAL_VARIANTS.md). Matching uses the map region and species with a biome fallback.

## Enchanting a sword

Anyone can use an enchanting table and gets level I. An **Enchanter** (a class from a scroll) gets everything the table offers at vanilla levels, so Sharpness V is a full set of bookshelves and 30 levels away, and is the only one who can combine two items in an anvil.

Mending, Frost Walker, Soul Speed, Swift Sneak and Wind Burst never come from the table. They drop as books from pirate ships, themed mobs and invasions; every pirate ship always holds Mending. Trims are only for looks. [How the class works](../ucucraft-skills/docs/enchanter.md) and [where the books drop](../ucucraft-skills/docs/enchantment-sources.md).

## Returning during an event

Login chat lists each running world event, its remaining time when timed, and the location of an active Blight. A nearby swarm also reports how many of its mobs are still alive in loaded chunks. Idle and expired events send no line.

## Installing on an existing world

Use Paper 26.4 and Java 25. The current plugin build targets Paper build 61 (alpha). Replace all seven plugin jars and install the 26.4 Countries datapack and Items resource pack. Mobs requires Git builds of BetterMob and BetterModel plus the [server content and client pack](../ucucraft-mobs/README.md). Utils uses the optional Simple Voice Chat API 2.6.27.

Countries automatically recognizes and upgrades untouched copies of every earlier stock era preset, including the eight-era ladder. Custom era files are preserved. To adopt the new ladder from a custom layout, set `settings.legacy-era-order` to the IDs in the **old** numeric order before first loading numeric-only saves with the new preset. New saves include stable era IDs. On an existing Mobs installation, set `difficulty.metrics.era.scale` to 11 for the twelve-era ladder. The optional Countries Titles adapter requires the separate Titles checkout at build time.
