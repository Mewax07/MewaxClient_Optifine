package org.mewaxdev.modules;

public enum Category {
    Combat("Combat"),
    Render("Render"),
    Player("Player"),
    Movement("Movement"),
    Misc("Misc");

    public String name;
    public static int moduleIndex;

    Category(String name) {
        this.name = name;
    }
}