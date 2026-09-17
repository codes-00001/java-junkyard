package name.minecraft_plus_plus.client;

import name.minecraft_plus_plus.particle.ModParticleTypes;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.particle.v1.ParticleProviderRegistry;
import net.minecraft.client.particle.EndRodParticle;

public class MinecraftPlusPlusClient implements ClientModInitializer {
	@Override
	public void onInitializeClient()
	{
		// This entrypoint is suitable for setting up client-specific logic, such as rendering.
		ParticleProviderRegistry.getInstance().register(ModParticleTypes.YELLOW_BLOOMSHROOM_PARTICLE, EndRodParticle.Provider::new);
	}
}