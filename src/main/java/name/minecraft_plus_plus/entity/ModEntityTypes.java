package name.minecraft_plus_plus.entity;

import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;

public class ModEntityTypes
{
    public static final EntityType<TestCreeper> TEST_CREEPER = register(ModEntityTypeIds.TEST_CREEPER, EntityType.Builder.<TestCreeper>of(TestCreeper::new, MobCategory.MONSTER).sized(0.6F, 1.7F).clientTrackingRange(8).notInPeaceful());

    private static <T extends Entity> EntityType<T> register(final ResourceKey<EntityType<?>> id, final EntityType.Builder<T> builder)
    {
        return Registry.register(BuiltInRegistries.ENTITY_TYPE, id, builder.build(id));
    }

    public static void registerModEntityTypes()
    {

    }

    public static void registerAttributes()
    {
        FabricDefaultAttributeRegistry.register(TEST_CREEPER, TestCreeper.createTestCreeperAttributes());
    }
}