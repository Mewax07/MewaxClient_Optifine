package org.mewaxdev.utils;

import net.minecraft.client.Minecraft;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.MathHelper;
import org.lwjgl.input.Keyboard;
import org.mewaxdev.MewaxClient;
import org.mewaxdev.modules.Module;
import org.mewaxdev.settings.KeybindSetting;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.function.Consumer;

public class Utils {
    public static String verif = null;
    public static Minecraft mc = Minecraft.getMinecraft();
    public static KeybindSetting error;
    public static String linkSave = mc.isRunningOnMac ? System.getProperty("user.home") + "/Library/Application Support/minecraft" : System.getenv("APPDATA") + "\\MewaxClient\\config";

    public static boolean createAllFolderSave() {
        Consumer<File> check = (File f) -> {
            if (!f.exists()) {
                f.mkdirs();
            }
        };
        check.accept(new File(linkSave));
        check.accept(new File(linkSave + "\\settings"));
        return true;
    }

//    public static String getBind(String mod) {
//        MewaxClient.getInstance().getModuleManager().getModules().values().forEach(m -> {
//            if (m.getName().equals(mod)) {
//                try {
//                    String s = Keyboard.getKeyName((m.getKey() == -1 ? 0 : m.getKey()));
//                    char ch[] = s.toCharArray();
//                    return s.toLowerCase().replaceFirst(".", String.valueOf(ch[0]));
//                } catch (Exception e) {
//                    switch (m.getKey()) {
//                        case -100:
//                            return "RClick";
//
//                        case -99:
//                            return "LClick";
//
//                        case -98:
//                            return "MClick";
//
//                        case -1:
//                            m.setBind(error);
//                            return "Failed to get chars";
//                    }
//
//                    return "Failed to get chars";
//                }
//            }
//        });
//
//        return "None";
//    }

    public static void addChat(String s) {
        mc.ingameGUI.getChatGUI().printChatMessage(new ChatComponentText(s));
    }

    public static synchronized void faceEntity(EntityLivingBase entity) {
        final float[] rotations = getRotationsNeeded(entity);

        if (rotations != null) {
            Minecraft.getMinecraft().thePlayer.rotationYaw = (float)(rotations[0] + Math.random() + 0.3);
            Minecraft.getMinecraft().thePlayer.rotationPitch = (float)(rotations[1] + Math.random() + 0.3);
        }
    }

    public static float[] getRotationsNeeded(Entity entity) {
        if (entity == null) {
            return null;
        }

        final double diffX = entity.posX - Minecraft.getMinecraft().thePlayer.posX;
        final double diffZ = entity.posZ - Minecraft.getMinecraft().thePlayer.posZ;
        double diffY;

        if (entity instanceof EntityLivingBase) {
            final EntityLivingBase entityLivingBase = (EntityLivingBase) entity;
            diffY = entityLivingBase.posY + entityLivingBase.getEyeHeight() - (Minecraft.getMinecraft().thePlayer.posY + Minecraft.getMinecraft().thePlayer.getEyeHeight());
        } else {
            diffY = (entity.boundingBox.minY + entity.boundingBox.maxY) / 2.0D - (Minecraft.getMinecraft().thePlayer.posY + Minecraft.getMinecraft().thePlayer.getEyeHeight());
        }

        final double dist = MathHelper.sqrt_double(diffX * diffX + diffZ * diffZ);
        final float yaw = (float)(Math.atan2(diffZ, diffX) * 180.0D / Math.PI) - 90.0F;
        final float pitch = (float) - (Math.atan2(diffY, dist) * 180.0D / Math.PI);
        return new float[] { Minecraft.getMinecraft().thePlayer.rotationYaw + MathHelper.wrapAngleTo180_float(yaw - Minecraft.getMinecraft().thePlayer.rotationYaw), Minecraft.getMinecraft().thePlayer.rotationPitch + MathHelper.wrapAngleTo180_float(pitch - Minecraft.getMinecraft().thePlayer.rotationPitch) };
    }

    public static Boolean isEntityInFov(Entity entity, double fov) {
        double x = entity.posX - mc.thePlayer.posX;
        double z = entity.posZ - mc.thePlayer.posZ;
        double h = mc.thePlayer.posY + mc.thePlayer.getEyeHeight() - (entity.posY + entity.getEyeHeight());
        double h2 = Math.sqrt(x * x + z * z);
        float yaw = (float)(Math.atan2(z, x) * 180.0D / Math.PI);
        float pitch = (float)(Math.atan2(h, h2) * 180.0D / Math.PI);
        double xDist = getDistanceBetweenAngles(yaw, mc.thePlayer.rotationYaw % 360);
        double yDist = getDistanceBetweenAngles(pitch, mc.thePlayer.rotationPitch % 360);
        double angleDistance = Math.sqrt(xDist * xDist + yDist * yDist);

        if (angleDistance > fov) {
            return false;
        } else {
            return true;
        }
    }

    private static double getDistanceBetweenAngles(float angle, float angle2) {
        float angle3 = Math.abs(angle - angle2)  % 360.0F;

        if (angle3 > 180.0F) {
            angle3 = 360.0F - angle3;
        }

        return angle3;
    }

    public static void saveFile(String fileName, String content) {
        if (verif != null) {
            return;
        }

        Utils.createAllFolderSave();
        File file = new File(Utils.linkSave + fileName + ".mewax");

        try {
            file.createNewFile();

            try (FileWriter writer = new FileWriter(file)) {
                writer.write(content);
                writer.flush();
            }
        } catch (IOException ex) {}
    }

//    public static void saveBind(String...fi) {
//        if (verif != null) {
//            return;
//        }
//
//        String s = "";
//
//        for (Module m : MewaxClient.modules) {
//            s += m.getName() + " " + (m.getKey() == 0 ? -1 : m.getKey()) + "§";
//        }
//
//        Utils.saveFile("bind", s);
//    }
}
