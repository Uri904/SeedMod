package com.seedscout.gui;

import java.util.List;

/** Variants of one structure (village_plains, village_desert...) share a single slot in the grid. */
public final class StructureFamily {
    private static final List<String> PREFIXES = List.of(
            "village", "abandoned_camp", "ruined_portal", "mineshaft", "shipwreck", "ocean_ruin");

    private StructureFamily() {}

    public static String of(String path) {
        for (String prefix : PREFIXES) {
            if (path.equals(prefix) || path.startsWith(prefix + "_")) return prefix;
        }
        if (path.endsWith("dungeon")) return "dungeon";
        return path;
    }
}
