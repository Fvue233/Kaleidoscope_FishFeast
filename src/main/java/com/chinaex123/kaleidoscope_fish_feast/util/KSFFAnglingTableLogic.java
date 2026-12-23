package com.chinaex123.kaleidoscope_fish_feast.util;

import com.chinaex123.kaleidoscope_fish_feast.blockentity.AnglingTableStorageBlockEntity;
import com.chinaex123.kaleidoscope_fish_feast.mixin.TideFishingRodItemAccessor;
import com.li64.tide.data.TideTags;
import com.li64.tide.data.item.TideItemData;
import com.li64.tide.data.rods.BaitContents;
import com.li64.tide.util.BaitUtils;
import net.minecraft.world.Container;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerLevelAccess;
import net.minecraft.world.inventory.ItemCombinerMenuSlotDefinition;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;

public final class KSFFAnglingTableLogic {

    private KSFFAnglingTableLogic() {
    }

    public static Supplier<ItemStack> rodSupplier(AbstractContainerMenu menu) {
        return () -> menu.slots.get(KSFFAnglingTableLayout.ROD_SLOT).getItem();
    }

    public static ItemStack getRod(AbstractContainerMenu menu) {
        if (menu.slots.size() <= KSFFAnglingTableLayout.ROD_SLOT) {
            return ItemStack.EMPTY;
        }
        return menu.slots.get(KSFFAnglingTableLayout.ROD_SLOT).getItem();
    }

    public static int getBaitCapacity(ItemStack rod) {
        if (rod.isEmpty() || !(rod.getItem() instanceof TideFishingRodItemAccessor accessor)) {
            return 0;
        }
        return accessor.KSFF$getBaitSlots();
    }

    public static boolean isBait(ItemStack stack) {
        if (stack.isEmpty()) {
            return false;
        }
        return stack.is(TideTags.Items.BAIT_ITEMS) || BaitUtils.isBait(stack);
    }

    public static List<ItemStack> getBaits(ItemStack rod) {
        return BaitUtils.getBaitItems(rod);
    }

    public static ItemStack lastBait(ItemStack rod) {
        List<ItemStack> items = getBaits(rod);
        return items.isEmpty() ? ItemStack.EMPTY : items.get(items.size() - 1);
    }

    public static int maxInsertable(ItemStack rod, ItemStack bait) {
        int capacity = getBaitCapacity(rod);
        if (capacity <= 0 || !isBait(bait)) {
            return 0;
        }
        List<ItemStack> items = getBaits(rod);
        if (items.size() < capacity) {
            return bait.getMaxStackSize();
        }
        for (ItemStack item : items) {
            if (ItemStack.isSameItemSameComponents(item, bait) && item.getCount() < item.getMaxStackSize()) {
                return item.getMaxStackSize() - item.getCount();
            }
        }
        return 0;
    }

    public static boolean canInsertBait(ItemStack rod, ItemStack bait) {
        return maxInsertable(rod, bait) > 0;
    }

    public static void insertBait(ItemStack rod, ItemStack bait) {
        int capacity = getBaitCapacity(rod);
        if (rod.isEmpty() || bait.isEmpty() || !isBait(bait) || capacity <= 0) {
            return;
        }
        List<ItemStack> items = new ArrayList<>();
        for (ItemStack stack : getBaits(rod)) {
            items.add(stack.copy());
        }
        int merge = -1;
        if (bait.isStackable()) {
            for (int i = 0; i < items.size(); i++) {
                if (ItemStack.isSameItemSameComponents(items.get(i), bait)) {
                    merge = i;
                    break;
                }
            }
        }
        int inserted = 0;
        if (merge >= 0) {
            ItemStack current = items.get(merge);
            int amount = Math.min(current.getMaxStackSize() - current.getCount(), bait.getCount());
            if (amount > 0) {
                current.grow(amount);
                inserted = amount;
                items.remove(merge);
                items.add(current);
            }
        } else {
            int amount = Math.min(bait.getMaxStackSize(), bait.getCount());
            if (items.size() < capacity && amount > 0) {
                items.add(bait.copyWithCount(amount));
                inserted = amount;
            }
        }
        if (inserted > 0) {
            bait.shrink(inserted);
            setBaits(rod, items);
        }
    }

