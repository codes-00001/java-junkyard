package name.minecraft_plus_plus.client.renderer.rendertype;

import name.minecraft_plus_plus.client.renderer.ModRenderPipelines;
import net.minecraft.client.renderer.rendertype.RenderSetup;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Util;

import java.util.function.BiFunction;

public class ModRenderTypes
{
    public static RenderType entityTranslucentEmissiveUnshaded(final Identifier texture, final boolean affectsOutline)
    {
        return ENTITY_TRANSLUCENT_EMISSIVE_UNSHADED.apply(texture, affectsOutline);
    }

    private static final BiFunction<Identifier, Boolean, RenderType> ENTITY_TRANSLUCENT_EMISSIVE_UNSHADED = Util.memoize(
            (texture, affectsOutline) -> {
                RenderSetup state = RenderSetup.builder(ModRenderPipelines.ENTITY_TRANSLUCENT_EMISSIVE_SHADELESS)
                        .withTexture("Sampler0", texture)
                        .useOverlay()
                        .affectsCrumbling()
                        .sortOnUpload()
                        .setOutline(affectsOutline ? RenderSetup.OutlineProperty.AFFECTS_OUTLINE : RenderSetup.OutlineProperty.NONE)
                        .createRenderSetup();
                return RenderType.create("entity_translucent_emissive_unshaded", state);
            }
    );
}
