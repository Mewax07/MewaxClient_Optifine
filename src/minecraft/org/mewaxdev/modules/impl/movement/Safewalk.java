package org.mewaxdev.modules.impl.movement;

import org.lwjgl.input.Keyboard;
import org.mewaxdev.modules.Category;
import org.mewaxdev.modules.Module;

public class Safewalk extends Module {
	public static boolean isOn = false;
	
	public Safewalk() {
		super("Safewalk", Keyboard.KEY_NONE, Category.Movement);
	}
	
	public void onEnabled() {
		isOn = true;
	}
	
	public void onDisabled() {
		isOn = false;
	}
}