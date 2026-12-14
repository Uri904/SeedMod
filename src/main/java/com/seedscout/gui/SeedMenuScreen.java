package com.seedscout.gui;

import com.seedscout.SeedScoutClient;
import com.seedscout.compat.Compat;
import com.seedscout.worldgen.Dimension;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

/** Start menu: pick what to look for, then the map opens showing only that. */
public final class SeedMenuScreen extends Screen {
    private static final int COLUMNS = 4;
    private static final int CARD_H = 20;
    private static final int GAP = 2;
    private static final int HEADER_H = 12;
    private static final int MIN_HEIGHT = 310;

    private record Section(String key, List<MenuCard> cards) {}

    private record Icon(ItemStack stack, int x, int y) {}

    private record Header(Component text, int x, int y) {}

    private final List<Icon> icons = new ArrayList<>();
    private final List<Header> headers = new ArrayList<>();

    public SeedMenuScreen() {
        super(Component.translatable("seedscout.cards.title"));
    }

    private static List<Section> sections() {
        Dimension over = Dimension.OVERWORLD;
        Dimension nether = Dimension.NETHER;
        Dimension end = Dimension.END;
        return List.of(
                new Section("popular", List.of(
                        MenuCard.biome(),
                        MenuCard.of("village", over, "village", Items.EMERALD),
                        MenuCard.of("fortress", nether, "fortress", Items.BLAZE_ROD))),
                new Section("new", List.of(
                        MenuCard.of("camp", over, "abandoned_camp", Items.CAMPFIRE),
                        MenuCard.of("trial_chamber", over, "trial_chambers", Items.TRIAL_KEY),
                        MenuCard.of("trail_ruins", over, "trail_ruins", Items.BRUSH))),
                new Section("overworld", List.of(
                        MenuCard.of("stronghold", over, "stronghold", Items.ENDER_EYE),
                        MenuCard.of("ancient_city", over, "ancient_city", Items.SCULK_SHRIEKER),
                        MenuCard.slime(),
                        MenuCard.of("outpost", over, "pillager_outpost", Items.CROSSBOW),
                        MenuCard.of("mansion", over, "mansion", Items.DARK_OAK_DOOR),
                        MenuCard.of("dungeon", over, "dungeon", Items.SPAWNER),
                        MenuCard.of("treasure", over, "buried_treasure", Items.CHEST),
                        MenuCard.of("portal", over, "ruined_portal", Items.CRYING_OBSIDIAN),
                        MenuCard.of("desert_temple", over, "desert_pyramid", Items.CHISELED_SANDSTONE),
                        MenuCard.soon("cave", Items.STONE),
                        MenuCard.of("mineshaft", over, "mineshaft", Items.RAIL),
                        MenuCard.of("monument", over, "monument", Items.PRISMARINE_BRICKS),
                        MenuCard.soon("lava_pool", Items.LAVA_BUCKET),
                        MenuCard.soon("ore_vein", Items.RAW_COPPER),
                        MenuCard.of("geode", over, "amethyst_geode", Items.AMETHYST_CLUSTER),
                        MenuCard.soon("ravine", Items.DEEPSLATE),
                        MenuCard.of("jungle_temple", over, "jungle_pyramid", Items.MOSSY_COBBLESTONE),
                        MenuCard.soon("fossil", Items.BONE),
                        MenuCard.of("shipwreck", over, "shipwreck", Items.OAK_BOAT),
                        MenuCard.of("witch_hut", over, "swamp_hut", Items.CAULDRON),
                        MenuCard.of("ocean_ruin", over, "ocean_ruin", Items.SEA_LANTERN),
                        MenuCard.of("igloo", over, "igloo", Items.SNOW_BLOCK),
                        MenuCard.soon("golden_apple", Items.GOLDEN_APPLE),
                        MenuCard.soon("desert_well", Items.WATER_BUCKET))),
                new Section("nether_end", List.of(
                        MenuCard.of("bastion", nether, "bastion_remnant", Items.PIGLIN_HEAD),
                        MenuCard.of("end_city", end, "end_city", Items.PURPUR_BLOCK),
                        MenuCard.of("portal", nether, "ruined_portal", Items.CRYING_OBSIDIAN),
                        MenuCard.of("gateway", end, "end_gateway", Items.ENDER_PEARL),
                        MenuCard.of("fossil", nether, "nether_fossil", Items.BONE))));
    }

    @Override
    protected void init() {
        GuiScale.fit(minecraft, SeedScoutClient.config().guiScale, MIN_HEIGHT);
        width = minecraft.getWindow().getGuiScaledWidth();
        height = minecraft.getWindow().getGuiScaledHeight();
        icons.clear();
        headers.clear();
        int cardW = Math.min(120, (width - 20 - (COLUMNS - 1) * GAP) / COLUMNS);
        int total = COLUMNS * cardW + (COLUMNS - 1) * GAP;
        int left = (width - total) / 2;
        addRenderableWidget(Button.builder(Component.translatable("seedscout.cards.map"),
                        b -> Compat.setScreen(minecraft, new SeedScoutScreen(minecraft)))
                .bounds(left + total - cardW, 4, cardW, 16).build());
        int y = 22;
        for (Section section : sections()) {
            headers.add(new Header(Component.translatable("seedscout.section." + section.key()), left, y + 2));
            y += HEADER_H;
            for (int i = 0; i < section.cards().size(); i++) {
                MenuCard card = section.cards().get(i);
                int x = left + (i % COLUMNS) * (cardW + GAP);
                int cy = y + (i / COLUMNS) * (CARD_H + GAP);
                Button button = Button.builder(Component.translatable("seedscout.card." + card.key()),
                                b -> Compat.setScreen(minecraft, new SeedScoutScreen(minecraft, card)))
                        .bounds(x, cy, cardW, CARD_H).build();
                if (card.kind() == MenuCard.Kind.SOON) {
                    button.active = false;
                    button.setTooltip(Tooltip.create(Component.translatable("seedscout.cards.soon")));
                }
                addRenderableWidget(button);
                icons.add(new Icon(new ItemStack(card.icon()), x + 2, cy + 2));
            }
            y += (section.cards().size() + COLUMNS - 1) / COLUMNS * (CARD_H + GAP);
        }
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor context, int mouseX, int mouseY, float deltaTicks) {
        super.extractRenderState(context, mouseX, mouseY, deltaTicks);
        if (!headers.isEmpty()) context.text(font, title, headers.get(0).x(), 8, 0xFFFFFFFF, true);
        for (Header header : headers) context.text(font, header.text(), header.x(), header.y(), 0xFFB0C4D8, true);
        for (Icon icon : icons) context.item(icon.stack(), icon.x(), icon.y());
    }

    @Override
    public void removed() {
        super.removed();
        GuiScale.restore(minecraft);
    }

    @Override
    public boolean keyPressed(KeyEvent input) {
        if (SeedScoutClient.OPEN_MAP.matches(input)) {
            onClose();
            return true;
        }
        return super.keyPressed(input);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
