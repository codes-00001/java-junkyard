package name.minecraft_plus_plus.client;

import name.minecraft_plus_plus.client.model.ModEntityModelLayers;
import name.minecraft_plus_plus.client.renderer.entity.TestCreeperRenderer;
import name.minecraft_plus_plus.entity.ModEntityTypes;
import name.minecraft_plus_plus.particle.ModParticleTypes;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.particle.v1.ParticleProviderRegistry;
import net.minecraft.client.particle.EndRodParticle;
import net.minecraft.client.renderer.entity.EntityRenderers;

public class MinecraftPlusPlusClient implements ClientModInitializer {
	@Override
	public void onInitializeClient()
	{
		// This entrypoint is suitable for setting up client-specific logic, such as rendering.
		ParticleProviderRegistry.getInstance().register(ModParticleTypes.YELLOW_BLOOMSHROOM_PARTICLE, EndRodParticle.Provider::new);

		ModEntityModelLayers.registerModelLayers();

		EntityRenderers.register(ModEntityTypes.TEST_CREEPER, TestCreeperRenderer::new);
	}
}