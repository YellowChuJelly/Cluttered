package net.redchujelly.cluttered.datagen;

import dev.architectury.registry.registries.RegistrySupplier;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricModelProvider;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.models.BlockModelGenerators;
import net.minecraft.data.models.ItemModelGenerators;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.properties.AttachFace;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.redchujelly.cluttered.Cluttered;
import net.redchujelly.cluttered.blocks.BlockRegistration;
import net.redchujelly.cluttered.blocks.custom.EyeBlock;
import net.redchujelly.cluttered.blocks.custom.PicketFenceGateBlock;
import net.redchujelly.cluttered.blocks.custom.WillowVinesBlock;
import net.redchujelly.cluttered.blocks.custom.food.BerryCakeBlock;
import net.redchujelly.cluttered.blocks.custom.food.HeartCakeBlock;
import net.redchujelly.cluttered.blocks.custom.furniture.*;
import net.redchujelly.cluttered.blocks.custom.furniture.storage.CardboardBoxBlock;
import net.redchujelly.cluttered.blocks.multiblock.MultiblockPlacer;

public class ClutteredFabricBlockstatesTwo extends FabricModelProvider {
    public ClutteredFabricBlockstatesTwo(FabricDataOutput output) {
        super(output);
    }

    @Override
    public void generateItemModels(ItemModelGenerators itemModelGenerators) {

    }

    @Override
    public void generateBlockStateModels(BlockModelGenerators blockModelGenerators) {
        BlockModelGenerators.BlockFamilyProvider willowPool = blockModelGenerators.family(BlockRegistration.WILLOW_PLANKS.get());
        willowPool.stairs(BlockRegistration.WILLOW_STAIRS.get());

    }
}