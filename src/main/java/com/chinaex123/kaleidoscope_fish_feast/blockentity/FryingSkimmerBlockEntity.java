package com.chinaex123.kaleidoscope_fish_feast.blockentity;

import com.chinaex123.kaleidoscope_fish_feast.init.KSFFBlockEntityTypes;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.Tag;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

public class FryingSkimmerBlockEntity extends BlockEntity {

    private ItemStack skimmerStack = ItemStack.EMPTY;

    public FryingSkimmerBlockEntity(BlockPos pos, BlockState state) {
        super(KSFFBlockEntityTypes.FRYING_SKIMMER.get(), pos, state);
    }

    public ItemStack getSkimmerStack() {
        return this.skimmerStack;
    }

    public void setSkimmerStack(ItemStack stack) {
        this.skimmerStack = stack.isEmpty() ? ItemStack.EMPTY : stack.copyWithCount(1);
        this.setChanged();
    }

    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        if (!this.skimmerStack.isEmpty()) {
            tag.put("SkimmerStack", this.skimmerStack.save(registries));
        }
    }

    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        this.skimmerStack = tag.contains("SkimmerStack", Tag.TAG_COMPOUND)
                ? ItemStack.parseOptional(registries, tag.getCompound("SkimmerStack")).copyWithCount(1)
                : ItemStack.EMPTY;
    }
}
