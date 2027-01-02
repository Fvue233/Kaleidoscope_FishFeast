package com.chinaex123.kaleidoscope_fish_feast.blockentity;

import com.chinaex123.kaleidoscope_fish_feast.init.KSFFBlockEntityTypes;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.Tag;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

public class FryingSkimmerBlockEntity extends BlockEntity {
    private static final String STACK_TAG = "SkimmerStack";

    private ItemStack skimmerStack = ItemStack.EMPTY;

    public FryingSkimmerBlockEntity(BlockPos pos, BlockState state) {
        super(KSFFBlockEntityTypes.FRYING_SKIMMER.get(), pos, state);
    }

    public ItemStack getSkimmerStack() {
        return this.skimmerStack;
    }

    public void setSkimmerStack(ItemStack stack) {
        this.skimmerStack = copySkimmer(stack);
        this.setChanged();
    }

    private ItemStack copySkimmer(ItemStack stack) {
        return stack.is(this.getBlockState().getBlock().asItem()) ? stack.copyWithCount(1) : ItemStack.EMPTY;
    }

    @Override
    public void load(CompoundTag tag) {
        super.load(tag);
        this.skimmerStack = tag.contains(STACK_TAG, Tag.TAG_COMPOUND)
                ? copySkimmer(ItemStack.of(tag.getCompound(STACK_TAG))) : ItemStack.EMPTY;
    }

    @Override
    protected void saveAdditional(CompoundTag tag) {
        super.saveAdditional(tag);
        if (!this.skimmerStack.isEmpty()) {
            tag.put(STACK_TAG, this.skimmerStack.save(new CompoundTag()));
        }
    }
}
