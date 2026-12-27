package net.redchujelly.cluttered.entity.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;

public class ChairEntity extends Entity {

    //fixes for the pos and tick method from MomokoKoigakubo
    private BlockPos CHAIR_POS;
    private final Level CHAIR_LEVEL;

    public ChairEntity(EntityType<?> pEntityType, Level pLevel) {
        super(pEntityType, pLevel);
        CHAIR_POS = new BlockPos(0, 0, 0);
        CHAIR_LEVEL = pLevel;
    }
    public ChairEntity(EntityType<?> pEntityType, Level pLevel, BlockPos pos) {
        super(pEntityType, pLevel);
        CHAIR_POS = pos;
        CHAIR_LEVEL = pLevel;
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
    }

    @Override
    protected void readAdditionalSaveData(CompoundTag compoundTag) {
        CHAIR_POS = new BlockPos(
                compoundTag.getInt("ChairX"),
                compoundTag.getInt("ChairY"),
                compoundTag.getInt("ChairZ")
        );
    }

    @Override
    protected void addAdditionalSaveData(CompoundTag compoundTag) {
        compoundTag.putInt("ChairX", CHAIR_POS.getX());
        compoundTag.putInt("ChairY", CHAIR_POS.getY());
        compoundTag.putInt("ChairZ", CHAIR_POS.getZ());
    }

    @Override
    protected void removePassenger(Entity pPassenger) {
        this.teleportTo(this.getX(), this.getY() + 0.5f, this.getZ());
        super.removePassenger(pPassenger);
        kill();
    }

    @Override
    public void tick(){
        super.tick();
        if(!level().isClientSide){
            BlockState state = level().getBlockState(CHAIR_POS);
            if(getPassengers().isEmpty() || !state.hasProperty(BlockStateProperties.OCCUPIED)) {
                kill();
            }
        }
    }

    @Override
    public void kill() {
        BlockState chair = CHAIR_LEVEL.getBlockState(CHAIR_POS);
        if (chair.hasProperty(BlockStateProperties.OCCUPIED)) {
            this.teleportTo(this.getX(), this.getY() + 0.5f, this.getZ());
            CHAIR_LEVEL.setBlock(CHAIR_POS, chair.setValue(BlockStateProperties.OCCUPIED, false), 2);
        }
        super.kill();
    }

    @Override
    public void dismountTo(double pX, double pY, double pZ) {
        super.dismountTo(pX, pY, pZ);
    }

    @Override
    public boolean canBeCollidedWith() {
        return false;
    }

    @Override
    public boolean isInvisible() {
        return true;
    }

    @Override
    public boolean isNoGravity() {
        return true;
    }
}
