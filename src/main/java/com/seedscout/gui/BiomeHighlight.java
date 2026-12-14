package com.seedscout.gui;

import java.text.Normalizer;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;

/** Biomes picked in the filter. While any is picked, the map darkens every other biome. */
public final class BiomeHighlight {
    // Replaced on every change, so tile worker threads always read a complete set.
    private static volatile Set<Object> selected = Set.of();

    private BiomeHighlight() {}

    public static boolean active() {
        return !selected.isEmpty();
    }

    public static int size() {
        return selected.size();
    }

    public static boolean isSelected(Object biomeId) {
        return selected.contains(biomeId);
    }

    public static void toggle(Object biomeId) {
        Set<Object> next = new HashSet<>(selected);
        if (!next.remove(biomeId)) next.add(biomeId);
        selected = Set.copyOf(next);
    }

    public static void clear() {
        selected = Set.of();
    }

    public static int apply(Object biomeId, int argb) {
        Set<Object> current = selected;
        if (current.isEmpty() || current.contains(biomeId)) return argb;
        int r = ((argb >> 16) & 0xFF) / 5;
        int g = ((argb >> 8) & 0xFF) / 5;
        int b = (argb & 0xFF) / 5;
        return (argb & 0xFF000000) | (r << 16) | (g << 8) | b;
    }

    /** Lower case without accents, so "bambu" finds "bambú". */
    public static String normalize(String text) {
        return Normalizer.normalize(text, Normalizer.Form.NFD).replaceAll("\\p{M}", "").toLowerCase(Locale.ROOT).trim();
    }
}
