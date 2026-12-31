package net.redchujelly.cluttered.blocks.multiblock;

import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.redchujelly.cluttered.entity.EntityTypeRegistration;
import net.redchujelly.cluttered.entity.custom.ChairEntity;

import java.util.List;

public class MultiblockChair extends MultiblockPlacer{

    public static final BooleanProperty OCCUPIED = BlockStateProperties.OCCUPIED;
    private static final float SEAT_OFFSET = 0.5f;

    public static final IntegerProperty MULTIBLOCK_PART = IntegerProperty.create("part", 1, 2);
    private static final int[][][] MULTIBLOCK_SHAPE = {
            {
                    {1},
                    {2}
            },
    };

    public MultiblockChair(Properties pProperties) {
        super(pProperties);
        this.registerDefaultState(this.defaultBlockState().setValue(OCCUPIED, false));
    }

    @Override
    public InteractionResult useWithoutItem(BlockState pState, Level pLevel, BlockPos pPos, Player pPlayer, BlockHitResult pHit) {
        if (!pLevel.isClientSide && pState.getValue(OCCUPIED) && !pPlayer.isShiftKeyDown()) {
            boolean hasSeatedChair = !pLevel.getEntitiesOfClass(
                    ChairEntity.class,
                    new AABB(pPos).inflate(0.0, 1.5, 0.0),
                    chair -> chair.isVehicle() && pPos.equals(chair.getChairPos())
            ).isEmpty();
            if (!hasSeatedChair) {
                pState = pState.setValue(OCCUPIED, false);
                pLevel.setBlock(pPos, pState, 2);
            }
        }
        if (!pState.getValue(OCCUPIED) && !pPlayer.isShiftKeyDown()){
            if (!pLevel.isClientSide) {
                pLevel.setBlock(pPos, pState.setValue(OCCUPIED, true), 2);
                Entity seat = new ChairEntity(EntityTypeRegistration.CHAIR_ENTITY.get(), pLevel, pPos);
                seat.setPos(pPos.getX() + .5, pPos.getY() - 1 + getSeatOffset(), pPos.getZ() + .5);
                pLevel.addFreshEntity(seat);
                pPlayer.startRiding(seat);
            }
            return InteractionResult.SUCCESS;
        }
        return InteractionResult.PASS;
    }

    @Override
    public void onRemove(BlockState pState, Level pLevel, BlockPos pPos, BlockState pNewState, boolean pMovedByPiston) {
        super.onRemove(pState, pLevel, pPos, pNewState, pMovedByPiston);
        if (!pLevel.isClientSide && !pState.is(pNewState.getBlock())) {
            List<ChairEntity> chairBlocks = pLevel.getEntitiesOfClass(
                    ChairEntity.class,
                    new AABB(pPos).inflate(0.0, 1.5, 0.0),
                    chair -> pPos.equals(chair.getChairPos())
            );
            for (ChairEntity chair : chairBlocks){
                chair.kill();
            }
        }
    }

    public float getSeatOffset(){
        return SEAT_OFFSET;
    }

    @Override
    public int[][][] getMultiblockShape() {
        return MULTIBLOCK_SHAPE;
    }

    @Override
    public IntegerProperty getMultiblockPart() {
        return MULTIBLOCK_PART;
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> pBuilder) {
        super.createBlockStateDefinition(pBuilder);
        pBuilder.add(OCCUPIED);

    }
}
