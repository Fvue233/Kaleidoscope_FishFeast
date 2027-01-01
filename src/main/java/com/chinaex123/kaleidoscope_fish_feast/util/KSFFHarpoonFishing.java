package com.chinaex123.kaleidoscope_fish_feast.util;

import com.chinaex123.kaleidoscope_fish_feast.item.HarpoonKind;
import com.li64.tide.Tide;
import com.li64.tide.compat.seasons.SeasonsCompat;
import com.li64.tide.data.TideData;
import com.li64.tide.data.fishing.CatchResult;
import com.li64.tide.data.fishing.FishingContext;
import com.li64.tide.data.fishing.FishingLootData;
import com.li64.tide.util.TideUtils;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.storage.loot.BuiltInLootTables;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.phys.Vec3;

import java.util.ArrayList;
import java.util.List;

public final class KSFFHarpoonFishing {

    public static CatchResult rollFish(ServerLevel level, HarpoonKind kind, Vec3 pos, BlockPos blockPos,
                                       ItemStack tool, int luck) {
        if (Tide.FISHING_MANAGER == null) {
            return CatchResult.empty();
        }
        FishingContext context = createContext(level, kind, pos, blockPos, tool, luck);
        return Tide.FISHING_MANAGER.getFishSelector().getResult(context);
    }

    /**
     * 未叉到鱼时，从 Tide 当前生效的捕鱼垃圾条里按权重随机挑一个战利品表并结算；
     * 若当前环境（如虚空）没有匹配的 Tide 垃圾条，则回退到原版钓鱼垃圾表。
     */
    public static List<ItemStack> rollJunk(ServerLevel level, HarpoonKind kind, Vec3 pos, BlockPos blockPos,
                                           ItemStack tool, int luck) {
        ResourceKey<LootTable> tableKey = selectJunkTable(level, kind, pos, blockPos, tool, luck);
        LootTable table = level.getServer().reloadableRegistries().getLootTable(tableKey);
        LootParams params = new LootParams.Builder(level)
                .withParameter(LootContextParams.ORIGIN, pos)
                .withParameter(LootContextParams.TOOL, tool)
                .withLuck(luck)
                .create(LootContextParamSets.FISHING);
        return table.getRandomItems(params);
    }

    private static ResourceKey<LootTable> selectJunkTable(ServerLevel level, HarpoonKind kind, Vec3 pos,
                                                          BlockPos blockPos, ItemStack tool, int luck) {
        if (Tide.FISHING_MANAGER == null || TideData.FISHING_LOOT.get() == null) {
            return BuiltInLootTables.FISHING_JUNK;
        }
        FishingContext context = createContext(level, kind, pos, blockPos, tool, luck);
        List<FishingLootData> junkEntries = new ArrayList<>();
        double totalWeight = 0.0;
        for (FishingLootData entry : TideData.FISHING_LOOT.get().values()) {
            if (!isJunk(entry) || !entry.shouldKeep(context)) {
                continue;
            }
            double weight = entry.weight(context);
            if (weight <= 0.0) {
                continue;
            }
            junkEntries.add(entry);
            totalWeight += weight;
        }
        if (junkEntries.isEmpty() || totalWeight <= 0.0) {
            return BuiltInLootTables.FISHING_JUNK;
        }
        double roll = level.random.nextDouble() * totalWeight;
        double cumulative = 0.0;
        for (FishingLootData entry : junkEntries) {
            cumulative += entry.weight(context);
            if (roll <= cumulative) {
                return entry.lootTable();
            }
        }
        return junkEntries.get(junkEntries.size() - 1).lootTable();
    }

    private static boolean isJunk(FishingLootData entry) {
        return entry.quality() < 0.0 || entry.lootTable().location().getPath().contains("junk");
    }

    private static FishingContext createContext(ServerLevel level, HarpoonKind kind, Vec3 pos, BlockPos blockPos,
                                                ItemStack tool, int luck) {
        Holder<Biome> biome = level.getBiome(blockPos);
        Holder<Biome> nearestBiome = TideUtils.findClosestNonWaterBiome(level, blockPos, 12, 2).orElse(biome);
        float temperature = Mth.clamp(TideUtils.getTemperatureAt(blockPos, level), -1.0F, 1.0F);
        return new FishingContext(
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
    }
}
