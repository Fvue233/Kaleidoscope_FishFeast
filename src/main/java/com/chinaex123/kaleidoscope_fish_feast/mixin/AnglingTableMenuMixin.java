package com.chinaex123.kaleidoscope_fish_feast.mixin;

import com.chinaex123.kaleidoscope_fish_feast.util.KSFFAnglingTableLayout;
import com.chinaex123.kaleidoscope_fish_feast.util.KSFFAnglingTableLogic;
import com.chinaex123.kaleidoscope_fish_feast.util.KSFFAnglingTableSlots;
import com.li64.tide.client.gui.menus.AnglingTableMenu;
import com.li64.tide.data.TideTags;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.*;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.function.Supplier;

@Mixin(AnglingTableMenu.class)
public abstract class AnglingTableMenuMixin extends ItemCombinerMenu {

    @Unique
    private Runnable tideAnglingTable$onChange;

    protected AnglingTableMenuMixin(MenuType<?> type, int containerId, Inventory inventory, ContainerLevelAccess access) {
        super(type, containerId, inventory, access);
    }

    @Inject(method = "createInputSlotDefinitions", at = @At("HEAD"), cancellable = true)
    private void KSFF$slotDefinitions(CallbackInfoReturnable<ItemCombinerMenuSlotDefinition> cir) {
        cir.setReturnValue(KSFFAnglingTableLogic.createSlotDefinition());
    }

    @Inject(remap = false, method = "<init>(ILnet/minecraft/world/entity/player/Inventory;Lnet/minecraft/world/inventory/ContainerLevelAccess;)V",
            at = @At("TAIL"))
    private void KSFF$init(int containerId, Inventory inventory, ContainerLevelAccess access, CallbackInfo ci) {
        boolean clientSide = inventory.player.level().isClientSide;
        KSFFAnglingTableLogic.bindStorage((AbstractContainerMenu) this, access, clientSide);
        Supplier<ItemStack> rod = KSFFAnglingTableLogic.rodSupplier((AbstractContainerMenu) this);
        this.tideAnglingTable$onChange = () -> access.execute((level, pos) -> {
            BlockEntity be = level.getBlockEntity(pos);
            if (be != null) {
                be.setChanged();
            }
        });
        KSFFAnglingTableSlots.BaitPreviewSlot bait = new KSFFAnglingTableSlots.BaitPreviewSlot(
                this.inputSlots, KSFFAnglingTableLayout.BAIT_SLOT, KSFFAnglingTableLayout.BAIT_X, KSFFAnglingTableLayout.BAIT_Y,
                rod, this.tideAnglingTable$onChange, clientSide);
        bait.index = KSFFAnglingTableLayout.BAIT_SLOT;
        this.slots.set(KSFFAnglingTableLayout.BAIT_SLOT, bait);
        this.KSFF$replaceAccessory(KSFFAnglingTableLayout.LINE_SLOT, KSFFAnglingTableLayout.LINE_X, KSFFAnglingTableLayout.LINE_Y,
                rod, KSFFAnglingTableSlots.AccessoryType.LINE);
        this.KSFF$replaceAccessory(KSFFAnglingTableLayout.BOBBER_SLOT, KSFFAnglingTableLayout.BOBBER_X, KSFFAnglingTableLayout.BOBBER_Y,
                rod, KSFFAnglingTableSlots.AccessoryType.BOBBER);
        this.KSFF$replaceAccessory(KSFFAnglingTableLayout.HOOK_SLOT, KSFFAnglingTableLayout.HOOK_X, KSFFAnglingTableLayout.HOOK_Y,
                rod, KSFFAnglingTableSlots.AccessoryType.HOOK);
        Slot hidden = new KSFFAnglingTableSlots.HiddenResultSlot(this.resultSlots, KSFFAnglingTableLayout.RESULT_SLOT);
        hidden.index = KSFFAnglingTableLayout.RESULT_SLOT;
        this.slots.set(KSFFAnglingTableLayout.RESULT_SLOT, hidden);
        KSFFAnglingTableLogic.alignInventorySlots((AbstractContainerMenu) this);
    }

