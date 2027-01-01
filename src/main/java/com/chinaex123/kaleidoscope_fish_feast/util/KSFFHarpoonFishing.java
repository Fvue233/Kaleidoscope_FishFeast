package com.chinaex123.kaleidoscope_fish_feast.util;

import com.chinaex123.kaleidoscope_fish_feast.item.HarpoonKind;
import com.li64.tide.Tide;
import com.li64.tide.compat.seasons.SeasonsCompat;
import com.li64.tide.data.fishing.CatchResult;
import com.li64.tide.data.fishing.FishingContext;
import com.li64.tide.util.TideUtils;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.phys.Vec3;

public final class KSFFHarpoonFishing {

    public static CatchResult rollFish(ServerLevel level, HarpoonKind kind, Vec3 pos, BlockPos blockPos,
                                       ItemStack tool, int luck) {
        if (Tide.FISHING_MANAGER == null) {
            return CatchResult.empty();
        }
        Holder<Biome> biome = level.getBiome(blockPos);
        Holder<Biome> nearestBiome = TideUtils.findClosestNonWaterBiome(level, blockPos, 12, 2).orElse(biome);
        float temperature = Mth.clamp(TideUtils.getTemperatureAt(blockPos, level), -1.0F, 1.0F);
        FishingContext context = new FishingContext(
                level,
                null,
                tool,
                level.getRandom(),
                pos,
                blockPos,
                luck,
                kind.mediumId(),
                biome,
                nearestBiome,
                level.dimension(),
                temperature,
                level.getMoonPhase(),
                SeasonsCompat.getSeason(level)
        );
        return Tide.FISHING_MANAGER.getFishSelector().getResult(context);
    }
}
