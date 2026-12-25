package amethyst;

import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

public class Menu extends Screen {
    private static final int W = 220, ROW = 34;
    Menu() { super(Text.literal("Amethyst Client")); }

    private int left() { return (width - W) / 2; }
    private int top() { return (height - 30 - ROW * Amethyst.MODULES.size()) / 2; }

    @Override
    public void render(DrawContext c, int mx, int my, float delta) {
        super.render(c, mx, my, delta);
        int x = left(), y = top();
        c.fill(x, y, x + W, y + 30 + ROW * Amethyst.MODULES.size(), 0xF0171329);
        c.fillGradient(x, y, x + W, y + 2, 0xFFB79CFF, 0xFF7DE2D1);
        c.drawTextWithShadow(textRenderer, "Amethyst Client", x + 12, y + 12, 0xFFB79CFF);
        y += 30;
        for (Module m : Amethyst.MODULES) {
            if (mx >= x && mx < x + W && my >= y && my < y + ROW) c.fill(x, y, x + W, y + ROW, 0x22FFFFFF);
            c.drawTextWithShadow(textRenderer, m.name, x + 12, y + 7, 0xFFF1EEFF);
            c.drawTextWithShadow(textRenderer, m.info, x + 12, y + 19, 0xFF8F87AD);
            int sx = x + W - 36;
            c.fill(sx, y + 11, sx + 24, y + 23, m.on ? 0xFF7DE2D1 : 0xFF3A3357);
            int knob = m.on ? sx + 14 : sx + 2;
            c.fill(knob, y + 13, knob + 8, y + 21, 0xFFFFFFFF);
            y += ROW;
        }
    }

    @Override
    public boolean mouseClicked(Click click, boolean doubled) {
        double mx = click.x(), my = click.y();
        int i = (int) Math.floor((my - top() - 30) / ROW);
        if (click.button() == 0 && mx >= left() && mx < left() + W && i >= 0 && i < Amethyst.MODULES.size()) {
            Amethyst.MODULES.get(i).toggle(client);
            return true;
        }
        return super.mouseClicked(click, doubled);
    }

    @Override
    public boolean shouldPause() { return false; }
}
