package com.chinaex123.kaleidoscope_fish_feast.init;

import com.chinaex123.kaleidoscope_fish_feast.KaleidoscopeFishFeast;
import com.chinaex123.kaleidoscope_fish_feast.entity.KSFFHarpoonEntity;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public interface KSFFEntityTypes {

    DeferredRegister<EntityType<?>> ENTITY_TYPES =
            DeferredRegister.create(Registries.ENTITY_TYPE, KaleidoscopeFishFeast.MODID);

    DeferredHolder<EntityType<?>, EntityType<KSFFHarpoonEntity>> HARPOON =
            ENTITY_TYPES.register("harpoon", () -> EntityType.Builder
                    .<KSFFHarpoonEntity>of(KSFFHarpoonEntity::new, MobCategory.MISC)
                    .sized(0.5F, 0.5F)
                    .clientTrackingRange(4)
                    .updateInterval(20)
                    .build(KaleidoscopeFishFeast.id("harpoon").toString()));

    static void register(IEventBus bus) {
        ENTITY_TYPES.register(bus);
    }
}
