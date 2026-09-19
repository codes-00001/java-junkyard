package name.minecraft_plus_plus.client.renderer;

import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.ColorTargetState;
import com.mojang.blaze3d.pipeline.DepthStencilState;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.platform.CompareOp;
import net.minecraft.client.renderer.BindGroupLayouts;

import static net.minecraft.client.renderer.RenderPipelines.*;

public class ModRenderPipelines
{
    public static final RenderPipeline ENTITY_TRANSLUCENT_EMISSIVE_SHADELESS =
            register(RenderPipeline.builder(ENTITY_EMISSIVE_SNIPPET)
                    .withLocation("pipeline/entity_translucent_emissive_unshaded")
                    .withShaderDefine("ALPHA_CUTOUT", 0.1F)
                    .withShaderDefine("NO_CARDINAL_LIGHTING")
                    .withBindGroupLayout(BindGroupLayouts.SAMPLER1)
                    .withColorTargetState(new ColorTargetState(BlendFunction.TRANSLUCENT))
                    .withCull(false)
                    .withDepthStencilState(new DepthStencilState(CompareOp.GREATER_THAN_OR_EQUAL, false))
                    .build()
            );
}