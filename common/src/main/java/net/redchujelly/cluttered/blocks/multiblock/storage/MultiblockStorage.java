package net.redchujelly.cluttered.blocks.multiblock.storage;

import net.minecraft.core.BlockPos;
import net.minecraft.world.Container;
import net.minecraft.world.Containers;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.redchujelly.cluttered.blocks.entity.BlockEntityRegistration;
import net.redchujelly.cluttered.blocks.entity.CustomStorageBlockEntity;
import net.redchujelly.cluttered.blocks.multiblock.MultiblockPlacer;
import org.jetbrains.annotations.Nullable;

public class MultiblockStorage extends MultiblockPlacer implements EntityBlock {
    public MultiblockStorage(Properties pProperties) {
        super(pProperties);
    }

    @Override
    public void onRemove(BlockState pState, Level pLevel, BlockPos pPos, BlockState pNewState, boolean pIsMoving) {
        if (!pState.is(pNewState.getBlock())) {
            BlockEntity blockEntity = pLevel.getBlockEntity(pPos);
            if (blockEntity instanceof Container) {
                Containers.dropContents(pLevel, pPos, (Container)blockEntity);
                pLevel.updateNeighbourForOutputSignal(pPos, this);
            }

            super.onRemove(pState, pLevel, pPos, pNewState, pIsMoving);
        }
    }

//    public void setPlacedBy(Level pLevel, BlockPos pPos, BlockState pState, @Nullable LivingEntity pPlacer, ItemStack pStack) {
//        if (pStack.hasCustomHoverName()) {
//            BlockEntity blockEntity = pLevel.getBlockEntity(pPos);
//            if (blockEntity instanceof CustomStorageBlockEntity) {
//                ((CustomStorageBlockEntity) blockEntity).setCustomName(pStack.getHoverName());
//            }
//        }
//    }


    @Override
    protected InteractionResult useWithoutItem(BlockState blockState, Level pLevel, BlockPos pPos, Player pPlayer, BlockHitResult blockHitResult) {
        if (pLevel.isClientSide){
            return InteractionResult.SUCCESS;
        } else {
            BlockPos pos1 = findBlockState1(pPos, pLevel);
            BlockEntity blockEntity = pLevel.getBlockEntity(pos1);
            if (blockEntity instanceof CustomStorageBlockEntity){
                pPlayer.openMenu((CustomStorageBlockEntity) blockEntity);
            }
            return InteractionResult.CONSUME;
        }
    }

    @Override
    public @Nullable BlockEntity newBlockEntity(BlockPos blockPos, BlockState blockState) {
        if (blockState.getValue(MULTIBLOCK_PART) != 1){
            return null;
        }
        return BlockEntityRegistration.TWO_ROWS_BE.get().create(blockPos, blockState);
    }
}
