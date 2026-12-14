package com.seedscout.config;

/** Identifies one structure of one world, so completed marks never leak between seeds. */
public final class CompletedKey {
    private CompletedKey() {}

    public static String of(long seed, String dimension, String structureId, int x, int z) {
        return seed + "|" + dimension + "|" + structureId + "|" + x + "|" + z;
    }
}
