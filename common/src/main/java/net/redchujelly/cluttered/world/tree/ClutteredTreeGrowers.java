package net.redchujelly.cluttered.world.tree;

import net.minecraft.world.level.block.grower.TreeGrower;
import net.redchujelly.cluttered.Cluttered;
import net.redchujelly.cluttered.world.ClutteredConfiguredFeatures;

import java.util.Optional;

public class ClutteredTreeGrowers {

    public static final TreeGrower WILLOW = new TreeGrower(Cluttered.MOD_ID + ":willow", Optional.empty(), Optional.of(ClutteredConfiguredFeatures.WILLOW_KEY), Optional.empty());
    public static final TreeGrower POPLAR = new TreeGrower(Cluttered.MOD_ID + ":poplar", Optional.empty(), Optional.of(ClutteredConfiguredFeatures.POPLAR_KEY), Optional.empty());
    public static final TreeGrower CRABAPPLE = new TreeGrower(Cluttered.MOD_ID + ":crabapple", Optional.empty(), Optional.of(ClutteredConfiguredFeatures.CRABAPPLE_KEY), Optional.empty());
    public static final TreeGrower SYCAMORE = new TreeGrower(Cluttered.MOD_ID + ":sycamore", Optional.empty(), Optional.of(ClutteredConfiguredFeatures.SYCAMORE_KEY), Optional.empty());
    public static final TreeGrower MAPLE = new TreeGrower(Cluttered.MOD_ID + ":maple", Optional.empty(), Optional.of(ClutteredConfiguredFeatures.MAPLE_KEY), Optional.empty());
    public static final TreeGrower BLUE_MUSHROOM = new TreeGrower(Cluttered.MOD_ID + ":blue_mushroom", Optional.empty(), Optional.of(ClutteredConfiguredFeatures.BLUE_MUSHROOM_KEY), Optional.empty());
    public static final TreeGrower RED_MUSHROOM = new TreeGrower(Cluttered.MOD_ID + ":red_mushroom", Optional.empty(), Optional.of(ClutteredConfiguredFeatures.RED_MUSHROOM_KEY), Optional.empty());
}
