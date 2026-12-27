package net.redchujelly.cluttered.world.tree.trunkplacer.fabric;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.levelgen.feature.foliageplacers.FoliagePlacerType;
import net.minecraft.world.level.levelgen.feature.trunkplacers.TrunkPlacer;
import net.minecraft.world.level.levelgen.feature.trunkplacers.TrunkPlacerType;

import net.redchujelly.cluttered.world.tree.trunkplacer.TrunkPlacerTypeRegistration;

import java.util.function.Supplier;

public class TrunkPlacerTypeRegistrationImpl extends TrunkPlacerTypeRegistration {

    public static <P extends TrunkPlacer> Supplier<TrunkPlacerType<P>> registerType(String id, MapCodec<P> codec){
        return TRUNK_PLACERS.register(id, () -> new TrunkPlacerType<>(codec));
    }
}
