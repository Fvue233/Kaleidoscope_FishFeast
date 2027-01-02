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

import com.chinaex123.kaleidoscope_fish_feast.effect.LuckyCatchEffect;
import com.chinaex123.kaleidoscope_fish_feast.init.KSFFEffect;
import com.li64.tide.data.fishing.FishData;
import com.li64.tide.data.fishing.FishingContext;
import com.li64.tide.data.journal.FishRarity;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = FishData.class, remap = false)
public abstract class TideFishDataMixin {

    @Inject(method = "weight(Lcom/li64/tide/data/fishing/FishingContext;)D", at = @At("RETURN"), cancellable = true)
    private void KSFF$luckyCatchRareFish(FishingContext context, CallbackInfoReturnable<Double> cir) {
        FishData self = (FishData) (Object) this;
        if (self.profile().rarity().ordinal() < FishRarity.RARE.ordinal()) {
            return;
        }
        if (context == null || context.hook() == null) {
            return;
        }
        Player owner = context.hook().getPlayerOwner();
        if (owner != null && owner.hasEffect(KSFFEffect.LUCKY_CATCH.get())) {
            cir.setReturnValue(cir.getReturnValue() * LuckyCatchEffect.RARE_FISH_WEIGHT_MULTIPLIER);
        }
    }
}
