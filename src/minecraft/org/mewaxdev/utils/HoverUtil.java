package org.mewaxdev.utils;

public class HoverUtil {
    public static boolean hovered(float x, float y, float width, float height, float mouseX, float mouseY) {
        return mouseX >= x && mouseY >= y && mouseX < x + width && mouseY < y + height;
    }
}
