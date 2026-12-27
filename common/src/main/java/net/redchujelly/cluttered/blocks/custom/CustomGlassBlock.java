package net.redchujelly.cluttered.blocks.custom;

import net.minecraft.core.Direction;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.TransparentBlock;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;
import net.minecraft.world.level.block.state.BlockState;
import net.redchujelly.cluttered.blocks.BlockRegistration;

public class CustomGlassBlock extends TransparentBlock {

    public CustomGlassBlock(Properties pProperties) {
        super(pProperties);
    }

    @Override
    public boolean skipRendering(BlockState pState, BlockState pAdjacentBlockState, Direction pSide) {
        boolean isGlass = pAdjacentBlockState.getBlock() instanceof TransparentBlock;
        return isGlass || super.skipRendering(pState, pAdjacentBlockState, pSide);
    }
}
