package com.seedscout.gui;

import com.mojang.blaze3d.platform.Window;
import net.minecraft.client.Minecraft;

/** Lowers the GUI scale while a mod screen is open, until its content fits. */
final class GuiScale {
    private GuiScale() {}

    static void fit(Minecraft client, int preferred, int minHeight) {
        Window window = client.getWindow();
        int wanted = preferred > 0 ? preferred : client.options.guiScale().get();
        int scale = window.calculateScale(wanted, client.isEnforceUnicode());
        while (scale > 1 && window.getHeight() / scale < minHeight) scale--;
        if (window.getGuiScale() != scale) window.setGuiScale(scale);
    }

    static void restore(Minecraft client) {
        Window window = client.getWindow();
        int scale = window.calculateScale(client.options.guiScale().get(), client.isEnforceUnicode());
        if (window.getGuiScale() != scale) window.setGuiScale(scale);
    }
}
