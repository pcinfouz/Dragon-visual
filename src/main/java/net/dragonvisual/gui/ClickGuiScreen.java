package net.dragonvisual.gui;

import net.dragonvisual.DragonVisual;
import net.dragonvisual.config.Config;
import net.dragonvisual.module.Category;
import net.dragonvisual.module.Module;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

/** One panel per category; left click toggles a module. */
public final class ClickGuiScreen extends Screen {
    private static final int WIDTH = 110;
    private static final int ROW = 16;
    private static final int TOP = 40;
    private static final int LEFT = 30;
    private static final int GAP = 10;

    public ClickGuiScreen() {
        super(Text.literal("Dragon Visual"));
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        int x = LEFT;
        for (Category category : Category.values()) {
            context.fill(x, TOP, x + WIDTH, TOP + ROW, 0xFFE0453A);
            context.drawTextWithShadow(textRenderer, category.title, x + 6, TOP + 4, 0xFFFFFFFF);
            int y = TOP + ROW;
            for (Module module : DragonVisual.MODULES.all()) {
                if (module.category() != category) {
                    continue;
                }
                boolean hovered = isOver(mouseX, mouseY, x, y);
                context.fill(x, y, x + WIDTH, y + ROW, hovered ? 0xE0303040 : 0xE0181820);
                context.drawTextWithShadow(textRenderer, module.name(), x + 6, y + 4,
                        module.enabled() ? 0xFF6CFF8A : 0xFFB0B0B0);
                y += ROW;
            }
            x += WIDTH + GAP;
        }
        super.render(context, mouseX, mouseY, delta);
    }

    @Override
    public boolean mouseClicked(Click click, boolean doubled) {
        if (click.button() == 0) {
            int x = LEFT;
            for (Category category : Category.values()) {
                int y = TOP + ROW;
                for (Module module : DragonVisual.MODULES.all()) {
                    if (module.category() != category) {
                        continue;
                    }
                    if (isOver(click.x(), click.y(), x, y)) {
                        module.setEnabled(!module.enabled());
                        return true;
                    }
                    y += ROW;
                }
                x += WIDTH + GAP;
            }
        }
        return super.mouseClicked(click, doubled);
    }

    private static boolean isOver(double mouseX, double mouseY, int x, int y) {
        return mouseX >= x && mouseX < x + WIDTH && mouseY >= y && mouseY < y + ROW;
    }

    @Override
    public void removed() {
        Config.save(DragonVisual.MODULES);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
