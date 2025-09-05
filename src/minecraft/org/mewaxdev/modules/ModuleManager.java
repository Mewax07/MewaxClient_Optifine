package org.mewaxdev.modules;

import lombok.Getter;
import org.reflections.Reflections;

import java.util.HashMap;
import java.util.Set;

@Getter
public final class ModuleManager {
    private final HashMap<Class<? extends Module>, Module> modules;

    public ModuleManager() {
        this.modules = new HashMap<>();
        register();
    }

    public Module getModule(Class<? extends Module> mod) {
        return modules.get(mod);
    }

    public Module getModule(String name) {
        for (Module mod : modules.values()) {
            if (mod.getName().equalsIgnoreCase(name)) {
                return mod;
            }
        }
        return null;
    }

    public Module[] getModules(Category category) {
        return getModules().values().stream().filter(module -> module.getCategories() == category).toArray(Module[]::new);
    }

    public void register() {
        final Reflections reflections = new Reflections("org.mewaxdev.modules.impl");

        final Set<Class<? extends Module>> classes = reflections.getSubTypesOf(Module.class);

        for (Class<? extends Module> aClass : classes) {
            try {
                final Module feet = aClass.newInstance();
                modules.put(aClass, feet);
            } catch (InstantiationException | IllegalAccessException ignored) {
            }
        }
    }

    public void unregister(Module... module) {
        for (Module mod : module) {
            modules.remove(mod.getClass());
        }
    }
}
