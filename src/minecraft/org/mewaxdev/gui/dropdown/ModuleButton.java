package org.mewaxdev.gui.dropdown;

import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.renderer.GlStateManager;
import org.mewaxdev.MewaxClient;
import org.mewaxdev.modules.Module;
import org.mewaxdev.utils.ColorUtil;
import org.mewaxdev.utils.HoverUtil;

import java.awt.*;
import java.io.IOException;

public class ModuleButton {
    public Module mod;
    public Frame parent;
    public int offset;

    public ModuleButton(Module mod, Frame parent, int offset) {
        this.mod = mod;
        this.parent = parent;
        this.offset = offset;
    }

    public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        FontRenderer fr = MewaxClient.getInstance().getMc().fontRendererObj;

        GlStateManager.pushAttrib();
        GlStateManager.pushMatrix();
        Gui.drawRoundedRect(parent.x + 0.75f, parent.y + offset + 0.75f, parent.x + parent.width - 0.75f, parent.y + parent.height + offset - 0.75f, 5, mod.isToggled() ? new Color(130, 120, 150, 210).getRGB() : new Color(0, 0, 0, 0).getRGB());
        GlStateManager.popMatrix();
        GlStateManager.popAttrib();

        fr.drawString(mod.getName(), parent.x + 8, parent.y + offset + (fr.FONT_HEIGHT / 2), mod.isToggled() ? ColorUtil.getRainbow(10, 0.9f, 0.9f) : 0xAAFFFFFF);
    }

    public void mouseClicked(int mouseX, int mouseY, int mouseButton) throws IOException {
        if (HoverUtil.hovered(parent.x, parent.y + offset, parent.width, parent.height, mouseX, mouseY) && mouseButton == 0) {
            mod.toggleModule();
        }
    }
}
