package com.chinaex123.kaleidoscope_fish_feast.block;

import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.phys.BlockHitResult;

import java.util.List;
import java.util.function.Supplier;

/**
 * 寻虚流心包拼盘：可逐只取包子，也可手持包子补入，空盘空手右键收碗。
 */
public class VoidseekerBunTray extends LegendaryTableDish {
    private final Supplier<Item> bun;

    public VoidseekerBunTray(Supplier<Item> bun) {
        super(0, 0);
        this.bun = bun;
        registerDefaultState(stateDefinition.any().setValue(FACING, Direction.NORTH).setValue(COUNT, 5));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(FACING, COUNT);
    }

    @Override public int portions() { return 5; }
    @Override public int remaining(BlockState state) { return state.getValue(COUNT); }

    @Override
    protected void serve(Level world, BlockPos pos, BlockState state) {
        world.setBlockAndUpdate(pos, state.setValue(COUNT, remaining(state) - 1));
    }

    @Override
    public void appendHoverText(ItemStack stack, Item.TooltipContext context, List<Component> lines, TooltipFlag flag) {
        lines.add(Component.translatable(tipKey("take")).withStyle(ChatFormatting.AQUA));
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level world, BlockPos pos, Player player,
                                               BlockHitResult hit) {
        int count = remaining(state);
        if (count == 0) return clear(world, pos, player);
        if (!world.isClientSide) {
            serve(world, pos, state);
            give(player, new ItemStack(bun.get()));
            world.playSound(null, pos, SoundEvents.ITEM_PICKUP, SoundSource.PLAYERS, 0.5F, 1.1F);
        }
        return InteractionResult.sidedSuccess(world.isClientSide);
    }

    @Override
    protected ItemInteractionResult useItemOn(ItemStack held, BlockState state, Level world, BlockPos pos,
                                              Player player, InteractionHand hand, BlockHitResult hit) {
        int count = remaining(state);
        if (!held.is(bun.get()) || count >= portions()) return ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
        if (!world.isClientSide) {
            world.setBlockAndUpdate(pos, state.setValue(COUNT, count + 1));
            if (!player.getAbilities().instabuild) held.shrink(1);
            world.playSound(null, pos, SoundEvents.WOOD_PLACE, SoundSource.BLOCKS, 0.45F, 1.25F);
        }
        return ItemInteractionResult.sidedSuccess(world.isClientSide);
    }

    @Override
    public List<ItemStack> getDrops(BlockState state, LootParams.Builder params) {
        int count = remaining(state);
        if (count == portions() || count == 0) return super.getDrops(state, params);
        return List.of(new ItemStack(Items.BOWL), new ItemStack(bun.get(), count));
    }
}
