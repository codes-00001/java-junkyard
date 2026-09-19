package name.minecraft_plus_plus.client.renderer.entity;

import name.minecraft_plus_plus.MinecraftPlusPlus;
import name.minecraft_plus_plus.client.model.ModEntityModelLayers;
import name.minecraft_plus_plus.client.model.monster.TestCreeperModel;
import name.minecraft_plus_plus.client.renderer.entity.layers.TestCreeperFlashLayer;
import name.minecraft_plus_plus.client.renderer.entity.state.TestCreeperRenderState;
import name.minecraft_plus_plus.entity.TestCreeper;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.Identifier;

public class TestCreeperRenderer extends MobRenderer<TestCreeper, TestCreeperRenderState, TestCreeperModel>
{
    public static final Identifier TEST_CREEPER_LOCATION = Identifier.fromNamespaceAndPath(MinecraftPlusPlus.MOD_ID, "textures/entity/test_creeper/test_creeper.png");

    public TestCreeperRenderer(EntityRendererProvider.Context context)
    {
        super(context, new TestCreeperModel(context.bakeLayer(ModEntityModelLayers.TEST_CREEPER)), 0.375f);
        this.addLayer(new TestCreeperFlashLayer(this, context.getModelSet()));
    }

    @Override
    public Identifier getTextureLocation(TestCreeperRenderState state)
    {
        return TEST_CREEPER_LOCATION;
    }

    @Override
    public TestCreeperRenderState createRenderState()
    {
        return new TestCreeperRenderState();
    }

    @Override
    public void extractRenderState(TestCreeper entity, TestCreeperRenderState state, float partialTicks)
    {
        super.extractRenderState(entity, state, partialTicks);

        state.isFlashing = entity.isFlashing();
        state.isAlive = entity.isAlive();
        state.swelling = entity.getSwelling(partialTicks);
    }
}
