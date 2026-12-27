package net.redchujelly.cluttered.blocks.custom.furniture;

import dev.architectury.registry.registries.RegistrySupplier;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.redchujelly.cluttered.blocks.BlockRegistration;
import net.redchujelly.cluttered.sounds.SoundEventRegistration;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.Random;

public class PolaroidCameraBlock extends SmallFurnitureBlock{
    private static final VoxelShape SHAPE = Block.box(3,0,3,13,8,13);

    private static final List<RegistrySupplier<Block>> OUTPUT_LIST = List.of(
            BlockRegistration.POLAROIDS_A,
            BlockRegistration.POLAROIDS_B,
            BlockRegistration.POLAROIDS_C
    );

    public PolaroidCameraBlock(Properties pProperties) {
        super(pProperties);
    }

    @Override
    public VoxelShape getShape(BlockState pState, BlockGetter pLevel, BlockPos pPos, CollisionContext pContext) {
        return SHAPE;
    }

    @Override
    public void appendHoverText(ItemStack itemStack, Item.TooltipContext tooltipContext, List<Component> list, TooltipFlag tooltipFlag) {
        list.add(Component.translatable("cluttered.polaroid_camera.tooltip"));

        super.appendHoverText(itemStack, tooltipContext, list, tooltipFlag);
    }

    @Override
    protected ItemInteractionResult useItemOn(ItemStack itemStack, BlockState blockState, Level level, BlockPos blockPos, Player player, InteractionHand interactionHand, BlockHitResult blockHitResult) {
        if (itemStack.is(Items.PAPER)){
            if (!level.isClientSide){
                itemStack.shrink(1);
                Random r = new Random();
                int rand = r.nextInt(0,OUTPUT_LIST.size());
                Item polaroid = OUTPUT_LIST.get(rand).get().asItem();
                popResource(level, blockPos, new ItemStack(polaroid, 1));
                level.playSound(null, blockPos, SoundEventRegistration.POLAROID_FLASH.get(), SoundSource.BLOCKS);
            }
            return ItemInteractionResult.SUCCESS;
        }
        return ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
    }

}
