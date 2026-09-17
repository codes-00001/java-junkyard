package name.minecraft_plus_plus.particle;

import name.minecraft_plus_plus.MinecraftPlusPlus;
import net.fabricmc.fabric.api.particle.v1.FabricParticleTypes;
import net.minecraft.core.Registry;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;

public class ModParticleTypes
{
    public static final SimpleParticleType YELLOW_BLOOMSHROOM_PARTICLE = register("yellow_bloomshroom_particle", FabricParticleTypes.simple());

    private static SimpleParticleType register(String name, SimpleParticleType particleType)
    {
        return  Registry.register(
                BuiltInRegistries.PARTICLE_TYPE,
                Identifier.fromNamespaceAndPath(MinecraftPlusPlus.MOD_ID, name),
                particleType);
    }
}