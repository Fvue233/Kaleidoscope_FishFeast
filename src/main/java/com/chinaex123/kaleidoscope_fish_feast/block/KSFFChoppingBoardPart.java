package com.chinaex123.kaleidoscope_fish_feast.block;

import net.minecraft.util.StringRepresentable;

public enum KSFFChoppingBoardPart implements StringRepresentable {
    SINGLE("single"),
    DOUBLE_LEFT("double_left"),
    DOUBLE_RIGHT("double_right"),
    TRIPLE_LEFT("triple_left"),
    TRIPLE_MIDDLE("triple_middle"),
    TRIPLE_RIGHT("triple_right");

    private final String name;

    KSFFChoppingBoardPart(String name) {
        this.name = name;
    }

    @Override
    public String getSerializedName() {
        return this.name;
    }
}
