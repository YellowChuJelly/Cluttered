package net.redchujelly.cluttered.blocks.entity.neoforge;

import dev.architectury.registry.registries.RegistrySupplier;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.event.BlockEntityTypeAddBlocksEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.redchujelly.cluttered.blocks.entity.BlockEntityRegistration;
import net.redchujelly.cluttered.blocks.entity.CardboardBoxBlockEntity;
import net.redchujelly.cluttered.blocks.entity.CustomStorageBlockEntity;
import net.redchujelly.cluttered.blocks.entity.FridgeBlockEntity;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Supplier;


public class BlockEntityRegistrationImpl extends BlockEntityRegistration {

    public static RegistrySupplier<BlockEntityType<CustomStorageBlockEntity>> registerWithStorage(Supplier<Supplier<BlockEntityType<CustomStorageBlockEntity>>> type, int rows, RegistrySupplier<Block>[] block, String name){
        return BLOCK_ENTITIES.register(name,
                () -> BlockEntityType.Builder.of((blockPos, blockState) -> new CustomStorageBlockEntity(type.get().get(), blockPos, blockState, rows),
                                getBlockArrayFromSupplierArray(block))
                        .build(null));
    }

    public static RegistrySupplier<BlockEntityType<CustomStorageBlockEntity>> registerWithStorageAndSounds(Supplier<Supplier<BlockEntityType<CustomStorageBlockEntity>>> type, int rows, RegistrySupplier<Block>[] block, String name, SoundEvent openSound, SoundEvent closeSound){
        return BLOCK_ENTITIES.register(name, () -> BlockEntityType.Builder.of((blockPos, blockState) ->
                        new CustomStorageBlockEntity(type.get().get(), blockPos, blockState, rows, openSound, closeSound), getBlockArrayFromSupplierArray(block))
                .build(null));
    }

    public static RegistrySupplier<BlockEntityType<FridgeBlockEntity>> registerFridge(Supplier<Supplier<BlockEntityType<FridgeBlockEntity>>> type, int rows, RegistrySupplier<Block>[] block, String name){
        return BLOCK_ENTITIES.register(name, () -> BlockEntityType.Builder.of((blockPos, blockState) ->
                        new FridgeBlockEntity(type.get().get(), blockPos, blockState, rows), getBlockArrayFromSupplierArray(block))
                .build(null));
    }

    public static RegistrySupplier<BlockEntityType<CardboardBoxBlockEntity>> registerCardboardBox(Supplier<Supplier<BlockEntityType<CardboardBoxBlockEntity>>> type, int rows, RegistrySupplier<Block>[] block, String name){
        return BLOCK_ENTITIES.register(name, () -> BlockEntityType.Builder.of((blockPos, blockState) ->
                        new CardboardBoxBlockEntity(type.get().get(), blockPos, blockState, rows), getBlockArrayFromSupplierArray(block))
                .build(null));
    }

    private static Block[] getBlockArrayFromSupplierArray(RegistrySupplier<Block>[] blocklist){
        List<Block> listOfBlocks = new ArrayList<Block>(){};
        for (RegistrySupplier<Block> block:blocklist){
            listOfBlocks.add(block.get());
        }
        Block[] toReturn = new Block[listOfBlocks.size()];
        return listOfBlocks.toArray(toReturn);
    }

    public static void registerJukeboxValidBlocks(IEventBus eventBus){
        eventBus.addListener(BlockEntityRegistrationImpl::addBlocks);
    }

    public static void addBlocks(BlockEntityTypeAddBlocksEvent event) {
        event.modify(BlockEntityType.JUKEBOX, getBlockArrayFromSupplierArray(jukeboxes));
    }



    public static void init(){
        BLOCK_ENTITIES.register();

    }
}
