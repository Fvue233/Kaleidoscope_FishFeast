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
import com.chinaex123.kaleidoscope_fish_feast.init.KSFFEffect;
import com.li64.tide.data.fishing.FishingContext;
import com.li64.tide.data.fishing.selector.CrateSelector;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = CrateSelector.class, remap = false)
public abstract class TideCrateSelectorMixin {

    @Inject(method = "weight(Lcom/li64/tide/data/fishing/FishingContext;)D", at = @At("RETURN"), cancellable = true)
    private void KSFF$bountifulTideCrateChance(FishingContext context, CallbackInfoReturnable<Double> cir) {
        if (context == null || context.hook() == null) {
            return;
        }
        Player owner = context.hook().getPlayerOwner();
        if (owner != null && owner.hasEffect(KSFFEffect.BOUNTIFUL_TIDE.get())) {
            cir.setReturnValue(cir.getReturnValue() * BountifulTideEffect.CRATE_WEIGHT_MULTIPLIER);
        }
    }
}
