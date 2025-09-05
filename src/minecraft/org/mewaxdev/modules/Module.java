package org.mewaxdev.modules;

import lombok.Getter;
import lombok.Setter;
import net.minecraft.client.Minecraft;
import org.mewaxdev.MewaxClient;
import org.mewaxdev.event.Event;
import org.mewaxdev.settings.KeybindSetting;
import org.mewaxdev.settings.Setting;
import org.mewaxdev.utils.Utils;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

@Setter
@Getter
public class Module {
    private String name;
    private KeybindSetting bind = new KeybindSetting(0);
    private boolean isToggled;
    private Category categories;

    public Minecraft mc = Minecraft.getMinecraft();

    public List<Setting> settings = new ArrayList<Setting>();
    public MewaxClient client = MewaxClient.getInstance();

    public Module(String name, int bindCode, Category c) {
        this.name = name;
        bind.keyCode = bindCode;
        this.categories = c;
        this.addSettings(bind);
    }

    public void addSettings(Setting... settings) {
        this.settings.addAll(Arrays.asList(settings));
        this.settings.sort(Comparator.comparingInt(s -> s == bind ? 1 : 0));
    }

    public int getKey() {
        return bind.keyCode;
    }

//    public boolean hasBind() {
//        if (Utils.getBind(this.name).equalsIgnoreCase("None")) {
//            return false;
//        }
//
//        return true;
//    }

    public void toggleModule() {
        isToggled = !isToggled;

        if (isToggled) {
            onEnabled();
        } else {
            onDisabled();
        }
    }

    public void onToggle() {}

    public void onEnabled() {}

    public void onDisabled() {}

    public void onUpdate() {}

    public void onEvent(Event e) {}

    public void onRender() {}

    public void onClick() {}

    public void onRightClick() {}

    public boolean sendChat(String s) {
        return false;
    }
}
