package sea;

import java.util.Locale;
import net.minecraft.world.level.LevelHeightAccessor;
import net.minecraft.world.level.levelgen.NoiseBasedChunkGenerator;
import net.minecraft.world.level.levelgen.RandomState;
import sea.OreProvinces.Ore;

/**
 * Ore provinces: every region has iron, Heartland has no rare ores, diamonds stay confined to a
 * small share of the land, geodes form in four regions and Beryl leads in emeralds.
 */
public final class OreCheck {
    public static void check(NoiseBasedChunkGenerator gen, RandomState rng, boolean mega, int divisor, LevelHeightAccessor bounds) {
        // Table sanity: every land region and the sea floor have a full row; common ores exist everywhere.
        for (int r = 0; r <= OreProvinces.OCEAN; r++)
            if (OreProvinces.richnessTable(r, Ore.IRON) <= 0 && r != OreProvinces.OCEAN)
                throw new AssertionError("Region " + r + " has no iron at all");
        // Amethyst geodes regrow forever, so any geode is an endless supply: only four regions get them.
        java.util.Set<Integer> geodes = java.util.Set.of(11, 13, 17, 26);   // deepeye, marblehold, whisperdeep, geodehaven
        for (int r = 0; r <= OreProvinces.OCEAN; r++)
            if ((OreProvinces.richnessTable(r, Ore.AMETHYST) > 0) != geodes.contains(r))
                throw new AssertionError("Region " + r + " amethyst " + OreProvinces.richnessTable(r, Ore.AMETHYST));
        // Beryl stays the richest emerald region.
        for (int r = 0; r <= OreProvinces.OCEAN; r++)
            if (r != 14 && OreProvinces.richnessTable(r, Ore.EMERALD) >= OreProvinces.richnessTable(14, Ore.EMERALD))
                throw new AssertionError("Region " + r + " out-emeralds Beryl");
        // Heartland: no diamonds, gold, lapis or emerald at its centre in this preset.
        int hx = 312 * 3 / divisor, hz = -299 * 3 / divisor;
        for (Ore o : new Ore[]{Ore.DIAMOND, Ore.GOLD, Ore.LAPIS, Ore.EMERALD})
            if (OreProvinces.richness(o, hx, hz, mega, divisor) != 0)
                throw new AssertionError("Heartland holds " + o.id);

        // Large veins come from the material rule, which generator base columns do not run;
        // they are verified in a live server instead (see PROJECT_HANDOFF.md).
        int rich = 0, lean = 0;
        int step = 96 / divisor + 5, x0 = TerrainMap.X0 / divisor, z0 = TerrainMap.Z0 / divisor;
        for (int z = z0 + 200; z < -z0 - 200; z += step) for (int x = x0 + 200; x < x0 + TerrainMap.WIDTH * 16 / divisor - 200; x += step) {
            if (MapLayout.weight(x, z, divisor) < 1 || MapLayout.baseHeight(x, z, mega, divisor) < 62.5f) continue;
            if (OreProvinces.richness(Ore.DIAMOND, x, z, mega, divisor) > 0) rich++; else lean++;
        }
        double share = rich / (double) (rich + lean);
        if (share < .02 || share > .2) throw new AssertionError("Diamond land share out of range: " + share);
        System.out.println(String.format(Locale.ROOT,
            "PASS: ore provinces divisor=%d mega=%b; Heartland without rare ores; diamonds under %.1f%% of land",
            divisor, mega, share * 100));
    }

}
