package name.minecraft_plus_plus.entity;

import name.minecraft_plus_plus.MinecraftPlusPlus;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;

public class ModEntityTypeIds
{
    public static final ResourceKey<EntityType<?>> TEST_CREEPER = create("test_creeper");

    private static ResourceKey<EntityType<?>> create(final String name)
    {
        return ResourceKey.create(Registries.ENTITY_TYPE, MinecraftPlusPlus.id(name));
    }
}
