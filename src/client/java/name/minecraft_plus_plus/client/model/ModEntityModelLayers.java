package name.minecraft_plus_plus.client.model;

import name.minecraft_plus_plus.MinecraftPlusPlus;
import name.minecraft_plus_plus.client.model.monster.TestCreeperModel;
import net.fabricmc.fabric.api.client.rendering.v1.ModelLayerRegistry;
import net.minecraft.client.model.geom.ModelLayerLocation;

public class ModEntityModelLayers
{
    public static final ModelLayerLocation TEST_CREEPER = createMain("test_creeper");

    private static ModelLayerLocation createMain(String name)
    {
        return new ModelLayerLocation(MinecraftPlusPlus.id(name), "main");
    }

    public static void registerModelLayers()
    {
        ModelLayerRegistry.registerModelLayer(ModEntityModelLayers.TEST_CREEPER, TestCreeperModel::getTexturedModelData);
    }
}
