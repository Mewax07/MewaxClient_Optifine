package org.mewaxdev.modules.impl.movement;

import org.lwjgl.input.Keyboard;
import org.mewaxdev.modules.Category;
import org.mewaxdev.modules.Module;
import org.mewaxdev.settings.NumberSetting;

public class FastLadder extends Module {
    public static NumberSetting speed = new NumberSetting("Speed", 1, 0.2, 2, 0.2);
    public static NumberSetting speedNumber = speed;

    public FastLadder() {
        super("FastLadder", Keyboard.KEY_NONE, Category.Movement);
        this.addSettings(speed);
    }

    public void onEnabled() {
        super.onEnabled();
    }

    public void onDisabled() {
        super.onDisabled();
    }
}
