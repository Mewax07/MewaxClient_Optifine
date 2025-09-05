package org.mewaxdev.utils;

import java.awt.Color;

public class ColorUtil {

	public static int getRainbow(float seconds, float saturation, float brightness)
    {
        float hue = (System.currentTimeMillis() % (int)(seconds * 1000)) / (float)(seconds * 1000);
        int color = Color.HSBtoRGB(hue, saturation, brightness);
        return color;
    }

    public static int getRainbow(float seconds, float saturation, float brightness, long index)
    {
        float hue = ((System.currentTimeMillis() + index) % (int)(seconds * 1000)) / (float)(seconds * 1000);
        int color = Color.HSBtoRGB(hue, saturation, brightness);
        return color;
    }

    public static float[] getRainbowHitbox(float seconds, float saturation, float brightness) {
        float hue = (System.currentTimeMillis() % (int) (seconds * 1000)) / (float) (seconds * 1000);
        Color color = Color.getHSBColor(hue, saturation, brightness);

        return new float[]{
                color.getRed() / 255.0f,
                color.getGreen() / 255.0f,
                color.getBlue() / 255.0f,
                1.0f
        };
    }
    
    public static float[] getRainbowHitcolor(float seconds, float saturation, float brightness) {
        float hue = (System.currentTimeMillis() % (int) (seconds * 1000)) / (float) (seconds * 1000);
        Color color = Color.getHSBColor(hue, saturation, brightness);

        return new float[]{
                color.getRed() / 255.0f,
                color.getGreen() / 255.0f,
                color.getBlue() / 255.0f,
                0.3f
        };
    }
    
    public static int[] getRainbowHitboxRender(float seconds, float saturation, float brightness) {
        float hue = (System.currentTimeMillis() % (int) (seconds * 1000)) / (float) (seconds * 1000);
        Color color = Color.getHSBColor(hue, saturation, brightness);

        return new int[]{
                color.getRed(),
                color.getGreen(),
                color.getBlue(),
                255
        };
    }
    
    public static float[] getColorHexa(String hexColor) {
        if (hexColor.length() == 8) {
            try {
            	float resultRed = Integer.parseInt(hexColor.substring(0, 2), 16);
                float resultGreen = Integer.parseInt(hexColor.substring(2, 4), 16);
                float resultBlue = Integer.parseInt(hexColor.substring(4, 6), 16);
                float alpha = Integer.parseInt(hexColor.substring(6, 8), 16);

                float[] colorArray = new float[]{resultRed, resultGreen, resultBlue, alpha};
                return colorArray;
            } catch (NumberFormatException e) {
                e.printStackTrace();
            }
        }

        return new float[]{0, 0, 0, 1.0f};
    }
}
