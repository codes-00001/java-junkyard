package name.minecraft_plus_plus.mixin;

import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;

@Mixin(Player.class)
public class PlayerMixin
{
    @ModifyConstant(method = "getDestroySpeed", constant = @Constant(floatValue = 5.0F))
    private static float changeDestroySpeedWhileAirborne(float value)
    {
        return value / 5.0F;
    }
}