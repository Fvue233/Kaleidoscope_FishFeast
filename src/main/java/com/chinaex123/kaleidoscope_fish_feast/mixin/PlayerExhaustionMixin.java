package com.chinaex123.kaleidoscope_fish_feast.mixin;

import com.chinaex123.kaleidoscope_fish_feast.effect.WarmBellyEffect;
import com.chinaex123.kaleidoscope_fish_feast.init.KSFFEffect;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(Player.class)
public abstract class PlayerExhaustionMixin {

    @ModifyVariable(method = "causeFoodExhaustion", at = @At("HEAD"), argsOnly = true)
    private float KSFF$reduceWarmBellyExhaustion(float exhaustion) {
        Player player = (Player) (Object) this;
        if (player.hasEffect(KSFFEffect.WARM_BELLY.get())) {
            return exhaustion * WarmBellyEffect.EXHAUSTION_MULTIPLIER;
        }
        return exhaustion;
    }
}
