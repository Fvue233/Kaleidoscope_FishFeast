package com.chinaex123.kaleidoscope_fish_feast.item;

import com.chinaex123.kaleidoscope_fish_feast.block.DeepFryerBlock;
import com.chinaex123.kaleidoscope_fish_feast.blockentity.DeepFryerBlockEntity;
import com.chinaex123.kaleidoscope_fish_feast.init.KSFFBlocks;
import com.github.ysbbbbbb.kaleidoscopecookery.block.kitchen.StockpotBlock;
import com.github.ysbbbbbb.kaleidoscopecookery.blockentity.kitchen.StockpotBlockEntity;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import com.google.common.collect.ImmutableMultimap;
import com.google.common.collect.Multimap;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import java.util.UUID;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.*;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;


import java.util.List;

public class FryingSkimmerItem extends BlockItem implements Equipable {

    @Override
    public Multimap<Attribute, AttributeModifier> getDefaultAttributeModifiers(EquipmentSlot slot) {
        if (slot == EquipmentSlot.HEAD) {
            return ImmutableMultimap.of(Attributes.ARMOR, new AttributeModifier(
                    UUID.fromString("79e04fb7-877b-48ea-9595-6e71f57ee9ab"), "Skimmer armor", 2.0,
                    AttributeModifier.Operation.ADDITION));
        }
        return super.getDefaultAttributeModifiers(slot);
    }

    @Override
    public EquipmentSlot getEquipmentSlot(ItemStack stack) {
        return EquipmentSlot.HEAD;
    }

    public FryingSkimmerItem(Block block, Properties properties) {
        super(block, properties);
    }

    @Override
    public EquipmentSlot getEquipmentSlot() {
        return EquipmentSlot.HEAD;
    }

    @Override
    public SoundEvent getEquipSound() {
        return SoundEvents.ARMOR_EQUIP_CHAIN;
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        return this.swapWithEquipmentSlot(this, level, player, hand);
    }

    @Override
    public InteractionResult onItemUseFirst(ItemStack stack, UseOnContext context) {
        Player player = context.getPlayer();
        if (player != null && player.isShiftKeyDown()) {
            return InteractionResult.PASS;
        }

        Level level = context.getLevel();
        BlockPos pos = context.getClickedPos();
        BlockState state = level.getBlockState(pos);

        // 只对“厨锅”生效，且不能已经是油炸锅
        if (!(state.getBlock() instanceof StockpotBlock) || state.getBlock() instanceof DeepFryerBlock) {
            return InteractionResult.PASS;
        }

        if (!level.isClientSide) {
            if (level.getBlockEntity(pos) instanceof StockpotBlockEntity stockpot) {
                boolean occupied = (state.hasProperty(StockpotBlock.HAS_LID)
                        && state.getValue(StockpotBlock.HAS_LID))
                        || stockpot.hasLid()
                        || stockpot.getStatus() != 0
                        || !stockpot.isEmpty()
                        || !stockpot.getResult().isEmpty();
                if (occupied) {
                    if (player != null) {
                        player.displayClientMessage(Component.translatable(
                                "message.kaleidoscope_fish_feast.deep_fryer.stockpot_not_empty"), true);
                    }
                    return InteractionResult.SUCCESS;
                }
            }

            BlockState newState = KSFFBlocks.DEEP_FRYER.get().defaultBlockState()
                    .setValue(StockpotBlock.FACING, state.getValue(StockpotBlock.FACING))
                    .setValue(StockpotBlock.WATERLOGGED, state.getValue(StockpotBlock.WATERLOGGED));

            level.setBlock(pos, newState, Block.UPDATE_ALL);

            if (level.getBlockEntity(pos) instanceof DeepFryerBlockEntity fryer) {
                fryer.setSkimmerStack(stack.copyWithCount(1));
            }

            level.playSound(null, pos, SoundEvents.ITEM_FRAME_REMOVE_ITEM, SoundSource.BLOCKS, 0.8F, 1.0F);

            if (player != null && !player.isCreative()) {
                stack.shrink(1);
            }
        }

        return InteractionResult.SUCCESS;
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        Player player = context.getPlayer();
        if (player != null && player.isShiftKeyDown()) {
            return super.useOn(context);
        }
        return InteractionResult.PASS;
    }

    @Override
    public void appendHoverText(ItemStack stack, @org.jetbrains.annotations.Nullable Level context,
                                List<Component> tooltip, TooltipFlag flag) {
        super.appendHoverText(stack, context, tooltip, flag);
        tooltip.add(Component.translatable("item.kaleidoscope_fish_feast.frying_skimmer.tooltip")
                .withStyle(ChatFormatting.GRAY));
    }

}