    private void KSFF$replaceAccessory(int index, int x, int y, Supplier<ItemStack> rod, KSFFAnglingTableSlots.AccessoryType type) {
        KSFFAnglingTableSlots.RodAccessorySlot slot = new KSFFAnglingTableSlots.RodAccessorySlot(
                this.inputSlots, index, x, y, rod, type, this.tideAnglingTable$onChange);
        slot.index = index;
        this.slots.set(index, slot);
    }

    @Inject(method = "createResult", at = @At("HEAD"), cancellable = true)
    private void KSFF$createResult(CallbackInfo ci) {
        ci.cancel();
    }

    @Override
    public void clicked(int slotId, int button, ClickType clickType, Player player) {
        if (slotId == KSFFAnglingTableLayout.BAIT_SLOT && player != null) {
            if (clickType == ClickType.QUICK_MOVE) {
                if (!player.level().isClientSide) {
                    this.quickMoveStack(player, slotId);
                }
                return;
            }
            if (clickType == ClickType.PICKUP && (button == 0 || button == 1)) {
                if (!player.level().isClientSide) {
                    this.KSFF$handleBaitPickup(button);
                }
                return;
            }
            if (clickType == ClickType.SWAP && ((button >= 0 && button < 9) || button == 40)) {
                Inventory inv = player.getInventory();
                ItemStack hotbar = inv.getItem(button);
                if (!hotbar.isEmpty() && KSFFAnglingTableLogic.isBait(hotbar)) {
                    if (!player.level().isClientSide) {
                        ItemStack rod = KSFFAnglingTableLogic.getRod((AbstractContainerMenu) this);
                        if (!rod.isEmpty()) {
                            ItemStack rest = hotbar.copy();
                            KSFFAnglingTableLogic.insertBait(rod, rest);
                            int inserted = hotbar.getCount() - rest.getCount();
                            if (inserted > 0) {
                                inv.setItem(button, rest.isEmpty() ? ItemStack.EMPTY : rest);
                                this.KSFF$markChanged();
                                this.broadcastChanges();
                            }
                        }
                    }
                    return;
                }
            }
        }
        super.clicked(slotId, button, clickType, player);
    }

    @Unique
    private void KSFF$handleBaitPickup(int button) {
        ItemStack rod = KSFFAnglingTableLogic.getRod((AbstractContainerMenu) this);
        if (rod.isEmpty()) {
            return;
        }
        ItemStack carried = this.getCarried();
        if (!carried.isEmpty()) {
            if (!KSFFAnglingTableLogic.isBait(carried)) {
                return;
            }
            int want = button == 0 ? carried.getCount() : 1;
            ItemStack insert = carried.copyWithCount(want);
            KSFFAnglingTableLogic.insertBait(rod, insert);
            int inserted = want - insert.getCount();
            if (inserted > 0) {
                this.setCarried(inserted >= carried.getCount()
                        ? ItemStack.EMPTY : carried.copyWithCount(carried.getCount() - inserted));
                this.KSFF$markChanged();
                this.broadcastChanges();
            }
            return;
        }
        ItemStack top = KSFFAnglingTableLogic.lastBait(rod);
        if (!top.isEmpty()) {
            int amount = button == 0 ? top.getCount() : (top.getCount() + 1) / 2;
            ItemStack taken = KSFFAnglingTableLogic.popBait(rod, amount);
            if (!taken.isEmpty()) {
                this.setCarried(taken);
                this.KSFF$markChanged();
                this.broadcastChanges();
            }
        }
    }