    public static ItemStack popBait(ItemStack rod, int amount) {
        if (rod.isEmpty()) {
            return ItemStack.EMPTY;
        }
        List<ItemStack> items = new ArrayList<>();
        for (ItemStack stack : getBaits(rod)) {
            items.add(stack.copy());
        }
        if (items.isEmpty()) {
            return ItemStack.EMPTY;
        }
        ItemStack top = items.remove(items.size() - 1);
        ItemStack taken = top.split(Math.min(amount, top.getCount()));
        if (!top.isEmpty()) {
            items.add(top);
        }
        setBaits(rod, items);
        return taken;
    }

    private static void setBaits(ItemStack rod, List<ItemStack> items) {
        items.removeIf(ItemStack::isEmpty);
        TideItemData.BAIT_CONTENTS.set(rod, new BaitContents(List.copyOf(items)));
    }

    public static void bindStorage(AbstractContainerMenu menu, ContainerLevelAccess access, boolean clientSide) {
        Container storage = null;
        if (!clientSide) {
            Container[] holder = new Container[1];
            access.execute((level, pos) -> {
                BlockEntity be = level.getBlockEntity(pos);
                if (be instanceof AnglingTableStorageBlockEntity storageBe) {
                    holder[0] = storageBe;
                } else {
                    // 旧存档里的钓鱼台没有收纳 BE，首次打开时补挂一个，避免物品丢失
                    AnglingTableStorageBlockEntity created =
                            new AnglingTableStorageBlockEntity(pos, level.getBlockState(pos));
                    level.setBlockEntity(created);
                    holder[0] = created;
                }
            });
            storage = holder[0];
        }
        if (storage == null) {
            storage = new SimpleContainer(AnglingTableStorageBlockEntity.SIZE);
        }
        for (int i = 0; i <= KSFFAnglingTableLayout.ROD_SLOT; i++) {
            Slot old = menu.slots.get(i);
            Slot moved = i == KSFFAnglingTableLayout.ROD_SLOT
                    ? new KSFFAnglingTableSlots.RodStorageSlot(storage, i, old.x, old.y)
                    : new Slot(storage, i, old.x, old.y);
            moved.index = old.index;
            menu.slots.set(old.index, moved);
        }
    }

    public static void alignInventorySlots(AbstractContainerMenu menu) {
        for (int i = 0; i < KSFFAnglingTableLayout.INVENTORY_SLOT_COUNT
                && KSFFAnglingTableLayout.INVENTORY_SLOT_START + i < menu.slots.size(); i++) {
            int col = i % 9;
            int shift = col == 8 ? KSFFAnglingTableLayout.INVENTORY_COL_9_SHIFT : KSFFAnglingTableLayout.INVENTORY_COL_8_SHIFT;
            if (shift == 0) {
                continue;
            }
            Slot old = menu.slots.get(KSFFAnglingTableLayout.INVENTORY_SLOT_START + i);
            Slot moved = new Slot(old.container, old.getContainerSlot(), old.x + shift, old.y);
            moved.index = old.index;
            menu.slots.set(old.index, moved);
        }
    }

    public static ItemCombinerMenuSlotDefinition createSlotDefinition() {
        ItemCombinerMenuSlotDefinition.Builder builder = ItemCombinerMenuSlotDefinition.create();
        int index = 0;
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 8; col++) {
                int slotIndex = index++;
                builder.withSlot(slotIndex, KSFFAnglingTableLayout.GRID_X + col * KSFFAnglingTableLayout.GRID_STEP,
                        KSFFAnglingTableLayout.GRID_Y + row * KSFFAnglingTableLayout.GRID_STEP, stack -> true);
            }
        }
        builder.withSlot(index++, KSFFAnglingTableLayout.ROD_X, KSFFAnglingTableLayout.ROD_Y,
                stack -> stack.is(TideTags.Items.FISHING_RODS));
        builder.withSlot(index++, KSFFAnglingTableLayout.BAIT_X, KSFFAnglingTableLayout.BAIT_Y, KSFFAnglingTableLogic::isBait);
        builder.withSlot(index++, KSFFAnglingTableLayout.LINE_X, KSFFAnglingTableLayout.LINE_Y,
                stack -> stack.is(TideTags.Items.LINES));
        builder.withSlot(index++, KSFFAnglingTableLayout.BOBBER_X, KSFFAnglingTableLayout.BOBBER_Y,
                stack -> stack.is(TideTags.Items.BOBBERS));
        builder.withSlot(index++, KSFFAnglingTableLayout.HOOK_X, KSFFAnglingTableLayout.HOOK_Y,
                stack -> stack.is(TideTags.Items.HOOKS));
        builder.withResultSlot(index, -1000, -1000);
        return builder.build();
    }
}
