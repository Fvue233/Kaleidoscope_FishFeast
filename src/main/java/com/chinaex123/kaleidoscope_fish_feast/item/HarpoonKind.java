package com.chinaex123.kaleidoscope_fish_feast.item;

import com.chinaex123.kaleidoscope_fish_feast.KaleidoscopeFishFeast;
import com.li64.tide.data.fishing.mediums.FishingMedium;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;

public enum HarpoonKind {

    HARPOON(4.0F, 8.0F, Level.OVERWORLD, "water", "harpoon", false),
    BLAZING(6.0F, 12.0F, Level.NETHER, "lava", "blazing_harpoon", true),
    VOID(6.0F, 12.0F, Level.END, "void", "void_harpoon", false);

    public static final float IGNITE_SECONDS = 5.0F;
    public static final int AREA_RADIUS = 1;
    public static final int AREA_HEIGHT = 2;

    private final float meleeDamage;
    private final float thrownDamage;
    private final ResourceKey<Level> dimension;
    private final String mediumId;
    private final String textureName;
    private final boolean ignites;

    HarpoonKind(float meleeDamage, float thrownDamage, ResourceKey<Level> dimension, String mediumId,
                String textureName, boolean ignites) {
        this.meleeDamage = meleeDamage;
        this.thrownDamage = thrownDamage;
        this.dimension = dimension;
        this.mediumId = mediumId;
        this.textureName = textureName;
        this.ignites = ignites;
    }

    public float meleeDamage() {
        return this.meleeDamage;
    }

    public float thrownDamage() {
        return this.thrownDamage;
    }

    public ResourceLocation texture() {
        return KaleidoscopeFishFeast.id("textures/eneity/" + this.textureName + ".png");
    }

    public String mediumId() {
        return this.mediumId;
    }

    public String textureName() {
        return this.textureName;
    }

    public boolean ignites() {
        return this.ignites;
    }

    public boolean matchesDimension(ResourceKey<Level> dimension) {
        return this.dimension.equals(dimension);
    }

    public boolean isInMedium(ServerLevel level, Entity entity) {
        BlockPos pos = entity.blockPosition();
        return switch (this) {
            case HARPOON -> level.getFluidState(pos).is(FluidTags.WATER);
            case BLAZING -> level.getFluidState(pos).is(FluidTags.LAVA);
            case VOID -> FishingMedium.VOID.isAt(pos, level);
        };
    }

    public boolean hasLargeEnoughArea(ServerLevel level, BlockPos center) {
        for (int dx = -AREA_RADIUS; dx <= AREA_RADIUS; dx++) {
            for (int dz = -AREA_RADIUS; dz <= AREA_RADIUS; dz++) {
                for (int dy = 1 - AREA_HEIGHT; dy <= 0; dy++) {
                    BlockPos pos = center.offset(dx, dy, dz);
                    boolean matches = switch (this) {
                        case HARPOON -> level.getFluidState(pos).is(FluidTags.WATER);
                        case BLAZING -> level.getFluidState(pos).is(FluidTags.LAVA);
                        case VOID -> FishingMedium.VOID.isAt(pos, level);
                    };
                    if (!matches) {
                        return false;
                    }
                }
            }
        }
        return true;
    }
}