    @Override
    public ItemStack quickMoveStack(Player player, int index) {
        if (index >= 0 && index < this.slots.size()) {
            if (index == KSFFAnglingTableLayout.BAIT_SLOT) {
                if (player.level().isClientSide) {
                    return ItemStack.EMPTY;
                }
                ItemStack taken = KSFFAnglingTableLogic.quickMoveBaitOut(
                        (AbstractContainerMenu) this,
                        moving -> this.moveItemStackTo(moving, KSFFAnglingTableLayout.INVENTORY_SLOT_START,
                                KSFFAnglingTableLayout.INVENTORY_SLOT_START + KSFFAnglingTableLayout.INVENTORY_SLOT_COUNT, false));
                if (!taken.isEmpty()) {
                    this.KSFF$markChanged();
                    this.broadcastChanges();
                }
                return taken;
            }
            boolean fromInventory = index >= KSFFAnglingTableLayout.INVENTORY_SLOT_START;
            boolean fromStorage = index < KSFFAnglingTableLayout.STORAGE_COUNT;
            if (fromInventory || fromStorage) {
                Slot slot = this.slots.get(index);
                if (slot != null && slot.hasItem()) {
                    ItemStack stack = slot.getItem();
                    ItemStack rod = KSFFAnglingTableLogic.getRod((AbstractContainerMenu) this);
                    if (!rod.isEmpty() && KSFFAnglingTableLogic.isBait(stack)
                            && KSFFAnglingTableLogic.canInsertBait(rod, stack)) {
                        if (player.level().isClientSide) {
                            return ItemStack.EMPTY;
                        }
                        ItemStack original = stack.copy();
                        int before = stack.getCount();
                        KSFFAnglingTableLogic.insertBait(rod, stack);
                        boolean changed = stack.getCount() < before;
                        if (!stack.isEmpty()) {
                            boolean movedRest = fromInventory
                                    ? this.moveItemStackTo(stack, 0, KSFFAnglingTableLayout.STORAGE_COUNT, false)
                                    : this.moveItemStackTo(stack, KSFFAnglingTableLayout.INVENTORY_SLOT_START,
                                            KSFFAnglingTableLayout.INVENTORY_SLOT_START + KSFFAnglingTableLayout.INVENTORY_SLOT_COUNT, false);
                            if (movedRest) {
                                changed = true;
                            }
                        }
                        if (changed) {
                            if (stack.isEmpty()) {
                                slot.setByPlayer(ItemStack.EMPTY);
                            } else {
                                slot.setChanged();
                            }
                            this.KSFF$markChanged();
                            this.broadcastChanges();
                            return original;
                        }
                        return ItemStack.EMPTY;
                    }
                }
            }
        }
        return super.quickMoveStack(player, index);
    }

    @Unique
    private void KSFF$markChanged() {
        if (this.tideAnglingTable$onChange != null) {
            this.tideAnglingTable$onChange.run();
        }
    }

    @Override
    public int getSlotToQuickMoveTo(ItemStack stack) {
        ItemStack rod = KSFFAnglingTableLogic.getRod((AbstractContainerMenu) this);
        if (rod.isEmpty() && stack.is(TideTags.Items.FISHING_RODS)) {
            return KSFFAnglingTableLayout.ROD_SLOT;
        }
        if (KSFFAnglingTableLogic.isBait(stack) && KSFFAnglingTableLogic.canInsertBait(rod, stack)) {
            return KSFFAnglingTableLayout.BAIT_SLOT;
        }
        if (!rod.isEmpty() && this.slots.size() > KSFFAnglingTableLayout.HOOK_SLOT) {
            if (stack.is(TideTags.Items.LINES)
                    && this.slots.get(KSFFAnglingTableLayout.LINE_SLOT).getItem().isEmpty()) {
                return KSFFAnglingTableLayout.LINE_SLOT;
            }
            if (stack.is(TideTags.Items.BOBBERS)
                    && this.slots.get(KSFFAnglingTableLayout.BOBBER_SLOT).getItem().isEmpty()) {
                return KSFFAnglingTableLayout.BOBBER_SLOT;
            }
            if (stack.is(TideTags.Items.HOOKS)
                    && this.slots.get(KSFFAnglingTableLayout.HOOK_SLOT).getItem().isEmpty()) {
                return KSFFAnglingTableLayout.HOOK_SLOT;
            }
        }
        return 0;
    }
}
