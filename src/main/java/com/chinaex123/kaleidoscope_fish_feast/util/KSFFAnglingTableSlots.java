package com.chinaex123.kaleidoscope_fish_feast.util;

import com.li64.tide.data.TideTags;
import com.li64.tide.data.rods.CustomRodManager;
import net.minecraft.tags.TagKey;
import net.minecraft.world.Container;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

import java.util.Optional;
import java.util.function.BiConsumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public final class KSFFAnglingTableSlots {

    private KSFFAnglingTableSlots() {
    }

    public static final class HiddenResultSlot extends Slot {
        public HiddenResultSlot(Container container, int index) {
            super(container, index, -1000, -1000);
        }

        @Override
        public boolean isActive() {
            return false;
        }

        @Override
        public boolean mayPlace(ItemStack stack) {
            return false;
        }
    }

    public static final class RodStorageSlot extends Slot {
        public RodStorageSlot(Container container, int index, int x, int y) {
            super(container, index, x, y);
        }

        @Override
        public boolean mayPlace(ItemStack stack) {
            return stack.is(TideTags.Items.FISHING_RODS);
        }

        @Override
        public int getMaxStackSize() {
            return 1;
        }

        @Override
        public int getMaxStackSize(ItemStack stack) {
            return 1;
        }
    }

    public static final class BaitPreviewSlot extends Slot {
        private final Supplier<ItemStack> rodSupplier;
        private final Runnable onChange;
        private final boolean clientSide;

        public BaitPreviewSlot(Container container, int index, int x, int y,
                               Supplier<ItemStack> rodSupplier, Runnable onChange, boolean clientSide) {
            super(container, index, x, y);
            this.rodSupplier = rodSupplier;
            this.onChange = onChange;
            this.clientSide = clientSide;
        }

        @Override
        public ItemStack getItem() {
            ItemStack top = KSFFAnglingTableLogic.lastBait(this.rodSupplier.get());
            return top.isEmpty() ? ItemStack.EMPTY : top.copy();
        }

        @Override
        public boolean isActive() {
            return KSFFAnglingTableLogic.getBaitCapacity(this.rodSupplier.get()) > 0;
        }

        @Override
        public boolean mayPlace(ItemStack stack) {
            return KSFFAnglingTableLogic.canInsertBait(this.rodSupplier.get(), stack);
        }

        @Override
        public int getMaxStackSize() {
            return 64;
        }

        @Override
        public int getMaxStackSize(ItemStack stack) {
            ItemStack rod = this.rodSupplier.get();
            ItemStack top = KSFFAnglingTableLogic.lastBait(rod);
            if (!top.isEmpty() && ItemStack.isSameItemSameComponents(top, stack)) {
                return Math.min(top.getMaxStackSize(),
                        top.getCount() + KSFFAnglingTableLogic.maxInsertable(rod, stack));
            }
            return KSFFAnglingTableLogic.maxInsertable(rod, stack);
        }

        @Override
        public void setChanged() {
        }

        @Override
        public void onTake(Player player, ItemStack stack) {
        }

        @Override
        public ItemStack remove(int amount) {
            return this.pop(amount);
        }

        @Override
        public Optional<ItemStack> tryRemove(int count, int decrement, Player player) {
            ItemStack taken = this.pop(Math.min(count, decrement));
            return taken.isEmpty() ? Optional.empty() : Optional.of(taken);
        }

        private ItemStack pop(int amount) {
            if (this.clientSide) {
                return ItemStack.EMPTY;
            }
            ItemStack taken = KSFFAnglingTableLogic.popBait(this.rodSupplier.get(), amount);
            if (!taken.isEmpty()) {
                this.onChange.run();
            }
            return taken;
        }

        @Override
        public ItemStack safeInsert(ItemStack stack, int increment) {
            if (this.clientSide || stack.isEmpty() || !this.mayPlace(stack)) {
                return stack;
            }
            int amount = Math.min(increment, stack.getCount());
            if (amount <= 0) {
                return stack;
            }
            ItemStack copy = stack.copyWithCount(amount);
            KSFFAnglingTableLogic.insertBait(this.rodSupplier.get(), copy);
            int inserted = amount - copy.getCount();
            if (inserted > 0) {
                stack.shrink(inserted);
                this.onChange.run();
            }
            return stack;
        }

        @Override
        public void set(ItemStack stack) {
            this.apply(stack, this.getItem());
        }

        @Override
        public void setByPlayer(ItemStack stack) {
            this.apply(stack, this.getItem());
        }

        @Override
        public void setByPlayer(ItemStack newStack, ItemStack oldStack) {
            this.apply(newStack, oldStack);
        }

        private void apply(ItemStack desired, ItemStack oldShown) {
            if (this.clientSide) {
                return;
            }
            ItemStack rod = this.rodSupplier.get();
            if (rod.isEmpty()) {
                return;
            }
            boolean changed = false;
            ItemStack top = KSFFAnglingTableLogic.lastBait(rod);
            if (!oldShown.isEmpty() && ItemStack.isSameItemSameComponents(top, oldShown)) {
                KSFFAnglingTableLogic.popBait(rod, top.getCount());
                changed = true;
            }
            if (!desired.isEmpty() && KSFFAnglingTableLogic.isBait(desired)) {
                KSFFAnglingTableLogic.insertBait(rod, desired.copy());
                changed = true;
            }
            if (changed) {
                this.onChange.run();
            }
        }
    }

    public static final class RodAccessorySlot extends Slot {
        private final Supplier<ItemStack> rodSupplier;
        private final AccessoryType type;
        private final Runnable onChange;

        public RodAccessorySlot(Container container, int index, int x, int y,
                                Supplier<ItemStack> rodSupplier, AccessoryType type, Runnable onChange) {
            super(container, index, x, y);
            this.rodSupplier = rodSupplier;
            this.type = type;
            this.onChange = onChange;
        }

        @Override
        public ItemStack getItem() {
            ItemStack rod = this.rodSupplier.get();
            if (rod.isEmpty() || !this.type.has.test(rod)) {
                return ItemStack.EMPTY;
            }
            return this.type.get.apply(rod);
        }

        @Override
        public void set(ItemStack stack) {
            ItemStack rod = this.rodSupplier.get();
            if (rod.isEmpty()) {
                return;
            }
            this.type.set.accept(rod, stack.isEmpty() ? ItemStack.EMPTY : stack.copyWithCount(1));
            this.onChange.run();
        }

        @Override
        public void setByPlayer(ItemStack stack) {
            this.set(stack);
        }

        @Override
        public void setByPlayer(ItemStack newStack, ItemStack oldStack) {
            this.set(newStack);
        }

        @Override
        public ItemStack remove(int amount) {
            ItemStack current = this.getItem().copy();
            if (current.isEmpty()) {
                return ItemStack.EMPTY;
            }
            this.set(ItemStack.EMPTY);
            return current;
        }

        @Override
        public boolean mayPlace(ItemStack stack) {
            return this.isActive() && this.getItem().isEmpty()
                    && stack.is(this.type.tag) && stack.getItem().canFitInsideContainerItems();
        }

        @Override
        public int getMaxStackSize() {
            return 1;
        }

        @Override
        public int getMaxStackSize(ItemStack stack) {
            return 1;
        }

        @Override
        public boolean isActive() {
            return !this.rodSupplier.get().isEmpty();
        }

        @Override
        public void setChanged() {
        }

        @Override
        public void onTake(Player player, ItemStack stack) {
        }
    }

    public enum AccessoryType {
        LINE(TideTags.Items.LINES, CustomRodManager::hasLine, CustomRodManager::getLine, CustomRodManager::setLine),
        BOBBER(TideTags.Items.BOBBERS, CustomRodManager::hasBobber, CustomRodManager::getBobber, CustomRodManager::setBobber),
        HOOK(TideTags.Items.HOOKS, CustomRodManager::hasHook, CustomRodManager::getHook, CustomRodManager::setHook);

        private final TagKey<Item> tag;
        private final Predicate<ItemStack> has;
        private final Function<ItemStack, ItemStack> get;
        private final BiConsumer<ItemStack, ItemStack> set;

        AccessoryType(TagKey<Item> tag, Predicate<ItemStack> has,
                      Function<ItemStack, ItemStack> get, BiConsumer<ItemStack, ItemStack> set) {
            this.tag = tag;
            this.has = has;
            this.get = get;
            this.set = set;
        }
    }
}
