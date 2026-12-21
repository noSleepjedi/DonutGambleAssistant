package com.example.donutgamble;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public final class GambleAssistantScreen extends Screen {
    private static final int PANEL_W = 500;
    private static final int PANEL_H = 270;
    private int left, top;

    public GambleAssistantScreen() { super(Component.literal("Donut Gamble Assistant")); }

    @Override
    protected void init() {
        left = (width - PANEL_W) / 2;
        top = (height - PANEL_H) / 2;
    }

    @Override
    public void render(GuiGraphics g, int mouseX, int mouseY, float delta) {
        renderBackground(g, mouseX, mouseY, delta);
        g.fill(left, top, left + PANEL_W, top + PANEL_H, 0xF0181B22);
        g.renderOutline(left, top, PANEL_W, PANEL_H, 0xFF65758B);
        g.drawCenteredString(font, "DONUT GAMBLE ASSISTANT", width / 2, top + 12, 0xFFFFFFFF);
        g.drawString(font, "Donut SMP 9-slot layout", left + 16, top + 35, 0xFFB9C8D8);
        g.drawString(font, "HOST (top row)", left + 16, top + 55, 0xFFFFD36A);
        g.drawString(font, "VIEWER (bottom row)", left + 16, top + 94, 0xFF76D7FF);
        for (int i = 0; i < 9; i++) {
            int x = left + 16 + i * 52;
            g.renderOutline(x, top + 68, 48, 22, 0xFF65758B);
            g.drawCenteredString(font, shorten(GambleState.hostSlots[i]), x + 24, top + 75, 0xFFFFFFFF);
            g.renderOutline(x, top + 107, 48, 22, 0xFF65758B);
            g.drawCenteredString(font, shorten(GambleState.viewerSlots[i]), x + 24, top + 114, 0xFFFFFFFF);
        }
        g.drawString(font, "Intent: " + GambleState.nextIntent, left + 16, top + 140, 0xFFFFFFFF);
        g.drawString(font, "Wins: " + GambleState.wins + "   Losses: " + GambleState.losses + "   Total: " + GambleState.total,
                left + 16, top + 156, 0xFFFFFFFF);
        g.drawString(font, "Last recorded: " + GambleState.lastResult, left + 16, top + 172, 0xFFB9C8D8);
        g.drawString(font, "CLIENT-SIDE SNAPSHOT / LOCAL TRACKING ONLY", left + 16, top + 190, 0xFFFFA0A0);

        button(g, left + 16, top + 222, 120, 30, "WIN", 0xFF246B43);
        button(g, left + 151, top + 222, 120, 30, "LOSE", 0xFF8B3434);
        button(g, left + 286, top + 222, 120, 30, "RESET", 0xFF45556B);
        super.render(g, mouseX, mouseY, delta);
    }

    private String shorten(String value) {
        if (value == null) return "?";
        return value.length() > 7 ? value.substring(0, 6) + "…" : value;
    }

    private void button(GuiGraphics g, int x, int y, int w, int h, String text, int color) {
        g.fill(x, y, x + w, y + h, color);
        g.renderOutline(x, y, w, h, 0xFFBFC9D5);
        g.drawCenteredString(font, text, x + w / 2, y + 10, 0xFFFFFFFF);
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (button == 0 && mouseY >= top + 222 && mouseY <= top + 252) {
            if (mouseX >= left + 16 && mouseX <= left + 136) {
                GambleState.setIntent(GambleState.Intent.WIN);
                GambleState.record(true);
                return true;
            }
            if (mouseX >= left + 151 && mouseX <= left + 271) {
                GambleState.setIntent(GambleState.Intent.LOSE);
                GambleState.record(false);
                return true;
            }
            if (mouseX >= left + 286 && mouseX <= left + 406) {
                GambleState.reset();
                return true;
            }
        }
        return super.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    public boolean isPauseScreen() { return false; }
}
