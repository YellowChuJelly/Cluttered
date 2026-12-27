package net.redchujelly.cluttered.blocks.neoforge_blocks;

import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.pathfinder.PathComputationType;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.redchujelly.cluttered.blocks.multiblock.MultiblockPlacer;

public class NeoforgeMultiblockBedBlock extends MultiblockPlacer {
    private static final VoxelShape SHAPE = Block.box(0,0,0,16,9,16);
    public static final BooleanProperty OCCUPIED = BlockStateProperties.OCCUPIED;

    public static final IntegerProperty MULTIBLOCK_PART = IntegerProperty.create("part", 1, 6);
    private static final int[][][] MULTIBLOCK_SHAPE = {
            {
                    {1,3,5},
                    {2,4,6},
            },
    };

    public NeoforgeMultiblockBedBlock(Properties pProperties) {
        super(pProperties);
        this.registerDefaultState(this.defaultBlockState().setValue(OCCUPIED, false));
    }

    @Override
    public boolean isBed(BlockState state, BlockGetter level, BlockPos pos, LivingEntity sleeper) {
        return true;
    }

    @Override
    public VoxelShape getShape(BlockState pState, BlockGetter pLevel, BlockPos pPos, CollisionContext pContext) {
        return SHAPE;
    }

//    public void setBedOccupied(BlockState state, Level level, BlockPos pos, LivingEntity sleeper, boolean occupied) {
//        BlockPos pos1 = findBlockState1(pos, level);
//        Direction facing = state.getValue(FACING);
//        if(state.getValue(MULTIBLOCK_PART) % 2 != 0){
//            BlockPos[] posList = new BlockPos[]{pos1, pos1.relative(facing), pos1.relative(facing, 2)};
//            for (BlockPos block : posList){
//                if (level.getBlockState(block).is(this.asBlock())){
//                    level.setBlock(block, state.setValue(OCCUPIED, occupied), 10);
//                }
//            }
//        }
//        else {
//            pos1 = pos1.relative(facing.getClockWise());
//            BlockPos[] posList = new BlockPos[]{pos1, pos1.relative(facing), pos1.relative(facing, 2)};
//            for (BlockPos block : posList){
//                if (level.getBlockState(block).is(this.asBlock())){
//                    level.setBlock(block, state.setValue(OCCUPIED, occupied), 10);
//                }
//            }
//        }
//    }

    @Override
    public void setBedOccupied(BlockState state, Level level, BlockPos pos, LivingEntity sleeper, boolean occupied) {
        level.setBlock(pos, state.setValue(OCCUPIED, occupied), 2);
    }


    public static boolean canSetSpawn(Level pLevel) {
        return pLevel.dimensionType().bedWorks();
    }

    @Override
    public void fallOn(Level pLevel, BlockState pState, BlockPos pPos, Entity pEntity, float pFallDistance) {
        super.fallOn(pLevel, pState, pPos, pEntity, pFallDistance * 0.5F);
    }

    @Override
    public void updateEntityAfterFallOn(BlockGetter pLevel, Entity pEntity) {
        if (pEntity.isSuppressingBounce()) {
            super.updateEntityAfterFallOn(pLevel, pEntity);
        } else {
            this.bounceUp(pEntity);
        }

    }

    private void bounceUp(Entity pEntity) {
        Vec3 $$1 = pEntity.getDeltaMovement();
        if ($$1.y < (double)0.0F) {
            double $$2 = pEntity instanceof LivingEntity ? (double)1.0F : 0.8;
            pEntity.setDeltaMovement($$1.x, -$$1.y * (double)0.66F * $$2, $$1.z);
        }

    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> pBuilder) {
        super.createBlockStateDefinition(pBuilder);
        pBuilder.add(OCCUPIED);
    }

    public boolean isPathfindable(BlockState pState, BlockGetter pLevel, BlockPos pPos, PathComputationType pType) {
        return false;
    }

    @Override
    public IntegerProperty getMultiblockPart() {
        return MULTIBLOCK_PART;
    }

    @Override
    public int[][][] getMultiblockShape() {
        return MULTIBLOCK_SHAPE;
    }
}
