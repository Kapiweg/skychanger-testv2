package dev.skychanger;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

import java.util.ArrayList;
import java.util.List;

public class SkyScreen extends Screen {
    private static final int TILE_W = 110;
    private static final int TILE_H = 74;
    private static final int GAP = 10;
    private static final int MARGIN = 20;
    private static final int LIST_TOP = 50;
    private static final int PURPLE = 0xFF8B5CF6;

    private final Screen parent;
    private final List<Tile> tiles = new ArrayList<>();
    private ButtonWidget toggle;
    private double scroll = 0;
    private int cols = 1;

    public SkyScreen(Screen parent) {
        super(Text.literal("Skies"));
        this.parent = parent;
    }

    @Override
    protected void init() {
        tiles.clear();
        SkyConfig cfg = SkyConfig.get();

        toggle = ButtonWidget.builder(toggleText(cfg), b -> {
            cfg.skyEnabled = !cfg.skyEnabled;
            cfg.save();
            b.setMessage(toggleText(cfg));
        }).dimensions(MARGIN, 22, 90, 20).build();
        addDrawableChild(toggle);

        cols = Math.max(1, (width - 2 * MARGIN + GAP) / (TILE_W + GAP));
        for (SkyPreset preset : SkyPreset.values()) {
            Tile tile = new Tile(preset, b -> {
                cfg.selected = preset.name();
                cfg.save();
            });
            tiles.add(tile);
            addDrawableChild(tile);
        }
        layout();
    }

    private static Text toggleText(SkyConfig cfg) {
        return Text.literal("Sky: " + (cfg.skyEnabled ? "ON" : "OFF"));
    }

    private int listBottom() {
        return height - 10;
    }

    private double maxScroll() {
        int rows = (tiles.size() + cols - 1) / cols;
        int contentH = rows * (TILE_H + GAP) - GAP;
        return Math.max(0, contentH - (listBottom() - LIST_TOP));
    }

    private void layout() {
        scroll = Math.max(0, Math.min(scroll, maxScroll()));
        for (int i = 0; i < tiles.size(); i++) {
            Tile t = tiles.get(i);
            int x = MARGIN + (i % cols) * (TILE_W + GAP);
            int y = LIST_TOP + (i / cols) * (TILE_H + GAP) - (int) scroll;
            t.setPosition(x, y);
            boolean inView = y + TILE_H > LIST_TOP && y < listBottom();
            t.visible = inView;
            t.active = inView;
        }
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double horizontalAmount, double verticalAmount) {
        scroll -= verticalAmount * 20;
        layout();
        return true;
    }

    @Override
    public void render(DrawContext ctx, int mouseX, int mouseY, float delta) {
        super.render(ctx, mouseX, mouseY, delta);
        ctx.drawText(textRenderer, "Skies", MARGIN + 100, 28, 0xFFFFFFFF, true);
        ctx.drawText(textRenderer, "Scroll = wiecej nieb  |  ESC = zamknij", MARGIN + 150, 28, 0xFFAAAAAA, false);
    }

    @Override
    public void close() {
        client.setScreen(parent);
    }

    private class Tile extends ButtonWidget {
        private final SkyPreset preset;

        Tile(SkyPreset preset, PressAction onPress) {
            super(0, 0, TILE_W, TILE_H, Text.literal(preset.label), onPress, DEFAULT_NARRATION_SUPPLIER);
            this.preset = preset;
        }

        @Override
        protected void renderWidget(DrawContext ctx, int mouseX, int mouseY, float delta) {
            ctx.enableScissor(0, LIST_TOP, SkyScreen.this.width, listBottom());

            int x = getX(), y = getY(), w = getWidth(), h = getHeight();
            boolean selected = SkyConfig.get().selected.equals(preset.name());

            ctx.fill(x, y, x + w, y + h, 0xCC1A1726);
            ctx.fillGradient(x + 4, y + 4, x + w - 4, y + h - 22, preset.top, preset.horizon);

            if (preset.stars) {
                int seed = preset.ordinal() * 31 + 7;
                for (int i = 0; i < 14; i++) {
                    int sx = x + 6 + Math.floorMod(seed * (i + 3) * 17 + i * 29, w - 12);
                    int sy = y + 6 + Math.floorMod(seed * (i + 5) * 13 + i * 19, h - 34);
                    ctx.fill(sx, sy, sx + 1, sy + 1, 0xFFFFFFFF);
                }
            }

            int border = selected ? PURPLE : (isHovered() ? 0xFFCCCCCC : 0xFF4A4660);
            ctx.drawBorder(x, y, w, h, border);
            ctx.drawText(MinecraftClient.getInstance().textRenderer, preset.label,
                    x + 6, y + h - 15, selected ? 0xFFD8C8FF : 0xFFFFFFFF, true);

            ctx.disableScissor();
        }
    }
}
