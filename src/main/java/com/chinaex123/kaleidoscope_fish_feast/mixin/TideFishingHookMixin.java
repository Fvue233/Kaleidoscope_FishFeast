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
import com.chinaex123.kaleidoscope_fish_feast.init.KSFFItems;
import com.chinaex123.kaleidoscope_fish_feast.util.KSFFTideFishingConstants;
import com.li64.tide.registries.entities.misc.fishing.TideFishingHook;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.storage.loot.LootParams;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.List;

@Mixin(TideFishingHook.class)
public abstract class TideFishingHookMixin {

    @Shadow(remap = false)
    private int timeUntilLured;
    @Shadow(remap = false)
    private int timeUntilHooked;
    @Shadow(remap = false)
    private int nibble;
    @Shadow(remap = false)
    protected List<ItemStack> hookedItems;

    @Shadow(remap = false)
    public abstract Player getPlayerOwner();

    @Shadow(remap = false)
    public abstract TideFishingHook.CatchType getCatchType();

    @Unique
    private boolean KSFF$pendingLureTimer;

    @Unique
    private boolean KSFF$bountifulDoubleCatchPending;

    @Unique
    private boolean KSFF$tandemHookExtraPending;

    /** 鱼来运转：钓鱼幸运值 +2。 */
    @Inject(remap = false, method = "getLuck", at = @At("RETURN"), cancellable = true)
    private void KSFF$luckyCatchLuck(CallbackInfoReturnable<Integer> cir) {
        Player owner = this.getPlayerOwner();
        if (owner != null && owner.hasEffect(KSFFEffect.LUCKY_CATCH.get())) {
            cir.setReturnValue(cir.getReturnValue() + LuckyCatchEffect.LUCK_BONUS);
        }
    }

    /** 标记本次调用进入重新计算咬钩等待时间的分支。 */
    @Inject(remap = false, method = "catchingFish", at = @At("HEAD"))
    private void KSFF$markLureTimerBranch(BlockPos pos, CallbackInfo ci) {
        this.KSFF$pendingLureTimer = this.timeUntilLured <= 0 && this.timeUntilHooked <= 0 && this.nibble <= 0;
    }

    /** 鱼来运转：咬钩等待时间缩短 10%。 */
    @Inject(remap = false, method = "catchingFish", at = @At("TAIL"))
    private void KSFF$luckyCatchBiteSpeed(BlockPos pos, CallbackInfo ci) {
        if (!this.KSFF$pendingLureTimer) {
            return;
        }
        this.KSFF$pendingLureTimer = false;
        Player owner = this.getPlayerOwner();
        if (owner != null && owner.hasEffect(KSFFEffect.LUCKY_CATCH.get())) {
            this.timeUntilLured = Math.max(1, (int) (this.timeUntilLured * LuckyCatchEffect.BITE_TIME_MULTIPLIER));
        }
    }

    /** 自动钩：鱼咬钩后自动执行一次收竿。 */
    @Inject(remap = false, method = "catchingFish", at = @At("TAIL"))
    private void KSFF$autoHookReel(BlockPos pos, CallbackInfo ci) {
        if (this.nibble <= 0) {
            return;
        }
        TideFishingHook hook = (TideFishingHook) (Object) this;
        if (hook.isRemoved() || hook.getPlayerOwner() == null || hook.getRodItem() == null) {
            return;
        }
        if (hook.getHook().is(KSFFItems.AUTO_HOOK.get())) {
            hook.retrieve(false);
        }
    }

