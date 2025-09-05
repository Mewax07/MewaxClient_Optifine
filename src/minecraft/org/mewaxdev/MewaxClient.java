package org.mewaxdev;

import lombok.Getter;
import net.minecraft.client.Minecraft;
import net.minecraft.util.ChatComponentText;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.opengl.Display;
import org.mewaxdev.event.EventManager;
import org.mewaxdev.event.EventTarget;
import org.mewaxdev.event.impl.EventClick;
import org.mewaxdev.event.impl.EventKey;
import org.mewaxdev.event.impl.EventRender;
import org.mewaxdev.event.impl.EventUpdate;
import org.mewaxdev.gui.SplashProgress;
import org.mewaxdev.gui.dropdown.DropdownGUI;
import org.mewaxdev.modules.ModuleManager;
import org.mewaxdev.storage.FileManager;

import java.util.Objects;

@Getter
public class MewaxClient {
    public static final String CLIENT_NAME = "MewaxClient (Reborn)";
    public static final String CLIENT_VERSION = "1.0.0";
    public static final String CLIENT_AUTHOR = "Anon Service";
    public static final String PREFIX = "..";

    private static final Logger LOGGER = LogManager.getLogger();

    public boolean dbg = false;

    public static void log(Object args) {
        LOGGER.info("[MewaxClient] " + args);
    }

    public static void addChatMessage(String message) {
        message = "§1[MewaxClient]:§6 " + message;
        Minecraft.getMinecraft().thePlayer.addChatMessage(new ChatComponentText(message));
    }

    public static void addErrorChatMessage(String message) {
        message = "§4[MewaxClient: Error] " + message;
        Minecraft.getMinecraft().thePlayer.addChatMessage(new ChatComponentText(message));
    }

    private Minecraft mc = Minecraft.getMinecraft();
    private static float zoomSize = 4.0f;

    private ModuleManager moduleManager;
    private DropdownGUI gui;

    private static final MewaxClient INSTANCE = new MewaxClient();

    public static final MewaxClient getInstance() {
        return INSTANCE;
    }

    public void init() {
        FileManager.init();
        SplashProgress.setProgress(7, "Client - Start Client");
        EventManager.register(this);
        moduleManager = new ModuleManager();
        gui = new DropdownGUI();
    }

    public void start() {
        Display.setTitle(CLIENT_NAME + " " + CLIENT_VERSION);
    }

    public void mainMenu() {
        //
    }

    public void shutdown() {
        // Nothing ...
    }

    public static float getZoom() {
        return zoomSize;
    }

    public static void changeZoom(int zoom) {
        if (canNextZoom(zoom)) {
            zoomSize = zoomSize + zoom;
        }
    }

    public static boolean canNextZoom(int zoom) {
        return getZoom() + zoom >= 2.0f;
    }

    @EventTarget
    public void onKey(EventKey key) {
        moduleManager.getModules().values().forEach(m -> {
            if (m.getKey() == key.getCode()) {
                m.toggleModule();
            }
        });
    }

    @EventTarget
    public void onUpdate(EventUpdate e) {
        moduleManager.getModules().values().forEach(m -> {
            if (m.isToggled()) {
                m.onUpdate();
            }
        });
    }

    @EventTarget
    public void onRender(EventRender e) {
        moduleManager.getModules().values().forEach(m -> {
            if (m.isToggled()) {
                m.onRender();
            }
        });
    }

    @EventTarget
    public void onClick(EventClick e) {
        moduleManager.getModules().values().forEach(m -> {
            if (m.isToggled()) {
                if (Objects.equals(e.getClick(), "left")) {
                    m.onClick();
                } else if (Objects.equals(e.getClick(), "right")) {
                    m.onRightClick();
                } else {
                    // ... Nothing
                }
            }
        });
    }
}
