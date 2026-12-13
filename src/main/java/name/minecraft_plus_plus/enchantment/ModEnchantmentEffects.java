package name.minecraft_plus_plus.enchantment;

import com.mojang.serialization.MapCodec;
import name.minecraft_plus_plus.MinecraftPlusPlus;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.enchantment.effects.EnchantmentEntityEffect;

public class ModEnchantmentEffects
{


    private static <T extends EnchantmentEntityEffect> MapCodec<T> register(String id, MapCodec<T> codec)
    {
        return Registry.register(BuiltInRegistries.ENCHANTMENT_ENTITY_EFFECT_TYPE, MinecraftPlusPlus.id(id), codec);
    }

    public static void intialize()
    {

    }
}
