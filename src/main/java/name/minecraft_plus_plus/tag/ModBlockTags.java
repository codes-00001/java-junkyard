package name.minecraft_plus_plus.tag;

import name.minecraft_plus_plus.MinecraftPlusPlus;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;

public class ModBlockTags
{
    public static final TagKey<Block> TRUNK_CONNECTABLE = TagKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(MinecraftPlusPlus.MOD_ID, "trunk_connectable"));
    public static final TagKey<Block> BRANCH_CONNECTABLE = TagKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(MinecraftPlusPlus.MOD_ID, "branch_connectable"));

}