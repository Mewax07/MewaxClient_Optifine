package org.mewaxdev.gui.dropdown;

import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.renderer.GlStateManager;
import org.mewaxdev.MewaxClient;
import org.mewaxdev.modules.Category;
import org.mewaxdev.modules.Module;
import org.mewaxdev.utils.ColorUtil;
import org.mewaxdev.utils.HoverUtil;

import java.awt.*;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Frame {
    private final List<ModuleButton> moduleButtons;

    public Category cat;
    public int x, y, width, height;
    public boolean extended;

    public Frame(Category cat, int x, int y, int width, int height) {
        this.cat = cat;
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;

        moduleButtons = new ArrayList<>();

        int offset = height;
        for (Module mod : MewaxClient.getInstance().getModuleManager().getModules(cat)) {
            moduleButtons.add(new ModuleButton(mod, this, offset));
            offset += height;
        }
    }

    public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        FontRenderer fr = MewaxClient.getInstance().getMc().fontRendererObj;

        GlStateManager.pushAttrib();
        GlStateManager.pushMatrix();
        Gui.drawRoundedRect(x, y, x + width, y + (extended ? height + (height * moduleButtons.size()) : height), 5, extended ? new Color(40, 40, 40, 200).getRGB() : new Color(40, 40, 40, 100).getRGB());
        Gui.drawRoundedOutline(x, y, x + width, y + (extended ? height + (height * moduleButtons.size()) : height), 5, 2, 0xFF212121);
        GlStateManager.popMatrix();
        GlStateManager.popAttrib();

        fr.drawString(cat.name(), x + 8, y + (fr.FONT_HEIGHT / 2), 0xAAFFFFFF);

        if (extended) {
            fr.drawString("-", x + 62, y + (fr.FONT_HEIGHT / 2), -1);

            for (ModuleButton moduleButton : moduleButtons) {
                moduleButton.drawScreen(mouseX, mouseY, partialTicks);
            }
        } else {
            fr.drawString("+", x + 62, y + (fr.FONT_HEIGHT / 2), -1);
        }
    }

    protected void keyTyped(char typedChar, int keyCode) throws IOException {}

    protected void mouseClicked(int mouseX, int mouseY, int mouseButton) throws IOException {
        for (ModuleButton moduleButton : moduleButtons) {
            moduleButton.mouseClicked(mouseX, mouseY, mouseButton);
        }

        if (HoverUtil.hovered(x, y, width, height, mouseX, mouseY) && mouseButton == 1) {
            extended = !extended;
        }
    }
}
