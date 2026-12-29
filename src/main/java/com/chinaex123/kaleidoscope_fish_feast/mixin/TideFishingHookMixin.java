/*
 * SPDX-License-Identifier: MPL-2.0
 * SPDX-FileCopyrightText: 2026 [ChinaEX123]
 *
 * This Source Code Form is subject to the terms of the Mozilla Public
 * License, v. 2.0. If a copy of the MPL was not distributed with this
 * file, You can obtain one at https://mozilla.org/MPL/2.0/.
 *
 * Based on/modified from [Tide] (Copyright [Lightning64])
 */
package com.chinaex123.kaleidoscope_fish_feast.mixin;

import com.chinaex123.kaleidoscope_fish_feast.effect.BountifulTideEffect;
import com.chinaex123.kaleidoscope_fish_feast.effect.LuckyCatchEffect;
import com.chinaex123.kaleidoscope_fish_feast.init.KSFFEffect;
import com.li64.tide.registries.entities.misc.fishing.TideFishingHook;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.ArrayList;
import java.util.List;

@Mixin(TideFishingHook.class)
public abstract class TideFishingHookMixin {

    @Shadow
    private int timeUntilLured;
    @Shadow
    private int timeUntilHooked;
    @Shadow
    private int nibble;
    @Shadow
    protected List<ItemStack> hookedItems;

    @Shadow
    public abstract Player getPlayerOwner();

    @Unique
    private boolean KSFF$pendingLureTimer;

    /** 鱼来运转：钓鱼幸运值 +2。 */
    @Inject(method = "getLuck", at = @At("RETURN"), cancellable = true)
    private void KSFF$luckyCatchLuck(CallbackInfoReturnable<Integer> cir) {
        Player owner = this.getPlayerOwner();
        if (owner != null && owner.hasEffect(KSFFEffect.LUCKY_CATCH)) {
            cir.setReturnValue(cir.getReturnValue() + LuckyCatchEffect.LUCK_BONUS);
        }
    }

    /** 标记本次调用进入重新计算咬钩等待时间的分支。 */
    @Inject(method = "catchingFish", at = @At("HEAD"))
    private void KSFF$markLureTimerBranch(BlockPos pos, CallbackInfo ci) {
        this.KSFF$pendingLureTimer = this.timeUntilLured <= 0 && this.timeUntilHooked <= 0 && this.nibble <= 0;
    }

    /** 鱼来运转：咬钩等待时间缩短 10%。 */
    @Inject(method = "catchingFish", at = @At("TAIL"))
    private void KSFF$luckyCatchBiteSpeed(BlockPos pos, CallbackInfo ci) {
        if (!this.KSFF$pendingLureTimer) {
            return;
        }
        this.KSFF$pendingLureTimer = false;
        Player owner = this.getPlayerOwner();
        if (owner != null && owner.hasEffect(KSFFEffect.LUCKY_CATCH)) {
            this.timeUntilLured = Math.max(1, (int) (this.timeUntilLured * LuckyCatchEffect.BITE_TIME_MULTIPLIER));
        }
    }

    /** 丰饶潮汐：收竿时每份渔获复制一份，使渔获数量翻倍。 */
    @Inject(
            method = "retrieve(Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/world/entity/player/Player;)I",
            at = @At("HEAD")
    )
    private void KSFF$bountifulTideDoubleCatch(ItemStack rod, ServerLevel level, Player player, CallbackInfoReturnable<Integer> cir) {
        if (player == null || level == null || level.isClientSide() || this.hookedItems == null || this.hookedItems.isEmpty()) {
            return;
        }
        if (!player.hasEffect(KSFFEffect.BOUNTIFUL_TIDE)) {
            return;
        }
        List<ItemStack> doubled = new ArrayList<>(this.hookedItems.size() * BountifulTideEffect.CATCH_MULTIPLIER);
        for (ItemStack stack : this.hookedItems) {
            if (stack.isEmpty()) {
                continue;
            }
            for (int i = 0; i < BountifulTideEffect.CATCH_MULTIPLIER; i++) {
                doubled.add(stack.copy());
            }
        }
        this.hookedItems = doubled;
    }
}
