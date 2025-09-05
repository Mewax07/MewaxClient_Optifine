package org.mewaxdev.modules.impl.render;

import org.lwjgl.input.Keyboard;
import org.mewaxdev.MewaxClient;
import org.mewaxdev.modules.Category;
import org.mewaxdev.modules.Module;
import org.mewaxdev.settings.NumberSetting;

public class ClickGUI extends Module {
    public static NumberSetting timecolor = new NumberSetting("TimeColor", 6, 2, 10, 1);

    public ClickGUI() {
        super("ClickGUI", Keyboard.KEY_RSHIFT, Category.Render);
        this.addSettings(timecolor);
    }

    public void onEnabled() {
        super.onEnabled();
    }

    public void onDisabled() {
        super.onDisabled();
    }

    @Override
    public void onRender() {
        super.onRender();
        mc.displayGuiScreen(MewaxClient.getInstance().getGui());
    }
}
