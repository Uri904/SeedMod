package com.seedscout.gui;

import com.seedscout.worldgen.Dimension;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;

/** One button of the start menu. A null family means the mod cannot calculate it yet. */
public record MenuCard(String key, Kind kind, Dimension dimension, String family, Item icon) {
    public enum Kind { BIOME, SLIME, STRUCTURE, SOON }

    static MenuCard biome() {
        return new MenuCard("biome", Kind.BIOME, null, null, Items.GRASS_BLOCK);
    }

    static MenuCard slime() {
        return new MenuCard("slime_chunk", Kind.SLIME, Dimension.OVERWORLD, null, Items.SLIME_BALL);
    }

    static MenuCard of(String key, Dimension dimension, String family, Item icon) {
        return new MenuCard(key, Kind.STRUCTURE, dimension, family, icon);
    }

    static MenuCard soon(String key, Item icon) {
        return new MenuCard(key, Kind.SOON, null, null, icon);
    }

    boolean matches(String path) {
        if (family == null) return false;
        if (family.equals("end_gateway")) return path.startsWith(family);
        return family.equals(StructureFamily.of(path));
    }
}
