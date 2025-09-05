package org.mewaxdev.gui.dropdown;

import com.sun.org.apache.xpath.internal.operations.Mod;
import net.minecraft.client.gui.GuiScreen;
import org.lwjgl.input.Keyboard;
import org.mewaxdev.MewaxClient;
import org.mewaxdev.modules.Module;
import org.mewaxdev.modules.Category;
import org.mewaxdev.modules.impl.render.ClickGUI;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class DropdownGUI extends GuiScreen {
    private final List<Frame> frames;

    public DropdownGUI() {
        frames = new ArrayList<>();

        int offset = 20;
        for (Category cat : Category.values()) {
            frames.add(new Frame(cat, offset, 15, 70, 15));
            offset += 80;
        }
    }

    private Module getClickGUI() {
        return MewaxClient.getInstance().getModuleManager().getModule(ClickGUI.class);
    }

    @Override
    public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        for (Frame frames : frames) {
            frames.drawScreen(mouseX, mouseY, partialTicks);
        }
        super.drawScreen(mouseX, mouseY, partialTicks);
    }

    @Override
    protected void keyTyped(char typedChar, int keyCode) throws IOException {
        for (Frame frame : frames) {
            frame.keyTyped(typedChar, keyCode);
        }

        if (keyCode == Keyboard.KEY_ESCAPE || keyCode == getClickGUI().getKey()) {
            getClickGUI().setToggled(false);
        }
        super.keyTyped(typedChar, keyCode);
    }

    @Override
    protected void mouseClicked(int mouseX, int mouseY, int mouseButton) throws IOException {
        for (Frame frame : frames) {
            frame.mouseClicked(mouseX, mouseY, mouseButton);
        }
        super.mouseClicked(mouseX, mouseY, mouseButton);
    }

    @Override
    public boolean doesGuiPauseGame() {
        return false;
    }
}
