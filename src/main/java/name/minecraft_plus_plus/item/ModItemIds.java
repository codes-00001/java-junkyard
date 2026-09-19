package name.minecraft_plus_plus.item;

import name.minecraft_plus_plus.MinecraftPlusPlus;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;

public class ModItemIds
{
    public static final ResourceKey<Item> TEST_CREEPER_SPAWN_EGG = create("test_creeper_spawn_egg");

    public static ResourceKey<Item> create(String name)
    {
        return ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(MinecraftPlusPlus.MOD_ID, name));
    }
}