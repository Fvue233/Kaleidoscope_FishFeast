package com.chinaex123.kaleidoscope_fish_feast.effect;

import com.chinaex123.kaleidoscope_fish_feast.init.KSFFItemTags;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderSet;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

import java.util.List;
import java.util.Optional;

public class WishingStarEffect extends MobEffect {

    public static final String TICK_KEY = "ksff_wishing_star_ticks";
    public static final int DROP_INTERVAL_TICKS = 400;

    public WishingStarEffect(MobEffectCategory category, int color) {
        super(category, color);
    }

    @Override
    public boolean shouldApplyEffectTickThisTick(int duration, int amplifier) {
        return true;
    }

    @Override
    public boolean applyEffectTick(LivingEntity livingEntity, int amplifier) {
        if (livingEntity.level() instanceof ServerLevel serverLevel) {
            CompoundTag data = livingEntity.getPersistentData();
            int elapsed = data.getInt(TICK_KEY) + 1;
            data.putInt(TICK_KEY, elapsed);
            if (elapsed % DROP_INTERVAL_TICKS != 0) {
                return true;
            }
            Optional<HolderSet.Named<Item>> holders = BuiltInRegistries.ITEM.getTag(KSFFItemTags.WISHING_STAR_DROPS);
            if (holders.isEmpty() || holders.get().size() == 0) {
                return true;
            }
            List<Holder<Item>> items = holders.get().stream().toList();
            Item item = items.get(livingEntity.getRandom().nextInt(items.size())).value();
            ItemEntity itemEntity = new ItemEntity(
                    serverLevel,
                    livingEntity.getX(),
                    livingEntity.getY() + 0.5,
                    livingEntity.getZ(),
                    new ItemStack(item)
            );
            itemEntity.setDefaultPickUpDelay();
            serverLevel.addFreshEntity(itemEntity);
        }
        return true;
    }
}
