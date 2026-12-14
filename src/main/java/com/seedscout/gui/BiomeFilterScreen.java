package com.seedscout.gui;

import com.seedscout.compat.Compat;
import java.util.List;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;

/** Lets several biomes be picked; the list stays open until "show map". */
public final class BiomeFilterScreen extends Screen {
    private final Screen parent;
    private final List<Identifier> biomes;
    private final Runnable onDone;

    BiomeFilterScreen(Screen parent, List<Identifier> biomes, Runnable onDone) {
        super(Component.translatable("seedscout.filter.title"));
        this.parent = parent;
        this.biomes = biomes;
        this.onDone = onDone;
    }

    @Override
    protected void init() {
        int w = Math.min(240, width - 20);
        int x = (width - w) / 2;
        EditBox field = new EditBox(font, x, 22, w, 16, Component.translatable("seedscout.screen.filter"));
        field.setHint(Component.translatable("seedscout.screen.filter"));
        field.setMaxLength(32);
        StructurePickerWidget list = new StructurePickerWidget(minecraft, x, 42, w, height - 72, biomes,
                id -> true, BiomeHighlight::toggle);
        list.setSelected(BiomeHighlight::isSelected);
        field.setResponder(list::filter);
        addRenderableWidget(field);
        addRenderableWidget(list);
        addRenderableWidget(Button.builder(Component.translatable("seedscout.filter.clear"), b -> BiomeHighlight.clear())
                .bounds(x, height - 26, w / 2 - 2, 20).build());
        addRenderableWidget(Button.builder(Component.translatable("seedscout.cards.map"), b -> onClose())
                .bounds(x + w / 2 + 2, height - 26, w / 2 - 2, 20).build());
        setFocused(field);
        field.setFocused(true);
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor context, int mouseX, int mouseY, float deltaTicks) {
        super.extractRenderState(context, mouseX, mouseY, deltaTicks);
        context.centeredText(font, Component.translatable("seedscout.filter.header", BiomeHighlight.size()), width / 2, 8, 0xFFFFFFFF);
    }

    @Override
    public void onClose() {
        onDone.run();
        Compat.setScreen(minecraft, parent);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
