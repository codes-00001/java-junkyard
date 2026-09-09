package name.minecraft_plus_plus.block.custom;

import net.minecraft.util.StringRepresentable;

public enum Positioning implements StringRepresentable
{
    CENTER("center"),
    TOP_LEFT("top_left"),
    TOP_RIGHT("top_right"),
    BOTTOM_LEFT("bottom_left"),
    BOTTOM_RIGHT("bottom_right");

    private final String name;

    Positioning(String name)
    {
        this.name = name;
    }

    @Override
    public String getSerializedName() {
        return name;
    }
}
