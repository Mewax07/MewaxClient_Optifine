package org.mewaxdev.modules.impl.render;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.ScaledResolution;
import org.lwjgl.input.Keyboard;
import org.mewaxdev.MewaxClient;
import org.mewaxdev.modules.Category;
import org.mewaxdev.modules.Module;
import org.mewaxdev.utils.ColorUtil;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class HUD extends Module {
    public HUD() {
        super("HUD", Keyboard.KEY_NONE, Category.Render);
    }

    public static class ModuleComparator implements Comparator<Module> {
        @Override
        public int compare(Module arg0, Module arg1) {
            if (Minecraft.getMinecraft().fontRendererObj.getStringWidth(arg0.getName()) > Minecraft.getMinecraft().fontRendererObj.getStringWidth(arg1.getName())) {
                return -1;
            }

            if (Minecraft.getMinecraft().fontRendererObj.getStringWidth(arg0.getName()) < Minecraft.getMinecraft().fontRendererObj.getStringWidth(arg1.getName())) {
                return 1;
            }

            return 0;
        }
    }

    @Override
    public void onEnabled() {
        super.onEnabled();
    }

    @Override
    public void onDisabled() {
        super.onDisabled();
    }

    @Override
    public void onRender() {
        if (!this.isToggled() && mc.theWorld != null) {
            return;
        }

        ScaledResolution sr = new ScaledResolution(mc);
        FontRenderer fr = mc.fontRendererObj;
        List<Module> modules = new ArrayList<>(MewaxClient.getInstance().getModuleManager().getModules().values());
        modules.sort(new ModuleComparator());
        modules.sort(Comparator.comparingInt(m -> fr.getStringWidth(((Module) m).getName())).reversed());

        int count = 0;

        for (Module m : MewaxClient.getInstance().getModuleManager().getModules().values())
        {
            if (!m.isToggled())
            {
                continue;
            }

            double offset = count * (fr.FONT_HEIGHT + 6);
            Gui.drawRect(sr.getScaledWidth() - fr.getStringWidth(m.getName()) - 10, (int) offset, sr.getScaledWidth() - fr.getStringWidth(m.getName()) - 8, (int) (6 + fr.FONT_HEIGHT + offset), ColorUtil.getRainbow(10, 0.9f, 0.9f, count * 100));
            Gui.drawRect(sr.getScaledWidth() - fr.getStringWidth(m.getName()) - 8, (int) offset, sr.getScaledWidth(), (int) (6 + fr.FONT_HEIGHT + offset), 0x90000000);
            fr.drawStringWithShadow(m.getName(), (float) (sr.getScaledWidth() - fr.getStringWidth(m.getName()) - 4), (float) (4 + offset), -1);
            count++;
        }
    }
}
