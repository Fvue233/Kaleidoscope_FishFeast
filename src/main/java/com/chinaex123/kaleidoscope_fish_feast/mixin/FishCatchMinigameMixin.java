package com.chinaex123.kaleidoscope_fish_feast.mixin;

import com.chinaex123.kaleidoscope_fish_feast.init.KSFFItems;
import com.chinaex123.kaleidoscope_fish_feast.util.KSFFTideFishingConstants;
import com.li64.tide.data.minigame.FishCatchMinigame;
import com.li64.tide.loaders.NetworkPlatform;
import com.li64.tide.network.messages.MinigameClientMsg;
import com.li64.tide.registries.entities.misc.fishing.TideFishingHook;

import net.minecraft.server.level.ServerPlayer;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(value = FishCatchMinigame.class, remap = false)
public abstract class FishCatchMinigameMixin {

    @Shadow
    @Final
    private TideFishingHook hook;

    @Redirect(
            method = "<init>(Lnet/minecraft/server/level/ServerPlayer;)V",
            at = @At(
                    value = "INVOKE",
                    target = "Lcom/li64/tide/loaders/NetworkPlatform;sendToPlayer(Ljava/lang/Object;Lnet/minecraft/server/level/ServerPlayer;)V"
            )
    )
    private void KSFF$barbedHookDifficulty(NetworkPlatform network, Object payload, ServerPlayer player) {
        if (payload instanceof MinigameClientMsg msg && msg.event() == 0
                && this.hook != null && this.hook.getHook().is(KSFFItems.BARBED_HOOK.get())) {
            float factor = KSFFTideFishingConstants.BARBED_HOOK_DIFFICULTY_MULTIPLIER;
            float area = net.minecraft.util.Mth.clamp((1.0F - factor) + factor * msg.area(), 0.05F, 1.0F);
            float speed = Math.max(msg.speed() * factor, 0.05F);
            network.sendToPlayer(new MinigameClientMsg(msg.event(), msg.display(), msg.behavior(), area, speed), player);
            return;
        }
        network.sendToPlayer(payload, player);
    }
}
