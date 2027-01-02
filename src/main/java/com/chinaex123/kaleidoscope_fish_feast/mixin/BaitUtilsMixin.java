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

import com.chinaex123.kaleidoscope_fish_feast.init.KSFFItems;
import com.chinaex123.kaleidoscope_fish_feast.util.KSFFTideFishingConstants;
import com.li64.tide.data.rods.BaitData;
import com.li64.tide.util.BaitUtils;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.Optional;

@Mixin(value = BaitUtils.class, remap = false)
public class BaitUtilsMixin {

    @Unique
    private static final String KSFF$CATERPILLAR_BAIT_ID = "kaleidoscope_fish_feast:caterpillar_bait";

    @Unique
    private static boolean KSFF$isCaterpillarBait(ItemStack stack) {
        return stack != null && !stack.isEmpty() && stack.is(KSFFItems.CATERPILLAR_BAIT.get());
    }

    @Inject(method = "isBait", at = @At("HEAD"), cancellable = true)
    private static void KSFF$isBait(ItemStack stack, CallbackInfoReturnable<Boolean> cir) {
        if (KSFF$isCaterpillarBait(stack)) {
            cir.setReturnValue(true);
        }
    }

    @Inject(method = "getBaitData", at = @At("HEAD"), cancellable = true)
    private static void KSFF$getBaitData(ItemStack stack, CallbackInfoReturnable<Optional<BaitData>> cir) {
        if (KSFF$isCaterpillarBait(stack)) {
            cir.setReturnValue(Optional.of(new BaitData(
                    KSFF$CATERPILLAR_BAIT_ID, 0, KSFFTideFishingConstants.CATERPILLAR_BAIT_LUCK_BONUS)));
        }
    }
}
