package name.minecraft_plus_plus.block;

import name.minecraft_plus_plus.MinecraftPlusPlus;
import net.minecraft.references.BlockItemId;
import net.minecraft.resources.Identifier;

public class ModBlockItemIds
{
    public static final BlockItemId SPRUCE_TRUNK = create("spruce_trunk");
    public static final BlockItemId WOODED_SPRUCE_TRUNK = create("wooded_spruce_trunk");

    public static final BlockItemId SPRUCE_BRANCH = create("spruce_branch");
    public static final BlockItemId WOODED_SPRUCE_BRANCH = create("wooded_spruce_branch");

    public static final BlockItemId SLATE = create("slate");
    public static final BlockItemId SHALE = create("shale");

    public static final BlockItemId SILT = create("silt");
    public static final BlockItemId BROWN_MUD = create("brown_mud");

    public static final BlockItemId CREEPER_MOSS_BLOCK = create("creeper_moss_block");
    public static final BlockItemId CREEPER_MOSS_STAIRS = create("creeper_moss_stairs");
    public static final BlockItemId CREEPER_MOSS_SLAB = create("creeper_moss_slab");

    public static final BlockItemId TEST_BLOCK = create("test_block");

    public static final BlockItemId TEST_PEBBLE = create("test_pebble");
    public static final BlockItemId YELLOW_BLOOMSHROOM = create("yellow_bloomshroom");



    private static BlockItemId create(String name)
    {
        Identifier id = Identifier.fromNamespaceAndPath(MinecraftPlusPlus.MOD_ID, name);

        return BlockItemId.create(id, id);
    }
}
