package name.minecraft_plus_plus.block;

import name.minecraft_plus_plus.MinecraftPlusPlus;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.block.Block;

public class ModBlockIds
{
    private static ResourceKey<Block> create(String name)
    {
        Identifier id = Identifier.fromNamespaceAndPath(MinecraftPlusPlus.MOD_ID, name);

        return ResourceKey.create(Registries.BLOCK, id);
    }
}
