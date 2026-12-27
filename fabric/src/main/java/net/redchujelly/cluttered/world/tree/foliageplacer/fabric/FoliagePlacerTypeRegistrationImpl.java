package net.redchujelly.cluttered.world.tree.foliageplacer.fabric;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import net.minecraft.world.level.levelgen.feature.foliageplacers.FoliagePlacer;
import net.minecraft.world.level.levelgen.feature.foliageplacers.FoliagePlacerType;
import net.redchujelly.cluttered.world.tree.foliageplacer.FoliagePlacerTypeRegistration;

import java.util.function.Supplier;

public class FoliagePlacerTypeRegistrationImpl extends FoliagePlacerTypeRegistration {

    public static <P extends FoliagePlacer> Supplier<FoliagePlacerType<P>> registerType(String id, MapCodec<P> codec){
        return FOLIAGE_PLACERS.register(id, () -> new FoliagePlacerType<>(codec));
    }
}
