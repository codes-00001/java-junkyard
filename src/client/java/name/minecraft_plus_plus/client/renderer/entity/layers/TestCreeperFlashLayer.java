package name.minecraft_plus_plus.client.renderer.entity.layers;

import com.mojang.blaze3d.vertex.PoseStack;
import name.minecraft_plus_plus.MinecraftPlusPlus;
import name.minecraft_plus_plus.client.model.ModEntityModelLayers;
import name.minecraft_plus_plus.client.model.monster.TestCreeperModel;
import name.minecraft_plus_plus.client.renderer.entity.state.TestCreeperRenderState;
import name.minecraft_plus_plus.client.renderer.rendertype.ModRenderTypes;
import net.minecraft.client.model.geom.EntityModelSet;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.Identifier;
import net.minecraft.util.ARGB;

public class TestCreeperFlashLayer extends RenderLayer<TestCreeperRenderState, TestCreeperModel>
{
    private static final Identifier LAYER_LOCATION = Identifier.fromNamespaceAndPath(MinecraftPlusPlus.MOD_ID, "textures/entity/test_creeper/test_creeper_flash_layer.png");
    private final TestCreeperModel model;

    public TestCreeperFlashLayer(RenderLayerParent<TestCreeperRenderState, TestCreeperModel> renderer, EntityModelSet modelSet)
    {
        super(renderer);
        this.model = new TestCreeperModel(modelSet.bakeLayer(ModEntityModelLayers.TEST_CREEPER));
    }

    @Override
    public void submit(PoseStack poseStack,
                       SubmitNodeCollector submitNodeCollector,
                       int lightCoords,
                       TestCreeperRenderState state,
                       float yRot,
                       float xRot)
    {
        if (state.swelling <= 0 || !state.isAlive)
        {
            return;
        }

        float cycle = state.swelling * 3.0F;
        float progress = cycle % 1.0F;

        float alpha;

        if (progress < 0.5F)
        {
            alpha = progress * 2.0F;
        }
        else
        {
            alpha = 2.0F - progress * 2.0F;
        }

        if (alpha <= 0.0F)
        {
            return;
        }

        int color = ARGB.white(alpha);

        RenderType renderType = ModRenderTypes.entityTranslucentEmissiveUnshaded(LAYER_LOCATION, false);

        submitNodeCollector
                .order(1)
                .submitModel(this.model, state, poseStack, renderType, lightCoords, OverlayTexture.NO_OVERLAY, color, null, state.outlineColor, null);
    }

    public boolean isFlashing(TestCreeperRenderState state)
    {
        return state.isFlashing;
    }
}