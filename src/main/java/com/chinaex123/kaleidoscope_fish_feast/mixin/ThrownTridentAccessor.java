package com.chinaex123.kaleidoscope_fish_feast.mixin;

import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.world.entity.projectile.ThrownTrident;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(ThrownTrident.class)
public interface ThrownTridentAccessor {
    @Accessor("tridentItem")
    ItemStack KSFF$getTridentItem();

    @Accessor("tridentItem")
    void KSFF$setTridentItem(ItemStack stack);

    @Accessor("dealtDamage")
    void KSFF$setDealtDamage(boolean dealtDamage);

    @Accessor("ID_LOYALTY")
    static EntityDataAccessor<Byte> KSFF$getLoyaltyData() {
        throw new AssertionError();
    }

    @Accessor("ID_FOIL")
    static EntityDataAccessor<Boolean> KSFF$getFoilData() {
        throw new AssertionError();
    }
}
