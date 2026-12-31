package net.redchujelly.cluttered.items.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.AttachedStemBlock;
import net.minecraft.world.level.block.BedBlock;
import net.minecraft.world.level.block.BigDripleafStemBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.DoorBlock;
import net.minecraft.world.level.block.piston.MovingPistonBlock;
import net.minecraft.world.level.block.piston.PistonBaseBlock;
import net.minecraft.world.level.block.piston.PistonHeadBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.redchujelly.cluttered.Cluttered;
import net.redchujelly.cluttered.blocks.custom.furniture.BracketBlock;
import net.redchujelly.cluttered.blocks.multiblock.MultiblockPlacer;
import net.redchujelly.cluttered.util.HandDrillCycleMap;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class HandDrillItem extends Item {
    public HandDrillItem(Properties pProperties) {
        super(pProperties);
    }

    private BlockState getNextBlock(BlockState block) {
        if (HandDrillCycleMap.BLOCK_CYCLE_MAP.containsKey(block.getBlock())) {
            return HandDrillCycleMap.BLOCK_CYCLE_MAP.get(block.getBlock()).defaultBlockState();
        }
        return null;
    }

    @Override
    public InteractionResult useOn(UseOnContext pContext) {
        Level level = pContext.getLevel();
        BlockPos pos = pContext.getClickedPos();
        Player player = pContext.getPlayer();
        BlockState state = level.getBlockState(pos);
        if (!canModifyBlock(level, pos, player, state, pContext.getClickedFace(), pContext.getItemInHand())) {
            return InteractionResult.PASS;
        }
        BlockState nextState = getNextBlock(state);
        if (player.isCrouching()){
            if (!canCrouchRotate(state)) {
                return InteractionResult.PASS;
            }
            if (state.getBlock() instanceof MultiblockPlacer || state.getBlock() instanceof BedBlock){
                return level.isClientSide ? InteractionResult.SUCCESS : InteractionResult.CONSUME;
            }
            if (state.getBlock() instanceof BracketBlock){
                if (!level.isClientSide) {
                    level.setBlock(pos, state.setValue(BracketBlock.OFFSET, !state.getValue(BracketBlock.OFFSET)), 2);
                    level.playSound(null, pos, SoundEvents.AXE_SCRAPE, SoundSource.BLOCKS);
                }
                return InteractionResult.SUCCESS;
            }
            if (state.hasProperty(BlockStateProperties.FACING)) {
                return facingRotation(state, level, pos) ? InteractionResult.SUCCESS : InteractionResult.PASS;
            }
            else if (state.hasProperty(BlockStateProperties.AXIS)) {
                if (!level.isClientSide) {
                    axisRotation(state, level, pos);
                }
                return InteractionResult.SUCCESS;
            }
            else if (state.hasProperty(BlockStateProperties.HORIZONTAL_FACING)) {
                return horizontalFacingRotation(state, level, pos) ? InteractionResult.SUCCESS : InteractionResult.PASS;
            }
            else if (state.hasProperty(BlockStateProperties.HORIZONTAL_AXIS)) {
                if (!level.isClientSide) {
                    horizontalAxisRotation(state, level, pos);
                }
                return InteractionResult.SUCCESS;
            }
            return InteractionResult.SUCCESS;
        }
        else if (nextState != null) {
            if(!level.isClientSide){
                if (state.getBlock() instanceof BracketBlock){
                    level.setBlock(pos, nextState.setValue(BracketBlock.IS_UP, state.getValue(BracketBlock.IS_UP)).setValue(BracketBlock.OFFSET, state.getValue(BracketBlock.OFFSET)).setValue(BracketBlock.FACING, state.getValue(BracketBlock.FACING)), 3);
                }
                else {
                    level.setBlock(pos, swapAxisAndFacing(state, nextState, pContext.getHorizontalDirection()), 3);
                }
                level.playSound(null, pos, SoundEvents.UI_STONECUTTER_TAKE_RESULT, SoundSource.BLOCKS);
            }
            return InteractionResult.SUCCESS;
        }
        return InteractionResult.PASS;
    }

    public static boolean canModifyBlock(Level level, BlockPos pos, @Nullable Player player, BlockState state,
                                         Direction clickedFace, ItemStack stack) {
        if (player == null || !player.mayBuild()) {
            return false;
        }
        if (!level.mayInteract(player, pos) || !player.mayUseItemAt(pos, clickedFace, stack)) {
            return false;
        }
        return state.getDestroySpeed(level, pos) >= 0.0F;
    }

    private static boolean canCrouchRotate(BlockState state) {
        Block block = state.getBlock();
        if (block instanceof DoorBlock
                || block instanceof PistonHeadBlock
                || block instanceof MovingPistonBlock
                || block instanceof AttachedStemBlock
                || block instanceof BigDripleafStemBlock) {
            return false;
        }
        if (state.hasProperty(BlockStateProperties.DOUBLE_BLOCK_HALF)
                || state.hasProperty(BlockStateProperties.BED_PART)) {
            return false;
        }
        if (block instanceof PistonBaseBlock
                && state.hasProperty(PistonBaseBlock.EXTENDED)
                && state.getValue(PistonBaseBlock.EXTENDED)) {
            return false;
        }
        if (state.hasBlockEntity() && !Cluttered.MOD_ID.equals(BuiltInRegistries.BLOCK.getKey(block).getNamespace())) {
            return false;
        }
        return true;
    }

    private static boolean facingRotation(BlockState state, Level level, BlockPos pos) {
        //Rotates a "facing" block in a cycle including up and down, skipping directions that cannot survive
        Direction facing = state.getValue(BlockStateProperties.FACING);
        for (int i = 0; i < 6; i++) {
            if (facing == Direction.WEST) {facing = Direction.UP;}
            else if (facing == Direction.UP) {facing = facing.getOpposite();}
            else if (facing == Direction.DOWN) {facing = Direction.NORTH;}
            else {facing = facing.getClockWise();}

            BlockState candidate = state.setValue(BlockStateProperties.FACING, facing);
            if (candidate != state && candidate.canSurvive(level, pos)) {
                if (!level.isClientSide) {
                    level.setBlock(pos, candidate, 2);
                    level.playSound(null, pos, SoundEvents.AXE_SCRAPE, SoundSource.BLOCKS);
                }
                return true;
            }
        }
        return false;
    }

    private static void axisRotation(BlockState state, Level level, BlockPos pos){
        //Rotates an "axis" block in a cycle including the Y axis
        Direction.Axis axis = state.getValue(BlockStateProperties.AXIS);
        if (axis == Direction.Axis.X) {axis = Direction.Axis.Y;}
        else if (axis == Direction.Axis.Y){axis = Direction.Axis.Z;}
        else axis = Direction.Axis.X;
        level.setBlock(pos, state.setValue(BlockStateProperties.AXIS, axis), 2);
        level.playSound(null, pos, SoundEvents.AXE_SCRAPE, SoundSource.BLOCKS);
    }

    private static boolean horizontalFacingRotation(BlockState state, Level level, BlockPos pos) {
        //Rotates a "horizontal facing" block in a cycle, skipping directions that cannot survive
        Direction facing = state.getValue(BlockStateProperties.HORIZONTAL_FACING);
        for (int i = 0; i < 4; i++) {
            facing = facing.getClockWise();
            BlockState candidate = state.setValue(BlockStateProperties.HORIZONTAL_FACING, facing);
            if (candidate != state && candidate.canSurvive(level, pos)) {
                if (!level.isClientSide) {
                    level.setBlock(pos, candidate, 2);
                    level.playSound(null, pos, SoundEvents.AXE_SCRAPE, SoundSource.BLOCKS);
                }
                return true;
            }
        }
        return false;
    }

    private static void horizontalAxisRotation(BlockState state, Level level, BlockPos pos){
        //Rotates a "horizontal axis" block in a cycle
        Direction.Axis axis = state.getValue(BlockStateProperties.HORIZONTAL_AXIS);
        if (axis == Direction.Axis.X) {axis = Direction.Axis.Z;}
        else axis = Direction.Axis.X;
        level.setBlock(pos, state.setValue(BlockStateProperties.HORIZONTAL_AXIS, axis), 2);
        level.playSound(null, pos, SoundEvents.AXE_SCRAPE, SoundSource.BLOCKS);
    }

    private BlockState swapAxisAndFacing(BlockState state, BlockState nextState, Direction playerFacing){
        if (state.hasProperty(BlockStateProperties.AXIS)) {
            Direction.Axis axis = state.getValue(BlockStateProperties.AXIS);
            if (nextState.hasProperty(BlockStateProperties.AXIS)) {return nextState.setValue(BlockStateProperties.AXIS, axis);}
            else if (nextState.hasProperty(BlockStateProperties.FACING)) {
                if (!axis.equals(Direction.Axis.Y)) {return nextState.setValue(BlockStateProperties.FACING, playerFacing);}
                else return nextState.setValue(BlockStateProperties.FACING, Direction.UP);}}
        else if (state.hasProperty(BlockStateProperties.FACING)) {
            Direction facing = state.getValue(BlockStateProperties.FACING);
            if (nextState.hasProperty(BlockStateProperties.FACING)) {return nextState.setValue(BlockStateProperties.FACING, facing);}
            else if (nextState.hasProperty(BlockStateProperties.AXIS)) {
                if (facing.equals(Direction.UP) || (facing.equals(Direction.DOWN))){return nextState.setValue(BlockStateProperties.AXIS, Direction.Axis.Y);}
                else if (facing.equals(Direction.NORTH) || facing.equals(Direction.SOUTH)) {return nextState.setValue(BlockStateProperties.AXIS, Direction.Axis.Z);}
                else return nextState.setValue(BlockStateProperties.AXIS, Direction.Axis.X);}
            else return nextState;}
        return nextState;
    }

    @Override
    public void appendHoverText(ItemStack itemStack, Item.TooltipContext tooltipContext, List<Component> list, TooltipFlag tooltipFlag) {
        list.add(Component.translatable("cluttered.hand_drill.tooltip"));

        super.appendHoverText(itemStack, tooltipContext, list, tooltipFlag);
    }
}