    /** 记录本次收竿是否需要额外复制渔获（丰饶潮汐翻倍 / 双联钩 50% 额外一条鱼）。 */
    @Inject(remap = false,
            method = "retrieve(Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/world/entity/player/Player;)I",
            at = @At("HEAD")
    )
    private void KSFF$markBountifulDoubleCatch(ItemStack rod, ServerLevel level, Player player, CallbackInfoReturnable<Integer> cir) {
        this.KSFF$bountifulDoubleCatchPending = false;
        this.KSFF$tandemHookExtraPending = false;
        if (player == null || level == null || level.isClientSide() || this.hookedItems == null || this.hookedItems.isEmpty()) {
            return;
        }
        TideFishingHook.CatchType type = this.getCatchType();
        boolean success = this.nibble > 0 && player.fishing != null;
        this.KSFF$bountifulDoubleCatchPending = success
                && player.hasEffect(KSFFEffect.BOUNTIFUL_TIDE.get())
                && (type == TideFishingHook.CatchType.FISH || type == TideFishingHook.CatchType.ITEM);
        if (success && type == TideFishingHook.CatchType.FISH) {
            TideFishingHook hook = (TideFishingHook) (Object) this;
            if (hook.getHook().is(KSFFItems.TANDEM_HOOK.get())
                    && level.random.nextFloat() < KSFFTideFishingConstants.TANDEM_HOOK_EXTRA_CHANCE) {
                this.KSFF$tandemHookExtraPending = true;
            }
        }
    }

    /** 丰饶潮汐/双联钩：收竿成功后额外生成渔获实体，不重复计算经验、统计和鱼饵消耗。 */
    @Inject(remap = false,
            method = "retrieve(Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/world/entity/player/Player;)I",
            at = @At("RETURN")
    )
    private void KSFF$bountifulTideExtraCatch(ItemStack rod, ServerLevel level, Player player, CallbackInfoReturnable<Integer> cir) {
        boolean bountiful = this.KSFF$bountifulDoubleCatchPending;
        boolean tandem = this.KSFF$tandemHookExtraPending;
        this.KSFF$bountifulDoubleCatchPending = false;
        this.KSFF$tandemHookExtraPending = false;
        if ((!bountiful && !tandem)
                || player == null || level == null || cir.getReturnValue() <= 0
                || this.hookedItems == null || this.hookedItems.isEmpty()) {
            return;
        }
        TideFishingHook hook = (TideFishingHook) (Object) this;
        if (bountiful) {
            for (ItemStack stack : this.hookedItems) {
                if (stack.isEmpty()) {
                    continue;
                }
                for (int i = 1; i < BountifulTideEffect.CATCH_MULTIPLIER; i++) {
                    KSFF$spawnExtraCatch(level, hook, player, stack);
                }
            }
        }
        if (tandem) {
            // 双联钩只额外复制一条鱼，不放大其他附加渔获
            for (ItemStack stack : this.hookedItems) {
                if (!stack.isEmpty()) {
                    KSFF$spawnExtraCatch(level, hook, player, stack);
                    break;
                }
            }
        }
    }

    @Unique
    private static void KSFF$spawnExtraCatch(ServerLevel level, TideFishingHook hook, Player player, ItemStack stack) {
        double dx = player.getX() - hook.getX();
        double dy = player.getY() - hook.getY();
        double dz = player.getZ() - hook.getZ();
        ItemEntity extra = new ItemEntity(level, hook.getX(), hook.getY(), hook.getZ(), stack.copy()) {
            @Override
            public boolean displayFireAnimation() {
                return false;
            }

            @Override
            public void lavaHurt() {
            }
        };
        extra.setDeltaMovement(dx * 0.1, dy * 0.11 + Math.sqrt(Math.sqrt(dx * dx + dy * dy + dz * dz)) * 0.08, dz * 0.1);
        level.addFreshEntity(extra);
    }

    /** 鱼来运转：板条箱战利品开箱时的幸运值同样 +2。 */
    @Redirect(remap = false,
            method = "retrieve(Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/world/entity/player/Player;)I",
            at = @At(value = "INVOKE", remap = true, target = "Lnet/minecraft/world/level/storage/loot/LootParams$Builder;withLuck(F)Lnet/minecraft/world/level/storage/loot/LootParams$Builder;")
    )
    private LootParams.Builder KSFF$luckyCatchCrateLuck(LootParams.Builder builder, float luck) {
        Player owner = this.getPlayerOwner();
        if (owner != null && owner.hasEffect(KSFFEffect.LUCKY_CATCH.get())) {
            luck += LuckyCatchEffect.LUCK_BONUS;
        }
        return builder.withLuck(luck);
    }
}
