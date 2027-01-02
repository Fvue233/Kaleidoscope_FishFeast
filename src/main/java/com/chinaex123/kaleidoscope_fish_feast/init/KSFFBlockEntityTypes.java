package com.chinaex123.kaleidoscope_fish_feast.init;

import com.chinaex123.kaleidoscope_fish_feast.KaleidoscopeFishFeast;
import com.chinaex123.kaleidoscope_fish_feast.blockentity.AnglingTableStorageBlockEntity;
import com.chinaex123.kaleidoscope_fish_feast.blockentity.DeepFryerBlockEntity;
import com.chinaex123.kaleidoscope_fish_feast.blockentity.FryingSkimmerBlockEntity;
import com.li64.tide.registries.TideBlocks;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public interface KSFFBlockEntityTypes {
    DeferredRegister<BlockEntityType<?>> BLOCK_ENTITY_TYPES =
            DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, KaleidoscopeFishFeast.MODID);

    /** 油炸锅。 */
    RegistryObject<BlockEntityType<DeepFryerBlockEntity>> DEEP_FRYER = BLOCK_ENTITY_TYPES.register("deep_fryer",
            () -> BlockEntityType.Builder.of(DeepFryerBlockEntity::new, KSFFBlocks.DEEP_FRYER.get()).build(null));

    /** 油炸漏网。 */
    RegistryObject<BlockEntityType<FryingSkimmerBlockEntity>> FRYING_SKIMMER = BLOCK_ENTITY_TYPES.register("frying_skimmer",
            () -> BlockEntityType.Builder.of(FryingSkimmerBlockEntity::new, KSFFBlocks.FRYING_SKIMMER.get()).build(null));

    /** 钓鱼台持久化收纳。 */
    RegistryObject<BlockEntityType<AnglingTableStorageBlockEntity>> ANGLING_TABLE_STORAGE = BLOCK_ENTITY_TYPES.register("angling_table_storage",
            () -> BlockEntityType.Builder.of(AnglingTableStorageBlockEntity::new, TideBlocks.ANGLING_TABLE).build(null));

    static void register(IEventBus bus) {
        BLOCK_ENTITY_TYPES.register(bus);
    }
}
