package net.redchujelly.cluttered.blocks;

import dev.architectury.injectables.annotations.ExpectPlatform;
import dev.architectury.registry.registries.DeferredRegister;
import dev.architectury.registry.registries.RegistrySupplier;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.WoodType;
import net.redchujelly.cluttered.Cluttered;
import net.redchujelly.cluttered.blocks.custom.*;
import net.redchujelly.cluttered.blocks.custom.food.BerryCakeBlock;
import net.redchujelly.cluttered.blocks.custom.food.HeartCakeBlock;
import net.redchujelly.cluttered.blocks.custom.food.PastryBlock;
import net.redchujelly.cluttered.blocks.custom.food.PastryPlateBlock;
import net.redchujelly.cluttered.blocks.custom.furniture.*;
import net.redchujelly.cluttered.blocks.custom.furniture.storage.*;
import net.redchujelly.cluttered.blocks.multiblock.*;
import net.redchujelly.cluttered.blocks.multiblock.storage.*;
import net.redchujelly.cluttered.util.ClutteredWoodTypes;
import net.redchujelly.cluttered.world.tree.*;

import java.util.HashMap;
import java.util.function.Supplier;

public class BlockRegistration {
    public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(Cluttered.MOD_ID, Registries.BLOCK);
    protected static final DeferredRegister<Item> BLOCK_ITEMS = DeferredRegister.create(Cluttered.MOD_ID, Registries.ITEM);

    public static final HashMap<RegistrySupplier<Block>, Integer> FUEL_BLOCKS = new HashMap<>();

    //WILLOW WOODSET
    public static final RegistrySupplier<Block> WILLOW_LOG = registerFuelBlock("willow_log",
            () -> new CustomLogLikeBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LOG).mapColor(DyeColor.PURPLE)), 300);
    public static final RegistrySupplier<Block> STRIPPED_WILLOW_LOG = registerFuelBlock("stripped_willow_log",
            () -> new CustomLogLikeBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.STRIPPED_OAK_LOG).mapColor(DyeColor.PURPLE)), 300);
    public static final RegistrySupplier<Block> WILLOW_WOOD = registerFuelBlock("willow_wood",
            () -> new CustomLogLikeBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WOOD).mapColor(DyeColor.PURPLE)), 300);
    public static final RegistrySupplier<Block> STRIPPED_WILLOW_WOOD = registerFuelBlock("stripped_willow_wood",
            () -> new CustomLogLikeBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.STRIPPED_OAK_WOOD).mapColor(DyeColor.PURPLE)), 300);
    public static final RegistrySupplier<Block> WILLOW_PLANKS = registerFuelBlock("willow_planks",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(DyeColor.PURPLE)), 300);
    public static final RegistrySupplier<Block> WILLOW_SLAB = registerFuelBlock("willow_slab",
            () -> new CustomWoodSlabBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_SLAB).mapColor(DyeColor.PURPLE)), 150);
    public static final RegistrySupplier<Block> WILLOW_STAIRS = registerFuelBlock("willow_stairs",
            () -> new CustomWoodStairs(BlockRegistration.WILLOW_PLANKS.get().defaultBlockState(),
                    BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_STAIRS).mapColor(DyeColor.PURPLE)), 300);
    public static final RegistrySupplier<Block> WILLOW_FENCE = registerFuelBlock("willow_fence",
            () -> new CustomWoodFenceBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_FENCE).mapColor(DyeColor.PURPLE)), 300);
    public static final RegistrySupplier<Block> WILLOW_FENCE_GATE = registerFuelBlock("willow_fence_gate",
            () -> new CustomWoodFenceGate( WoodType.OAK, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_FENCE_GATE).mapColor(DyeColor.PURPLE)), 300);
    public static final RegistrySupplier<Block> WILLOW_LOG_DOOR = registerFuelBlock("willow_log_door",
            () -> new DoorBlock(BlockSetType.OAK, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_DOOR).mapColor(DyeColor.PURPLE)), 300);
    public static final RegistrySupplier<Block> WILLOW_GARDEN_DOOR = registerFuelBlock("willow_garden_door",
            () -> new DoorBlock(BlockSetType.OAK, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_DOOR).mapColor(DyeColor.PURPLE)), 300);
    public static final RegistrySupplier<Block> WILLOW_DOOR = registerFuelBlock("willow_door",
            () -> new DoorBlock(BlockSetType.OAK, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_DOOR).mapColor(DyeColor.PURPLE)), 300);
    public static final RegistrySupplier<Block> WILLOW_TRAPDOOR = registerFuelBlock("willow_trapdoor",
            () -> new TrapDoorBlock(BlockSetType.OAK, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_TRAPDOOR).mapColor(DyeColor.PURPLE)), 300);
    public static final RegistrySupplier<Block> WILLOW_BUTTON = registerFuelBlock("willow_button",
            () -> new ButtonBlock(BlockSetType.OAK, 30, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_BUTTON).mapColor(DyeColor.PURPLE)), 100);
    public static final RegistrySupplier<Block> WILLOW_PRESSURE_PLATE = registerFuelBlock("willow_pressure_plate",
            () -> new PressurePlateBlock(BlockSetType.OAK, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_BUTTON).mapColor(DyeColor.PURPLE)), 300);
    public static final RegistrySupplier<Block> WILLOW_LEAVES = registerBlock("willow_leaves",
            () -> new LeavesBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LEAVES).mapColor(DyeColor.PURPLE)));
    public static final RegistrySupplier<Block> WILLOW_VINES = registerBlock("willow_vines",
            () -> new WillowVinesBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.VINE).mapColor(DyeColor.PURPLE)));

    public static final RegistrySupplier<Block> WILLOW_SIGN = BLOCKS.register("willow_sign",
            () -> new CustomStandingSignBlock(ClutteredWoodTypes.WILLOW, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_SIGN).mapColor(DyeColor.PURPLE)));
    public static final RegistrySupplier<Block> WILLOW_WALL_SIGN = BLOCKS.register("willow_wall_sign",
            () -> new CustomWallSignBlock(ClutteredWoodTypes.WILLOW, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WALL_SIGN).mapColor(DyeColor.PURPLE)));
    public static final RegistrySupplier<Block> WILLOW_HANGING_SIGN = BLOCKS.register("willow_hanging_sign",
            () -> new CustomHangingSignBlock(ClutteredWoodTypes.WILLOW, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_HANGING_SIGN).mapColor(DyeColor.PURPLE)));
    public static final RegistrySupplier<Block> WILLOW_WALL_HANGING_SIGN = BLOCKS.register("willow_wall_hanging_sign",
            () -> new CustomWallHangingSignBlock(ClutteredWoodTypes.WILLOW, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WALL_HANGING_SIGN).mapColor(DyeColor.PURPLE)));


    public static final RegistrySupplier<Block> WILLOW_SAPLING = registerFuelBlock("willow_sapling",
            () -> new SaplingBlock(ClutteredTreeGrowers.WILLOW, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_SAPLING).mapColor(DyeColor.PURPLE)), 100);
    public static final RegistrySupplier<Block> POTTED_WILLOW_SAPLING = BLOCKS.register("potted_willow_sapling",
            () -> new FlowerPotBlock(BlockRegistration.WILLOW_SAPLING.get(), BlockBehaviour.Properties.ofFullCopy(Blocks.POTTED_BIRCH_SAPLING)));

    //FLOWERING WILLOW
    public static final RegistrySupplier<Block> WILLOW_BOOKSHELF_BLACK_CAT = registerFuelBlock("willow_bookshelf_black_cat",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BOOKSHELF).mapColor(DyeColor.PURPLE)), 300);
    public static final RegistrySupplier<Block> WILLOW_BOOKSHELF_CALICO_CAT = registerFuelBlock("willow_bookshelf_calico_cat",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BOOKSHELF).mapColor(DyeColor.PURPLE)), 300);
    public static final RegistrySupplier<Block> WILLOW_BOOKSHELF_COBWEB = registerFuelBlock("willow_bookshelf_cobweb",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BOOKSHELF).mapColor(DyeColor.PURPLE)), 300);
    public static final RegistrySupplier<Block> WILLOW_BOOKSHELF_BOTTLES = registerFuelBlock("willow_bookshelf_bottles",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BOOKSHELF).mapColor(DyeColor.PURPLE)), 300);
    public static final RegistrySupplier<Block> WILLOW_BOOKSHELF_VASE = registerFuelBlock("willow_bookshelf_vase",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BOOKSHELF).mapColor(DyeColor.PURPLE)), 300);
    public static final RegistrySupplier<Block> WILLOW_WINDOW = registerBlock("willow_window",
            () -> new CustomGlassBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS).mapColor(DyeColor.PURPLE).noOcclusion()));
    public static final RegistrySupplier<Block> WILLOW_WINDOW_PANE = registerBlock("willow_window_pane",
            () -> new IronBarsBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS_PANE).mapColor(DyeColor.PURPLE).noOcclusion()));

    public static final RegistrySupplier<Block> FLOWERING_WILLOW_LOG = registerFuelBlock("flowering_willow_log",
            () -> new CustomLogLikeBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LOG).mapColor(DyeColor.PURPLE)), 300);
    public static final RegistrySupplier<Block> STRIPPED_FLOWERING_WILLOW_LOG = registerFuelBlock("stripped_flowering_willow_log",
            () -> new CustomLogLikeBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LOG).mapColor(DyeColor.PURPLE)), 300);
    public static final RegistrySupplier<Block> FLOWERING_WILLOW_WOOD = registerFuelBlock("flowering_willow_wood",
            () -> new CustomLogLikeBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LOG).mapColor(DyeColor.PURPLE)), 300);
    public static final RegistrySupplier<Block> STRIPPED_FLOWERING_WILLOW_WOOD = registerFuelBlock("stripped_flowering_willow_wood",
            () -> new CustomLogLikeBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LOG).mapColor(DyeColor.PURPLE)), 300);
    public static final RegistrySupplier<Block> FLOWERING_WILLOW_PLANKS = registerFuelBlock("flowering_willow_planks",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(DyeColor.PURPLE)), 300);
    public static final RegistrySupplier<Block> FLOWERING_WILLOW_SLAB = registerFuelBlock("flowering_willow_slab",
            () -> new CustomWoodSlabBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_SLAB).mapColor(DyeColor.PURPLE)), 150);
    public static final RegistrySupplier<Block> FLOWERING_WILLOW_STAIRS = registerFuelBlock("flowering_willow_stairs",
            () -> new CustomWoodStairs(BlockRegistration.FLOWERING_WILLOW_PLANKS.get().defaultBlockState(),
                    BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_STAIRS).mapColor(DyeColor.PURPLE)), 300);
    public static final RegistrySupplier<Block> FLOWERING_WILLOW_FENCE = registerFuelBlock("flowering_willow_fence",
            () -> new CustomWoodFenceBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_FENCE).mapColor(DyeColor.PURPLE)), 300);
    public static final RegistrySupplier<Block> FLOWERING_WILLOW_FENCE_GATE = registerFuelBlock("flowering_willow_fence_gate",
            () -> new CustomWoodFenceGate(WoodType.OAK, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_FENCE_GATE).mapColor(DyeColor.PURPLE)), 300);
    public static final RegistrySupplier<Block> FLOWERING_WILLOW_DOOR = registerFuelBlock("flowering_willow_door",
            () -> new DoorBlock(BlockSetType.OAK, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_DOOR).mapColor(DyeColor.PURPLE)), 300);
    public static final RegistrySupplier<Block> FLOWERING_WILLOW_TRAPDOOR = registerFuelBlock("flowering_willow_trapdoor",
            () -> new TrapDoorBlock(BlockSetType.OAK, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_TRAPDOOR).mapColor(DyeColor.PURPLE)), 300);
    public static final RegistrySupplier<Block> FLOWERING_WILLOW_BUTTON = registerFuelBlock("flowering_willow_button",
            () -> new ButtonBlock(BlockSetType.OAK, 30, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_BUTTON).mapColor(DyeColor.PURPLE)), 100);
    public static final RegistrySupplier<Block> FLOWERING_WILLOW_PRESSURE_PLATE = registerFuelBlock("flowering_willow_pressure_plate",
            () -> new PressurePlateBlock(BlockSetType.OAK, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_BUTTON).mapColor(DyeColor.PURPLE)), 300);
    public static final RegistrySupplier<Block> FLOWERING_WILLOW_LEAVES = registerBlock("flowering_willow_leaves",
            () -> new LeavesBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LEAVES).mapColor(DyeColor.PURPLE)));
    public static final RegistrySupplier<Block> FLOWERING_WILLOW_WINDOW = registerBlock("flowering_willow_window",
            () -> new CustomGlassBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS).mapColor(DyeColor.PURPLE).noOcclusion()));
    public static final RegistrySupplier<Block> FLOWERING_WILLOW_WINDOW_PANE = registerBlock("flowering_willow_window_pane",
            () -> new IronBarsBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS_PANE).mapColor(DyeColor.PURPLE).noOcclusion()));

    public static final RegistrySupplier<Block> FLOWERING_WILLOW_SIGN = BLOCKS.register("flowering_willow_sign",
            () -> new CustomStandingSignBlock(ClutteredWoodTypes.FLOWERING_WILLOW, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_SIGN).mapColor(DyeColor.PURPLE)));
    public static final RegistrySupplier<Block> FLOWERING_WILLOW_WALL_SIGN = BLOCKS.register("flowering_willow_wall_sign",
            () -> new CustomWallSignBlock(ClutteredWoodTypes.FLOWERING_WILLOW, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WALL_SIGN).mapColor(DyeColor.PURPLE)));
    public static final RegistrySupplier<Block> FLOWERING_WILLOW_HANGING_SIGN = BLOCKS.register("flowering_willow_hanging_sign",
            () -> new CustomHangingSignBlock(ClutteredWoodTypes.FLOWERING_WILLOW, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_HANGING_SIGN).mapColor(DyeColor.PURPLE)));
    public static final RegistrySupplier<Block> FLOWERING_WILLOW_WALL_HANGING_SIGN = BLOCKS.register("flowering_willow_wall_hanging_sign",
            () -> new CustomWallHangingSignBlock(ClutteredWoodTypes.FLOWERING_WILLOW, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WALL_HANGING_SIGN).mapColor(DyeColor.PURPLE)));


    //POPLAR
    public static final RegistrySupplier<Block> POPLAR_LOG = registerFuelBlock("poplar_log",
            () -> new CustomLogLikeBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LOG).mapColor(DyeColor.YELLOW)), 300);
    public static final RegistrySupplier<Block> STRIPPED_POPLAR_LOG = registerFuelBlock("stripped_poplar_log",
            () -> new CustomLogLikeBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LOG).mapColor(DyeColor.YELLOW)), 300);
    public static final RegistrySupplier<Block> POPLAR_WOOD = registerFuelBlock("poplar_wood",
            () -> new CustomLogLikeBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LOG).mapColor(DyeColor.YELLOW)), 300);
    public static final RegistrySupplier<Block> STRIPPED_POPLAR_WOOD = registerFuelBlock("stripped_poplar_wood",
            () -> new CustomLogLikeBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LOG).mapColor(DyeColor.YELLOW)), 300);
    public static final RegistrySupplier<Block> POPLAR_PLANKS = registerFuelBlock("poplar_planks",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(DyeColor.YELLOW)), 300);
    public static final RegistrySupplier<Block> POPLAR_SLAB = registerFuelBlock("poplar_slab",
            () -> new CustomWoodSlabBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_SLAB).mapColor(DyeColor.YELLOW)), 150);
    public static final RegistrySupplier<Block> POPLAR_STAIRS = registerFuelBlock("poplar_stairs",
            () -> new CustomWoodStairs(BlockRegistration.POPLAR_PLANKS.get().defaultBlockState(),
                    BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_STAIRS).mapColor(DyeColor.YELLOW)), 300);
    public static final RegistrySupplier<Block> POPLAR_FENCE = registerFuelBlock("poplar_fence",
            () -> new CustomWoodFenceBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_FENCE).mapColor(DyeColor.YELLOW)), 300);
    public static final RegistrySupplier<Block> POPLAR_FENCE_GATE = registerFuelBlock("poplar_fence_gate",
            () -> new CustomWoodFenceGate(WoodType.OAK, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_FENCE_GATE).mapColor(DyeColor.YELLOW)), 300);
    public static final RegistrySupplier<Block> POPLAR_DOOR = registerFuelBlock("poplar_door",
            () -> new DoorBlock(BlockSetType.OAK, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_DOOR).mapColor(DyeColor.YELLOW)), 300);
    public static final RegistrySupplier<Block> POPLAR_TRAPDOOR = registerFuelBlock("poplar_trapdoor",
            () -> new TrapDoorBlock(BlockSetType.OAK, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_TRAPDOOR).mapColor(DyeColor.YELLOW)), 300);
    public static final RegistrySupplier<Block> POPLAR_BUTTON = registerFuelBlock("poplar_button",
            () -> new ButtonBlock(BlockSetType.OAK, 30, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_BUTTON).mapColor(DyeColor.YELLOW)), 100);
    public static final RegistrySupplier<Block> POPLAR_PRESSURE_PLATE = registerFuelBlock("poplar_pressure_plate",
            () -> new PressurePlateBlock(BlockSetType.OAK, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_BUTTON).mapColor(DyeColor.YELLOW)), 300);
    public static final RegistrySupplier<Block> POPLAR_BOOKSHELF = registerFuelBlock("poplar_bookshelf",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BOOKSHELF).mapColor(DyeColor.YELLOW)), 300);
    public static final RegistrySupplier<Block> POPLAR_WINDOW = registerBlock("poplar_window",
            () -> new CustomGlassBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS).mapColor(DyeColor.YELLOW).noOcclusion()));
    public static final RegistrySupplier<Block> POPLAR_WINDOW_PANE = registerBlock("poplar_window_pane",
            () -> new IronBarsBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS_PANE).mapColor(DyeColor.YELLOW).noOcclusion()));
    public static final RegistrySupplier<Block> POPLAR_LEAVES = registerBlock("poplar_leaves",
            () -> new LeavesBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LEAVES).mapColor(DyeColor.YELLOW)));
    public static final RegistrySupplier<Block> POPLAR_SAPLING = registerFuelBlock("poplar_sapling",
            () -> new SaplingBlock(ClutteredTreeGrowers.POPLAR, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_SAPLING).mapColor(DyeColor.YELLOW)), 100);
    public static final RegistrySupplier<Block> POTTED_POPLAR_SAPLING = BLOCKS.register("potted_poplar_sapling",
            () -> new FlowerPotBlock(BlockRegistration.POPLAR_SAPLING.get(), BlockBehaviour.Properties.ofFullCopy(Blocks.POTTED_BIRCH_SAPLING)));

    public static final RegistrySupplier<Block> POPLAR_SIGN = BLOCKS.register("poplar_sign",
            () -> new CustomStandingSignBlock(ClutteredWoodTypes.POPLAR, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_SIGN).mapColor(DyeColor.YELLOW)));
    public static final RegistrySupplier<Block> POPLAR_WALL_SIGN = BLOCKS.register("poplar_wall_sign",
            () -> new CustomWallSignBlock(ClutteredWoodTypes.POPLAR, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WALL_SIGN).mapColor(DyeColor.YELLOW)));
    public static final RegistrySupplier<Block> POPLAR_HANGING_SIGN = BLOCKS.register("poplar_hanging_sign",
            () -> new CustomHangingSignBlock(ClutteredWoodTypes.POPLAR, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_HANGING_SIGN).mapColor(DyeColor.YELLOW)));
    public static final RegistrySupplier<Block> POPLAR_WALL_HANGING_SIGN = BLOCKS.register("poplar_wall_hanging_sign",
            () -> new CustomWallHangingSignBlock(ClutteredWoodTypes.POPLAR, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WALL_HANGING_SIGN).mapColor(DyeColor.YELLOW)));


    //FLOWERING POPLAR
    public static final RegistrySupplier<Block> FLOWERING_POPLAR_LOG = registerFuelBlock("flowering_poplar_log",
            () -> new CustomLogLikeBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LOG).mapColor(DyeColor.PINK)), 300);
    public static final RegistrySupplier<Block> STRIPPED_FLOWERING_POPLAR_LOG = registerFuelBlock("stripped_flowering_poplar_log",
            () -> new CustomLogLikeBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LOG).mapColor(DyeColor.PINK)), 300);
    public static final RegistrySupplier<Block> FLOWERING_POPLAR_WOOD = registerFuelBlock("flowering_poplar_wood",
            () -> new CustomLogLikeBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LOG).mapColor(DyeColor.PINK)), 300);
    public static final RegistrySupplier<Block> STRIPPED_FLOWERING_POPLAR_WOOD = registerFuelBlock("stripped_flowering_poplar_wood",
            () -> new CustomLogLikeBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LOG).mapColor(DyeColor.PINK)), 300);
    public static final RegistrySupplier<Block> FLOWERING_POPLAR_PLANKS = registerFuelBlock("flowering_poplar_planks",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(DyeColor.PINK)), 300);
    public static final RegistrySupplier<Block> FLOWERING_POPLAR_SLAB = registerFuelBlock("flowering_poplar_slab",
            () -> new CustomWoodSlabBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_SLAB).mapColor(DyeColor.PINK)), 150);
    public static final RegistrySupplier<Block> FLOWERING_POPLAR_STAIRS = registerFuelBlock("flowering_poplar_stairs",
            () -> new CustomWoodStairs(BlockRegistration.FLOWERING_POPLAR_PLANKS.get().defaultBlockState(),
                    BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_STAIRS).mapColor(DyeColor.PINK)), 300);
    public static final RegistrySupplier<Block> FLOWERING_POPLAR_FENCE = registerFuelBlock("flowering_poplar_fence",
            () -> new CustomWoodFenceBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_FENCE).mapColor(DyeColor.PINK)), 300);
    public static final RegistrySupplier<Block> FLOWERING_POPLAR_FENCE_GATE = registerFuelBlock("flowering_poplar_fence_gate",
            () -> new CustomWoodFenceGate(WoodType.OAK, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_FENCE_GATE).mapColor(DyeColor.PINK)), 300);
    public static final RegistrySupplier<Block> FLOWERING_POPLAR_DOOR = registerFuelBlock("flowering_poplar_door",
            () -> new DoorBlock(BlockSetType.OAK, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_DOOR).mapColor(DyeColor.PINK)), 300);
    public static final RegistrySupplier<Block> FLOWERING_POPLAR_TRAPDOOR = registerFuelBlock("flowering_poplar_trapdoor",
            () -> new TrapDoorBlock(BlockSetType.OAK, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_TRAPDOOR).mapColor(DyeColor.PINK)), 300);
    public static final RegistrySupplier<Block> FLOWERING_POPLAR_BUTTON = registerFuelBlock("flowering_poplar_button",
            () -> new ButtonBlock(BlockSetType.OAK, 30, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_BUTTON).mapColor(DyeColor.PINK)), 100);
    public static final RegistrySupplier<Block> FLOWERING_POPLAR_PRESSURE_PLATE = registerFuelBlock("flowering_poplar_pressure_plate",
            () -> new PressurePlateBlock(BlockSetType.OAK, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_BUTTON).mapColor(DyeColor.PINK)), 300);
    public static final RegistrySupplier<Block> FLOWERING_POPLAR_BOOKSHELF = registerFuelBlock("flowering_poplar_bookshelf",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BOOKSHELF).mapColor(DyeColor.PINK)), 300);
    public static final RegistrySupplier<Block> FLOWERING_POPLAR_WINDOW = registerBlock("flowering_poplar_window",
            () -> new CustomGlassBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS).mapColor(DyeColor.PINK).noOcclusion()));
    public static final RegistrySupplier<Block> FLOWERING_POPLAR_WINDOW_PANE = registerBlock("flowering_poplar_window_pane",
            () -> new IronBarsBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS_PANE).mapColor(DyeColor.PINK).noOcclusion()));
    public static final RegistrySupplier<Block> FLOWERING_POPLAR_LEAVES = registerBlock("flowering_poplar_leaves",
            () -> new LeavesBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LEAVES).mapColor(DyeColor.PINK)));

    public static final RegistrySupplier<Block> FLOWERING_POPLAR_SIGN = BLOCKS.register("flowering_poplar_sign",
            () -> new CustomStandingSignBlock(ClutteredWoodTypes.FLOWERING_POPLAR, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_SIGN).mapColor(DyeColor.YELLOW)));
    public static final RegistrySupplier<Block> FLOWERING_POPLAR_WALL_SIGN = BLOCKS.register("flowering_poplar_wall_sign",
            () -> new CustomWallSignBlock(ClutteredWoodTypes.FLOWERING_POPLAR, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WALL_SIGN).mapColor(DyeColor.YELLOW)));
    public static final RegistrySupplier<Block> FLOWERING_POPLAR_HANGING_SIGN = BLOCKS.register("flowering_poplar_hanging_sign",
            () -> new CustomHangingSignBlock(ClutteredWoodTypes.FLOWERING_POPLAR, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_HANGING_SIGN).mapColor(DyeColor.YELLOW)));
    public static final RegistrySupplier<Block> FLOWERING_POPLAR_WALL_HANGING_SIGN = BLOCKS.register("flowering_poplar_wall_hanging_sign",
            () -> new CustomWallHangingSignBlock(ClutteredWoodTypes.FLOWERING_POPLAR, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WALL_HANGING_SIGN).mapColor(DyeColor.YELLOW)));

    //CRABAPPLE
    public static final RegistrySupplier<Block> CRABAPPLE_LOG = registerFuelBlock("crabapple_log",
            () -> new CustomLogLikeBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LOG).mapColor(DyeColor.PINK)), 300);
    public static final RegistrySupplier<Block> STRIPPED_CRABAPPLE_LOG = registerFuelBlock("stripped_crabapple_log",
            () -> new CustomLogLikeBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LOG).mapColor(DyeColor.PINK)), 300);
    public static final RegistrySupplier<Block> CRABAPPLE_WOOD = registerFuelBlock("crabapple_wood",
            () -> new CustomLogLikeBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LOG).mapColor(DyeColor.PINK)), 300);
    public static final RegistrySupplier<Block> STRIPPED_CRABAPPLE_WOOD = registerFuelBlock("stripped_crabapple_wood",
            () -> new CustomLogLikeBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LOG).mapColor(DyeColor.PINK)), 300);
    public static final RegistrySupplier<Block> CRABAPPLE_PLANKS = registerFuelBlock("crabapple_planks",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(DyeColor.PINK)), 300);
    public static final RegistrySupplier<Block> CRABAPPLE_SLAB = registerFuelBlock("crabapple_slab",
            () -> new CustomWoodSlabBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_SLAB).mapColor(DyeColor.PINK)), 150);
    public static final RegistrySupplier<Block> CRABAPPLE_STAIRS = registerFuelBlock("crabapple_stairs",
            () -> new CustomWoodStairs(BlockRegistration.CRABAPPLE_PLANKS.get().defaultBlockState(),
                    BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_STAIRS).mapColor(DyeColor.PINK)), 300);
    public static final RegistrySupplier<Block> CRABAPPLE_FENCE = registerFuelBlock("crabapple_fence",
            () -> new CustomWoodFenceBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_FENCE).mapColor(DyeColor.PINK)), 300);
    public static final RegistrySupplier<Block> CRABAPPLE_FENCE_GATE = registerFuelBlock("crabapple_fence_gate",
            () -> new CustomWoodFenceGate(WoodType.OAK, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_FENCE_GATE).mapColor(DyeColor.PINK)), 300);
    public static final RegistrySupplier<Block> CRABAPPLE_DOOR = registerFuelBlock("crabapple_door",
            () -> new DoorBlock(BlockSetType.OAK, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_DOOR).mapColor(DyeColor.PINK)), 300);
    public static final RegistrySupplier<Block> CRABAPPLE_TRAPDOOR = registerFuelBlock("crabapple_trapdoor",
            () -> new TrapDoorBlock(BlockSetType.OAK, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_TRAPDOOR).mapColor(DyeColor.PINK)), 300);
    public static final RegistrySupplier<Block> CRABAPPLE_BUTTON = registerFuelBlock("crabapple_button",
            () -> new ButtonBlock(BlockSetType.OAK, 30, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_BUTTON).mapColor(DyeColor.PINK)), 100);
    public static final RegistrySupplier<Block> CRABAPPLE_PRESSURE_PLATE = registerFuelBlock("crabapple_pressure_plate",
            () -> new PressurePlateBlock(BlockSetType.OAK, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_BUTTON).mapColor(DyeColor.PINK)), 300);
    public static final RegistrySupplier<Block> CRABAPPLE_BOOKSHELF = registerFuelBlock("crabapple_bookshelf",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BOOKSHELF).mapColor(DyeColor.PINK)), 300);
    public static final RegistrySupplier<Block> CRABAPPLE_WINDOW = registerBlock("crabapple_window",
            () -> new CustomGlassBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS).mapColor(DyeColor.PINK).noOcclusion()));
    public static final RegistrySupplier<Block> CRABAPPLE_WINDOW_PANE = registerBlock("crabapple_window_pane",
            () -> new IronBarsBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS_PANE).mapColor(DyeColor.PINK).noOcclusion()));
    public static final RegistrySupplier<Block> CRABAPPLE_LEAVES = registerBlock("crabapple_leaves",
            () -> new LeavesBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LEAVES).mapColor(DyeColor.PINK)));
    public static final RegistrySupplier<Block> CRABAPPLE_SAPLING = registerFuelBlock("crabapple_sapling",
            () -> new SaplingBlock(ClutteredTreeGrowers.CRABAPPLE, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_SAPLING).mapColor(DyeColor.PINK)), 100);
    public static final RegistrySupplier<Block> POTTED_CRABAPPLE_SAPLING = BLOCKS.register("potted_crabapple_sapling",
            () -> new FlowerPotBlock(BlockRegistration.CRABAPPLE_SAPLING.get(), BlockBehaviour.Properties.ofFullCopy(Blocks.POTTED_BIRCH_SAPLING)));

    public static final RegistrySupplier<Block> CRABAPPLE_SIGN = BLOCKS.register("crabapple_sign",
            () -> new CustomStandingSignBlock(ClutteredWoodTypes.CRABAPPLE, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_SIGN).mapColor(DyeColor.PINK)));
    public static final RegistrySupplier<Block> CRABAPPLE_WALL_SIGN = BLOCKS.register("crabapple_wall_sign",
            () -> new CustomWallSignBlock(ClutteredWoodTypes.CRABAPPLE, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WALL_SIGN).mapColor(DyeColor.PINK)));
    public static final RegistrySupplier<Block> CRABAPPLE_HANGING_SIGN = BLOCKS.register("crabapple_hanging_sign",
            () -> new CustomHangingSignBlock(ClutteredWoodTypes.CRABAPPLE, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_HANGING_SIGN).mapColor(DyeColor.PINK)));
    public static final RegistrySupplier<Block> CRABAPPLE_WALL_HANGING_SIGN = BLOCKS.register("crabapple_wall_hanging_sign",
            () -> new CustomWallHangingSignBlock(ClutteredWoodTypes.CRABAPPLE, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WALL_HANGING_SIGN).mapColor(DyeColor.PINK)));


    //FLOWERING CRABAPPLE
    public static final RegistrySupplier<Block> FLOWERING_CRABAPPLE_LOG = registerFuelBlock("flowering_crabapple_log",
            () -> new CustomLogLikeBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LOG).mapColor(DyeColor.PINK)), 300);
    public static final RegistrySupplier<Block> STRIPPED_FLOWERING_CRABAPPLE_LOG = registerFuelBlock("stripped_flowering_crabapple_log",
            () -> new CustomLogLikeBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LOG).mapColor(DyeColor.PINK)), 300);
    public static final RegistrySupplier<Block> FLOWERING_CRABAPPLE_WOOD = registerFuelBlock("flowering_crabapple_wood",
            () -> new CustomLogLikeBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LOG).mapColor(DyeColor.PINK)), 300);
    public static final RegistrySupplier<Block> STRIPPED_FLOWERING_CRABAPPLE_WOOD = registerFuelBlock("stripped_flowering_crabapple_wood",
            () -> new CustomLogLikeBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LOG).mapColor(DyeColor.PINK)), 300);
    public static final RegistrySupplier<Block> FLOWERING_CRABAPPLE_PLANKS = registerFuelBlock("flowering_crabapple_planks",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(DyeColor.PINK)), 300);
    public static final RegistrySupplier<Block> FLOWERING_CRABAPPLE_SLAB = registerFuelBlock("flowering_crabapple_slab",
            () -> new CustomWoodSlabBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_SLAB).mapColor(DyeColor.PINK)), 150);
    public static final RegistrySupplier<Block> FLOWERING_CRABAPPLE_STAIRS = registerFuelBlock("flowering_crabapple_stairs",
            () -> new CustomWoodStairs(BlockRegistration.FLOWERING_CRABAPPLE_PLANKS.get().defaultBlockState(),
                    BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_STAIRS).mapColor(DyeColor.PINK)), 300);
    public static final RegistrySupplier<Block> FLOWERING_CRABAPPLE_FENCE = registerFuelBlock("flowering_crabapple_fence",
            () -> new CustomWoodFenceBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_FENCE).mapColor(DyeColor.PINK)), 300);
    public static final RegistrySupplier<Block> FLOWERING_CRABAPPLE_FENCE_GATE = registerFuelBlock("flowering_crabapple_fence_gate",
            () -> new CustomWoodFenceGate(WoodType.OAK, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_FENCE_GATE).mapColor(DyeColor.PINK)), 300);
    public static final RegistrySupplier<Block> FLOWERING_CRABAPPLE_DOOR = registerFuelBlock("flowering_crabapple_door",
            () -> new DoorBlock(BlockSetType.OAK, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_DOOR).mapColor(DyeColor.PINK)), 300);
    public static final RegistrySupplier<Block> FLOWERING_CRABAPPLE_TRAPDOOR = registerFuelBlock("flowering_crabapple_trapdoor",
            () -> new TrapDoorBlock(BlockSetType.OAK, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_TRAPDOOR).mapColor(DyeColor.PINK)), 300);
    public static final RegistrySupplier<Block> FLOWERING_CRABAPPLE_BUTTON = registerFuelBlock("flowering_crabapple_button",
            () -> new ButtonBlock(BlockSetType.OAK, 30, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_BUTTON).mapColor(DyeColor.PINK)), 100);
    public static final RegistrySupplier<Block> FLOWERING_CRABAPPLE_PRESSURE_PLATE = registerFuelBlock("flowering_crabapple_pressure_plate",
            () -> new PressurePlateBlock(BlockSetType.OAK, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_BUTTON).mapColor(DyeColor.PINK)), 300);
    public static final RegistrySupplier<Block> FLOWERING_CRABAPPLE_LEAVES = registerBlock("flowering_crabapple_leaves",
            () -> new LeavesBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LEAVES).mapColor(DyeColor.PINK)));
    public static final RegistrySupplier<Block> FLOWERING_CRABAPPLE_BOOKSHELF = registerFuelBlock("flowering_crabapple_bookshelf",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BOOKSHELF).mapColor(DyeColor.PINK)), 300);
    public static final RegistrySupplier<Block> FLOWERING_CRABAPPLE_WINDOW = registerBlock("flowering_crabapple_window",
            () -> new CustomGlassBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS).mapColor(DyeColor.PINK).noOcclusion()));
    public static final RegistrySupplier<Block> FLOWERING_CRABAPPLE_WINDOW_PANE = registerBlock("flowering_crabapple_window_pane",
            () -> new IronBarsBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS_PANE).mapColor(DyeColor.PINK).noOcclusion()));

    public static final RegistrySupplier<Block> FLOWERING_CRABAPPLE_SIGN = BLOCKS.register("flowering_crabapple_sign",
            () -> new CustomStandingSignBlock(ClutteredWoodTypes.FLOWERING_CRABAPPLE, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_SIGN).mapColor(DyeColor.PINK)));
    public static final RegistrySupplier<Block> FLOWERING_CRABAPPLE_WALL_SIGN = BLOCKS.register("flowering_crabapple_wall_sign",
            () -> new CustomWallSignBlock(ClutteredWoodTypes.FLOWERING_CRABAPPLE, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WALL_SIGN).mapColor(DyeColor.PINK)));
    public static final RegistrySupplier<Block> FLOWERING_CRABAPPLE_HANGING_SIGN = BLOCKS.register("flowering_crabapple_hanging_sign",
            () -> new CustomHangingSignBlock(ClutteredWoodTypes.FLOWERING_CRABAPPLE, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_HANGING_SIGN).mapColor(DyeColor.PINK)));
    public static final RegistrySupplier<Block> FLOWERING_CRABAPPLE_WALL_HANGING_SIGN = BLOCKS.register("flowering_crabapple_wall_hanging_sign",
            () -> new CustomWallHangingSignBlock(ClutteredWoodTypes.FLOWERING_CRABAPPLE, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WALL_HANGING_SIGN).mapColor(DyeColor.PINK)));

    //SYCAMORE WOODSET
    public static final RegistrySupplier<Block> SYCAMORE_LOG = registerFuelBlock("sycamore_log",
            () -> new CustomLogLikeBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LOG).mapColor(DyeColor.GREEN)), 300);
    public static final RegistrySupplier<Block> STRIPPED_SYCAMORE_LOG = registerFuelBlock("stripped_sycamore_log",
            () -> new CustomLogLikeBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LOG).mapColor(DyeColor.GREEN)), 300);
    public static final RegistrySupplier<Block> SYCAMORE_WOOD = registerFuelBlock("sycamore_wood",
            () -> new CustomLogLikeBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LOG).mapColor(DyeColor.GREEN)), 300);
    public static final RegistrySupplier<Block> STRIPPED_SYCAMORE_WOOD = registerFuelBlock("stripped_sycamore_wood",
            () -> new CustomLogLikeBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LOG).mapColor(DyeColor.GREEN)), 300);
    public static final RegistrySupplier<Block> SYCAMORE_PLANKS = registerFuelBlock("sycamore_planks",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(DyeColor.GREEN)), 300);
    public static final RegistrySupplier<Block> SYCAMORE_SLAB = registerFuelBlock("sycamore_slab",
            () -> new CustomWoodSlabBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_SLAB).mapColor(DyeColor.GREEN)), 150);
    public static final RegistrySupplier<Block> SYCAMORE_STAIRS = registerFuelBlock("sycamore_stairs",
            () -> new CustomWoodStairs(BlockRegistration.SYCAMORE_PLANKS.get().defaultBlockState(),
                    BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_STAIRS).mapColor(DyeColor.GREEN)), 300);
    public static final RegistrySupplier<Block> SYCAMORE_FENCE = registerFuelBlock("sycamore_fence",
            () -> new CustomWoodFenceBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_FENCE).mapColor(DyeColor.GREEN)), 300);
    public static final RegistrySupplier<Block> SYCAMORE_FENCE_GATE = registerFuelBlock("sycamore_fence_gate",
            () -> new CustomWoodFenceGate(WoodType.OAK, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_FENCE_GATE).mapColor(DyeColor.GREEN)), 300);
    public static final RegistrySupplier<Block> SYCAMORE_DOOR = registerFuelBlock("sycamore_door",
            () -> new DoorBlock(BlockSetType.OAK, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_DOOR).mapColor(DyeColor.GREEN)), 300);
    public static final RegistrySupplier<Block> SYCAMORE_TRAPDOOR = registerFuelBlock("sycamore_trapdoor",
            () -> new TrapDoorBlock(BlockSetType.OAK, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_TRAPDOOR).mapColor(DyeColor.GREEN)), 300);
    public static final RegistrySupplier<Block> SYCAMORE_BUTTON = registerFuelBlock("sycamore_button",
            () -> new ButtonBlock(BlockSetType.OAK, 30, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_BUTTON).mapColor(DyeColor.GREEN)), 100);
    public static final RegistrySupplier<Block> SYCAMORE_PRESSURE_PLATE = registerFuelBlock("sycamore_pressure_plate",
            () -> new PressurePlateBlock(BlockSetType.OAK, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_BUTTON).mapColor(DyeColor.GREEN)), 300);
    public static final RegistrySupplier<Block> SYCAMORE_BOOKSHELF = registerFuelBlock("sycamore_bookshelf",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BOOKSHELF).mapColor(DyeColor.GREEN)), 300);
    public static final RegistrySupplier<Block> SYCAMORE_WINDOW = registerBlock("sycamore_window",
            () -> new CustomGlassBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS).mapColor(DyeColor.GREEN).noOcclusion()));
    public static final RegistrySupplier<Block> SYCAMORE_WINDOW_PANE = registerBlock("sycamore_window_pane",
            () -> new IronBarsBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS_PANE).mapColor(DyeColor.GREEN).noOcclusion()));
    public static final RegistrySupplier<Block> SYCAMORE_LEAVES = registerBlock("sycamore_leaves",
            () -> new LeavesBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LEAVES).mapColor(DyeColor.GREEN)));
    public static final RegistrySupplier<Block> SYCAMORE_SAPLING = registerFuelBlock("sycamore_sapling",
            () -> new SaplingBlock(ClutteredTreeGrowers.SYCAMORE, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_SAPLING).mapColor(DyeColor.GREEN)), 100);
    public static final RegistrySupplier<Block> POTTED_SYCAMORE_SAPLING = BLOCKS.register("potted_sycamore_sapling",
            () -> new FlowerPotBlock(BlockRegistration.SYCAMORE_SAPLING.get(), BlockBehaviour.Properties.ofFullCopy(Blocks.POTTED_BIRCH_SAPLING)));

    public static final RegistrySupplier<Block> SYCAMORE_SIGN = BLOCKS.register("sycamore_sign",
        () -> new CustomStandingSignBlock(ClutteredWoodTypes.SYCAMORE, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_SIGN).mapColor(DyeColor.GREEN)));
    public static final RegistrySupplier<Block> SYCAMORE_WALL_SIGN = BLOCKS.register("sycamore_wall_sign",
            () -> new CustomWallSignBlock(ClutteredWoodTypes.SYCAMORE, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WALL_SIGN).mapColor(DyeColor.GREEN)));
    public static final RegistrySupplier<Block> SYCAMORE_HANGING_SIGN = BLOCKS.register("sycamore_hanging_sign",
            () -> new CustomHangingSignBlock(ClutteredWoodTypes.SYCAMORE, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_HANGING_SIGN).mapColor(DyeColor.GREEN)));
    public static final RegistrySupplier<Block> SYCAMORE_WALL_HANGING_SIGN = BLOCKS.register("sycamore_wall_hanging_sign",
            () -> new CustomWallHangingSignBlock(ClutteredWoodTypes.SYCAMORE, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WALL_HANGING_SIGN).mapColor(DyeColor.GREEN)));


    //FLUORESCENT MAPLE WOODSET
    public static final RegistrySupplier<Block> MAPLE_LOG = registerFuelBlock("fluorescent_maple_log",
            () -> new CustomLogLikeBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LOG).mapColor(DyeColor.CYAN).lightLevel(p -> 4)), 300);
    public static final RegistrySupplier<Block> STRIPPED_MAPLE_LOG = registerFuelBlock("stripped_fluorescent_maple_log",
            () -> new CustomLogLikeBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LOG).mapColor(DyeColor.CYAN).lightLevel(p -> 4)), 300);
    public static final RegistrySupplier<Block> MAPLE_WOOD = registerFuelBlock("fluorescent_maple_wood",
            () -> new CustomLogLikeBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LOG).mapColor(DyeColor.CYAN).lightLevel(p -> 4)), 300);
    public static final RegistrySupplier<Block> STRIPPED_MAPLE_WOOD = registerFuelBlock("stripped_fluorescent_maple_wood",
            () -> new CustomLogLikeBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LOG).mapColor(DyeColor.CYAN).lightLevel(p -> 4)), 300);
    public static final RegistrySupplier<Block> MAPLE_PLANKS = registerFuelBlock("fluorescent_maple_planks",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(DyeColor.CYAN).lightLevel(p -> 4)), 300);
    public static final RegistrySupplier<Block> MAPLE_SLAB = registerFuelBlock("fluorescent_maple_slab",
            () -> new CustomWoodSlabBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_SLAB).mapColor(DyeColor.CYAN).lightLevel(p -> 4)), 150);
    public static final RegistrySupplier<Block> MAPLE_STAIRS = registerFuelBlock("fluorescent_maple_stairs",
            () -> new CustomWoodStairs(BlockRegistration.MAPLE_PLANKS.get().defaultBlockState(),
                    BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_STAIRS).mapColor(DyeColor.CYAN).lightLevel(p -> 4)), 300);
    public static final RegistrySupplier<Block> MAPLE_FENCE = registerFuelBlock("fluorescent_maple_fence",
            () -> new CustomWoodFenceBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_FENCE).mapColor(DyeColor.CYAN).lightLevel(p -> 4).noOcclusion()), 300);
    public static final RegistrySupplier<Block> MAPLE_FENCE_GATE = registerFuelBlock("fluorescent_maple_fence_gate",
            () -> new CustomWoodFenceGate(WoodType.OAK, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_FENCE_GATE).mapColor(DyeColor.CYAN).lightLevel(p -> 4).noOcclusion()), 300);
    public static final RegistrySupplier<Block> MAPLE_DOOR = registerFuelBlock("fluorescent_maple_door",
            () -> new DoorBlock(BlockSetType.OAK, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_DOOR).mapColor(DyeColor.CYAN).lightLevel(p -> 4)), 300);
    public static final RegistrySupplier<Block> MAPLE_TRAPDOOR = registerFuelBlock("fluorescent_maple_trapdoor",
            () -> new TrapDoorBlock(BlockSetType.OAK, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_TRAPDOOR).mapColor(DyeColor.CYAN).lightLevel(p -> 4)), 300);
    public static final RegistrySupplier<Block> MAPLE_BUTTON = registerFuelBlock("fluorescent_maple_button",
            () -> new ButtonBlock(BlockSetType.OAK, 30, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_BUTTON).mapColor(DyeColor.CYAN).lightLevel(p -> 4)), 100);
    public static final RegistrySupplier<Block> MAPLE_PRESSURE_PLATE = registerFuelBlock("fluorescent_maple_pressure_plate",
            () -> new PressurePlateBlock(BlockSetType.OAK, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_BUTTON).mapColor(DyeColor.CYAN).lightLevel(p -> 4).noOcclusion()), 300);
    public static final RegistrySupplier<Block> MAPLE_BOOKSHELF = registerFuelBlock("fluorescent_maple_bookshelf",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BOOKSHELF).mapColor(DyeColor.CYAN).lightLevel(p -> 4)), 300);
    public static final RegistrySupplier<Block> MAPLE_WINDOW = registerBlock("fluorescent_maple_window",
            () -> new CustomGlassBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS).mapColor(DyeColor.CYAN).lightLevel(p -> 4).noOcclusion()));
    public static final RegistrySupplier<Block> MAPLE_WINDOW_PANE = registerBlock("fluorescent_maple_window_pane",
            () -> new IronBarsBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS_PANE).mapColor(DyeColor.CYAN).lightLevel(p -> 4).noOcclusion()));
    public static final RegistrySupplier<Block> MAPLE_LEAVES = registerBlock("fluorescent_maple_leaves",
            () -> new LeavesBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LEAVES).mapColor(DyeColor.CYAN).lightLevel(p -> 4)));
    public static final RegistrySupplier<Block> MAPLE_LEAVES_FLOWERING = registerBlock("flowering_fluorescent_maple_leaves",
            () -> new LeavesBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LEAVES).mapColor(DyeColor.CYAN).lightLevel(p -> 12)));
    public static final RegistrySupplier<Block> MAPLE_SAPLING = registerFuelBlock("fluorescent_maple_sapling",
            () -> new SaplingBlock(ClutteredTreeGrowers.MAPLE, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_SAPLING).lightLevel(p -> 6).mapColor(DyeColor.CYAN)), 100);
    public static final RegistrySupplier<Block> POTTED_MAPLE_SAPLING = BLOCKS.register("potted_fluorescent_maple_sapling",
            () -> new FlowerPotBlock(BlockRegistration.MAPLE_SAPLING.get(), BlockBehaviour.Properties.ofFullCopy(Blocks.POTTED_BIRCH_SAPLING).lightLevel(p -> 6)));

    public static final RegistrySupplier<Block> MAPLE_SIGN = BLOCKS.register("fluorescent_maple_sign",
            () -> new CustomStandingSignBlock(ClutteredWoodTypes.MAPLE, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_SIGN).mapColor(DyeColor.CYAN).lightLevel(p -> 4)));
    public static final RegistrySupplier<Block> MAPLE_WALL_SIGN = BLOCKS.register("fluorescent_maple_wall_sign",
            () -> new CustomWallSignBlock(ClutteredWoodTypes.MAPLE, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WALL_SIGN).mapColor(DyeColor.CYAN).lightLevel(p -> 4)));
    public static final RegistrySupplier<Block> MAPLE_HANGING_SIGN = BLOCKS.register("fluorescent_maple_hanging_sign",
            () -> new CustomHangingSignBlock(ClutteredWoodTypes.MAPLE, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_HANGING_SIGN).mapColor(DyeColor.CYAN).lightLevel(p -> 4)));
    public static final RegistrySupplier<Block> MAPLE_WALL_HANGING_SIGN = BLOCKS.register("fluorescent_maple_wall_hanging_sign",
            () -> new CustomWallHangingSignBlock(ClutteredWoodTypes.MAPLE, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WALL_HANGING_SIGN).mapColor(DyeColor.CYAN).lightLevel(p -> 4)));


    //BLUE MUSHROOM WOODSET
    public static final RegistrySupplier<Block> BLUE_MUSHROOM_LOG = registerFuelBlock("blue_mushroom_log",
            () -> new CustomLogLikeBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LOG).mapColor(DyeColor.BLUE).sound(SoundType.NETHER_WOOD)), 300);
    public static final RegistrySupplier<Block> BLUE_MUSHROOM_WOOD = registerFuelBlock("blue_mushroom_wood",
            () -> new CustomLogLikeBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LOG).mapColor(DyeColor.BLUE).sound(SoundType.NETHER_WOOD)), 300);
    public static final RegistrySupplier<Block> BLUE_MUSHROOM_PLANKS = registerFuelBlock("blue_mushroom_planks",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(DyeColor.BLUE).sound(SoundType.NETHER_WOOD)), 300);
    public static final RegistrySupplier<Block> BLUE_MUSHROOM_CAP = registerBlock("blue_mushroom_cap",
            () -> new BouncyMushroomBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.RED_MUSHROOM_BLOCK).mapColor(DyeColor.BLUE).sound(SoundType.SHROOMLIGHT)));
    public static final RegistrySupplier<Block> BLUE_MUSHROOM_SLAB = registerFuelBlock("blue_mushroom_slab",
            () -> new CustomWoodSlabBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_SLAB).mapColor(DyeColor.BLUE).sound(SoundType.NETHER_WOOD)), 150);
    public static final RegistrySupplier<Block> BLUE_MUSHROOM_STAIRS = registerFuelBlock("blue_mushroom_stairs",
            () -> new CustomWoodStairs(BlockRegistration.BLUE_MUSHROOM_PLANKS.get().defaultBlockState(),
                    BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_STAIRS).mapColor(DyeColor.BLUE).sound(SoundType.NETHER_WOOD)), 300);
    public static final RegistrySupplier<Block> BLUE_MUSHROOM_FENCE = registerFuelBlock("blue_mushroom_fence",
            () -> new CustomWoodFenceBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_FENCE).mapColor(DyeColor.BLUE).sound(SoundType.NETHER_WOOD)), 300);
    public static final RegistrySupplier<Block> BLUE_MUSHROOM_FENCE_GATE = registerFuelBlock("blue_mushroom_fence_gate",
            () -> new CustomWoodFenceGate(WoodType.WARPED, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_FENCE_GATE).mapColor(DyeColor.BLUE).sound(SoundType.NETHER_WOOD)), 300);
    public static final RegistrySupplier<Block> BLUE_MUSHROOM_DOOR = registerFuelBlock("blue_mushroom_door",
            () -> new DoorBlock(BlockSetType.WARPED, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_DOOR).mapColor(DyeColor.BLUE).sound(SoundType.NETHER_WOOD)), 300);
    public static final RegistrySupplier<Block> BLUE_MUSHROOM_TRAPDOOR = registerFuelBlock("blue_mushroom_trapdoor",
            () -> new TrapDoorBlock(BlockSetType.WARPED, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_TRAPDOOR).mapColor(DyeColor.BLUE).sound(SoundType.NETHER_WOOD)), 300);
    public static final RegistrySupplier<Block> BLUE_MUSHROOM_BUTTON = registerFuelBlock("blue_mushroom_button",
            () -> new ButtonBlock(BlockSetType.WARPED, 30, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_BUTTON).mapColor(DyeColor.BLUE).sound(SoundType.NETHER_WOOD)), 100);
    public static final RegistrySupplier<Block> BLUE_MUSHROOM_PRESSURE_PLATE = registerFuelBlock("blue_mushroom_pressure_plate",
            () -> new PressurePlateBlock(BlockSetType.WARPED, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_BUTTON).mapColor(DyeColor.BLUE).sound(SoundType.NETHER_WOOD)), 300);
    public static final RegistrySupplier<Block> BLUE_MUSHROOM_BOOKSHELF = registerFuelBlock("blue_mushroom_bookshelf",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BOOKSHELF).mapColor(DyeColor.BLUE).sound(SoundType.NETHER_WOOD)), 300);
    public static final RegistrySupplier<Block> BLUE_MUSHROOM_WINDOW = registerBlock("blue_mushroom_window",
            () -> new CustomGlassBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS).mapColor(DyeColor.BLUE).noOcclusion()));
    public static final RegistrySupplier<Block> BLUE_MUSHROOM_WINDOW_PANE = registerBlock("blue_mushroom_window_pane",
            () -> new IronBarsBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS_PANE).mapColor(DyeColor.BLUE).noOcclusion()));
    public static final RegistrySupplier<Block> BLUE_MUSHROOM_SAPLING = registerBlock("blue_roundhead",
            () -> new MushroomSaplingBlock(ClutteredTreeGrowers.BLUE_MUSHROOM, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_SAPLING).mapColor(DyeColor.BLUE)));
    public static final RegistrySupplier<Block> POTTED_BLUE_MUSHROOM_SAPLING = BLOCKS.register("potted_blue_roundhead",
            () -> new FlowerPotBlock(BlockRegistration.BLUE_MUSHROOM_SAPLING.get(), BlockBehaviour.Properties.ofFullCopy(Blocks.POTTED_BIRCH_SAPLING)));

    public static final RegistrySupplier<Block> BLUE_MUSHROOM_SIGN = BLOCKS.register("blue_mushroom_sign",
            () -> new CustomStandingSignBlock(ClutteredWoodTypes.BLUE_MUSHROOM, BlockBehaviour.Properties.ofFullCopy(Blocks.WARPED_SIGN).mapColor(DyeColor.BLUE)));
    public static final RegistrySupplier<Block> BLUE_MUSHROOM_WALL_SIGN = BLOCKS.register("blue_mushroom_wall_sign",
            () -> new CustomWallSignBlock(ClutteredWoodTypes.BLUE_MUSHROOM, BlockBehaviour.Properties.ofFullCopy(Blocks.WARPED_WALL_SIGN).mapColor(DyeColor.BLUE)));
    public static final RegistrySupplier<Block> BLUE_MUSHROOM_HANGING_SIGN = BLOCKS.register("blue_mushroom_hanging_sign",
            () -> new CustomHangingSignBlock(ClutteredWoodTypes.BLUE_MUSHROOM, BlockBehaviour.Properties.ofFullCopy(Blocks.WARPED_HANGING_SIGN).mapColor(DyeColor.BLUE)));
    public static final RegistrySupplier<Block> BLUE_MUSHROOM_WALL_HANGING_SIGN = BLOCKS.register("blue_mushroom_wall_hanging_sign",
            () -> new CustomWallHangingSignBlock(ClutteredWoodTypes.BLUE_MUSHROOM, BlockBehaviour.Properties.ofFullCopy(Blocks.WARPED_WALL_HANGING_SIGN).mapColor(DyeColor.BLUE)));

    //RED MUSHROOM WOODSET
    public static final RegistrySupplier<Block> RED_MUSHROOM_LOG = registerFuelBlock("red_mushroom_log",
            () -> new CustomLogLikeBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LOG).mapColor(DyeColor.RED).sound(SoundType.NETHER_WOOD)), 300);
    public static final RegistrySupplier<Block> RED_MUSHROOM_WOOD = registerFuelBlock("red_mushroom_wood",
            () -> new CustomLogLikeBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LOG).mapColor(DyeColor.RED).sound(SoundType.NETHER_WOOD)), 300);
    public static final RegistrySupplier<Block> RED_MUSHROOM_PLANKS = registerFuelBlock("red_mushroom_planks",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(DyeColor.RED).sound(SoundType.NETHER_WOOD)), 300);
    public static final RegistrySupplier<Block> RED_MUSHROOM_CAP = registerFuelBlock("red_mushroom_cap",
            () -> new BouncyMushroomBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(DyeColor.RED).sound(SoundType.SHROOMLIGHT)), 300);
    public static final RegistrySupplier<Block> RED_MUSHROOM_SLAB = registerFuelBlock("red_mushroom_slab",
            () -> new CustomWoodSlabBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_SLAB).mapColor(DyeColor.RED).sound(SoundType.NETHER_WOOD)), 150);
    public static final RegistrySupplier<Block> RED_MUSHROOM_STAIRS = registerFuelBlock("red_mushroom_stairs",
            () -> new CustomWoodStairs(BlockRegistration.RED_MUSHROOM_PLANKS.get().defaultBlockState(),
                    BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_STAIRS).mapColor(DyeColor.RED).sound(SoundType.NETHER_WOOD)), 300);
    public static final RegistrySupplier<Block> RED_MUSHROOM_FENCE = registerFuelBlock("red_mushroom_fence",
            () -> new CustomWoodFenceBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_FENCE).mapColor(DyeColor.RED).sound(SoundType.NETHER_WOOD)), 300);
    public static final RegistrySupplier<Block> RED_MUSHROOM_FENCE_GATE = registerFuelBlock("red_mushroom_fence_gate",
            () -> new CustomWoodFenceGate(WoodType.WARPED, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_FENCE_GATE).mapColor(DyeColor.RED).sound(SoundType.NETHER_WOOD)), 300);
    public static final RegistrySupplier<Block> RED_MUSHROOM_DOOR = registerFuelBlock("red_mushroom_door",
            () -> new DoorBlock(BlockSetType.CRIMSON, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_DOOR).mapColor(DyeColor.RED).sound(SoundType.NETHER_WOOD)), 300);
    public static final RegistrySupplier<Block> RED_MUSHROOM_TRAPDOOR = registerFuelBlock("red_mushroom_trapdoor",
            () -> new TrapDoorBlock(BlockSetType.CRIMSON, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_TRAPDOOR).mapColor(DyeColor.RED).sound(SoundType.NETHER_WOOD)), 300);
    public static final RegistrySupplier<Block> RED_MUSHROOM_BUTTON = registerFuelBlock("red_mushroom_button",
            () -> new ButtonBlock(BlockSetType.OAK, 30, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_BUTTON).mapColor(DyeColor.RED).sound(SoundType.NETHER_WOOD)), 100);
    public static final RegistrySupplier<Block> RED_MUSHROOM_PRESSURE_PLATE = registerFuelBlock("red_mushroom_pressure_plate",
            () -> new PressurePlateBlock(BlockSetType.OAK, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_BUTTON).mapColor(DyeColor.RED).sound(SoundType.NETHER_WOOD)), 300);
    public static final RegistrySupplier<Block> RED_MUSHROOM_BOOKSHELF = registerFuelBlock("red_mushroom_bookshelf",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BOOKSHELF).mapColor(DyeColor.RED).sound(SoundType.NETHER_WOOD)), 300);
    public static final RegistrySupplier<Block> RED_MUSHROOM_WINDOW = registerBlock("red_mushroom_window",
            () -> new CustomGlassBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS).mapColor(DyeColor.RED).noOcclusion()));
    public static final RegistrySupplier<Block> RED_MUSHROOM_WINDOW_PANE = registerBlock("red_mushroom_window_pane",
            () -> new IronBarsBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS_PANE).mapColor(DyeColor.RED).noOcclusion()));
    public static final RegistrySupplier<Block> RED_MUSHROOM_SAPLING = registerBlock("fly_agaric",
            () -> new MushroomSaplingBlock(ClutteredTreeGrowers.RED_MUSHROOM, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_SAPLING).mapColor(DyeColor.RED)));
    public static final RegistrySupplier<Block> POTTED_RED_MUSHROOM_SAPLING = BLOCKS.register("potted_fly_agaric",
            () -> new FlowerPotBlock(BlockRegistration.RED_MUSHROOM_SAPLING.get(), BlockBehaviour.Properties.ofFullCopy(Blocks.POTTED_BIRCH_SAPLING)));

    public static final RegistrySupplier<Block> RED_MUSHROOM_SIGN = BLOCKS.register("red_mushroom_sign",
            () -> new CustomStandingSignBlock(ClutteredWoodTypes.RED_MUSHROOM, BlockBehaviour.Properties.ofFullCopy(Blocks.CRIMSON_SIGN).mapColor(DyeColor.RED)));
    public static final RegistrySupplier<Block> RED_MUSHROOM_WALL_SIGN = BLOCKS.register("red_mushroom_wall_sign",
            () -> new CustomWallSignBlock(ClutteredWoodTypes.RED_MUSHROOM, BlockBehaviour.Properties.ofFullCopy(Blocks.CRIMSON_WALL_SIGN).mapColor(DyeColor.RED)));
    public static final RegistrySupplier<Block> RED_MUSHROOM_HANGING_SIGN = BLOCKS.register("red_mushroom_hanging_sign",
            () -> new CustomHangingSignBlock(ClutteredWoodTypes.RED_MUSHROOM, BlockBehaviour.Properties.ofFullCopy(Blocks.CRIMSON_HANGING_SIGN).mapColor(DyeColor.RED)));
    public static final RegistrySupplier<Block> RED_MUSHROOM_WALL_HANGING_SIGN = BLOCKS.register("red_mushroom_wall_hanging_sign",
            () -> new CustomWallHangingSignBlock(ClutteredWoodTypes.RED_MUSHROOM, BlockBehaviour.Properties.ofFullCopy(Blocks.CRIMSON_WALL_HANGING_SIGN).mapColor(DyeColor.RED)));


    //CHALCEDONY SET
    public static final RegistrySupplier<Block> CHALCEDONY = registerBlock("raw_chalcedony",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BLOCK).mapColor(DyeColor.WHITE)));
    public static final RegistrySupplier<Block> CHALCEDONY_STAIRS = registerBlock("chalcedony_stairs",
            () -> new StairBlock(BlockRegistration.CHALCEDONY.get().defaultBlockState(),
                    BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_STAIRS).mapColor(DyeColor.WHITE)));
    public static final RegistrySupplier<Block> CHALCEDONY_SLAB = registerBlock("chalcedony_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_SLAB).mapColor(DyeColor.WHITE)));
    public static final RegistrySupplier<Block> CHALCEDONY_BRICKS = registerBlock("chalcedony_bricks",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BRICKS).mapColor(DyeColor.WHITE)));
    public static final RegistrySupplier<Block> CHALCEDONY_BRICK_STAIRS = registerBlock("chalcedony_brick_stairs",
            () -> new StairBlock(BlockRegistration.CHALCEDONY.get().defaultBlockState(),
                    BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_STAIRS).mapColor(DyeColor.WHITE)));
    public static final RegistrySupplier<Block> CHALCEDONY_BRICK_SLAB = registerBlock("chalcedony_brick_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_SLAB).mapColor(DyeColor.WHITE)));
    public static final RegistrySupplier<Block> CHALCEDONY_TILES = registerBlock("chalcedony_tiles",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BRICKS).mapColor(DyeColor.WHITE)));
    public static final RegistrySupplier<Block> CHALCEDONY_SMALL_TILES = registerBlock("chalcedony_subway_tiles",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BRICKS).mapColor(DyeColor.WHITE)));
    public static final RegistrySupplier<Block> POLISHED_CHALCEDONY = registerBlock("chalcedony_polished",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BRICKS).mapColor(DyeColor.WHITE)));
    public static final RegistrySupplier<Block> CHISELED_CHALCEDONY = registerBlock("chalcedony_chiseled_block",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BRICKS).mapColor(DyeColor.WHITE)));
    public static final RegistrySupplier<Block> CHALCEDONY_BORDER = registerBlock("chalcedony_border",
            () -> new CustomHorizontalBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BLOCK).mapColor(DyeColor.WHITE)));
    public static final RegistrySupplier<Block> CHALCEDONY_ACANTHUS = registerBlock("chalcedony_acanthus",
            () -> new CustomHorizontalBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BLOCK).mapColor(DyeColor.WHITE)));
    public static final RegistrySupplier<Block> CHALCEDONY_HELIX = registerBlock("chalcedony_helix",
            () -> new CustomHorizontalBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BLOCK).mapColor(DyeColor.WHITE)));
    public static final RegistrySupplier<Block> CHALCEDONY_MEANDER = registerBlock("chalcedony_meander",
            () -> new CustomHorizontalBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BRICKS).mapColor(DyeColor.WHITE)));
    public static final RegistrySupplier<Block> STARRY_CHISELED_CHALCEDONY = registerBlock("chalcedony_sun_block",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BRICKS).mapColor(DyeColor.WHITE).lightLevel(p -> 15)));
    public static final RegistrySupplier<Block> CHALCEDONY_PILLAR = registerBlock("chalcedony_pillar",
            () -> new RotatedPillarBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_PILLAR).mapColor(DyeColor.WHITE)));
    public static final RegistrySupplier<Block> CHALCEDONY_PILLAR_BASE = registerBlock("chalcedony_pillar_base",
            () -> new DirectionalPillarBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_PILLAR).mapColor(DyeColor.WHITE)));
    public static final RegistrySupplier<Block> CHALCEDONY_PILLAR_DORIC = registerBlock("chalcedony_pillar_doric",
            () -> new DirectionalPillarBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_PILLAR).mapColor(DyeColor.WHITE)));
    public static final RegistrySupplier<Block> CHALCEDONY_PILLAR_IONIC = registerBlock("chalcedony_pillar_ionic",
            () -> new DirectionalPillarBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_PILLAR).mapColor(DyeColor.WHITE)));
    public static final RegistrySupplier<Block> STARRY_CHALCEDONY_PILLAR = registerBlock("chalcedony_pillar_starry",
            () -> new RotatedPillarBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_PILLAR).mapColor(DyeColor.WHITE).lightLevel(p -> 5)));
    public static final RegistrySupplier<Block> STARRY_CHALCEDONY_PILLAR_BASE = registerBlock("chalcedony_pillar_starry_base",
            () -> new DirectionalPillarBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_PILLAR).mapColor(DyeColor.WHITE).lightLevel(p -> 5)));
    public static final RegistrySupplier<Block> STARRY_CHALCEDONY_PILLAR_DORIC = registerBlock("chalcedony_pillar_starry_doric",
            () -> new DirectionalPillarBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_PILLAR).mapColor(DyeColor.WHITE).lightLevel(p -> 5)));
    public static final RegistrySupplier<Block> STARRY_CHALCEDONY_PILLAR_IONIC = registerBlock("chalcedony_pillar_starry_ionic",
            () -> new DirectionalPillarBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_PILLAR).mapColor(DyeColor.WHITE).lightLevel(p -> 5)));
    public static final RegistrySupplier<Block> CHALCEDONY_TEXTILES = registerBlock("textile_block_chalcedony",
            () -> new CustomHorizontalBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BRICKS).mapColor(DyeColor.WHITE)));

    public static final RegistrySupplier<Block> CHALCEDONY_BRACKET_VICTORIAN = registerBlock("chalcedony_victorian_bracket",
            () -> new BracketBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BLOCK).mapColor(DyeColor.WHITE).noOcclusion()));
    public static final RegistrySupplier<Block> CHALCEDONY_BRACKET_BOW = registerBlock("chalcedony_victorian_bracket_bow",
            () -> new BracketBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BLOCK).mapColor(DyeColor.WHITE).noOcclusion()));
    public static final RegistrySupplier<Block> CHALCEDONY_BRACKET_BOW_SCROLL = registerBlock("chalcedony_victorian_bracket_bow_scroll",
            () -> new BracketBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BLOCK).mapColor(DyeColor.WHITE).noOcclusion()));
    public static final RegistrySupplier<Block> CHALCEDONY_BRACKET_SCROLL = registerBlock("chalcedony_victorian_bracket_scroll",
            () -> new BracketBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BLOCK).mapColor(DyeColor.WHITE).noOcclusion()));
    public static final RegistrySupplier<Block> CHALCEDONY_BRACKET_STAR = registerBlock("chalcedony_victorian_bracket_star",
            () -> new BracketBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BLOCK).mapColor(DyeColor.WHITE).noOcclusion()));
    public static final RegistrySupplier<Block> CHALCEDONY_BRACKET_STAR_SCROLL = registerBlock("chalcedony_victorian_bracket_star_scroll",
            () -> new BracketBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BLOCK).mapColor(DyeColor.WHITE).noOcclusion()));
    public static final RegistrySupplier<Block> CHALCEDONY_BRACKET_SCROLL_SHELF = registerBlock("chalcedony_victorian_bracket_scroll_shelf",
            () -> new BracketBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BLOCK).mapColor(DyeColor.WHITE).noOcclusion()));

    public static final RegistrySupplier<Block> CHALCEDONY_WINDOW = registerBlock("chalcedony_window",
            () -> new CustomGlassBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS).mapColor(DyeColor.WHITE)));
    public static final RegistrySupplier<Block> CHALCEDONY_WINDOW_PANE = registerBlock("chalcedony_window_pane",
            () -> new IronBarsBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS).mapColor(DyeColor.WHITE)));

    //DEEP CHALCEDONY SET
    public static final RegistrySupplier<Block> DEEP_CHALCEDONY = registerBlock("deep_raw_chalcedony",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BLOCK).mapColor(DyeColor.LIGHT_BLUE)));
    public static final RegistrySupplier<Block> DEEP_CHALCEDONY_STAIRS = registerBlock("deep_chalcedony_stairs",
            () -> new StairBlock(BlockRegistration.DEEP_CHALCEDONY.get().defaultBlockState(),
                    BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_STAIRS).mapColor(DyeColor.LIGHT_BLUE)));
    public static final RegistrySupplier<Block> DEEP_CHALCEDONY_SLAB = registerBlock("deep_chalcedony_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_SLAB).mapColor(DyeColor.LIGHT_BLUE)));
    public static final RegistrySupplier<Block> DEEP_CHALCEDONY_BRICKS = registerBlock("deep_chalcedony_bricks",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BRICKS).mapColor(DyeColor.LIGHT_BLUE)));
    public static final RegistrySupplier<Block> DEEP_CHALCEDONY_BRICK_STAIRS = registerBlock("deep_chalcedony_brick_stairs",
            () -> new StairBlock(BlockRegistration.DEEP_CHALCEDONY.get().defaultBlockState(),
                    BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_STAIRS).mapColor(DyeColor.LIGHT_BLUE)));
    public static final RegistrySupplier<Block> DEEP_CHALCEDONY_BRICK_SLAB = registerBlock("deep_chalcedony_brick_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_SLAB).mapColor(DyeColor.LIGHT_BLUE)));
    public static final RegistrySupplier<Block> DEEP_CHALCEDONY_TILES = registerBlock("deep_chalcedony_tiles",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BRICKS).mapColor(DyeColor.LIGHT_BLUE)));
    public static final RegistrySupplier<Block> DEEP_CHALCEDONY_SMALL_TILES = registerBlock("deep_chalcedony_subway_tiles",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BRICKS).mapColor(DyeColor.LIGHT_BLUE)));
    public static final RegistrySupplier<Block> DEEP_POLISHED_CHALCEDONY = registerBlock("deep_chalcedony_polished",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BRICKS).mapColor(DyeColor.LIGHT_BLUE)));
    public static final RegistrySupplier<Block> DEEP_CHISELED_CHALCEDONY = registerBlock("deep_chalcedony_chiseled_block",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BRICKS).mapColor(DyeColor.LIGHT_BLUE)));
    public static final RegistrySupplier<Block> DEEP_CHALCEDONY_BORDER = registerBlock("deep_chalcedony_border",
            () -> new CustomHorizontalBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BRICKS).mapColor(DyeColor.LIGHT_BLUE)));
    public static final RegistrySupplier<Block> DEEP_CHALCEDONY_ACANTHUS = registerBlock("deep_chalcedony_acanthus",
            () -> new CustomHorizontalBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BRICKS).mapColor(DyeColor.LIGHT_BLUE)));
    public static final RegistrySupplier<Block> DEEP_CHALCEDONY_HELIX = registerBlock("deep_chalcedony_helix",
            () -> new CustomHorizontalBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BRICKS).mapColor(DyeColor.LIGHT_BLUE)));
    public static final RegistrySupplier<Block> DEEP_CHALCEDONY_MEANDER = registerBlock("deep_chalcedony_meander",
            () -> new CustomHorizontalBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BRICKS).mapColor(DyeColor.LIGHT_BLUE)));
    public static final RegistrySupplier<Block> DEEP_STARRY_CHISELED_CHALCEDONY = registerBlock("deep_chalcedony_sun_block",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BRICKS).mapColor(DyeColor.LIGHT_BLUE).lightLevel(p -> 15)));
    public static final RegistrySupplier<Block> DEEP_CHALCEDONY_PILLAR = registerBlock("deep_chalcedony_pillar",
            () -> new RotatedPillarBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_PILLAR).mapColor(DyeColor.LIGHT_BLUE)));
    public static final RegistrySupplier<Block> DEEP_CHALCEDONY_PILLAR_BASE = registerBlock("deep_chalcedony_pillar_base",
            () -> new DirectionalPillarBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_PILLAR).mapColor(DyeColor.LIGHT_BLUE)));
    public static final RegistrySupplier<Block> DEEP_CHALCEDONY_PILLAR_DORIC = registerBlock("deep_chalcedony_pillar_doric",
            () -> new DirectionalPillarBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_PILLAR).mapColor(DyeColor.LIGHT_BLUE)));
    public static final RegistrySupplier<Block> DEEP_CHALCEDONY_PILLAR_IONIC = registerBlock("deep_chalcedony_pillar_ionic",
            () -> new DirectionalPillarBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_PILLAR).mapColor(DyeColor.LIGHT_BLUE)));
    public static final RegistrySupplier<Block> DEEP_STARRY_CHALCEDONY_PILLAR = registerBlock("deep_chalcedony_pillar_starry",
            () -> new RotatedPillarBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_PILLAR).mapColor(DyeColor.LIGHT_BLUE).lightLevel(p -> 5)));
    public static final RegistrySupplier<Block> DEEP_STARRY_CHALCEDONY_PILLAR_BASE = registerBlock("deep_chalcedony_pillar_starry_base",
            () -> new DirectionalPillarBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_PILLAR).mapColor(DyeColor.LIGHT_BLUE).lightLevel(p -> 5)));
    public static final RegistrySupplier<Block> DEEP_STARRY_CHALCEDONY_PILLAR_DORIC = registerBlock("deep_chalcedony_pillar_starry_doric",
            () -> new DirectionalPillarBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_PILLAR).mapColor(DyeColor.LIGHT_BLUE).lightLevel(p -> 5)));
    public static final RegistrySupplier<Block> DEEP_STARRY_CHALCEDONY_PILLAR_IONIC = registerBlock("deep_chalcedony_pillar_starry_ionic",
            () -> new DirectionalPillarBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_PILLAR).mapColor(DyeColor.LIGHT_BLUE).lightLevel(p -> 5)));
    public static final RegistrySupplier<Block> DEEP_CHALCEDONY_TEXTILES = registerBlock("textile_block_deep_chalcedony",
            () -> new CustomHorizontalBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BRICKS).mapColor(DyeColor.LIGHT_BLUE)));

    public static final RegistrySupplier<Block> DEEP_CHALCEDONY_BRACKET_VICTORIAN = registerBlock("deep_chalcedony_victorian_bracket",
            () -> new BracketBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BLOCK).mapColor(DyeColor.LIGHT_BLUE).noOcclusion()));
    public static final RegistrySupplier<Block> DEEP_CHALCEDONY_BRACKET_BOW = registerBlock("deep_chalcedony_victorian_bracket_bow",
            () -> new BracketBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BLOCK).mapColor(DyeColor.LIGHT_BLUE).noOcclusion()));
    public static final RegistrySupplier<Block> DEEP_CHALCEDONY_BRACKET_BOW_SCROLL = registerBlock("deep_chalcedony_victorian_bracket_bow_scroll",
            () -> new BracketBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BLOCK).mapColor(DyeColor.LIGHT_BLUE).noOcclusion()));
    public static final RegistrySupplier<Block> DEEP_CHALCEDONY_BRACKET_SCROLL = registerBlock("deep_chalcedony_victorian_bracket_scroll",
            () -> new BracketBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BLOCK).mapColor(DyeColor.LIGHT_BLUE).noOcclusion()));
    public static final RegistrySupplier<Block> DEEP_CHALCEDONY_BRACKET_STAR = registerBlock("deep_chalcedony_victorian_bracket_star",
            () -> new BracketBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BLOCK).mapColor(DyeColor.LIGHT_BLUE).noOcclusion()));
    public static final RegistrySupplier<Block> DEEP_CHALCEDONY_BRACKET_STAR_SCROLL = registerBlock("deep_chalcedony_victorian_bracket_star_scroll",
            () -> new BracketBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BLOCK).mapColor(DyeColor.LIGHT_BLUE).noOcclusion()));
    public static final RegistrySupplier<Block> DEEP_CHALCEDONY_BRACKET_SCROLL_SHELF = registerBlock("deep_chalcedony_victorian_bracket_scroll_shelf",
            () -> new BracketBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BLOCK).mapColor(DyeColor.LIGHT_BLUE).noOcclusion()));


    public static final RegistrySupplier<Block> DEEP_CHALCEDONY_WINDOW = registerBlock("deep_chalcedony_window",
            () -> new CustomGlassBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS).mapColor(DyeColor.LIGHT_BLUE)));
    public static final RegistrySupplier<Block> DEEP_CHALCEDONY_WINDOW_PANE = registerBlock("deep_chalcedony_window_pane",
            () -> new IronBarsBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS).mapColor(DyeColor.LIGHT_BLUE)));
    //MARBLE SET
    public static final RegistrySupplier<Block> MARBLE = registerBlock("raw_marble",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BLOCK).mapColor(DyeColor.WHITE)));
    public static final RegistrySupplier<Block> MARBLE_STAIRS = registerBlock("marble_stairs",
            () -> new StairBlock(BlockRegistration.MARBLE.get().defaultBlockState(),
                    BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_STAIRS).mapColor(DyeColor.WHITE)));
    public static final RegistrySupplier<Block> MARBLE_SLAB = registerBlock("marble_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_SLAB).mapColor(DyeColor.WHITE)));
    public static final RegistrySupplier<Block> MARBLE_BRICKS = registerBlock("marble_bricks",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BRICKS).mapColor(DyeColor.WHITE)));
    public static final RegistrySupplier<Block> MARBLE_BRICK_STAIRS = registerBlock("marble_brick_stairs",
            () -> new StairBlock(BlockRegistration.MARBLE.get().defaultBlockState(),
                    BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_STAIRS).mapColor(DyeColor.WHITE)));
    public static final RegistrySupplier<Block> MARBLE_BRICK_SLAB = registerBlock("marble_brick_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_SLAB).mapColor(DyeColor.WHITE)));
    public static final RegistrySupplier<Block> MARBLE_TILES = registerBlock("marble_tiles",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BRICKS).mapColor(DyeColor.WHITE)));
    public static final RegistrySupplier<Block> MARBLE_SMALL_TILES = registerBlock("marble_subway_tiles",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BRICKS).mapColor(DyeColor.WHITE)));
    public static final RegistrySupplier<Block> POLISHED_MARBLE = registerBlock("marble_polished",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BRICKS).mapColor(DyeColor.WHITE)));
    public static final RegistrySupplier<Block> CHISELED_MARBLE = registerBlock("marble_chiseled_block",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BRICKS).mapColor(DyeColor.WHITE)));
    public static final RegistrySupplier<Block> MARBLE_BORDER = registerBlock("marble_border",
            () -> new CustomHorizontalBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BRICKS).mapColor(DyeColor.WHITE)));
    public static final RegistrySupplier<Block> MARBLE_ACANTHUS = registerBlock("marble_acanthus",
            () -> new CustomHorizontalBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BRICKS).mapColor(DyeColor.WHITE)));
    public static final RegistrySupplier<Block> MARBLE_HELIX = registerBlock("marble_helix",
            () -> new CustomHorizontalBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BRICKS).mapColor(DyeColor.WHITE)));
    public static final RegistrySupplier<Block> MARBLE_MEANDER = registerBlock("marble_meander",
            () -> new CustomHorizontalBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BRICKS).mapColor(DyeColor.WHITE)));
    public static final RegistrySupplier<Block> STARRY_CHISELED_MARBLE = registerBlock("marble_sun_block",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BRICKS).mapColor(DyeColor.WHITE).lightLevel(p -> 15)));
    public static final RegistrySupplier<Block> MARBLE_PILLAR = registerBlock("marble_pillar",
            () -> new RotatedPillarBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_PILLAR).mapColor(DyeColor.WHITE)));
    public static final RegistrySupplier<Block> MARBLE_PILLAR_BASE = registerBlock("marble_pillar_base",
            () -> new DirectionalPillarBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_PILLAR).mapColor(DyeColor.WHITE)));
    public static final RegistrySupplier<Block> MARBLE_PILLAR_DORIC = registerBlock("marble_pillar_doric",
            () -> new DirectionalPillarBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_PILLAR).mapColor(DyeColor.WHITE)));
    public static final RegistrySupplier<Block> MARBLE_PILLAR_IONIC = registerBlock("marble_pillar_ionic",
            () -> new DirectionalPillarBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_PILLAR).mapColor(DyeColor.WHITE)));
    public static final RegistrySupplier<Block> MARBLE_TEXTILES = registerBlock("textile_block_marble",
            () -> new CustomHorizontalBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BRICKS).mapColor(DyeColor.WHITE)));

    public static final RegistrySupplier<Block> MARBLE_BRACKET_VICTORIAN = registerBlock("marble_victorian_bracket",
            () -> new BracketBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BLOCK).mapColor(DyeColor.WHITE).noOcclusion()));
    public static final RegistrySupplier<Block> MARBLE_BRACKET_BOW = registerBlock("marble_victorian_bracket_bow",
            () -> new BracketBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BLOCK).mapColor(DyeColor.WHITE).noOcclusion()));
    public static final RegistrySupplier<Block> MARBLE_BRACKET_BOW_SCROLL = registerBlock("marble_victorian_bracket_bow_scroll",
            () -> new BracketBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BLOCK).mapColor(DyeColor.WHITE).noOcclusion()));
    public static final RegistrySupplier<Block> MARBLE_BRACKET_SCROLL = registerBlock("marble_victorian_bracket_scroll",
            () -> new BracketBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BLOCK).mapColor(DyeColor.WHITE).noOcclusion()));
    public static final RegistrySupplier<Block> MARBLE_BRACKET_STAR = registerBlock("marble_victorian_bracket_star",
            () -> new BracketBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BLOCK).mapColor(DyeColor.WHITE).noOcclusion()));
    public static final RegistrySupplier<Block> MARBLE_BRACKET_STAR_SCROLL = registerBlock("marble_victorian_bracket_star_scroll",
            () -> new BracketBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BLOCK).mapColor(DyeColor.WHITE).noOcclusion()));
    public static final RegistrySupplier<Block> MARBLE_BRACKET_SCROLL_SHELF = registerBlock("marble_victorian_bracket_scroll_shelf",
            () -> new BracketBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BLOCK).mapColor(DyeColor.WHITE).noOcclusion()));

    public static final RegistrySupplier<Block> WOODEN_BRACKET_VICTORIAN = registerBlock("wooden_victorian_bracket",
            () -> new BracketBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(DyeColor.BROWN).noOcclusion()));
    public static final RegistrySupplier<Block> WOODEN_BRACKET_BOW = registerBlock("wooden_victorian_bracket_bow",
            () -> new BracketBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(DyeColor.BROWN).noOcclusion()));
    public static final RegistrySupplier<Block> WOODEN_BRACKET_BOW_SCROLL = registerBlock("wooden_victorian_bracket_bow_scroll",
            () -> new BracketBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(DyeColor.BROWN).noOcclusion()));
    public static final RegistrySupplier<Block> WOODEN_BRACKET_SCROLL = registerBlock("wooden_victorian_bracket_scroll",
            () -> new BracketBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(DyeColor.BROWN).noOcclusion()));
    public static final RegistrySupplier<Block> WOODEN_BRACKET_STAR = registerBlock("wooden_victorian_bracket_star",
            () -> new BracketBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(DyeColor.BROWN).noOcclusion()));
    public static final RegistrySupplier<Block> WOODEN_BRACKET_STAR_SCROLL = registerBlock("wooden_victorian_bracket_star_scroll",
            () -> new BracketBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(DyeColor.BROWN).noOcclusion()));
    public static final RegistrySupplier<Block> WOODEN_BRACKET_SCROLL_SHELF = registerBlock("wooden_victorian_bracket_scroll_shelf",
            () -> new BracketBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(DyeColor.BROWN).noOcclusion()));

    //WALLPAPERS
    public static final RegistrySupplier<Block> STARRY_WALLPAPER = registerBlock("starry_wallpaper",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BLUE_WOOL).sound(SoundType.SPORE_BLOSSOM).lightLevel(p -> 4)));
    public static final RegistrySupplier<Block> STARRY_WALLPAPER_TOP = registerBlock("starry_wallpaper_upper_trim",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BLUE_WOOL).sound(SoundType.SPORE_BLOSSOM).lightLevel(p -> 4)));
    public static final RegistrySupplier<Block> STARRY_WALLPAPER_BOTTOM = registerBlock("starry_wallpaper_lower_trim",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BLUE_WOOL).sound(SoundType.SPORE_BLOSSOM).lightLevel(p -> 4)));
    public static final RegistrySupplier<Block> DARK_STARRY_WALLPAPER = registerBlock("dark_starry_wallpaper",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BLUE_WOOL).sound(SoundType.SPORE_BLOSSOM)));
    public static final RegistrySupplier<Block> DARK_STARRY_WALLPAPER_TOP = registerBlock("dark_starry_wallpaper_upper_trim",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BLUE_WOOL).sound(SoundType.SPORE_BLOSSOM)));
    public static final RegistrySupplier<Block> DARK_STARRY_WALLPAPER_BOTTOM = registerBlock("dark_starry_wallpaper_lower_trim",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BLUE_WOOL).sound(SoundType.SPORE_BLOSSOM)));

    public static final RegistrySupplier<Block> RETRO_RAINBOW_WALLPAPER = registerBlock("retro_rainbow_wallpaper",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.ORANGE_WOOL).sound(SoundType.SPORE_BLOSSOM)));
    public static final RegistrySupplier<Block> APPLE_WALLPAPER = registerBlock("apple_wallpaper",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GREEN_WOOL).sound(SoundType.SPORE_BLOSSOM)));
    public static final RegistrySupplier<Block> BLUE_ROSE_STRIPED_WALLPAPER = registerBlock("blue_rose_striped_wallpaper",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.PINK_WOOL).sound(SoundType.SPORE_BLOSSOM)));
    public static final RegistrySupplier<Block> CHECKERED_FRUIT_WALLPAPER = registerBlock("checkered_fruit_wallpaper",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GREEN_WOOL).sound(SoundType.SPORE_BLOSSOM)));
    public static final RegistrySupplier<Block> CHECKERED_GREEN_WALLPAPER = registerBlock("checkered_green_wallpaper",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GREEN_WOOL).sound(SoundType.SPORE_BLOSSOM)));
    public static final RegistrySupplier<Block> CHECKERED_GREEN_STRAWBERRY_WALLPAPER = registerBlock("checkered_green_strawberry_wallpaper",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GREEN_WOOL).sound(SoundType.SPORE_BLOSSOM)));
    public static final RegistrySupplier<Block> CHECKERED_PINK_WALLPAPER = registerBlock("checkered_pink_wallpaper",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.PINK_WOOL).sound(SoundType.SPORE_BLOSSOM)));
    public static final RegistrySupplier<Block> CHECKERED_PINK_STRAWBERRY_WALLPAPER = registerBlock("checkered_pink_strawberry_wallpaper",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.PINK_WOOL).sound(SoundType.SPORE_BLOSSOM)));
    public static final RegistrySupplier<Block> CHIC_WALLPAPER = registerBlock("chic_wallpaper",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.YELLOW_WOOL).sound(SoundType.SPORE_BLOSSOM)));
    public static final RegistrySupplier<Block> CHIC_WALLPAPER_UPPER_TRIM = registerBlock("chic_wallpaper_upper_trim",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.YELLOW_WOOL).sound(SoundType.SPORE_BLOSSOM)));
    public static final RegistrySupplier<Block> CHIC_WALLPAPER_LOWER_TRIM = registerBlock("chic_wallpaper_lower_trim",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.YELLOW_WOOL).sound(SoundType.SPORE_BLOSSOM)));
    public static final RegistrySupplier<Block> CONFECTIONARY_WALLPAPER = registerBlock("confectionary_wallpaper",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.YELLOW_WOOL).sound(SoundType.SPORE_BLOSSOM)));
    public static final RegistrySupplier<Block> FLORAL_BERRY_WALLPAPER = registerBlock("floral_berry_wallpaper",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.PINK_WOOL).sound(SoundType.SPORE_BLOSSOM)));
    public static final RegistrySupplier<Block> FLORAL_BORDER_WALLPAPER = registerBlock("floral_border_wallpaper",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GREEN_WOOL).sound(SoundType.SPORE_BLOSSOM)));
    public static final RegistrySupplier<Block> GHOST_WALLPAPER = registerBlock("ghost_wallpaper",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.PURPLE_WOOL).sound(SoundType.SPORE_BLOSSOM)));
    public static final RegistrySupplier<Block> GHOST_WALLPAPER_TRIM = registerBlock("ghost_wallpaper_trim",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.PURPLE_WOOL).sound(SoundType.SPORE_BLOSSOM)));
    public static final RegistrySupplier<Block> GHOST_WALLPAPER_BOTTOM = registerBlock("ghost_wallpaper_bottom",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.PURPLE_WOOL).sound(SoundType.SPORE_BLOSSOM)));
    public static final RegistrySupplier<Block> GHOST_WALLPAPER_TOP = registerBlock("ghost_wallpaper_top",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.PURPLE_WOOL).sound(SoundType.SPORE_BLOSSOM)));
    public static final RegistrySupplier<Block> GHOST_WALLPAPER_WAINSCOTING = registerBlock("ghost_wallpaper_wainscoting",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(DyeColor.PURPLE)));
    public static final RegistrySupplier<Block> HALLOWEEN_WALLPAPER = registerBlock("halloween_wallpaper",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.ORANGE_WOOL).sound(SoundType.SPORE_BLOSSOM)));
    public static final RegistrySupplier<Block> HALLOWEEN_WALLPAPER_BOTTOM = registerBlock("halloween_wallpaper_bottom",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.ORANGE_WOOL).sound(SoundType.SPORE_BLOSSOM)));
    public static final RegistrySupplier<Block> HALLOWEEN_WALLPAPER_TOP = registerBlock("halloween_wallpaper_top",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.ORANGE_WOOL).sound(SoundType.SPORE_BLOSSOM)));
    public static final RegistrySupplier<Block> HALLOWEEN_WAINSCOTING = registerBlock("halloween_wainscoting",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(DyeColor.PURPLE)));
    public static final RegistrySupplier<Block> RIALTO_GOLD_WALLPAPER = registerBlock("rialto_gold_wallpaper",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BLUE_WOOL).sound(SoundType.SPORE_BLOSSOM)));
    public static final RegistrySupplier<Block> RIALTO_GOLD_WALLPAPER_TOP = registerBlock("rialto_wallpaper_upper_trim",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BLUE_WOOL).sound(SoundType.SPORE_BLOSSOM)));
    public static final RegistrySupplier<Block> RIALTO_GOLD_WALLPAPER_BOTTOM = registerBlock("rialto_wallpaper_lower_trim",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BLUE_WOOL).sound(SoundType.SPORE_BLOSSOM)));
    public static final RegistrySupplier<Block> MARIGOLD_WALLPAPER = registerBlock("marigold_wallpaper",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.YELLOW_WOOL).sound(SoundType.SPORE_BLOSSOM)));
    public static final RegistrySupplier<Block> MARIGOLD_WALLPAPER_BOTTOM = registerBlock("marigold_wallpaper_bottom",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.YELLOW_WOOL).sound(SoundType.SPORE_BLOSSOM)));
    public static final RegistrySupplier<Block> MARIGOLD_WALLPAPER_TOP = registerBlock("marigold_wallpaper_top",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.YELLOW_WOOL).sound(SoundType.SPORE_BLOSSOM)));
    public static final RegistrySupplier<Block> MINT_WALLPAPER = registerBlock("mint_wallpaper",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.LIME_WOOL).sound(SoundType.SPORE_BLOSSOM)));
    public static final RegistrySupplier<Block> PINK_STRIPE_WALLPAPER = registerBlock("pink_striped_wallpaper",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.PINK_WOOL).sound(SoundType.SPORE_BLOSSOM)));
    public static final RegistrySupplier<Block> PINK_STRIPE_WALLPAPER_LOWER_TRIM = registerBlock("pink_striped_wallpaper_lower_trim",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.PINK_WOOL).sound(SoundType.SPORE_BLOSSOM)));
    public static final RegistrySupplier<Block> PINK_STRIPE_WALLPAPER_UPPER_TRIM = registerBlock("pink_striped_wallpaper_upper_trim",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.PINK_WOOL).sound(SoundType.SPORE_BLOSSOM)));
    public static final RegistrySupplier<Block> FISH_WALLPAPER = registerBlock("fish_wallpaper",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BLUE_WOOL).sound(SoundType.SPORE_BLOSSOM)));
    public static final RegistrySupplier<Block> TROPICAL_FISH_WALLPAPER = registerBlock("fish_wallpaper_tropical",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.LIGHT_BLUE_WOOL).sound(SoundType.SPORE_BLOSSOM)));
    public static final RegistrySupplier<Block> TARTAN_YELLOW_WALLPAPER = registerBlock("tartan_yellow_wallpaper",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.YELLOW_WOOL).sound(SoundType.SPORE_BLOSSOM)));


    //DIAMOND WALLPAPER
    public static final RegistrySupplier<Block> DIAMOND_WALLPAPER_APPLE = registerBlock("diamond_wallpaper_apple",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.RED_WOOL).sound(SoundType.SPORE_BLOSSOM)));
    public static final RegistrySupplier<Block> DIAMOND_WALLPAPER_APPLE_BOTTOM_BROWN = registerBlock("diamond_wallpaper_apple_bottom_brown",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.RED_WOOL).sound(SoundType.SPORE_BLOSSOM)));
    public static final RegistrySupplier<Block> DIAMOND_WALLPAPER_APPLE_TOP_BROWN = registerBlock("diamond_wallpaper_apple_top_brown",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.RED_WOOL).sound(SoundType.SPORE_BLOSSOM)));
    public static final RegistrySupplier<Block> DIAMOND_WALLPAPER_APPLE_BOTTOM_WHITE = registerBlock("diamond_wallpaper_apple_bottom_white",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.RED_WOOL).sound(SoundType.SPORE_BLOSSOM)));
    public static final RegistrySupplier<Block> DIAMOND_WALLPAPER_APPLE_TOP_WHITE = registerBlock("diamond_wallpaper_apple_top_white",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.RED_WOOL).sound(SoundType.SPORE_BLOSSOM)));
    public static final RegistrySupplier<Block> DIAMOND_WALLPAPER_APPLE_BOTTOM_COLOR = registerBlock("diamond_wallpaper_apple_bottom_color",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.RED_WOOL).sound(SoundType.SPORE_BLOSSOM)));
    public static final RegistrySupplier<Block> DIAMOND_WALLPAPER_APPLE_TOP_COLOR = registerBlock("diamond_wallpaper_apple_top_color",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.RED_WOOL).sound(SoundType.SPORE_BLOSSOM)));

    public static final RegistrySupplier<Block> DIAMOND_WALLPAPER_BLACKBERRY = registerBlock("diamond_wallpaper_blackberry",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.PURPLE_WOOL).sound(SoundType.SPORE_BLOSSOM)));
    public static final RegistrySupplier<Block> DIAMOND_WALLPAPER_BLACKBERRY_BOTTOM_BROWN = registerBlock("diamond_wallpaper_blackberry_bottom_brown",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.PURPLE_WOOL).sound(SoundType.SPORE_BLOSSOM)));
    public static final RegistrySupplier<Block> DIAMOND_WALLPAPER_BLACKBERRY_TOP_BROWN = registerBlock("diamond_wallpaper_blackberry_top_brown",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.PURPLE_WOOL).sound(SoundType.SPORE_BLOSSOM)));
    public static final RegistrySupplier<Block> DIAMOND_WALLPAPER_BLACKBERRY_BOTTOM_WHITE = registerBlock("diamond_wallpaper_blackberry_bottom_white",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.PURPLE_WOOL).sound(SoundType.SPORE_BLOSSOM)));
    public static final RegistrySupplier<Block> DIAMOND_WALLPAPER_BLACKBERRY_TOP_WHITE = registerBlock("diamond_wallpaper_blackberry_top_white",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.PURPLE_WOOL).sound(SoundType.SPORE_BLOSSOM)));
    public static final RegistrySupplier<Block> DIAMOND_WALLPAPER_BLACKBERRY_BOTTOM_COLOR = registerBlock("diamond_wallpaper_blackberry_bottom_color",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.PURPLE_WOOL).sound(SoundType.SPORE_BLOSSOM)));
    public static final RegistrySupplier<Block> DIAMOND_WALLPAPER_BLACKBERRY_TOP_COLOR = registerBlock("diamond_wallpaper_blackberry_top_color",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.PURPLE_WOOL).sound(SoundType.SPORE_BLOSSOM)));

    public static final RegistrySupplier<Block> DIAMOND_WALLPAPER_BLUEBERRY = registerBlock("diamond_wallpaper_blueberry",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BLUE_WOOL).sound(SoundType.SPORE_BLOSSOM)));
    public static final RegistrySupplier<Block> DIAMOND_WALLPAPER_BLUEBERRY_BOTTOM_BROWN = registerBlock("diamond_wallpaper_blueberry_bottom_brown",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BLUE_WOOL).sound(SoundType.SPORE_BLOSSOM)));
    public static final RegistrySupplier<Block> DIAMOND_WALLPAPER_BLUEBERRY_TOP_BROWN = registerBlock("diamond_wallpaper_blueberry_top_brown",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BLUE_WOOL).sound(SoundType.SPORE_BLOSSOM)));
    public static final RegistrySupplier<Block> DIAMOND_WALLPAPER_BLUEBERRY_BOTTOM_WHITE = registerBlock("diamond_wallpaper_blueberry_bottom_white",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BLUE_WOOL).sound(SoundType.SPORE_BLOSSOM)));
    public static final RegistrySupplier<Block> DIAMOND_WALLPAPER_BLUEBERRY_TOP_WHITE = registerBlock("diamond_wallpaper_blueberry_top_white",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BLUE_WOOL).sound(SoundType.SPORE_BLOSSOM)));
    public static final RegistrySupplier<Block> DIAMOND_WALLPAPER_BLUEBERRY_BOTTOM_COLOR = registerBlock("diamond_wallpaper_blueberry_bottom_color",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BLUE_WOOL).sound(SoundType.SPORE_BLOSSOM)));
    public static final RegistrySupplier<Block> DIAMOND_WALLPAPER_BLUEBERRY_TOP_COLOR = registerBlock("diamond_wallpaper_blueberry_top_color",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BLUE_WOOL).sound(SoundType.SPORE_BLOSSOM)));

    public static final RegistrySupplier<Block> DIAMOND_WALLPAPER_BONES = registerBlock("diamond_wallpaper_bones",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BLACK_WOOL).sound(SoundType.SPORE_BLOSSOM)));
    public static final RegistrySupplier<Block> DIAMOND_WALLPAPER_BONES_BOTTOM_BROWN = registerBlock("diamond_wallpaper_bones_bottom_brown",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BLACK_WOOL).sound(SoundType.SPORE_BLOSSOM)));
    public static final RegistrySupplier<Block> DIAMOND_WALLPAPER_BONES_TOP_BROWN = registerBlock("diamond_wallpaper_bones_top_brown",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BLACK_WOOL).sound(SoundType.SPORE_BLOSSOM)));
    public static final RegistrySupplier<Block> DIAMOND_WALLPAPER_BONES_BOTTOM_WHITE = registerBlock("diamond_wallpaper_bones_bottom_white",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BLACK_WOOL).sound(SoundType.SPORE_BLOSSOM)));
    public static final RegistrySupplier<Block> DIAMOND_WALLPAPER_BONES_TOP_WHITE = registerBlock("diamond_wallpaper_bones_top_white",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BLACK_WOOL).sound(SoundType.SPORE_BLOSSOM)));

    public static final RegistrySupplier<Block> DIAMOND_WALLPAPER_BOUQUET = registerBlock("diamond_wallpaper_bouquet",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.MAGENTA_WOOL).sound(SoundType.SPORE_BLOSSOM)));
    public static final RegistrySupplier<Block> DIAMOND_WALLPAPER_BOUQUET_BOTTOM_BROWN = registerBlock("diamond_wallpaper_bouquet_bottom_brown",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.MAGENTA_WOOL).sound(SoundType.SPORE_BLOSSOM)));
    public static final RegistrySupplier<Block> DIAMOND_WALLPAPER_BOUQUET_TOP_BROWN = registerBlock("diamond_wallpaper_bouquet_top_brown",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.MAGENTA_WOOL).sound(SoundType.SPORE_BLOSSOM)));
    public static final RegistrySupplier<Block> DIAMOND_WALLPAPER_BOUQUET_BOTTOM_WHITE = registerBlock("diamond_wallpaper_bouquet_bottom_white",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.MAGENTA_WOOL).sound(SoundType.SPORE_BLOSSOM)));
    public static final RegistrySupplier<Block> DIAMOND_WALLPAPER_BOUQUET_TOP_WHITE = registerBlock("diamond_wallpaper_bouquet_top_white",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.MAGENTA_WOOL).sound(SoundType.SPORE_BLOSSOM)));
    public static final RegistrySupplier<Block> DIAMOND_WALLPAPER_BOUQUET_BOTTOM_COLOR = registerBlock("diamond_wallpaper_bouquet_bottom_color",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.MAGENTA_WOOL).sound(SoundType.SPORE_BLOSSOM)));
    public static final RegistrySupplier<Block> DIAMOND_WALLPAPER_BOUQUET_TOP_COLOR = registerBlock("diamond_wallpaper_bouquet_top_color",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.MAGENTA_WOOL).sound(SoundType.SPORE_BLOSSOM)));

    public static final RegistrySupplier<Block> DIAMOND_WALLPAPER_BROWN_MUSHROOM = registerBlock("diamond_wallpaper_brown_mushroom",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BROWN_WOOL).sound(SoundType.SPORE_BLOSSOM)));
    public static final RegistrySupplier<Block> DIAMOND_WALLPAPER_BROWN_MUSHROOM_BOTTOM_BROWN = registerBlock("diamond_wallpaper_brown_mushroom_bottom_brown",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BROWN_WOOL).sound(SoundType.SPORE_BLOSSOM)));
    public static final RegistrySupplier<Block> DIAMOND_WALLPAPER_BROWN_MUSHROOM_TOP_BROWN = registerBlock("diamond_wallpaper_brown_mushroom_top_brown",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BROWN_WOOL).sound(SoundType.SPORE_BLOSSOM)));
    public static final RegistrySupplier<Block> DIAMOND_WALLPAPER_BROWN_MUSHROOM_BOTTOM_WHITE = registerBlock("diamond_wallpaper_brown_mushroom_bottom_white",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BROWN_WOOL).sound(SoundType.SPORE_BLOSSOM)));
    public static final RegistrySupplier<Block> DIAMOND_WALLPAPER_BROWN_MUSHROOM_TOP_WHITE = registerBlock("diamond_wallpaper_brown_mushroom_top_white",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BROWN_WOOL).sound(SoundType.SPORE_BLOSSOM)));
    public static final RegistrySupplier<Block> DIAMOND_WALLPAPER_BROWN_MUSHROOM_BOTTOM_COLOR = registerBlock("diamond_wallpaper_brown_mushroom_bottom_color",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BROWN_WOOL).sound(SoundType.SPORE_BLOSSOM)));
    public static final RegistrySupplier<Block> DIAMOND_WALLPAPER_BROWN_MUSHROOM_TOP_COLOR = registerBlock("diamond_wallpaper_brown_mushroom_top_color",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BROWN_WOOL).sound(SoundType.SPORE_BLOSSOM)));


    public static final RegistrySupplier<Block> DIAMOND_WALLPAPER_GREEN_GRAPES = registerBlock("diamond_wallpaper_green_grapes",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.LIME_WOOL).sound(SoundType.SPORE_BLOSSOM)));
    public static final RegistrySupplier<Block> DIAMOND_WALLPAPER_GREEN_GRAPES_BOTTOM_BROWN = registerBlock("diamond_wallpaper_green_grapes_bottom_brown",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.LIME_WOOL).sound(SoundType.SPORE_BLOSSOM)));
    public static final RegistrySupplier<Block> DIAMOND_WALLPAPER_GREEN_GRAPES_TOP_BROWN = registerBlock("diamond_wallpaper_green_grapes_top_brown",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.LIME_WOOL).sound(SoundType.SPORE_BLOSSOM)));
    public static final RegistrySupplier<Block> DIAMOND_WALLPAPER_GREEN_GRAPES_BOTTOM_WHITE = registerBlock("diamond_wallpaper_green_grapes_bottom_white",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.LIME_WOOL).sound(SoundType.SPORE_BLOSSOM)));
    public static final RegistrySupplier<Block> DIAMOND_WALLPAPER_GREEN_GRAPES_TOP_WHITE = registerBlock("diamond_wallpaper_green_grapes_top_white",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.LIME_WOOL).sound(SoundType.SPORE_BLOSSOM)));
    public static final RegistrySupplier<Block> DIAMOND_WALLPAPER_GREEN_GRAPES_BOTTOM_COLOR = registerBlock("diamond_wallpaper_green_grapes_bottom_color",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.LIME_WOOL).sound(SoundType.SPORE_BLOSSOM)));
    public static final RegistrySupplier<Block> DIAMOND_WALLPAPER_GREEN_GRAPES_TOP_COLOR = registerBlock("diamond_wallpaper_green_grapes_top_color",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.LIME_WOOL).sound(SoundType.SPORE_BLOSSOM)));

    public static final RegistrySupplier<Block> DIAMOND_WALLPAPER_LEMON = registerBlock("diamond_wallpaper_lemon",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.YELLOW_WOOL).sound(SoundType.SPORE_BLOSSOM)));
    public static final RegistrySupplier<Block> DIAMOND_WALLPAPER_LEMON_BOTTOM_BROWN = registerBlock("diamond_wallpaper_lemon_bottom_brown",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.YELLOW_WOOL).sound(SoundType.SPORE_BLOSSOM)));
    public static final RegistrySupplier<Block> DIAMOND_WALLPAPER_LEMON_TOP_BROWN = registerBlock("diamond_wallpaper_lemon_top_brown",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.YELLOW_WOOL).sound(SoundType.SPORE_BLOSSOM)));
    public static final RegistrySupplier<Block> DIAMOND_WALLPAPER_LEMON_BOTTOM_WHITE = registerBlock("diamond_wallpaper_lemon_bottom_white",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.YELLOW_WOOL).sound(SoundType.SPORE_BLOSSOM)));
    public static final RegistrySupplier<Block> DIAMOND_WALLPAPER_LEMON_TOP_WHITE = registerBlock("diamond_wallpaper_lemon_top_white",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.YELLOW_WOOL).sound(SoundType.SPORE_BLOSSOM)));
    public static final RegistrySupplier<Block> DIAMOND_WALLPAPER_LEMON_BOTTOM_COLOR = registerBlock("diamond_wallpaper_lemon_bottom_color",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.YELLOW_WOOL).sound(SoundType.SPORE_BLOSSOM)));
    public static final RegistrySupplier<Block> DIAMOND_WALLPAPER_LEMON_TOP_COLOR = registerBlock("diamond_wallpaper_lemon_top_color",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.YELLOW_WOOL).sound(SoundType.SPORE_BLOSSOM)));

    public static final RegistrySupplier<Block> DIAMOND_WALLPAPER_ORANGE = registerBlock("diamond_wallpaper_orange",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.ORANGE_WOOL).sound(SoundType.SPORE_BLOSSOM)));
    public static final RegistrySupplier<Block> DIAMOND_WALLPAPER_ORANGE_BOTTOM_BROWN = registerBlock("diamond_wallpaper_orange_bottom_brown",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.ORANGE_WOOL).sound(SoundType.SPORE_BLOSSOM)));
    public static final RegistrySupplier<Block> DIAMOND_WALLPAPER_ORANGE_TOP_BROWN = registerBlock("diamond_wallpaper_orange_top_brown",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.ORANGE_WOOL).sound(SoundType.SPORE_BLOSSOM)));
    public static final RegistrySupplier<Block> DIAMOND_WALLPAPER_ORANGE_BOTTOM_WHITE = registerBlock("diamond_wallpaper_orange_bottom_white",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.ORANGE_WOOL).sound(SoundType.SPORE_BLOSSOM)));
    public static final RegistrySupplier<Block> DIAMOND_WALLPAPER_ORANGE_TOP_WHITE = registerBlock("diamond_wallpaper_orange_top_white",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.ORANGE_WOOL).sound(SoundType.SPORE_BLOSSOM)));
    public static final RegistrySupplier<Block> DIAMOND_WALLPAPER_ORANGE_BOTTOM_COLOR = registerBlock("diamond_wallpaper_orange_bottom_color",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.ORANGE_WOOL).sound(SoundType.SPORE_BLOSSOM)));
    public static final RegistrySupplier<Block> DIAMOND_WALLPAPER_ORANGE_TOP_COLOR = registerBlock("diamond_wallpaper_orange_top_color",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.ORANGE_WOOL).sound(SoundType.SPORE_BLOSSOM)));

    public static final RegistrySupplier<Block> DIAMOND_WALLPAPER_PEAR = registerBlock("diamond_wallpaper_pear",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.LIME_WOOL).sound(SoundType.SPORE_BLOSSOM)));
    public static final RegistrySupplier<Block> DIAMOND_WALLPAPER_PEAR_BOTTOM_BROWN = registerBlock("diamond_wallpaper_pear_bottom_brown",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.LIME_WOOL).sound(SoundType.SPORE_BLOSSOM)));
    public static final RegistrySupplier<Block> DIAMOND_WALLPAPER_PEAR_TOP_BROWN = registerBlock("diamond_wallpaper_pear_top_brown",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.LIME_WOOL).sound(SoundType.SPORE_BLOSSOM)));
    public static final RegistrySupplier<Block> DIAMOND_WALLPAPER_PEAR_BOTTOM_WHITE = registerBlock("diamond_wallpaper_pear_bottom_white",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.LIME_WOOL).sound(SoundType.SPORE_BLOSSOM)));
    public static final RegistrySupplier<Block> DIAMOND_WALLPAPER_PEAR_TOP_WHITE = registerBlock("diamond_wallpaper_pear_top_white",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.LIME_WOOL).sound(SoundType.SPORE_BLOSSOM)));
    public static final RegistrySupplier<Block> DIAMOND_WALLPAPER_PEAR_BOTTOM_COLOR = registerBlock("diamond_wallpaper_pear_bottom_color",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.LIME_WOOL).sound(SoundType.SPORE_BLOSSOM)));
    public static final RegistrySupplier<Block> DIAMOND_WALLPAPER_PEAR_TOP_COLOR = registerBlock("diamond_wallpaper_pear_top_color",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.LIME_WOOL).sound(SoundType.SPORE_BLOSSOM)));

    public static final RegistrySupplier<Block> DIAMOND_WALLPAPER_PLUM = registerBlock("diamond_wallpaper_plum",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.PURPLE_WOOL).sound(SoundType.SPORE_BLOSSOM)));
    public static final RegistrySupplier<Block> DIAMOND_WALLPAPER_PLUM_BOTTOM_BROWN = registerBlock("diamond_wallpaper_plum_bottom_brown",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.PURPLE_WOOL).sound(SoundType.SPORE_BLOSSOM)));
    public static final RegistrySupplier<Block> DIAMOND_WALLPAPER_PLUM_TOP_BROWN = registerBlock("diamond_wallpaper_plum_top_brown",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.PURPLE_WOOL).sound(SoundType.SPORE_BLOSSOM)));
    public static final RegistrySupplier<Block> DIAMOND_WALLPAPER_PLUM_BOTTOM_WHITE = registerBlock("diamond_wallpaper_plum_bottom_white",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.PURPLE_WOOL).sound(SoundType.SPORE_BLOSSOM)));
    public static final RegistrySupplier<Block> DIAMOND_WALLPAPER_PLUM_TOP_WHITE = registerBlock("diamond_wallpaper_plum_top_white",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.PURPLE_WOOL).sound(SoundType.SPORE_BLOSSOM)));
    public static final RegistrySupplier<Block> DIAMOND_WALLPAPER_PLUM_BOTTOM_COLOR = registerBlock("diamond_wallpaper_plum_bottom_color",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.PURPLE_WOOL).sound(SoundType.SPORE_BLOSSOM)));
    public static final RegistrySupplier<Block> DIAMOND_WALLPAPER_PLUM_TOP_COLOR = registerBlock("diamond_wallpaper_plum_top_color",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.PURPLE_WOOL).sound(SoundType.SPORE_BLOSSOM)));

    public static final RegistrySupplier<Block> DIAMOND_WALLPAPER_PURPLE_GRAPES = registerBlock("diamond_wallpaper_purple_grapes",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.PURPLE_WOOL).sound(SoundType.SPORE_BLOSSOM)));
    public static final RegistrySupplier<Block> DIAMOND_WALLPAPER_PURPLE_GRAPES_BOTTOM_BROWN = registerBlock("diamond_wallpaper_purple_grapes_bottom_brown",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.PURPLE_WOOL).sound(SoundType.SPORE_BLOSSOM)));
    public static final RegistrySupplier<Block> DIAMOND_WALLPAPER_PURPLE_GRAPES_TOP_BROWN = registerBlock("diamond_wallpaper_purple_grapes_top_brown",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.PURPLE_WOOL).sound(SoundType.SPORE_BLOSSOM)));
    public static final RegistrySupplier<Block> DIAMOND_WALLPAPER_PURPLE_GRAPES_BOTTOM_WHITE = registerBlock("diamond_wallpaper_purple_grapes_bottom_white",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.PURPLE_WOOL).sound(SoundType.SPORE_BLOSSOM)));
    public static final RegistrySupplier<Block> DIAMOND_WALLPAPER_PURPLE_GRAPES_TOP_WHITE = registerBlock("diamond_wallpaper_purple_grapes_top_white",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.PURPLE_WOOL).sound(SoundType.SPORE_BLOSSOM)));
    public static final RegistrySupplier<Block> DIAMOND_WALLPAPER_PURPLE_GRAPES_BOTTOM_COLOR = registerBlock("diamond_wallpaper_purple_grapes_bottom_color",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.PURPLE_WOOL).sound(SoundType.SPORE_BLOSSOM)));
    public static final RegistrySupplier<Block> DIAMOND_WALLPAPER_PURPLE_GRAPES_TOP_COLOR = registerBlock("diamond_wallpaper_purple_grapes_top_color",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.PURPLE_WOOL).sound(SoundType.SPORE_BLOSSOM)));

    public static final RegistrySupplier<Block> DIAMOND_WALLPAPER_STRAWBERRY = registerBlock("diamond_wallpaper_strawberry",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.RED_WOOL).sound(SoundType.SPORE_BLOSSOM)));
    public static final RegistrySupplier<Block> DIAMOND_WALLPAPER_STRAWBERRY_BOTTOM_BROWN = registerBlock("diamond_wallpaper_strawberry_bottom_brown",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.RED_WOOL).sound(SoundType.SPORE_BLOSSOM)));
    public static final RegistrySupplier<Block> DIAMOND_WALLPAPER_STRAWBERRY_TOP_BROWN = registerBlock("diamond_wallpaper_strawberry_top_brown",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.RED_WOOL).sound(SoundType.SPORE_BLOSSOM)));
    public static final RegistrySupplier<Block> DIAMOND_WALLPAPER_STRAWBERRY_BOTTOM_WHITE = registerBlock("diamond_wallpaper_strawberry_bottom_white",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.RED_WOOL).sound(SoundType.SPORE_BLOSSOM)));
    public static final RegistrySupplier<Block> DIAMOND_WALLPAPER_STRAWBERRY_TOP_WHITE = registerBlock("diamond_wallpaper_strawberry_top_white",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.RED_WOOL).sound(SoundType.SPORE_BLOSSOM)));
    public static final RegistrySupplier<Block> DIAMOND_WALLPAPER_STRAWBERRY_BOTTOM_COLOR = registerBlock("diamond_wallpaper_strawberry_bottom_color",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.RED_WOOL).sound(SoundType.SPORE_BLOSSOM)));
    public static final RegistrySupplier<Block> DIAMOND_WALLPAPER_STRAWBERRY_TOP_COLOR = registerBlock("diamond_wallpaper_strawberry_top_color",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.RED_WOOL).sound(SoundType.SPORE_BLOSSOM)));

    public static final RegistrySupplier<Block> DIAMOND_WALLPAPER_RED_MUSHROOM = registerBlock("diamond_wallpaper_red_mushroom",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.RED_WOOL).sound(SoundType.SPORE_BLOSSOM)));
    public static final RegistrySupplier<Block> DIAMOND_WALLPAPER_RED_MUSHROOM_BOTTOM_BROWN = registerBlock("diamond_wallpaper_red_mushroom_bottom_brown",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.RED_WOOL).sound(SoundType.SPORE_BLOSSOM)));
    public static final RegistrySupplier<Block> DIAMOND_WALLPAPER_RED_MUSHROOM_TOP_BROWN = registerBlock("diamond_wallpaper_red_mushroom_top_brown",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.RED_WOOL).sound(SoundType.SPORE_BLOSSOM)));
    public static final RegistrySupplier<Block> DIAMOND_WALLPAPER_RED_MUSHROOM_BOTTOM_WHITE = registerBlock("diamond_wallpaper_red_mushroom_bottom_white",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.RED_WOOL).sound(SoundType.SPORE_BLOSSOM)));
    public static final RegistrySupplier<Block> DIAMOND_WALLPAPER_RED_MUSHROOM_TOP_WHITE = registerBlock("diamond_wallpaper_red_mushroom_top_white",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.RED_WOOL).sound(SoundType.SPORE_BLOSSOM)));
    public static final RegistrySupplier<Block> DIAMOND_WALLPAPER_RED_MUSHROOM_BOTTOM_COLOR = registerBlock("diamond_wallpaper_red_mushroom_bottom_color",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.RED_WOOL).sound(SoundType.SPORE_BLOSSOM)));
    public static final RegistrySupplier<Block> DIAMOND_WALLPAPER_RED_MUSHROOM_TOP_COLOR = registerBlock("diamond_wallpaper_red_mushroom_top_color",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.RED_WOOL).sound(SoundType.SPORE_BLOSSOM)));

    public static final RegistrySupplier<Block> DIAMOND_WALLPAPER_ANCHOR = registerBlock("diamond_wallpaper_anchor",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BROWN_WOOL).sound(SoundType.SPORE_BLOSSOM)));
    public static final RegistrySupplier<Block> DIAMOND_WALLPAPER_ANCHOR_BOTTOM_BROWN = registerBlock("diamond_wallpaper_anchor_bottom_brown",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BROWN_WOOL).sound(SoundType.SPORE_BLOSSOM)));
    public static final RegistrySupplier<Block> DIAMOND_WALLPAPER_ANCHOR_TOP_BROWN = registerBlock("diamond_wallpaper_anchor_top_brown",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BROWN_WOOL).sound(SoundType.SPORE_BLOSSOM)));
    public static final RegistrySupplier<Block> DIAMOND_WALLPAPER_ANCHOR_BOTTOM_WHITE = registerBlock("diamond_wallpaper_anchor_bottom_white",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BROWN_WOOL).sound(SoundType.SPORE_BLOSSOM)));
    public static final RegistrySupplier<Block> DIAMOND_WALLPAPER_ANCHOR_TOP_WHITE = registerBlock("diamond_wallpaper_anchor_top_white",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BROWN_WOOL).sound(SoundType.SPORE_BLOSSOM)));

    //TODO ? WALLPAPER TRIMS
    public static final RegistrySupplier<Block> BLUE_ROSE_STRIPED_WALLPAPER_BOTTOM = registerBlock("blue_rose_striped_wallpaper_bottom",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BLUE_WOOL).sound(SoundType.SPORE_BLOSSOM)));
    public static final RegistrySupplier<Block> BLUE_ROSE_STRIPED_WALLPAPER_TOP = registerBlock("blue_rose_striped_wallpaper_top",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BLUE_WOOL).sound(SoundType.SPORE_BLOSSOM)));
    public static final RegistrySupplier<Block> CONFECTIONARY_WALLPAPER_BOTTOM = registerBlock("confectionary_wallpaper_bottom",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BLUE_WOOL).sound(SoundType.SPORE_BLOSSOM)));
    public static final RegistrySupplier<Block> CONFECTIONARY_WALLPAPER_TOP = registerBlock("confectionary_wallpaper_top",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BLUE_WOOL).sound(SoundType.SPORE_BLOSSOM)));
    public static final RegistrySupplier<Block> MINT_WALLPAPER_BOTTOM = registerBlock("mint_wallpaper_bottom",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GREEN_WOOL).sound(SoundType.SPORE_BLOSSOM)));
    public static final RegistrySupplier<Block> MINT_WALLPAPER_TOP = registerBlock("mint_wallpaper_top",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GREEN_WOOL).sound(SoundType.SPORE_BLOSSOM)));
    public static final RegistrySupplier<Block> STRIPED_FLORAL_WALLPAPER = registerBlock("striped_floral_wallpaper",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.PINK_WOOL).sound(SoundType.SPORE_BLOSSOM)));
    public static final RegistrySupplier<Block> STRIPED_FLORAL_WALLPAPER_BOTTOM = registerBlock("striped_floral_wallpaper_bottom",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.PINK_WOOL).sound(SoundType.SPORE_BLOSSOM)));
    public static final RegistrySupplier<Block> STRIPED_FLORAL_WALLPAPER_TOP = registerBlock("striped_floral_wallpaper_top",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.PINK_WOOL).sound(SoundType.SPORE_BLOSSOM)));
    public static final RegistrySupplier<Block> FLORAL_BERRY_WALLPAPER_BOTTOM = registerBlock("floral_berry_wallpaper_bottom",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.PINK_WOOL).sound(SoundType.SPORE_BLOSSOM)));
    public static final RegistrySupplier<Block> FLORAL_BERRY_WALLPAPER_TOP = registerBlock("floral_berry_wallpaper_top",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.PINK_WOOL).sound(SoundType.SPORE_BLOSSOM)));

    //WAINSCOTING
    public static final RegistrySupplier<Block> BLUE_WAINSCOTING = registerFuelBlock("blue_wainscoting",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(DyeColor.BLUE)), 300);
    public static final RegistrySupplier<Block> BROWN_WAINSCOTING = registerFuelBlock("brown_wainscoting",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(DyeColor.BLUE)), 300);
    public static final RegistrySupplier<Block> WILLOW_WAINSCOTING = registerFuelBlock("willow_wainscoting",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(DyeColor.PURPLE)), 300);
    public static final RegistrySupplier<Block> FLOWERING_WILLOW_WAINSCOTING = registerFuelBlock("flowering_willow_wainscoting",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(DyeColor.PURPLE)), 300);
    public static final RegistrySupplier<Block> POPLAR_WAINSCOTING = registerFuelBlock("poplar_wainscoting",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(DyeColor.YELLOW)), 300);
    public static final RegistrySupplier<Block> FLOWERING_POPLAR_WAINSCOTING = registerFuelBlock("flowering_poplar_wainscoting",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(DyeColor.YELLOW)), 300);
    public static final RegistrySupplier<Block> CRABAPPLE_WAINSCOTING = registerFuelBlock("crabapple_wainscoting",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(DyeColor.PINK)), 300);
    public static final RegistrySupplier<Block> FLOWERING_CRABAPPLE_WAINSCOTING = registerFuelBlock("flowering_crabapple_wainscoting",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(DyeColor.PINK)), 300);
    public static final RegistrySupplier<Block> SYCAMORE_WAINSCOTING = registerFuelBlock("sycamore_wainscoting",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(DyeColor.GREEN)), 300);
    public static final RegistrySupplier<Block> MAPLE_WAINSCOTING = registerFuelBlock("fluorescent_maple_wainscoting",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(DyeColor.LIGHT_BLUE).lightLevel(p -> 4)), 300);
    public static final RegistrySupplier<Block> BLUE_MUSHROOM_WAINSCOTING = registerFuelBlock("blue_mushroom_wainscoting",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(DyeColor.BLUE).sound(SoundType.SHROOMLIGHT)), 300);
    public static final RegistrySupplier<Block> RED_MUSHROOM_WAINSCOTING = registerFuelBlock("red_mushroom_wainscoting",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(DyeColor.RED).sound(SoundType.SHROOMLIGHT)), 300);
    public static final RegistrySupplier<Block> ALABASTER_WAINSCOTING = registerBlock("alabaster_wainscoting",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BLOCK)));

    //BRICKS AND TILES
    public static final RegistrySupplier<Block> GINGERBREAD_BRICKS = registerBlock("gingerbread_bricks",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.BRICKS).mapColor(DyeColor.BROWN).sound(SoundType.CHERRY_WOOD)));
    public static final RegistrySupplier<Block> GINGERBREAD_BRICKS_TOP = registerBlock("gingerbread_bricks_top",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.BRICKS).mapColor(DyeColor.BROWN).sound(SoundType.CHERRY_WOOD)));
    public static final RegistrySupplier<Block> GINGERBREAD_BRICKS_SIDE = registerBlock("gingerbread_bricks_corner",
            () -> new CustomHorizontalBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BRICKS).mapColor(DyeColor.BROWN).sound(SoundType.CHERRY_WOOD)));
    public static final RegistrySupplier<Block> GINGERBREAD_BRICKS_TOP_CORNER = registerBlock("gingerbread_bricks_top_corner",
            () -> new CustomHorizontalBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BRICKS).mapColor(DyeColor.BROWN).sound(SoundType.CHERRY_WOOD)));
    public static final RegistrySupplier<Block> GINGERBREAD_BRICK_STAIRS = registerBlock("gingerbread_brick_stairs",
            () -> new StairBlock(BlockRegistration.GINGERBREAD_BRICKS.get().defaultBlockState(),
                    BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_STAIRS).mapColor(DyeColor.BROWN).sound(SoundType.CHERRY_WOOD)));
    public static final RegistrySupplier<Block> GINGERBREAD_BRICK_SLAB = registerBlock("gingerbread_brick_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BRICKS).mapColor(DyeColor.BROWN).sound(SoundType.CHERRY_WOOD)));

    public static final RegistrySupplier<Block> ESPERANCA_TILE = registerBlock("esperanca_tile",
            () -> new CustomHorizontalBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.TERRACOTTA).mapColor(DyeColor.LIGHT_BLUE)));
    public static final RegistrySupplier<Block> LILIY_HILLS_TILE = registerBlock("lily_hills_tile",
            () -> new CustomHorizontalBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.TERRACOTTA).mapColor(DyeColor.BROWN)));
    public static final RegistrySupplier<Block> HANNISH_TILE = registerBlock("hannish_tile",
            () -> new CustomHorizontalBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.TERRACOTTA).mapColor(DyeColor.PURPLE)));
    public static final RegistrySupplier<Block> AURA_TILES = registerBlock("aura_tiles",
            () -> new CustomHorizontalBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.TERRACOTTA).mapColor(DyeColor.ORANGE)));
    public static final RegistrySupplier<Block> BIFURCATING_TILES = registerBlock("bifurcating_tiles",
            () -> new CustomHorizontalBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.TERRACOTTA).mapColor(DyeColor.WHITE)));
    public static final RegistrySupplier<Block> BLACK_AMARYLLIS_TILES = registerBlock("black_amaryllis_tiles",
            () -> new CustomHorizontalBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.TERRACOTTA).mapColor(DyeColor.BLACK)));
    public static final RegistrySupplier<Block> ROSETTE_TILES = registerBlock("rosette_tiles",
            () -> new CustomHorizontalBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.TERRACOTTA).mapColor(DyeColor.ORANGE)));
    public static final RegistrySupplier<Block> SEISMIC_TILES = registerBlock("seismic_tiles",
            () -> new CustomHorizontalBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.TERRACOTTA).mapColor(DyeColor.LIGHT_GRAY)));

    public static final RegistrySupplier<Block> VERDANT_TILE = registerBlock("verdant_tile",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.TERRACOTTA).mapColor(DyeColor.GREEN)));
    public static final RegistrySupplier<Block> VERDANT_TILE_EDGE = registerBlock("verdant_tile_edge",
            () -> new CustomHorizontalBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.TERRACOTTA).mapColor(DyeColor.GREEN)));
    public static final RegistrySupplier<Block> VERDANT_TILE_CORNER = registerBlock("verdant_tile_corner",
            () -> new CustomHorizontalBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.TERRACOTTA).mapColor(DyeColor.GREEN)));

    public static final RegistrySupplier<Block> MARBLE_TILE = registerBlock("marble_tile",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.TERRACOTTA).mapColor(DyeColor.WHITE)));
    public static final RegistrySupplier<Block> MARBLE_TILE_CHISELED = registerBlock("marble_tile_chiseled",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.TERRACOTTA).mapColor(DyeColor.YELLOW)));
    public static final RegistrySupplier<Block> MARBLE_TILE_BORDER = registerBlock("marble_tile_border",
            () -> new CustomHorizontalBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.TERRACOTTA).mapColor(DyeColor.WHITE)));
    public static final RegistrySupplier<Block> MARBLE_TILE_BORDER_CIRCLE = registerBlock("marble_tile_border_circle",
            () -> new CustomHorizontalBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.TERRACOTTA).mapColor(DyeColor.WHITE)));
    public static final RegistrySupplier<Block> MARBLE_TILE_BORDER_DETAIL = registerBlock("marble_tile_border_detailed",
            () -> new CustomHorizontalBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.TERRACOTTA).mapColor(DyeColor.WHITE)));
    public static final RegistrySupplier<Block> MARBLE_TILE_CORNER = registerBlock("marble_tile_corner",
            () -> new CustomHorizontalBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.TERRACOTTA).mapColor(DyeColor.WHITE)));
    public static final RegistrySupplier<Block> MARBLE_TILE_CORNER_CIRCLE = registerBlock("marble_tile_corner_circle",
            () -> new CustomHorizontalBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.TERRACOTTA).mapColor(DyeColor.WHITE)));

    public static final RegistrySupplier<Block> IRIDESCENT_TILES = registerBlock("tiles_iridescent",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.TERRACOTTA).mapColor(DyeColor.PINK)));
    public static final RegistrySupplier<Block> SMALL_IRIDESCENT_TILES = registerBlock("tiles_iridescent_small",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.TERRACOTTA).mapColor(DyeColor.PINK)));
    public static final RegistrySupplier<Block> GREEN_TILES = registerBlock("tiles_green",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.TERRACOTTA).mapColor(DyeColor.GREEN)));
    public static final RegistrySupplier<Block> SMALL_GREEN_TILES = registerBlock("subway_tiles_green",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.TERRACOTTA).mapColor(DyeColor.GREEN)));
    public static final RegistrySupplier<Block> YELLOW_TILES = registerBlock("tiles_yellow",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.TERRACOTTA).mapColor(DyeColor.YELLOW)));
    public static final RegistrySupplier<Block> SMALL_YELLOW_TILES = registerBlock("subway_tiles_yellow",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.TERRACOTTA).mapColor(DyeColor.YELLOW)));
    public static final RegistrySupplier<Block> PURPLE_TILES = registerBlock("tiles_purple",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.TERRACOTTA).mapColor(DyeColor.PURPLE)));
    public static final RegistrySupplier<Block> SMALL_PURPLE_TILES = registerBlock("subway_tiles_purple",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.TERRACOTTA).mapColor(DyeColor.PURPLE)));
    public static final RegistrySupplier<Block> PINK_TILES = registerBlock("tiles_pink",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.TERRACOTTA).mapColor(DyeColor.PINK)));
    public static final RegistrySupplier<Block> SMALL_PINK_TILES = registerBlock("subway_tiles_pink",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.TERRACOTTA).mapColor(DyeColor.PINK)));
    public static final RegistrySupplier<Block> KITCHEN_TILES = registerBlock("tiles_kitchen",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.TERRACOTTA).mapColor(DyeColor.RED)));

    public static final RegistrySupplier<Block> X_TILE_TERRACOTTA = registerBlock("x_tile_terracotta",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.TERRACOTTA).mapColor(DyeColor.BROWN)));
    public static final RegistrySupplier<Block> X_TILE_INVERSE_TERRACOTTA = registerBlock("x_tile_terracotta_inverse",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.TERRACOTTA).mapColor(DyeColor.BROWN)));
    public static final RegistrySupplier<Block> X_TILE_GRAY = registerBlock("x_tile_gray",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.TERRACOTTA).mapColor(DyeColor.GRAY)));
    public static final RegistrySupplier<Block> X_TILE_INVERSE_GRAY = registerBlock("x_tile_gray_inverse",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.TERRACOTTA).mapColor(DyeColor.GRAY)));
    public static final RegistrySupplier<Block> X_TILE_BLUE = registerBlock("x_tile_blue",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.TERRACOTTA).mapColor(DyeColor.BLUE)));
    public static final RegistrySupplier<Block> X_TILE_INVERSE_BLUE = registerBlock("x_tile_blue_inverse",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.TERRACOTTA).mapColor(DyeColor.BLUE)));

    public static final RegistrySupplier<Block> STONE_TEXTILES = registerBlock("textile_block_stone",
            () -> new CustomHorizontalBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.STONE_BRICKS)));

    public static final RegistrySupplier<Block> WICKER_BLOCK = registerFuelBlock("wicker_block",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).sound(SoundType.BAMBOO).strength(0.5f)), 100);
    public static final RegistrySupplier<Block> CHISELED_GOLD_BLOCK = registerBlock("chiseled_gold_block",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.GOLD_BLOCK)));
    public static final RegistrySupplier<Block> VARYING_BRICKS = registerBlock("antique_bricks",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.BRICKS)));
    public static final RegistrySupplier<Block> VARYING_BRICKS_BORDER = registerBlock("antique_bricks_border",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.BRICKS)));
    public static final RegistrySupplier<Block> EYE_BLOCK = registerBlock("eye_block",
            () -> new EyeBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.HAY_BLOCK).sound(SoundType.FROGSPAWN)));
    public static final RegistrySupplier<Block> PUMPKIN_BOOKSHELF = registerBlock("pumpkin_bookshelf",
            () -> new CustomHorizontalBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BOOKSHELF).mapColor(DyeColor.ORANGE)));
    public static final RegistrySupplier<Block> DYNASTY_DOOR = registerFuelBlock("dynasty_door",
            () -> new DoorBlock(BlockSetType.OAK, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_DOOR).mapColor(DyeColor.CYAN)), 300);

    public static final RegistrySupplier<Block> FLOWERING_CARPET_CRABAPPLE = registerBlock("flower_carpet_crabapple",
            () -> new FlowerCarpetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GLOW_LICHEN).mapColor(DyeColor.GREEN).lightLevel(p -> 0)));
    public static final RegistrySupplier<Block> FLOWERING_CARPET_WILLOW = registerBlock("flower_carpet_willow",
            () -> new FlowerCarpetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GLOW_LICHEN).mapColor(DyeColor.GREEN).lightLevel(p -> 0)));
    public static final RegistrySupplier<Block> FLOWERING_CARPET_POPLAR = registerBlock("flower_carpet_poplar",
            () -> new FlowerCarpetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GLOW_LICHEN).mapColor(DyeColor.GREEN).lightLevel(p -> 0)));

    public static final RegistrySupplier<Block> ALABASTER_WINDOW_DIVIDED = registerBlock("alabaster_window_divided",
            () -> new CustomGlassBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS)));
    public static final RegistrySupplier<Block> ALABASTER_WINDOW_PANE = registerBlock("alabaster_window_pane",
            () -> new IronBarsBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS_PANE)));

    public static final RegistrySupplier<Block> GREENHOUSE_WINDOW_ARCH_LEFT = registerBlock("greenhouse_window_arch_left",
            () -> new CustomHorizontalGlassBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS)));
    public static final RegistrySupplier<Block> GREENHOUSE_WINDOW_ARCH_RIGHT = registerBlock("greenhouse_window_arch_right",
            () -> new CustomHorizontalGlassBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS)));
    public static final RegistrySupplier<Block> GREENHOUSE_WINDOW_CIRCLE = registerBlock("greenhouse_window_circle",
            () -> new CustomGlassBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS)));
    public static final RegistrySupplier<Block> GREENHOUSE_WINDOW_POINT = registerBlock("greenhouse_window_pointed",
            () -> new CustomHorizontalGlassBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS)));
    public static final RegistrySupplier<Block> GREENHOUSE_WINDOW = registerBlock("greenhouse_window",
            () -> new CustomGlassBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS)));
    public static final RegistrySupplier<Block> GREENHOUSE_WINDOW_RADIAL_LEFT = registerBlock("greenhouse_window_radial_left",
            () -> new CustomHorizontalGlassBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS)));
    public static final RegistrySupplier<Block> GREENHOUSE_WINDOW_RADIAL_RIGHT = registerBlock("greenhouse_window_radial_right",
            () -> new CustomHorizontalGlassBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS)));
    public static final RegistrySupplier<Block> GREENHOUSE_WINDOW_ROUNDED = registerBlock("greenhouse_window_rounded",
            () -> new CustomHorizontalGlassBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS)));

    public static final RegistrySupplier<Block> WOOD_WINDOW_DIVIDED = registerBlock("wooden_window_divided",
            () -> new CustomGlassBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS).mapColor(DyeColor.BROWN)));
    public static final RegistrySupplier<Block> WOOD_WINDOW_PANE = registerBlock("wooden_window_pane",
            () -> new IronBarsBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS_PANE).mapColor(DyeColor.BROWN)));

    public static final RegistrySupplier<Block> ALABASTER_SCREEN_DOOR = registerBlock("alabaster_screen_door",
            () -> new DoorBlock(BlockSetType.STONE, BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_DOOR)));
    public static final RegistrySupplier<Block> ALABASTER_FRENCH_DOOR = registerBlock("alabaster_french_door",
            () -> new DoorBlock(BlockSetType.STONE, BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_DOOR)));
    public static final RegistrySupplier<Block> WOOD_SCREEN_DOOR = registerBlock("wooden_screen_door",
            () -> new DoorBlock(BlockSetType.OAK, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_DOOR)));
    public static final RegistrySupplier<Block> WOOD_FRENCH_DOOR = registerBlock("wooden_french_door",
            () -> new DoorBlock(BlockSetType.OAK, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_DOOR)));

    public static final RegistrySupplier<Block> COLOSSEO_PILLAR = registerBlock("colosseo_pillar",
            () -> new DirectionalPillarBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_PILLAR).mapColor(DyeColor.RED)));
    public static final RegistrySupplier<Block> COLOSSEO_PILLAR_BASE = registerBlock("colosseo_pillar_base",
            () -> new DirectionalPillarBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_PILLAR).mapColor(DyeColor.RED)));
    public static final RegistrySupplier<Block> COLOSSEO_PILLAR_TOP = registerBlock("colosseo_pillar_top",
            () -> new DirectionalPillarBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_PILLAR).mapColor(DyeColor.RED)));

    public static final RegistrySupplier<Block> HONEY_JAR_BLOCK = registerBlock("jam_jar_honey",
            () -> new CustomHorizontalBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS).sound(SoundType.SCULK_CATALYST)));
    public static final RegistrySupplier<Block> ORANGE_JAR_BLOCK = registerBlock("jam_jar_orange",
            () -> new CustomHorizontalBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS).sound(SoundType.SCULK_CATALYST)));
    public static final RegistrySupplier<Block> CHERRY_JAR_BLOCK = registerBlock("jam_jar_cherry",
            () -> new CustomHorizontalBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS).sound(SoundType.SCULK_CATALYST)));
    public static final RegistrySupplier<Block> STRAWBERRY_JAR_BLOCK = registerBlock("jam_jar_strawberry",
            () -> new CustomHorizontalBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS).sound(SoundType.SCULK_CATALYST)));
    public static final RegistrySupplier<Block> BLUEBERRY_JAR_BLOCK = registerBlock("jam_jar_blueberry",
            () -> new CustomHorizontalBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS).sound(SoundType.SCULK_CATALYST)));
    public static final RegistrySupplier<Block> APRICOT_JAR_BLOCK = registerBlock("jam_jar_apricot",
            () -> new CustomHorizontalBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS).sound(SoundType.SCULK_CATALYST)));

    public static final RegistrySupplier<Block> ART_NOUVEAU_DOOR = registerFuelBlock("art_nouveau_door",
            () -> new DoorBlock(BlockSetType.OAK, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_DOOR).mapColor(DyeColor.YELLOW)), 300);
    public static final RegistrySupplier<Block> ART_NOUVEAU_DOOR_DARK = registerFuelBlock("art_nouveau_door_dark",
            () -> new DoorBlock(BlockSetType.OAK, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_DOOR).mapColor(DyeColor.BROWN)), 300);


    public static final RegistrySupplier<Block> MARBLE_BALUSTRADE = registerBlock("marble_balustrade",
            () -> new FenceBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.STONE_BRICK_WALL).mapColor(DyeColor.WHITE)));
    public static final RegistrySupplier<Block> MARBLE_PICKET_FENCE = registerBlock("marble_picket_fence",
            () -> new FenceBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.STONE_BRICK_WALL).mapColor(DyeColor.WHITE)));
    public static final RegistrySupplier<Block> MARBLE_PICKET_FENCE_GATE = registerBlock("marble_picket_fence_gate",
            () -> new PicketFenceGateBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.STONE_BRICK_WALL).mapColor(DyeColor.WHITE)));

    public static final RegistrySupplier<Block> CHALCEDONY_BALUSTRADE = registerBlock("chalcedony_balustrade",
            () -> new FenceBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.STONE_BRICK_WALL).mapColor(DyeColor.WHITE)));
    public static final RegistrySupplier<Block> CHALCEDONY_PICKET_FENCE = registerBlock("chalcedony_picket_fence",
            () -> new FenceBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.STONE_BRICK_WALL).mapColor(DyeColor.WHITE)));
    public static final RegistrySupplier<Block> CHALCEDONY_PICKET_FENCE_GATE = registerBlock("chalcedony_picket_fence_gate",
            () -> new PicketFenceGateBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.STONE_BRICK_WALL).mapColor(DyeColor.WHITE)));

    public static final RegistrySupplier<Block> DEEP_CHALCEDONY_BALUSTRADE = registerBlock("deep_chalcedony_balustrade",
            () -> new FenceBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.STONE_BRICK_WALL).mapColor(DyeColor.BLUE)));
    public static final RegistrySupplier<Block> DEEP_CHALCEDONY_PICKET_FENCE = registerBlock("deep_chalcedony_picket_fence",
            () -> new FenceBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.STONE_BRICK_WALL).mapColor(DyeColor.BLUE)));
    public static final RegistrySupplier<Block> DEEP_CHALCEDONY_PICKET_FENCE_GATE = registerBlock("deep_chalcedony_picket_fence_gate",
            () -> new PicketFenceGateBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.STONE_BRICK_WALL).mapColor(DyeColor.BLUE)));

    public static final RegistrySupplier<Block> WOODEN_PICKET_FENCE = registerFuelBlock("wooden_picket_fence",
            () -> new CustomWoodFenceBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_FENCE).mapColor(DyeColor.BROWN)), 300);
    public static final RegistrySupplier<Block> WOODEN_PICKET_FENCE_GATE = registerFuelBlock("wooden_picket_fence_gate",
            () -> new WoodPicketFenceGateBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_FENCE).mapColor(DyeColor.BROWN)), 300);

    //MISC FULL BLOCKS
    //CAT WINDOWS
    public static final RegistrySupplier<Block> BLACK_CAT_WINDOW = registerBlock("black_cat_window",
            () -> new CustomGlassBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS)));
    public static final RegistrySupplier<Block> BLACK_CAT_WINDOW_PANE = registerBlock("black_cat_window_pane",
            () -> new IronBarsBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS_PANE)));

    //PLANTER BOXES
    public static final RegistrySupplier<Block> YELLOW_PLANTER = registerBlock("tarrey_town_planter_yellow",
            () -> new PlanterBoxBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.FARMLAND).mapColor(DyeColor.YELLOW).sound(SoundType.WOOD)));
    public static final RegistrySupplier<Block> PINK_PLANTER = registerBlock("tarrey_town_planter_pink",
            () -> new PlanterBoxBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.FARMLAND).mapColor(DyeColor.PINK).sound(SoundType.WOOD)));
    public static final RegistrySupplier<Block> GREEN_PLANTER = registerBlock("tarrey_town_planter_green",
            () -> new PlanterBoxBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.FARMLAND).mapColor(DyeColor.GREEN).sound(SoundType.WOOD)));
    public static final RegistrySupplier<Block> PURPLE_PLANTER = registerBlock("tarrey_town_planter_purple",
            () -> new PlanterBoxBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.FARMLAND).mapColor(DyeColor.PURPLE).sound(SoundType.WOOD)));
    public static final RegistrySupplier<Block> FLUORESCENT_PLANTER = registerBlock("tarrey_town_planter_fluorescent",
            () -> new PlanterBoxBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.FARMLAND).mapColor(DyeColor.LIGHT_BLUE).sound(SoundType.WOOD).lightLevel(p -> 4)));
    public static final RegistrySupplier<Block> BEIGE_PLANTER = registerBlock("tarrey_town_planter_beige",
            () -> new PlanterBoxBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.FARMLAND).mapColor(DyeColor.LIGHT_GRAY).sound(SoundType.WOOD)));
    public static final RegistrySupplier<Block> BLUE_PLANTER = registerBlock("tarrey_town_planter_blue",
            () -> new PlanterBoxBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.FARMLAND).mapColor(DyeColor.BLUE).sound(SoundType.WOOD)));
    public static final RegistrySupplier<Block> RED_PLANTER = registerBlock("tarrey_town_planter_red",
            () -> new PlanterBoxBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.FARMLAND).mapColor(DyeColor.RED).sound(SoundType.WOOD)));



    //FURNITURE
    //SMALL FURNITURE
    //MISC
    public static final RegistrySupplier<Block> BIRDHOUSE_UNPAINTED = registerBlock("birdhouse_unpainted",
            () -> new BirdhouseBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).noOcclusion()));
    public static final RegistrySupplier<Block> BIRDHOUSE_RED = registerBlock("birdhouse_red",
            () -> new BirdhouseBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(DyeColor.RED).noOcclusion()));
    public static final RegistrySupplier<Block> BIRDHOUSE_BLUE = registerBlock("birdhouse_blue",
            () -> new BirdhouseBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(DyeColor.BLUE).noOcclusion()));
    public static final RegistrySupplier<Block> BIRDHOUSE_PASTEL = registerBlock("birdhouse_pastel",
            () -> new BirdhouseBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(DyeColor.PINK).noOcclusion()));

    public static final RegistrySupplier<Block> CARDBOARD_BOX = registerBlock("cardboard_box_open",
            () -> new CardboardBoxBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.HAY_BLOCK).mapColor(DyeColor.BROWN)));

    public static final RegistrySupplier<Block> KITCHEN_SCALE = registerBlock("analog_kitchen_scale",
            () -> new MediumFurnitureBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK).mapColor(DyeColor.RED)));
    public static final RegistrySupplier<Block> ANTIQUE_MINI_TABLE = registerBlock("antique_mini_table",
            () -> new AntiqueMiniTableBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(DyeColor.BROWN).noOcclusion()));
    public static final RegistrySupplier<Block> ANCIENT_CODEX = registerBlock("ancient_codex",
            () -> new AncientCodexBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(DyeColor.BROWN).noOcclusion()));
    public static final RegistrySupplier<Block> ANTIQUE_BOOK_STAND = registerBlock("antique_book_stand",
            () -> new AntiqueBookStandBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(DyeColor.BROWN).noOcclusion()));



    public static final RegistrySupplier<Block> BUNNY_BOOK_ENDS = registerBlock("bunny_book_ends",
            () -> new BunnyBookendsBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CHERRY_WOOD).mapColor(DyeColor.YELLOW)));
    public static final RegistrySupplier<Block> BOX_OF_PAINTS = registerBlock("box_of_paints",
            () -> new ShortMediumFurnitureBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(DyeColor.BROWN)));

    public static final RegistrySupplier<Block> THREAD_SPOOL_YELLOW = registerBlock("spool_of_thread_yellow",
            () -> new ThreadSpoolBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.YELLOW_WOOL)));
    public static final RegistrySupplier<Block> THREAD_SPOOL_GREEN = registerBlock("spool_of_thread_green",
            () -> new ThreadSpoolBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GREEN_WOOL)));
    public static final RegistrySupplier<Block> THREAD_SPOOL_PURPLE = registerBlock("spool_of_thread_purple",
            () -> new ThreadSpoolBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.PURPLE_WOOL)));
    public static final RegistrySupplier<Block> THREAD_SPOOL_PINK = registerBlock("spool_of_thread_pink",
            () -> new ThreadSpoolBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.PINK_WOOL)));
    public static final RegistrySupplier<Block> CAT_MUGS_CLUTTERED = registerBlock("cat_mugs_cluttered",
            () -> new ShortMediumFurnitureBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BLUE_WOOL).sound(SoundType.DECORATED_POT).strength(0.3f)));
    public static final RegistrySupplier<Block> CAT_PLANT_POT_BLACK = registerBlock("cat_plant_pot_black",
            () -> new CatPlantPotBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BLACK_WOOL).sound(SoundType.DECORATED_POT)));
    public static final RegistrySupplier<Block> CAT_PLANT_POT_ORANGE = registerBlock("cat_plant_pot_orange",
            () -> new CatPlantPotBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.ORANGE_CONCRETE).sound(SoundType.DECORATED_POT)));
    public static final RegistrySupplier<Block> COFFEE_GRINDER = registerBlock("coffee_grinder",
            () -> new MediumFurnitureBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS)));
    public static final RegistrySupplier<Block> ENDTABLE_DECOR = registerBlock("endtable_decor",
            () -> new MediumFurnitureBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.HAY_BLOCK).sound(SoundType.DECORATED_POT).noCollission()));
    public static final RegistrySupplier<Block> MINI_CACTUS_SET = registerBlock("mini_cactus_set",
            () -> new MediumFurnitureBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GREEN_WOOL).sound(SoundType.DECORATED_POT).strength(0.2f)));
    public static final RegistrySupplier<Block> MUSHROOM_JARS = registerBlock("mushroom_jars",
            () -> new MushroomJarsBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BROWN_WOOL).sound(SoundType.GLASS).mapColor(DyeColor.BROWN).strength(0.2f)));
    public static final RegistrySupplier<Block> NEWSPAPER_PILE_SHORT = registerBlock("newspaper_pile_short",
            () -> new ShortPaperPileBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.WHITE_WOOL).sound(SoundType.SPORE_BLOSSOM).mapColor(DyeColor.WHITE).strength(0.2f)));
    public static final RegistrySupplier<Block> NEWSPAPER_PILE_TALL = registerBlock("newspaper_pile_tall",
            () -> new TallPaperPileBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.WHITE_WOOL).sound(SoundType.SPORE_BLOSSOM).mapColor(DyeColor.WHITE).strength(0.2f)));
    public static final RegistrySupplier<Block> PAPER_PILE = registerBlock("paper_pile",
            () -> new ShortPaperPileBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.WHITE_WOOL).sound(SoundType.SPORE_BLOSSOM).mapColor(DyeColor.WHITE).strength(0.2f)));
    public static final RegistrySupplier<Block> FENCE_SHELF = registerBlock("fence_shelf_blue",
            () -> new FenceShelfBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(DyeColor.BLUE)));
    public static final RegistrySupplier<Block> HANGING_PLANT_POT_FLOWERS = registerBlock("hanging_plant_pot_flowers",
            () -> new HangingPlantPotBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).sound(SoundType.DECORATED_POT).mapColor(DyeColor.BROWN).strength(0.4f)));
    public static final RegistrySupplier<Block> HANGING_PLANT_POT_GRASS = registerBlock("hanging_plant_pot_grass",
            () -> new HangingPlantPotBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).sound(SoundType.DECORATED_POT).mapColor(DyeColor.BROWN).strength(0.4f)));
    public static final RegistrySupplier<Block> PEDESTAL_HK = registerBlock("pedestal_hk",
            () -> new PedestalBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(DyeColor.ORANGE)));
    public static final RegistrySupplier<Block> PICNIC_BASKET = registerBlock("picnic_basket",
            () -> new PicnicBasketBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BLUE_WOOL).mapColor(DyeColor.BLUE)));
    public static final RegistrySupplier<Block> PICNIC_BASKET_PREPARED = registerBlock("picnic_basket_prepared",
            () -> new PicnicBasketBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BLUE_WOOL).mapColor(DyeColor.BLUE)));

    public static final RegistrySupplier<Block> BASKET_OF_FLOWERS = registerBlock("basket_of_flowers",
            () -> new ProduceBasketBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.YELLOW_WOOL).mapColor(DyeColor.YELLOW)));
    public static final RegistrySupplier<Block> BASKET_OF_PRODUCE = registerBlock("basket_of_produce",
            () -> new ProduceBasketBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.ORANGE_WOOL).mapColor(DyeColor.ORANGE)));

    public static final RegistrySupplier<Block> ROW_OF_SMALL_BOOKS = registerBlock("row_of_small_books",
            () -> new SmallBookRowBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.HAY_BLOCK).sound(SoundType.CHERRY_WOOD).mapColor(DyeColor.BLUE)));
    public static final RegistrySupplier<Block> ROW_OF_SMALL_BOOKS_PASTEL = registerBlock("row_of_small_books_pastel",
            () -> new SmallBookRowBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.HAY_BLOCK).sound(SoundType.CHERRY_WOOD).mapColor(DyeColor.PINK)));
    public static final RegistrySupplier<Block> ROW_OF_SMALL_BOOKS_SHELVED = registerBlock("row_of_small_books_shelved",
            () -> new ShelvedBooksBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(DyeColor.BLUE)));
    public static final RegistrySupplier<Block> ROW_OF_SMALL_BOOKS_PASTEL_SHELVED = registerBlock("row_of_small_books_pastel_shelved",
            () -> new ShelvedBooksBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(DyeColor.PINK)));
    public static final RegistrySupplier<Block> SMALL_SHELF = registerBlock("small_shelf",
            () -> new SmallShelfBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(DyeColor.BROWN)));
    public static final RegistrySupplier<Block> SMALL_SHELF_PINK = registerBlock("small_shelf_pink",
            () -> new SmallShelfBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(DyeColor.PINK)));
    public static final RegistrySupplier<Block> RUBIKS_CUBE = registerBlock("rubiks_cube",
            () -> new RubiksCubeBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BLUE_WOOL).sound(SoundType.DEEPSLATE_BRICKS).mapColor(DyeColor.RED)));
    public static final RegistrySupplier<Block> RUBIKS_CUBE_PASTEL = registerBlock("rubiks_cube_pastel",
            () -> new RubiksCubeBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BLUE_WOOL).sound(SoundType.DEEPSLATE_BRICKS).mapColor(DyeColor.PINK)));
    public static final RegistrySupplier<Block> SCATTERED_PAPERS = registerBlock("scattered_papers",
            () -> new FlatFloorBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.SPORE_BLOSSOM).mapColor(DyeColor.WHITE).noCollission()));
    public static final RegistrySupplier<Block> SEWING_MACHINE_ANTIQUE = registerBlock("sewing_machine_antique",
            () -> new MediumFurnitureBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK).sound(SoundType.ANVIL).mapColor(DyeColor.BLACK)));
    public static final RegistrySupplier<Block> SMALL_BUSH = registerBlock("small_bush",
            () -> new MediumFurnitureBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LEAVES)));
    public static final RegistrySupplier<Block> TEDDY_BEAR = registerBlock("teddy_bear",
            () -> new MediumFurnitureBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BROWN_WOOL)));

    public static final RegistrySupplier<Block> POLAROID_CAMERA = registerBlock("polaroid_camera",
            () -> new PolaroidCameraBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GRAY_WOOL).sound(SoundType.SCAFFOLDING)));

    public static final RegistrySupplier<Block> RED_MUSHROOM_TV = registerBlock("red_mushroom_tv",
            () -> new MushroomTVBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(DyeColor.RED).lightLevel(p -> p.getValue(MushroomTVBlock.CHANNEL) == 0 ? 0 : 7)));
    public static final RegistrySupplier<Block> RED_MUSHROOM_LAMP = registerBlock("red_mushroom_lamp",
            () -> new MushroomLampBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(DyeColor.BLUE).lightLevel(p -> 15)));
    public static final RegistrySupplier<Block> RED_MUSHROOM_TABLE = registerBlock("red_mushroom_table",
            () -> new MushroomTableBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(DyeColor.RED)));
    public static final RegistrySupplier<Block> RED_MUSHROOM_WARDROBE = registerBlock("red_mushroom_wardrobe",
            () -> new MushroomWardrobeBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(DyeColor.RED).noOcclusion()));
    public static final RegistrySupplier<Block> RED_MUSHROOM_BED = registerBed("red_mushroom_bed", "mushroom", BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(DyeColor.RED).noOcclusion());

    public static final RegistrySupplier<Block> BLUE_MUSHROOM_TV = registerBlock("blue_mushroom_tv",
            () -> new MushroomTVBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(DyeColor.BLUE).lightLevel(p -> p.getValue(MushroomTVBlock.CHANNEL) == 0 ? 0 : 7)));
    public static final RegistrySupplier<Block> BLUE_MUSHROOM_LAMP = registerBlock("blue_mushroom_lamp",
            () -> new MushroomLampBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(DyeColor.BLUE).lightLevel(p -> 15)));
    public static final RegistrySupplier<Block> BLUE_MUSHROOM_TABLE = registerBlock("blue_mushroom_table",
            () -> new MushroomTableBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(DyeColor.BLUE)));
    public static final RegistrySupplier<Block> BLUE_MUSHROOM_WARDROBE = registerBlock("blue_mushroom_wardrobe",
            () -> new MushroomWardrobeBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(DyeColor.BLUE).noOcclusion()));
    public static final RegistrySupplier<Block> BLUE_MUSHROOM_BED = registerBed("blue_mushroom_bed", "mushroom", BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(DyeColor.BLUE).noOcclusion());


    //TODO idr if i ahve another to do somewhere else sorry
    public static final RegistrySupplier<Block> BOOK_OPEN = registerBlock("book_open",
            () -> new ShortMediumFurnitureBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BROWN_WOOL).sound(SoundType.CHERRY_WOOD).strength(0.2f)));
    public static final RegistrySupplier<Block> BRASS_KEY = registerBlock("brass_key",
            () -> new SmallFurnitureBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).sound(SoundType.STONE).strength(0.5f)));
    public static final RegistrySupplier<Block> ENVELOPE_STACK = registerBlock("envelope_stack",
            () -> new FlatClutterBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BROWN_WOOL).sound(SoundType.SPORE_BLOSSOM).strength(0.2f)));
    public static final RegistrySupplier<Block> FLOWER_DESK_LAMP = registerBlock("flower_desk_lamp",
            () -> new FlowerDeskLampBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.PINK_WOOL).strength(0.4f).sound(SoundType.CHERRY_LEAVES).lightLevel(p -> 15)));
    public static final RegistrySupplier<Block> FLOWER_SHELF_BLUE = registerBlock("flower_shelf_blue",
            () -> new FlowerShelfBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).strength(0.4f)));
    public static final RegistrySupplier<Block> FLOWER_SHELF_GREEN = registerBlock("flower_shelf_green",
            () -> new FlowerShelfBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).strength(0.4f)));
    public static final RegistrySupplier<Block> FLOWER_SHELF_PASTEL_YELLOW = registerBlock("flower_shelf_pastel_yellow",
            () -> new FlowerShelfBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).strength(0.4f)));
    public static final RegistrySupplier<Block> FLOWER_SHELF_PINK = registerBlock("flower_shelf_pink",
            () -> new FlowerShelfBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).strength(0.4f)));
    public static final RegistrySupplier<Block> FLOWER_SHELF_PURPLE = registerBlock("flower_shelf_purple",
            () -> new FlowerShelfBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).strength(0.4f)));
    public static final RegistrySupplier<Block> FLOWER_SHELF_YELLOW = registerBlock("flower_shelf_yellow",
            () -> new FlowerShelfBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).strength(0.4f)));
    public static final RegistrySupplier<Block> FLOWER_SHELF_CANDLE_BLUE = registerBlock("flower_shelf_candle_blue",
            () -> new ShelfCandleBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.WHITE_WOOL).sound(SoundType.CANDLE).strength(0.1f).lightLevel(p -> p.getValue(ShelfCandleBlock.LIT).equals(true) ? 10 : 0)));
    public static final RegistrySupplier<Block> FLOWER_SHELF_CANDLE_GREEN = registerBlock("flower_shelf_candle_green",
            () -> new ShelfCandleBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.WHITE_WOOL).sound(SoundType.CANDLE).strength(0.1f).lightLevel(p -> p.getValue(ShelfCandleBlock.LIT).equals(true) ? 10 : 0)));
    public static final RegistrySupplier<Block> FLOWER_SHELF_CANDLE_PASTEL_YELLOW = registerBlock("flower_shelf_candle_pastel_yellow",
            () -> new ShelfCandleBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.WHITE_WOOL).sound(SoundType.CANDLE).strength(0.1f).lightLevel(p -> p.getValue(ShelfCandleBlock.LIT).equals(true) ? 10 : 0)));
    public static final RegistrySupplier<Block> FLOWER_SHELF_CANDLE_PINK = registerBlock("flower_shelf_candle_pink",
            () -> new ShelfCandleBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.WHITE_WOOL).sound(SoundType.CANDLE).strength(0.1f).lightLevel(p -> p.getValue(ShelfCandleBlock.LIT).equals(true) ? 10 : 0)));
    public static final RegistrySupplier<Block> FLOWER_SHELF_CANDLE_PURPLE = registerBlock("flower_shelf_candle_purple",
            () -> new ShelfCandleBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.WHITE_WOOL).sound(SoundType.CANDLE).strength(0.1f).lightLevel(p -> p.getValue(ShelfCandleBlock.LIT).equals(true) ? 10 : 0)));
    public static final RegistrySupplier<Block> FLOWER_SHELF_CANDLE_YELLOW = registerBlock("flower_shelf_candle_yellow",
            () -> new ShelfCandleBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.WHITE_WOOL).sound(SoundType.CANDLE).strength(0.1f).lightLevel(p -> p.getValue(ShelfCandleBlock.LIT).equals(true) ? 10 : 0)));
    public static final RegistrySupplier<Block> FLOWER_SHELF_PLANT = registerBlock("flower_shelf_plant",
            () -> new FlowerShelfPlantBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.WHITE_WOOL).sound(SoundType.DECORATED_POT).strength(0.2f)));
    public static final RegistrySupplier<Block> FLOWER_TEA_KETTLE = registerBlock("flower_tea_kettle",
            () -> new TeaKettleBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.WHITE_WOOL).sound(SoundType.DECORATED_POT)));
    public static final RegistrySupplier<Block> HEAVENLY_ORNAMENTAL_ARRAY = registerBlock("heavenly_ornamental_array",
            () -> new HeavenlyArrayBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).sound(SoundType.AMETHYST).strength(0.3f).noOcclusion().lightLevel(p -> 8)));
    public static final RegistrySupplier<Block> SALT_PEPPER_SHAKERS = registerBlock("salt_pepper_shakers",
            () -> new SaltAndPepperBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS)));
    public static final RegistrySupplier<Block> SAND_SEAL_PLUSH_BLUE = registerBlock("sand_seal_plush_blue",
            () -> new SandsealPlushBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BROWN_WOOL)));
    public static final RegistrySupplier<Block> SAND_SEAL_PLUSH_GREEN = registerBlock("sand_seal_plush_green",
            () -> new SandsealPlushBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BROWN_WOOL)));
    public static final RegistrySupplier<Block> SAND_SEAL_PLUSH_RED = registerBlock("sand_seal_plush_red",
            () -> new SandsealPlushBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BROWN_WOOL)));
    public static final RegistrySupplier<Block> SKETCHBOOK_SINGLE = registerBlock("sketchbook_single",
            () -> new FlatClutterBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.YELLOW_WOOL).sound(SoundType.SPORE_BLOSSOM).strength(0.2f)));
    public static final RegistrySupplier<Block> STACK_OF_BOOKS = registerBlock("stack_of_books",
            () -> new MediumFurnitureBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GREEN_WOOL).sound(SoundType.CHERRY_WOOD)));
    public static final RegistrySupplier<Block> STACK_OF_BOOKS_TALL = registerBlock("stack_of_books_tall",
            () -> new BookStackBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GREEN_WOOL).sound(SoundType.CHERRY_WOOD)));
    public static final RegistrySupplier<Block> SWEETHEART_BAKING_SET_BOWL = registerBlock("sweetheart_baking_set_bowl",
            () -> new MediumFurnitureBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.PINK_WOOL).sound(SoundType.WOOD).strength(0.2f)));
    public static final RegistrySupplier<Block> SWEETHEART_BAKING_SET_INGREDIENTS = registerBlock("sweetheart_baking_set_ingredients",
            () -> new BakingIngredientsBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BROWN_WOOL).noOcclusion()));
    public static final RegistrySupplier<Block> WINE_BOTTLE_RACK = registerBlock("wine_bottle_rack",
            () -> new WineBottleRackBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).strength(0.5f)));
    public static final RegistrySupplier<Block> WINE_BOTTLES = registerBlock("wine_bottles",
            () -> new WineBottlesBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BROWN_WOOL).sound(SoundType.GLASS).strength(0.2f)));
    public static final RegistrySupplier<Block> YELLOW_NOTEPAD = registerBlock("yellow_notepad",
            () -> new FlatClutterBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BROWN_WOOL).sound(SoundType.SPORE_BLOSSOM).strength(0.2f)));
    public static final RegistrySupplier<Block> FABRIC_BOLTS = registerBlock("fabric_bolts",
            () -> new FabricBoltsBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BROWN_WOOL).strength(0.4f)));
    public static final RegistrySupplier<Block> SCISSORS_AND_THREAD = registerBlock("scissors_and_thread",
            () -> new FlatClutterBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BROWN_WOOL).noCollission().strength(0.2f)));
    public static final RegistrySupplier<Block> SLICED_BREAD = registerBlock("sliced_bread",
            () -> new SlicedBreadBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BROWN_WOOL)));
    public static final RegistrySupplier<Block> VIAL_STAND = registerBlock("vial_stand",
            () -> new VialStandBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS).strength(0.4f)));
    public static final RegistrySupplier<Block> PINEAPPLE = registerBlock("pineapple",
            () -> new PineappleBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.MELON).strength(0.3f)));
    public static final RegistrySupplier<Block> HONEYCOMB_LAMP = registerBlock("honeycomb_lamp",
            () -> new HoneycombLampBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS).sound(SoundType.HONEY_BLOCK).lightLevel(p -> 15)));
    public static final RegistrySupplier<Block> SEAWEED_PLANTER = registerBlock("seaweed_planter",
            () -> new MediumFurnitureBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.TERRACOTTA).sound(SoundType.DECORATED_POT).mapColor(DyeColor.GREEN)));
    //TODO remove maybe?
    public static final RegistrySupplier<Block> MUSHROOM_FLAT = registerBlock("mushroom_flat",
            () -> new MediumFurnitureBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BROWN_WOOL)));

    //SMALL STORAGE
    //MISC
    public static final RegistrySupplier<Block> BRIEFCASE_BLANK = registerBlock("briefcase_blank",
            () -> new BriefcaseBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(DyeColor.RED)));
    public static final RegistrySupplier<Block> BRIEFCASE_ROVER = registerBlock("briefcase_rover",
            () -> new BriefcaseBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(DyeColor.RED)));
    public static final RegistrySupplier<Block> SAFE_NOVAKID = registerBlock("safe_novakid",
            () -> new NovakidSafeBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK).sound(SoundType.ANVIL)));
    public static final RegistrySupplier<Block> FILING_BOX = registerBlock("filing_box",
            () -> new FilingBoxBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BLACK_WOOL).sound(SoundType.WOOD)));

    //KITCHEN SETS
    public static final RegistrySupplier<Block> KITCHEN_SET_BROWN_CABINET = registerBlock("kitchen_set_brown_cabinet",
            () -> new KitchenCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS)));
    public static final RegistrySupplier<Block> KITCHEN_SET_BROWN_CABINET_MINI = registerBlock("kitchen_set_brown_cabinet_mini",
            () -> new KitchenHalfCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS)));
    public static final RegistrySupplier<Block> KITCHEN_SET_BROWN_CABINET_GLASS = registerBlock("kitchen_set_brown_cabinet_glass",
            () -> new KitchenCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS)));
    public static final RegistrySupplier<Block> KITCHEN_SET_BROWN_CABINET_INNER_CORNER = registerBlock("kitchen_set_brown_cabinet_inner_corner",
            () -> new KitchenInnerCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS)));
    public static final RegistrySupplier<Block> KITCHEN_SET_BROWN_CABINET_OUTER_CORNER = registerBlock("kitchen_set_brown_cabinet_outer_corner",
            () -> new KitchenOuterCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS)));
    public static final RegistrySupplier<Block> KITCHEN_SET_BROWN_CABINET_OPEN = registerBlock("kitchen_set_brown_cabinet_open",
            () -> new KitchenCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS)));
    public static final RegistrySupplier<Block> KITCHEN_SET_BROWN_COUNTER = registerBlock("kitchen_set_brown_counter",
            () -> new KitchenCounterBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS)));
    public static final RegistrySupplier<Block> KITCHEN_SET_BROWN_COUNTER_INNER_CORNER = registerBlock("kitchen_set_brown_counter_inner_corner",
            () -> new KitchenInnerCounterBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).noOcclusion()));
    public static final RegistrySupplier<Block> KITCHEN_SET_BROWN_COUNTER_OUTER_CORNER_LEFT = registerBlock("kitchen_set_brown_counter_outer_corner_left",
            () -> new KitchenCounterLeftBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS)));
    public static final RegistrySupplier<Block> KITCHEN_SET_BROWN_COUNTER_OUTER_CORNER_RIGHT = registerBlock("kitchen_set_brown_counter_outer_corner_right",
            () -> new KitchenCounterRightBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS)));
    public static final RegistrySupplier<Block> KITCHEN_SET_BROWN_COUNTER_SINK = registerBlock("kitchen_set_brown_counter_sink",
            () -> new KitchenSinkBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS)));

    public static final RegistrySupplier<Block> KITCHEN_SET_LIGHT_GREEN_CABINET = registerBlock("kitchen_set_light_green_cabinet",
            () -> new KitchenCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS)));
    public static final RegistrySupplier<Block> KITCHEN_SET_LIGHT_GREEN_CABINET_MINI = registerBlock("kitchen_set_light_green_cabinet_mini",
            () -> new KitchenHalfCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS)));
    public static final RegistrySupplier<Block> KITCHEN_SET_LIGHT_GREEN_CABINET_GLASS = registerBlock("kitchen_set_light_green_cabinet_glass",
            () -> new KitchenCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS)));
    public static final RegistrySupplier<Block> KITCHEN_SET_LIGHT_GREEN_CABINET_OPEN = registerBlock("kitchen_set_light_green_cabinet_open",
            () -> new KitchenCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS)));
    public static final RegistrySupplier<Block> KITCHEN_SET_LIGHT_GREEN_CABINET_INNER_CORNER = registerBlock("kitchen_set_light_green_cabinet_inner_corner",
            () -> new KitchenInnerCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS)));
    public static final RegistrySupplier<Block> KITCHEN_SET_LIGHT_GREEN_CABINET_OUTER_CORNER = registerBlock("kitchen_set_light_green_cabinet_outer_corner",
            () -> new KitchenOuterCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS)));
    public static final RegistrySupplier<Block> KITCHEN_SET_LIGHT_GREEN_COUNTER = registerBlock("kitchen_set_light_green_counter",
            () -> new KitchenCounterBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS)));
    public static final RegistrySupplier<Block> KITCHEN_SET_LIGHT_GREEN_COUNTER_INNER_CORNER = registerBlock("kitchen_set_light_green_counter_inner_corner",
            () -> new KitchenInnerCounterBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).noOcclusion()));
    public static final RegistrySupplier<Block> KITCHEN_SET_LIGHT_GREEN_COUNTER_OUTER_CORNER_LEFT = registerBlock("kitchen_set_light_green_counter_outer_corner_left",
            () -> new KitchenCounterLeftBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS)));
    public static final RegistrySupplier<Block> KITCHEN_SET_LIGHT_GREEN_COUNTER_OUTER_CORNER_RIGHT = registerBlock("kitchen_set_light_green_counter_outer_corner_right",
            () -> new KitchenCounterRightBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS)));
    public static final RegistrySupplier<Block> KITCHEN_SET_LIGHT_GREEN_COUNTER_SINK = registerBlock("kitchen_set_light_green_counter_sink",
            () -> new KitchenSinkBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS)));

    public static final RegistrySupplier<Block> KITCHEN_SET_PINK_CABINET = registerBlock("kitchen_set_pink_cabinet",
            () -> new KitchenCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS)));
    public static final RegistrySupplier<Block> KITCHEN_SET_PINK_CABINET_MINI = registerBlock("kitchen_set_pink_cabinet_mini",
            () -> new KitchenHalfCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS)));
    public static final RegistrySupplier<Block> KITCHEN_SET_PINK_CABINET_GLASS = registerBlock("kitchen_set_pink_cabinet_glass",
            () -> new KitchenCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS)));
    public static final RegistrySupplier<Block> KITCHEN_SET_PINK_CABINET_OPEN = registerBlock("kitchen_set_pink_cabinet_open",
            () -> new KitchenCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS)));
    public static final RegistrySupplier<Block> KITCHEN_SET_PINK_CABINET_INNER_CORNER = registerBlock("kitchen_set_pink_cabinet_inner_corner",
            () -> new KitchenInnerCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS)));
    public static final RegistrySupplier<Block> KITCHEN_SET_PINK_CABINET_OUTER_CORNER = registerBlock("kitchen_set_pink_cabinet_outer_corner",
            () -> new KitchenOuterCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS)));
    public static final RegistrySupplier<Block> KITCHEN_SET_PINK_COUNTER = registerBlock("kitchen_set_pink_counter",
            () -> new KitchenCounterBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS)));
    public static final RegistrySupplier<Block> KITCHEN_SET_PINK_COUNTER_INNER_CORNER = registerBlock("kitchen_set_pink_counter_inner_corner",
            () -> new KitchenInnerCounterBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).noOcclusion()));
    public static final RegistrySupplier<Block> KITCHEN_SET_PINK_COUNTER_OUTER_CORNER_LEFT = registerBlock("kitchen_set_pink_counter_outer_corner_left",
            () -> new KitchenCounterLeftBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS)));
    public static final RegistrySupplier<Block> KITCHEN_SET_PINK_COUNTER_OUTER_CORNER_RIGHT = registerBlock("kitchen_set_pink_counter_outer_corner_right",
            () -> new KitchenCounterRightBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS)));
    public static final RegistrySupplier<Block> KITCHEN_SET_PINK_COUNTER_SINK = registerBlock("kitchen_set_pink_counter_sink",
            () -> new KitchenSinkBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS)));

    public static final RegistrySupplier<Block> KITCHEN_SET_PURPLE_CABINET = registerBlock("kitchen_set_purple_cabinet",
            () -> new KitchenCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS)));
    public static final RegistrySupplier<Block> KITCHEN_SET_PURPLE_CABINET_MINI = registerBlock("kitchen_set_purple_cabinet_mini",
            () -> new KitchenHalfCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS)));
    public static final RegistrySupplier<Block> KITCHEN_SET_PURPLE_CABINET_GLASS = registerBlock("kitchen_set_purple_cabinet_glass",
            () -> new KitchenCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS)));
    public static final RegistrySupplier<Block> KITCHEN_SET_PURPLE_CABINET_OPEN = registerBlock("kitchen_set_purple_cabinet_open",
            () -> new KitchenCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS)));
    public static final RegistrySupplier<Block> KITCHEN_SET_PURPLE_CABINET_INNER_CORNER = registerBlock("kitchen_set_purple_cabinet_inner_corner",
            () -> new KitchenInnerCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS)));
    public static final RegistrySupplier<Block> KITCHEN_SET_PURPLE_CABINET_OUTER_CORNER = registerBlock("kitchen_set_purple_cabinet_outer_corner",
            () -> new KitchenOuterCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS)));
    public static final RegistrySupplier<Block> KITCHEN_SET_PURPLE_COUNTER = registerBlock("kitchen_set_purple_counter",
            () -> new KitchenCounterBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS)));
    public static final RegistrySupplier<Block> KITCHEN_SET_PURPLE_COUNTER_INNER_CORNER = registerBlock("kitchen_set_purple_counter_inner_corner",
            () -> new KitchenInnerCounterBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).noOcclusion()));
    public static final RegistrySupplier<Block> KITCHEN_SET_PURPLE_COUNTER_OUTER_CORNER_LEFT = registerBlock("kitchen_set_purple_counter_outer_corner_left",
            () -> new KitchenCounterLeftBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS)));
    public static final RegistrySupplier<Block> KITCHEN_SET_PURPLE_COUNTER_OUTER_CORNER_RIGHT = registerBlock("kitchen_set_purple_counter_outer_corner_right",
            () -> new KitchenCounterRightBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS)));
    public static final RegistrySupplier<Block> KITCHEN_SET_PURPLE_COUNTER_SINK = registerBlock("kitchen_set_purple_counter_sink",
            () -> new KitchenSinkBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS)));

    public static final RegistrySupplier<Block> KITCHEN_SET_WHITE_CABINET = registerBlock("kitchen_set_white_cabinet",
            () -> new KitchenCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS)));
    public static final RegistrySupplier<Block> KITCHEN_SET_WHITE_CABINET_MINI = registerBlock("kitchen_set_white_cabinet_mini",
            () -> new KitchenHalfCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS)));
    public static final RegistrySupplier<Block> KITCHEN_SET_WHITE_CABINET_GLASS = registerBlock("kitchen_set_white_cabinet_glass",
            () -> new KitchenCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS)));
    public static final RegistrySupplier<Block> KITCHEN_SET_WHITE_CABINET_OPEN = registerBlock("kitchen_set_white_cabinet_open",
            () -> new KitchenCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS)));
    public static final RegistrySupplier<Block> KITCHEN_SET_WHITE_CABINET_INNER_CORNER = registerBlock("kitchen_set_white_cabinet_inner_corner",
            () -> new KitchenInnerCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS)));
    public static final RegistrySupplier<Block> KITCHEN_SET_WHITE_CABINET_OUTER_CORNER = registerBlock("kitchen_set_white_cabinet_outer_corner",
            () -> new KitchenOuterCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS)));
    public static final RegistrySupplier<Block> KITCHEN_SET_WHITE_COUNTER = registerBlock("kitchen_set_white_counter",
            () -> new KitchenCounterBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS)));
    public static final RegistrySupplier<Block> KITCHEN_SET_WHITE_COUNTER_INNER_CORNER = registerBlock("kitchen_set_white_counter_inner_corner",
            () -> new KitchenInnerCounterBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).noOcclusion()));
    public static final RegistrySupplier<Block> KITCHEN_SET_WHITE_COUNTER_OUTER_CORNER_LEFT = registerBlock("kitchen_set_white_counter_outer_corner_left",
            () -> new KitchenCounterLeftBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS)));
    public static final RegistrySupplier<Block> KITCHEN_SET_WHITE_COUNTER_OUTER_CORNER_RIGHT = registerBlock("kitchen_set_white_counter_outer_corner_right",
            () -> new KitchenCounterRightBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS)));
    public static final RegistrySupplier<Block> KITCHEN_SET_WHITE_COUNTER_SINK = registerBlock("kitchen_set_white_counter_sink",
            () -> new KitchenSinkBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS)));

    public static final RegistrySupplier<Block> KITCHEN_SET_YELLOW_CABINET = registerBlock("kitchen_set_yellow_cabinet",
            () -> new KitchenCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS)));
    public static final RegistrySupplier<Block> KITCHEN_SET_YELLOW_CABINET_MINI = registerBlock("kitchen_set_yellow_cabinet_mini",
            () -> new KitchenHalfCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS)));
    public static final RegistrySupplier<Block> KITCHEN_SET_YELLOW_CABINET_GLASS = registerBlock("kitchen_set_yellow_cabinet_glass",
            () -> new KitchenCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS)));
    public static final RegistrySupplier<Block> KITCHEN_SET_YELLOW_CABINET_OPEN = registerBlock("kitchen_set_yellow_cabinet_open",
            () -> new KitchenCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS)));
    public static final RegistrySupplier<Block> KITCHEN_SET_YELLOW_CABINET_INNER_CORNER = registerBlock("kitchen_set_yellow_cabinet_inner_corner",
            () -> new KitchenInnerCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS)));
    public static final RegistrySupplier<Block> KITCHEN_SET_YELLOW_CABINET_OUTER_CORNER = registerBlock("kitchen_set_yellow_cabinet_outer_corner",
            () -> new KitchenOuterCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS)));
    public static final RegistrySupplier<Block> KITCHEN_SET_YELLOW_COUNTER = registerBlock("kitchen_set_yellow_counter",
            () -> new KitchenCounterBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS)));
    public static final RegistrySupplier<Block> KITCHEN_SET_YELLOW_COUNTER_INNER_CORNER = registerBlock("kitchen_set_yellow_counter_inner_corner",
            () -> new KitchenInnerCounterBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).noOcclusion()));
    public static final RegistrySupplier<Block> KITCHEN_SET_YELLOW_COUNTER_OUTER_CORNER_LEFT = registerBlock("kitchen_set_yellow_counter_outer_corner_left",
            () -> new KitchenCounterLeftBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS)));
    public static final RegistrySupplier<Block> KITCHEN_SET_YELLOW_COUNTER_OUTER_CORNER_RIGHT = registerBlock("kitchen_set_yellow_counter_outer_corner_right",
            () -> new KitchenCounterRightBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS)));
    public static final RegistrySupplier<Block> KITCHEN_SET_YELLOW_COUNTER_SINK = registerBlock("kitchen_set_yellow_counter_sink",
            () -> new KitchenSinkBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS)));


    public static final RegistrySupplier<Block> CHINA_CABINET = registerBlock("china_cabinet",
            () -> new ChinaCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BOOKSHELF).mapColor(DyeColor.GREEN).noOcclusion()));
    public static final RegistrySupplier<Block> GENERAL_STORE_CABINET = registerBlock("general_store_cabinet",
            () -> new CardIndexBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(DyeColor.GREEN).noOcclusion()));
    public static final RegistrySupplier<Block> RETRO_FRIDGE_BLACK = registerBlock("retro_fridge_black",
            () -> new FridgeBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK).mapColor(DyeColor.BLACK).noOcclusion()));
    public static final RegistrySupplier<Block> RETRO_FRIDGE_BLUE = registerBlock("retro_fridge_blue",
            () -> new FridgeBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK).mapColor(DyeColor.BLUE).noOcclusion()));
    public static final RegistrySupplier<Block> RETRO_FRIDGE_PINK = registerBlock("retro_fridge_pink",
            () -> new FridgeBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK).mapColor(DyeColor.PINK).noOcclusion()));
    public static final RegistrySupplier<Block> RETRO_FRIDGE_PURPLE = registerBlock("retro_fridge_purple",
            () -> new FridgeBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK).mapColor(DyeColor.PURPLE).noOcclusion()));
    public static final RegistrySupplier<Block> RETRO_FRIDGE_RED = registerBlock("retro_fridge_red",
            () -> new FridgeBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK).mapColor(DyeColor.RED).noOcclusion()));
    public static final RegistrySupplier<Block> RETRO_FRIDGE_TURQUOISE = registerBlock("retro_fridge_turquoise",
            () -> new FridgeBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK).mapColor(DyeColor.CYAN).noOcclusion()));
    public static final RegistrySupplier<Block> RETRO_FRIDGE_WHITE = registerBlock("retro_fridge_white",
            () -> new FridgeBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK).mapColor(DyeColor.WHITE).noOcclusion()));
    public static final RegistrySupplier<Block> RETRO_FRIDGE_YELLOW = registerBlock("retro_fridge_yellow",
            () -> new FridgeBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK).mapColor(DyeColor.YELLOW).noOcclusion()));
    public static final RegistrySupplier<Block> FWISH_ARMCHAIR = registerBlock("fwish_armchair",
            () -> new FwishArmchairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(DyeColor.BLUE).noOcclusion()));
    public static final RegistrySupplier<Block> FWISH_OTTOMAN = registerBlock("fwish_ottoman",
            () -> new FwishOttomanBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(DyeColor.BLUE).noOcclusion()));
    public static final RegistrySupplier<Block> PLANT_LADDER = registerBlock("plant_ladder",
            () -> new PlantLadderBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(DyeColor.BLUE).noOcclusion()));
    public static final RegistrySupplier<Block> STEAMPUNK_GLOBE = registerBlock("steampunk_globe",
            () -> new SteampunkGlobeBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(DyeColor.BLUE).noOcclusion()));
    public static final RegistrySupplier<Block> UNLIVING_CHAIR = registerBlock("unliving_chair",
            () -> new GhostChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(DyeColor.BLUE).noOcclusion()));

    public static final RegistrySupplier<Block> TRADITIONAL_RADIO = registerBlock("traditional_radio",
            () -> new TraditionalRadioBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS)));
    public static final RegistrySupplier<Block> TWO_FLOWER_POTS = registerBlock("two_flower_pots",
            () -> new MushroomJarsBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BROWN_WOOL).sound(SoundType.DECORATED_POT)));
    public static final RegistrySupplier<Block> SEWING_MANNEQUIN = registerBlock("sewing_mannequin",
            () -> new SewingMannequinBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS)));
    public static final RegistrySupplier<Block> STARS_PENDANT = registerBlock("stars_pendant",
            () -> new StarPendantBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS).sound(SoundType.SMALL_AMETHYST_BUD).mapColor(DyeColor.YELLOW).noCollission().lightLevel(p -> 5)));
    public static final RegistrySupplier<Block> MOON_PENDANT = registerBlock("moon_pendant",
            () -> new StarPendantBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS).sound(SoundType.SMALL_AMETHYST_BUD).mapColor(DyeColor.YELLOW).noCollission().lightLevel(p -> 8)));

    public static final RegistrySupplier<Block> OSSON_PENDANT_BLACK = registerBlock("osson_pendant_black",
            () -> new PendantLampBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.LANTERN)));
    public static final RegistrySupplier<Block> OSSON_PENDANT_BROWN = registerBlock("osson_pendant_brown",
            () -> new PendantLampBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.LANTERN)));
    public static final RegistrySupplier<Block> OSSON_PENDANT_ORANGE = registerBlock("osson_pendant_orange",
            () -> new PendantLampBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.LANTERN)));
    public static final RegistrySupplier<Block> OSSON_PENDANT_RACING_GREEN = registerBlock("osson_pendant_racing_green",
            () -> new PendantLampBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.LANTERN)));
    public static final RegistrySupplier<Block> OSSON_PENDANT_SAGE_GREEN = registerBlock("osson_pendant_sage_green",
            () -> new PendantLampBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.LANTERN)));
    public static final RegistrySupplier<Block> OSSON_PENDANT_RED = registerBlock("osson_pendant_red",
            () -> new PendantLampBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.LANTERN)));
    public static final RegistrySupplier<Block> OSSON_PENDANT_YELLOW = registerBlock("osson_pendant_yellow",
            () -> new PendantLampBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.LANTERN)));
    public static final RegistrySupplier<Block> OSSON_PENDANT_WHITE = registerBlock("osson_pendant_white",
            () -> new PendantLampBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.LANTERN)));

    public static final RegistrySupplier<Block> COTTAGE_BOOKCASE = registerBlock("cottage_bookcase",
            () -> new CottageBookcaseBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).noOcclusion()));
    public static final RegistrySupplier<Block> COTTAGE_STANDING_LAMP = registerBlock("cottage_standing_lamp",
            () -> new CottageLampBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WOOD).strength(0.5f).lightLevel(p -> 15)));
    public static final RegistrySupplier<Block> DRYING_HERBS = registerBlock("drying_herbs",
            () -> new DryingHerbsBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.WHITE_WOOL)));
    public static final RegistrySupplier<Block> HANGING_CLOTH = registerBlock("hanging_cloth",
            () -> new HangingClothBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.WHITE_WOOL)));

    public static final RegistrySupplier<Block> MINI_HANGING_TERRARIUMS = registerBlock("mini_hanging_terrariums",
            () -> new HangingMiniTerrariumsBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS)));
    public static final RegistrySupplier<Block> OFFICE_SUPPLIES_A = registerBlock("office_supplies_a",
            () -> new ShortMediumFurnitureBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).strength(0.3f)));
    public static final RegistrySupplier<Block> OFFICE_SUPPLIES_B = registerBlock("office_supplies_b",
            () -> new ShortMediumFurnitureBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).strength(0.3f)));
    public static final RegistrySupplier<Block> RITO_BOOKS = registerBlock("rito_wooden_books",
            () -> new BunnyBookendsBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).strength(0.4f)));
    public static final RegistrySupplier<Block> ROVER_MUG = registerBlock("rover_mug",
            () -> new SmallFurnitureBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).strength(0.3f).sound(SoundType.DECORATED_POT)));
    public static final RegistrySupplier<Block> SELTZER_CANS = registerBlock("seltzer_cans",
            () -> new SmallFurnitureBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).strength(0.3f).sound(SoundType.COPPER)));

    public static final RegistrySupplier<Block> SMALL_CAULDRON = registerBlock("small_cauldron_set",
            () -> new MediumFurnitureBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.COPPER_BLOCK).strength(1.0f).sound(SoundType.COPPER)));
    public static final RegistrySupplier<Block> STEAMPUNK_LAMP = registerBlock("steampunk_lamp",
            () -> new SteampunkLampBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.COPPER_BLOCK).sound(SoundType.COPPER).lightLevel(p -> 15)));
    public static final RegistrySupplier<Block> TARRY_TOWN_STOVE = registerBlock("tarrytown_stove",
            () -> new TarrytownStoveBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.COPPER_BLOCK).sound(SoundType.COPPER).noOcclusion()));

    //TODO
    public static final RegistrySupplier<Block> HOPPIN_PARK_LANTERN = registerBlock("hoppin_park_lantern",
            () -> new HoppinParkLantern(BlockBehaviour.Properties.ofFullCopy(Blocks.LANTERN).lightLevel(p -> 15)));
    public static final RegistrySupplier<Block> SEA_GEM_LANTERN = registerBlock("sea_gem_lantern",
            () -> new SeaGemLanternBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.LANTERN).lightLevel(p -> 15)));
    public static final RegistrySupplier<Block> HANGING_SHELVES_PLANTS = registerBlock("hanging_shelves_plants",
            () -> new HangingShelvesBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).strength(0.4f)));
    public static final RegistrySupplier<Block> HANGING_SHELVES_POTTERY = registerBlock("hanging_shelves_pottery",
            () -> new HangingShelvesBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).strength(0.4f)));
    public static final RegistrySupplier<Block> RETRO_TOASTER_BLACK = registerBlock("retro_toaster_black",
            () -> new ToasterBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK)));
    public static final RegistrySupplier<Block> RETRO_TOASTER_BLUE = registerBlock("retro_toaster_blue",
            () -> new ToasterBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK)));
    public static final RegistrySupplier<Block> RETRO_TOASTER_PINK = registerBlock("retro_toaster_pink",
            () -> new ToasterBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK)));
    public static final RegistrySupplier<Block> RETRO_TOASTER_PURPLE = registerBlock("retro_toaster_purple",
            () -> new ToasterBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK)));
    public static final RegistrySupplier<Block> RETRO_TOASTER_RED = registerBlock("retro_toaster_red",
            () -> new ToasterBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK)));
    public static final RegistrySupplier<Block> RETRO_TOASTER_TURQUOISE = registerBlock("retro_toaster_turquoise",
            () -> new ToasterBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK)));
    public static final RegistrySupplier<Block> RETRO_TOASTER_WHITE = registerBlock("retro_toaster_white",
            () -> new ToasterBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK)));
    public static final RegistrySupplier<Block> RETRO_TOASTER_YELLOW = registerBlock("retro_toaster_yellow",
            () -> new ToasterBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK)));
    public static final RegistrySupplier<Block> POK_TA_POK_HOOP = registerBlock("pok_ta_pok_hoop",
            () -> new PokTaPokHoopBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.STONE)));
    public static final RegistrySupplier<Block> POK_TA_POK_HOOP_SNAKES = registerBlock("pok_ta_pok_hoop_snakes",
            () -> new PokTaPokHoopSnakesBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.STONE)));

    public static final RegistrySupplier<Block> JAM_JARS = registerBlock("jam_jars",
            () -> new JamJarsBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS)));

    public static final RegistrySupplier<Block> WATERING_CAN = registerBlock("watering_can",
            () -> new MediumFurnitureBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK).strength(1.0f)));
    public static final RegistrySupplier<Block> WATERING_CAN_COPPER = registerBlock("watering_can_copper",
            () -> new MediumFurnitureBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.COPPER_BLOCK).strength(1.0f)));

    public static final RegistrySupplier<Block> VIOLET_SCREEN = registerBlock("violet_screen",
            () -> new VioletScreenBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BROWN_WOOL).sound(SoundType.WOOD)));

    //SMALL TABLES
    public static final RegistrySupplier<Block> COTTAGE_SIDE_TABLE = registerBlock("cottage_side_table",
            () -> new EndTableBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS)));
    public static final RegistrySupplier<Block> ENDTABLE_AMETHYST = registerBlock("endtable_amethyst",
            () -> new EndTableBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS)));
    public static final RegistrySupplier<Block> ENDTABLE_BUBBLEGUM = registerBlock("endtable_bubblegum",
            () -> new EndTableBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS)));
    public static final RegistrySupplier<Block> ENDTABLE_CHARCOAL = registerBlock("endtable_charcoal",
            () -> new EndTableBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS)));
    public static final RegistrySupplier<Block> ENDTABLE_MEADOW = registerBlock("endtable_meadow",
            () -> new EndTableBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS)));
    public static final RegistrySupplier<Block> ENDTABLE_PERIWINKLE = registerBlock("endtable_periwinkle",
            () -> new EndTableBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS)));
    public static final RegistrySupplier<Block> ENDTABLE_SUNSHINE = registerBlock("endtable_sunshine",
            () -> new EndTableBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS)));
    public static final RegistrySupplier<Block> ENDTABLE_WOOD = registerBlock("endtable_wood",
            () -> new EndTableBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS)));
    public static final RegistrySupplier<Block> NIGHTSTAND_GREEN = registerBlock("nightstand_green",
            () -> new EndTableBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(DyeColor.GREEN).noOcclusion()));

    public static final RegistrySupplier<Block> ROSE_END_TABLE = registerBlock("rose_end_table",
            () -> new RoseEndtableBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(DyeColor.GREEN).noOcclusion()));
    public static final RegistrySupplier<Block> ROSE_END_TABLE_BLACK = registerBlock("rose_end_table_black",
            () -> new RoseEndtableBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(DyeColor.GREEN).noOcclusion()));

    public static final RegistrySupplier<Block> PUZZLE_PIECE_TABLE_BLUE = registerBlock("puzzle_piece_table_blue",
            () -> new PuzzlePieceTableBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(DyeColor.BLUE).noOcclusion()));
    public static final RegistrySupplier<Block> PUZZLE_PIECE_TABLE_PASTEL_BLUE = registerBlock("puzzle_piece_table_pastel_blue",
            () -> new PuzzlePieceTableBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(DyeColor.LIGHT_BLUE).noOcclusion()));
    public static final RegistrySupplier<Block> PUZZLE_PIECE_TABLE_PASTEL_PINK = registerBlock("puzzle_piece_table_pastel_pink",
            () -> new PuzzlePieceTableBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(DyeColor.PINK).noOcclusion()));
    public static final RegistrySupplier<Block> PUZZLE_PIECE_TABLE_PASTEL_PURPLE = registerBlock("puzzle_piece_table_pastel_purple",
            () -> new PuzzlePieceTableBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(DyeColor.PURPLE).noOcclusion()));
    public static final RegistrySupplier<Block> PUZZLE_PIECE_TABLE_PASTEL_YELLOW = registerBlock("puzzle_piece_table_pastel_yellow",
            () -> new PuzzlePieceTableBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(DyeColor.YELLOW).noOcclusion()));
    public static final RegistrySupplier<Block> PUZZLE_PIECE_TABLE_RED = registerBlock("puzzle_piece_table_red",
            () -> new PuzzlePieceTableBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(DyeColor.RED).noOcclusion()));
    public static final RegistrySupplier<Block> PUZZLE_PIECE_TABLE_YELLOW = registerBlock("puzzle_piece_table_yellow",
            () -> new PuzzlePieceTableBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(DyeColor.YELLOW).noOcclusion()));
    public static final RegistrySupplier<Block> PUZZLE_PIECE_TABLE_GREEN = registerBlock("puzzle_piece_table_green",
            () -> new PuzzlePieceTableBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(DyeColor.GREEN).noOcclusion()));

    public static final RegistrySupplier<Block> LEMON_TABLE = registerBlock("lemon_table",
            () -> new LemonTableBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.YELLOW_CONCRETE).mapColor(DyeColor.YELLOW).noOcclusion()));


    //ROTATIONAL FACE BLOCKS
    public static final RegistrySupplier<Block> ANTIQUE_MAP = registerBlock("antique_map",
            () -> new FlatDirectionalBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.SPORE_BLOSSOM).mapColor(DyeColor.BROWN)));
    public static final RegistrySupplier<Block> CAULDRON_POSTER = registerBlock("cauldron_poster",
            () -> new FlatDirectionalBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.SPORE_BLOSSOM).mapColor(DyeColor.WHITE)));
    public static final RegistrySupplier<Block> MOON_DECORATION = registerBlock("moon_decoration",
            () -> new FlatDirectionalBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS).lightLevel(p -> 10).sound(SoundType.SMALL_AMETHYST_BUD).mapColor(DyeColor.YELLOW).noOcclusion().noCollission().lightLevel(p -> 8)));
    public static final RegistrySupplier<Block> CAGED_BULB = registerBlock("caged_bulb",
            () -> new CagedBulbBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.LANTERN).mapColor(DyeColor.BLACK).lightLevel(p -> 15)));
    public static final RegistrySupplier<Block> POLAROIDS_A = registerBlock("polaroids_a",
            () -> new FlatDirectionalBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.SPORE_BLOSSOM)));
    public static final RegistrySupplier<Block> POLAROIDS_B = registerBlock("polaroids_b",
            () -> new FlatDirectionalBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.SPORE_BLOSSOM)));
    public static final RegistrySupplier<Block> POLAROIDS_C = registerBlock("polaroids_c",
            () -> new FlatDirectionalBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.SPORE_BLOSSOM)));

    public static final RegistrySupplier<Block> MINI_FLAG_BI = registerBlock("mini_flag_bi",
            () -> new MiniFlagBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BLUE_WOOL).strength(0f).noCollission()));
    public static final RegistrySupplier<Block> MINI_FLAG_LESBIAN = registerBlock("mini_flag_lesbian",
            () -> new MiniFlagBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.ORANGE_WOOL).strength(0f).noCollission()));
    public static final RegistrySupplier<Block> MINI_FLAG_TRANS = registerBlock("mini_flag_trans",
            () -> new MiniFlagBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.PINK_WOOL).strength(0f).noCollission()));
    public static final RegistrySupplier<Block> MINI_FLAG_NONBINARY = registerBlock("mini_flag_nonbinary",
            () -> new MiniFlagBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.PURPLE_WOOL).strength(0f).noCollission()));
    public static final RegistrySupplier<Block> MINI_FLAG_PAN = registerBlock("mini_flag_pan",
            () -> new MiniFlagBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.YELLOW_WOOL).strength(0f).noCollission()));
    public static final RegistrySupplier<Block> MINI_FLAG_RAINBOW = registerBlock("mini_flag_rainbow",
            () -> new MiniFlagBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.RED_WOOL).strength(0f).noCollission()));
    public static final RegistrySupplier<Block> MINI_FLAG_ACE = registerBlock("mini_flag_ace",
            () -> new MiniFlagBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.RED_WOOL).strength(0f).noCollission()));

    public static final RegistrySupplier<Block> ANIMATED_FLAG_ASEXUAL = registerBlock("animated_flag_asexual",
            () -> new AnimatedFlagBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.RED_WOOL).noCollission().sound(SoundType.LANTERN).strength(0.5f)));
    public static final RegistrySupplier<Block> ANIMATED_FLAG_BISEXUAL = registerBlock("animated_flag_bisexual",
            () -> new AnimatedFlagBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.RED_WOOL).noCollission().sound(SoundType.LANTERN).strength(0.5f)));
    public static final RegistrySupplier<Block> ANIMATED_FLAG_PANSEXUAL = registerBlock("animated_flag_pansexual",
            () -> new AnimatedFlagBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.RED_WOOL).noCollission().sound(SoundType.LANTERN).strength(0.5f)));
    public static final RegistrySupplier<Block> ANIMATED_FLAG_LESBIAN = registerBlock("animated_flag_lesbian",
            () -> new AnimatedFlagBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.RED_WOOL).noCollission().sound(SoundType.LANTERN).strength(0.5f)));
    public static final RegistrySupplier<Block> ANIMATED_FLAG_TRANSGENDER = registerBlock("animated_flag_transgender",
            () -> new AnimatedFlagBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.RED_WOOL).noCollission().sound(SoundType.LANTERN).strength(0.5f)));
    public static final RegistrySupplier<Block> ANIMATED_FLAG_NONBINARY = registerBlock("animated_flag_nonbinary",
            () -> new AnimatedFlagBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.RED_WOOL).noCollission().sound(SoundType.LANTERN).strength(0.5f)));
    public static final RegistrySupplier<Block> ANIMATED_FLAG_RAINBOW = registerBlock("animated_flag_rainbow",
            () -> new AnimatedFlagBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.RED_WOOL).noCollission().sound(SoundType.LANTERN).strength(0.5f)));


    //DARKWOOD SET
    public static final RegistrySupplier<Block> DARKWOOD_CABINET = registerBlock("darkwood_cabinet",
            () -> new DarkwoodCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WOOD).mapColor(DyeColor.BROWN)));
    public static final RegistrySupplier<Block> DARKWOOD_CHAIR_GEOMETRIC = registerBlock("darkwood_chair_geometric",
            () -> new DarkwoodChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WOOD).noOcclusion()));
    public static final RegistrySupplier<Block> DARKWOOD_CHAIR_QUILTED = registerBlock("darkwood_chair_quilted",
            () -> new DarkwoodChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WOOD).noOcclusion()));
    public static final RegistrySupplier<Block> DARKWOOD_CHAIR_SOUTHERN_FLAIR = registerBlock("darkwood_chair_southern_flair",
            () -> new DarkwoodChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WOOD).noOcclusion()));
    public static final RegistrySupplier<Block> DARKWOOD_SOFA_GEOMETRIC = registerBlock("darkwood_sofa_geometric",
            () -> new DarkwoodSofaBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WOOD).noOcclusion()));
    public static final RegistrySupplier<Block> DARKWOOD_SOFA_QUILTED = registerBlock("darkwood_sofa_quilted",
            () -> new DarkwoodSofaBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WOOD).noOcclusion()));
    public static final RegistrySupplier<Block> DARKWOOD_SOFA_SOUTHERN_FLAIR = registerBlock("darkwood_sofa_southern_flair",
            () -> new DarkwoodSofaBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.PINK_WOOL).noOcclusion()));
    public static final RegistrySupplier<Block> DARKWOOD_CLOCK = registerBlock("darkwood_clock",
            () -> new DarkwoodClockBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WOOD).strength(0.4f)));
    public static final RegistrySupplier<Block> DARKWOOD_DECORATIVE_SHELVES_GEOMETRIC = registerBlock("darkwood_decorative_shelves_geometric",
            () -> new DarkwoodShelvesBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WOOD).mapColor(DyeColor.BROWN).noOcclusion()));
    public static final RegistrySupplier<Block> DARKWOOD_DECORATIVE_SHELVES_QUILTED = registerBlock("darkwood_decorative_shelves_quilted",
            () -> new DarkwoodShelvesBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WOOD).mapColor(DyeColor.BROWN).noOcclusion()));
    public static final RegistrySupplier<Block> DARKWOOD_DECORATIVE_SHELVES_SOUTHERN_FLAIR = registerBlock("darkwood_decorative_shelves_southern_flair",
            () -> new DarkwoodShelvesBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WOOD).mapColor(DyeColor.BROWN).noOcclusion()));
    public static final RegistrySupplier<Block> DARKWOOD_ENDTABLE = registerBlock("darkwood_endtable",
            () -> new DarkwoodEndtableBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WOOD).mapColor(DyeColor.GREEN).noOcclusion()));
    public static final RegistrySupplier<Block> DARKWOOD_STOOL = registerBlock("darkwood_stool",
            () -> new DarkwoodStoolBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WOOD).mapColor(DyeColor.BROWN).noOcclusion()));
    public static final RegistrySupplier<Block> DARKWOOD_TABLE = registerBlock("darkwood_table",
            () -> new DarkwoodTableBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WOOD).mapColor(DyeColor.BROWN).noOcclusion()));
    public static final RegistrySupplier<Block> DARKWOOD_BED_GEOMETRIC = registerBed("darkwood_bed_geometric", "darkwood", BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WOOD).mapColor(DyeColor.BROWN).noOcclusion());
    public static final RegistrySupplier<Block> DARKWOOD_BED_QUILTED = registerBed("darkwood_bed_quilted", "darkwood", BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WOOD).mapColor(DyeColor.BROWN).noOcclusion());
    public static final RegistrySupplier<Block> DARKWOOD_BED_SOUTHERN_FLAIR = registerBed("darkwood_bed_southern_flair", "darkwood", BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WOOD).mapColor(DyeColor.BROWN).noOcclusion());

    //WOODEN BLOCK BOOKSHELF
    public static final RegistrySupplier<Block> WOODEN_BLOCK_BOOKSHELF_PASTEL = registerBlock("wooden_block_bookshelf_pastel",
            () -> new WoodenBlockBookshelfBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WOOD).mapColor(DyeColor.PINK).noOcclusion()));

    //PASTEL SET
    public static final RegistrySupplier<Block> PASTEL_BED = registerBed("pastel_bed", "pastel", BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WOOD).mapColor(DyeColor.PINK).noOcclusion());
    public static final RegistrySupplier<Block> PASTEL_CABINET = registerBlock("pastel_cabinet",
            () -> new PastelCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WOOD).mapColor(DyeColor.PINK)));
    public static final RegistrySupplier<Block> PASTEL_CHAIR = registerBlock("pastel_chair",
            () -> new PastelChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WOOD).mapColor(DyeColor.PINK)));
    public static final RegistrySupplier<Block> PASTEL_STOOL = registerBlock("pastel_stool",
            () -> new PastelStoolBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WOOD).mapColor(DyeColor.PINK)));
    public static final RegistrySupplier<Block> PASTEL_LIGHT = registerBlock("pastel_light",
            () -> new PastelLampBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WOOD).mapColor(DyeColor.PINK).lightLevel(p -> 15)));
    public static final RegistrySupplier<Block> PASTEL_TABLE = registerBlock("pastel_table",
            () -> new TableBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WOOD).mapColor(DyeColor.PINK)));
    public static final RegistrySupplier<Block> PASTEL_PLUSH = registerBlock("pastel_bunny_plushie",
            () -> new MediumFurnitureBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.PINK_WOOL).mapColor(DyeColor.PINK)));
    public static final RegistrySupplier<Block> PASTEL_WARDROBE = registerBlock("pastel_wardrobe",
            () -> new PastelWardrobeBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WOOD).mapColor(DyeColor.PINK).noOcclusion()));

    //LAMPS
    public static final RegistrySupplier<Block> BEE_LAMP = registerBlock("bee_lamp",
            () -> new BeeLampBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS).sound(SoundType.GLASS).mapColor(DyeColor.YELLOW).lightLevel(p -> 15), false));
    public static final RegistrySupplier<Block> BEE_LAMP_ANGRY = registerBlock("bee_lamp_angry",
            () -> new BeeLampBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS).sound(SoundType.GLASS).mapColor(DyeColor.YELLOW).lightLevel(p -> 8), true));
    public static final RegistrySupplier<Block> STAINED_GLASS_LAMP = registerBlock("stained_glass_lamp",
            () -> new StainedGlassLampBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS).sound(SoundType.GLASS).mapColor(DyeColor.YELLOW).lightLevel(p -> 15)));
    public static final RegistrySupplier<Block> COLOSSEO_WALL_LANTERN = registerBlock("colosseo_wall_lantern",
            () -> new ColosseoLanternBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.LANTERN).mapColor(DyeColor.GREEN).lightLevel(p -> 15)));

    //TERRARIUMS
    public static final RegistrySupplier<Block> GLOWSHROOM_TERRARIUM_YELLOW = registerBlock("glowshroom_terrarium_yellow",
            () -> new MushroomTerrariumBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.YELLOW_WOOL).sound(SoundType.GLASS).mapColor(DyeColor.YELLOW).lightLevel(p -> 15), true));
    public static final RegistrySupplier<Block> GLOWSHROOM_TERRARIUM_GREEN = registerBlock("glowshroom_terrarium_green",
            () -> new MushroomTerrariumBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.YELLOW_WOOL).sound(SoundType.GLASS).mapColor(DyeColor.GREEN).lightLevel(p -> 15), true));
    public static final RegistrySupplier<Block> GLOWSHROOM_TERRARIUM_BLUE = registerBlock("glowshroom_terrarium_blue",
            () -> new MushroomTerrariumBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.YELLOW_WOOL).sound(SoundType.GLASS).mapColor(DyeColor.BLUE).lightLevel(p -> 15), true));
    public static final RegistrySupplier<Block> GLOWSHROOM_TERRARIUM_PURPLE = registerBlock("glowshroom_terrarium_purple",
            () -> new MushroomTerrariumBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.YELLOW_WOOL).sound(SoundType.GLASS).mapColor(DyeColor.PURPLE).lightLevel(p -> 15), true));
    public static final RegistrySupplier<Block> GLOWSHROOM_TERRARIUM_PINK = registerBlock("glowshroom_terrarium_pink",
            () -> new MushroomTerrariumBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.YELLOW_WOOL).sound(SoundType.GLASS).mapColor(DyeColor.PINK).lightLevel(p -> 15), true));
    public static final RegistrySupplier<Block> MUSHROOM_TERRARIUM_RED = registerBlock("mushroom_terrarium_red",
            () -> new MushroomTerrariumBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.YELLOW_WOOL).sound(SoundType.GLASS).mapColor(DyeColor.RED), false));
    public static final RegistrySupplier<Block> MUSHROOM_TERRARIUM_BROWN = registerBlock("mushroom_terrarium_brown",
            () -> new MushroomTerrariumBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.YELLOW_WOOL).sound(SoundType.GLASS).mapColor(DyeColor.BROWN), false));


    //RECORD PLAYERS
    public static final RegistrySupplier<Block> RECORD_PLAYER_BLUE = registerBlock("record_player_blue",
            () -> new CustomJukeboxBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.JUKEBOX).mapColor(DyeColor.BLUE)));
    public static final RegistrySupplier<Block> RECORD_PLAYER_BROWN = registerBlock("record_player_brown",
            () -> new CustomJukeboxBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.JUKEBOX).mapColor(DyeColor.BROWN)));
    public static final RegistrySupplier<Block> RECORD_PLAYER_PINK = registerBlock("record_player_pink",
            () -> new CustomJukeboxBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.JUKEBOX).mapColor(DyeColor.PINK)));
    public static final RegistrySupplier<Block> RECORD_PLAYER_PURPLE = registerBlock("record_player_purple",
            () -> new CustomJukeboxBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.JUKEBOX).mapColor(DyeColor.PURPLE)));
    public static final RegistrySupplier<Block> RECORD_PLAYER_RED = registerBlock("record_player_red",
            () -> new CustomJukeboxBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.JUKEBOX).mapColor(DyeColor.RED)));
    public static final RegistrySupplier<Block> RECORD_PLAYER_WHITE = registerBlock("record_player_white",
            () -> new CustomJukeboxBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.JUKEBOX).mapColor(DyeColor.WHITE)));
    public static final RegistrySupplier<Block> RECORD_PLAYER_YELLOW = registerBlock("record_player_yellow",
            () -> new CustomJukeboxBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.JUKEBOX).mapColor(DyeColor.YELLOW)));

    //CAKES
    public static final RegistrySupplier<Block> HEART_CAKE = registerBlock("heart_cake",
            () -> new HeartCakeBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CAKE).mapColor(DyeColor.RED)));
    public static final RegistrySupplier<Block> BERRY_CAKE = registerBlock("berry_cake",
            () -> new BerryCakeBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CAKE).mapColor(DyeColor.RED)));

    //MISC AGAIN
    public static final RegistrySupplier<Block> GLASS_FLOWER_VASE = registerBlock("glass_vase_of_flowers",
            () -> new GlassFlowerVaseBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS).mapColor(DyeColor.GREEN)));
    public static final RegistrySupplier<Block> LUNAR_OBSERVATORY_PAPER_BASKET = registerBlock("lunar_observatory_basket_of_papers",
            () -> new LunarObservatoryBasketBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(DyeColor.GREEN)));
    public static final RegistrySupplier<Block> LUNAR_OBSERVATORY_BOOKS = registerBlock("lunar_observatory_books",
            () -> new MediumFurnitureBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).sound(SoundType.CHERRY_WOOD).mapColor(DyeColor.BLUE)));
    public static final RegistrySupplier<Block> LUNAR_OBSERVATORY_GLOBE = registerBlock("lunar_observatory_globe",
            () -> new LunarObservatoryGlobeBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.COPPER_BLOCK).mapColor(DyeColor.YELLOW)));
    public static final RegistrySupplier<Block> LUNAR_OBSERVATORY_PEDESTAL = registerBlock("lunar_observatory_pedestal_table",
            () -> new LunarObservatoryPedestalTableBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(DyeColor.RED)));
    public static final RegistrySupplier<Block> MERMAID_PEARL = registerBlock("mermaid_pearl",
            () -> new MediumFurnitureBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BLOCK).mapColor(DyeColor.RED)));
    public static final RegistrySupplier<Block> PAINT_WATER_JAR = registerBlock("paint_water_jar",
            () -> new SmallFurnitureBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS).mapColor(DyeColor.WHITE)));
    public static final RegistrySupplier<Block> PASTRY_PLATE = registerBlock("pastry_plate",
            () -> new PastryPlateBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.DECORATED_POT).mapColor(DyeColor.WHITE).noCollission()));

    public static final RegistrySupplier<Block> ASSORTED_GLASS_JARS = registerBlock("assorted_glass_jars",
            () -> new JarsBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS).mapColor(DyeColor.WHITE)));
    public static final RegistrySupplier<Block> SMALL_GLASS_JARS = registerBlock("small_glass_jars",
            () -> new JarsBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS).mapColor(DyeColor.WHITE)));
    public static final RegistrySupplier<Block> ASSORTED_SPICE_JARS = registerBlock("small_spice_jars",
            () -> new JarsBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS).mapColor(DyeColor.WHITE)));
    public static final RegistrySupplier<Block> LUNAR_OBSERVATORY_JARS = registerBlock("lunar_observatory_jar",
            () -> new JarsBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS).mapColor(DyeColor.WHITE).lightLevel(p -> 8)));

    //PASTRIES
    public static final RegistrySupplier<Block> BLUEBERRY_MUFFIN = registerBlock("blueberry_muffin",
            () -> new PastryBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.DECORATED_POT).mapColor(DyeColor.BROWN), 3, 0.8f));
    public static final RegistrySupplier<Block> CHOCOLATE_CROISSANT = registerBlock("chocolate_croissant",
            () -> new PastryBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.DECORATED_POT).mapColor(DyeColor.BROWN), 4, 0.5f));
    public static final RegistrySupplier<Block> CINNAMON_BUN = registerBlock("cinnamon_bun",
            () -> new PastryBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.DECORATED_POT).mapColor(DyeColor.BROWN), 3, 1.5f));
    public static final RegistrySupplier<Block> CROISSANT = registerBlock("croissant",
            () -> new PastryBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.DECORATED_POT).mapColor(DyeColor.BROWN), 2, 1.0f));
    public static final RegistrySupplier<Block> HAM_SANDWICH = registerBlock("ham_sandwich",
            () -> new PastryBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.DECORATED_POT).mapColor(DyeColor.BROWN), 9, 1.25f));
    public static final RegistrySupplier<Block> PANCAKE_STACK = registerBlock("pancake_stack",
            () -> new PastryBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.DECORATED_POT).mapColor(DyeColor.BROWN), 7, .8f));

    //SMALL CHAIRS
    public static final RegistrySupplier<Block> APPLE_CHAIR = registerBlock("apple_chair",
            () -> new AppleChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(DyeColor.RED).noOcclusion()));
    public static final RegistrySupplier<Block> BUTTON_STOOL = registerBlock("button_stool",
            () -> new ButtonStoolBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(DyeColor.BROWN).noOcclusion()));
    public static final RegistrySupplier<Block> ROVER_STOOL = registerBlock("rover_stool",
            () -> new RoverStoolBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(DyeColor.RED).noOcclusion()));
    public static final RegistrySupplier<Block> COTTAGE_CHAIR = registerBlock("cottage_chair",
            () -> new CottageChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(DyeColor.BROWN).noOcclusion()));
    public static final RegistrySupplier<Block> COTTAGE_CHAIR_CUSHIONED = registerBlock("cottage_chair_cushioned",
            () -> new CottageChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(DyeColor.PINK).noOcclusion()));
    public static final RegistrySupplier<Block> COTTAGE_OTTOMAN = registerBlock("cottage_ottoman",
            () -> new CottageOttomanBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.PINK_WOOL).mapColor(DyeColor.PINK).noOcclusion()));
    public static final RegistrySupplier<Block> MADONNA_OTTOMAN = registerBlock("madonna_ottoman",
            () -> new MadonnaOttomanBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(DyeColor.BLUE).noOcclusion()));

    //GARLANDS
    public static final RegistrySupplier<Block> BLACK_CAT_GARLAND = registerBlock("garland_black_cat",
            () -> new GarlandBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.SPORE_BLOSSOM).mapColor(DyeColor.BLACK)));
    public static final RegistrySupplier<Block> BLOSSOM_GARLAND = registerBlock("garland_blossom",
            () -> new GarlandBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.SPORE_BLOSSOM).mapColor(DyeColor.BLACK)));
    public static final RegistrySupplier<Block> BUNNY_GARLAND = registerBlock("garland_bunny",
            () -> new GarlandBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.SPORE_BLOSSOM).mapColor(DyeColor.WHITE)));
    public static final RegistrySupplier<Block> POLAROID_A_GARLAND = registerBlock("garland_polaroid_a",
            () -> new GarlandBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.SPORE_BLOSSOM).mapColor(DyeColor.WHITE)));
    public static final RegistrySupplier<Block> POLAROID_B_GARLAND = registerBlock("garland_polaroid_b",
            () -> new GarlandBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.SPORE_BLOSSOM).mapColor(DyeColor.WHITE)));
    public static final RegistrySupplier<Block> SUNFLOWER_GARLAND = registerBlock("garland_sunflower",
            () -> new GarlandBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.SPORE_BLOSSOM).mapColor(DyeColor.YELLOW)));
    public static final RegistrySupplier<Block> STARRY_GARLAND = registerBlock("garland_starry",
            () -> new GarlandBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.SPORE_BLOSSOM).mapColor(DyeColor.YELLOW).lightLevel(p -> 5)));

    //KITCHEN SET SMALL
    public static final RegistrySupplier<Block> BLACK_CAT_COUNTER_DRAWERS= registerBlock("black_cat_counter_drawers",
            () -> new FullCounterBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(DyeColor.PURPLE).noOcclusion()));
    public static final RegistrySupplier<Block> BLACK_CAT_COUNTER_LEFT_DOOR= registerBlock("black_cat_counter_left_door",
            () -> new FullCounterBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(DyeColor.PURPLE).noOcclusion()));
    public static final RegistrySupplier<Block> BLACK_CAT_COUNTER_RIGHT_DOOR= registerBlock("black_cat_counter_right_door",
            () -> new FullCounterBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(DyeColor.PURPLE).noOcclusion()));
    public static final RegistrySupplier<Block> SWEETHEART_COUNTER_DRAWERS= registerBlock("sweetheart_counter_drawers",
            () -> new FullCounterBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(DyeColor.PINK).noOcclusion()));
    public static final RegistrySupplier<Block> SWEETHEART_COUNTER_LEFT_DOOR= registerBlock("sweetheart_counter_left_door",
            () -> new FullCounterBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(DyeColor.PINK).noOcclusion()));
    public static final RegistrySupplier<Block> SWEETHEART_COUNTER_RIGHT_DOOR= registerBlock("sweetheart_counter_right_door",
            () -> new FullCounterBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(DyeColor.PINK).noOcclusion()));

    //MULTIBLOCK FURNITURE
    //MISC NO FUNCTION
    public static final RegistrySupplier<Block> DESK_GREEN = registerBlock("desk_green",
            () -> new GreenDeskBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).sound(SoundType.WOOD).mapColor(DyeColor.GREEN).noOcclusion()));
    public static final RegistrySupplier<Block> DESK_BROWN = registerBlock("desk_brown",
            () -> new GreenDeskBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).sound(SoundType.WOOD).mapColor(DyeColor.BROWN).noOcclusion()));
    public static final RegistrySupplier<Block> DESK_GREEN_CLUTTERED = registerBlock("desk_green_cluttered",
            () -> new GreenDeskBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).sound(SoundType.WOOD).mapColor(DyeColor.BROWN).noOcclusion()));
    public static final RegistrySupplier<Block> DESK_BROWN_CLUTTERED = registerBlock("desk_brown_cluttered",
            () -> new GreenDeskBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).sound(SoundType.WOOD).mapColor(DyeColor.BROWN).noOcclusion()));

    public static final RegistrySupplier<Block> ANTIQUE_LIBRARY_BOOKS = registerBlock("antique_library_books",
            () -> new AntiqueLibraryBooksBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.HAY_BLOCK).sound(SoundType.CHERRY_WOOD).mapColor(DyeColor.RED).noOcclusion()));

    public static final RegistrySupplier<Block> GUMBALL_MACHINE_RED = registerBlock("gumball_machine_red",
            () -> new GumballMachineBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK).mapColor(DyeColor.RED).noOcclusion()));
    public static final RegistrySupplier<Block> GUMBALL_MACHINE_BLUE = registerBlock("gumball_machine_blue",
            () -> new GumballMachineBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK).mapColor(DyeColor.BLUE)));
    public static final RegistrySupplier<Block> GUMBALL_MACHINE_PURPLE = registerBlock("gumball_machine_purple",
            () -> new GumballMachineBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK).mapColor(DyeColor.PURPLE)));
    public static final RegistrySupplier<Block> BULLETIN_BOARD = registerBlock("bulletin_board",
            () -> new BullitenBoardBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(DyeColor.BROWN).noOcclusion()));
    public static final RegistrySupplier<Block> BULLETIN_BOARD_CLUTTERED = registerBlock("bulletin_board_cluttered",
            () -> new BullitenBoardBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(DyeColor.BROWN).noOcclusion()));

    public static final RegistrySupplier<Block> SMALL_BOOKCASE = registerBlock("small_bookcase",
            () -> new SmallBookcaseBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(DyeColor.BROWN).noOcclusion()));

    //CABINETS AND SHELVES
    public static final RegistrySupplier<Block> CARD_INDEX = registerBlock("card_index",
            () -> new CardIndexBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BOOKSHELF).mapColor(DyeColor.GREEN).noOcclusion()));
    public static final RegistrySupplier<Block> BAMBOO_BOOKSHELF = registerBlock("bamboo_bookshelf",
            () -> new TwoByTwoFullSizeBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BOOKSHELF).mapColor(DyeColor.GREEN).noOcclusion()));
    public static final RegistrySupplier<Block> FWISH_BOOKCASE = registerBlock("fwish_bookcase",
            () -> new FwishBookcaseBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BOOKSHELF).mapColor(DyeColor.BLUE).noOcclusion()));

    public static final RegistrySupplier<Block> RETRO_CAFE_SHELF = registerBlock("retro_cafe_shelf",
            () -> new TwoByTwoFullSizeBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WOOD).sound(SoundType.WOOD).mapColor(DyeColor.BROWN).noOcclusion()));
    public static final RegistrySupplier<Block> RETRO_CAFE_SHELF_WINDOW = registerBlock("retro_cafe_shelf_window",
            () -> new RetroCafeShelfWindowBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS).sound(SoundType.GLASS).mapColor(DyeColor.PURPLE).noOcclusion()));

    public static final RegistrySupplier<Block> POTION_SHELF = registerBlock("potion_shelf",
            () -> new TwoByTwoFullSizeBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WOOD).sound(SoundType.WOOD).mapColor(DyeColor.BROWN).noOcclusion()));
    public static final RegistrySupplier<Block> DORADO_CABINET = registerBlock("dorado_cabinet",
            () -> new DoradoCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WOOD).sound(SoundType.WOOD).mapColor(DyeColor.BROWN).noOcclusion()));
    public static final RegistrySupplier<Block> DORADO_CABINET_CLUTTERED = registerBlock("dorado_cabinet_cluttered",
            () -> new DoradoCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WOOD).sound(SoundType.WOOD).mapColor(DyeColor.BROWN).noOcclusion()));
    public static final RegistrySupplier<Block> HAVANA_CABINET = registerBlock("havana_cabinet",
            () -> new DoradoCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WOOD).sound(SoundType.WOOD).mapColor(DyeColor.BROWN).noOcclusion()));
    public static final RegistrySupplier<Block> HAVANA_CABINET_CLUTTERED = registerBlock("havana_cabinet_cluttered",
            () -> new DoradoCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WOOD).sound(SoundType.WOOD).mapColor(DyeColor.BROWN).noOcclusion()));
    public static final RegistrySupplier<Block> MUREX_CABINET = registerBlock("murex_cabinet",
            () -> new DoradoCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WOOD).sound(SoundType.WOOD).mapColor(DyeColor.BROWN).noOcclusion()));
    public static final RegistrySupplier<Block> MUREX_CABINET_CLUTTERED = registerBlock("murex_cabinet_cluttered",
            () -> new DoradoCabinetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WOOD).sound(SoundType.WOOD).mapColor(DyeColor.BROWN).noOcclusion()));

    public static final RegistrySupplier<Block> MERMAID_DRESSER = registerBlock("mermaid_dresser",
            () -> new MermaidDresserBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WOOD).sound(SoundType.WOOD).mapColor(DyeColor.PINK).noOcclusion()));

    public static final RegistrySupplier<Block> BLACK_CAT_SINK = registerBlock("black_cat_sink",
            () -> new DoubleSinkBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(DyeColor.BROWN).noOcclusion()));
    public static final RegistrySupplier<Block> BLACK_CAT_TABLE = registerBlock("black_cat_table",
            () -> new TableBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(DyeColor.BROWN).noOcclusion()));
    public static final RegistrySupplier<Block> SWEETHEART_SINK = registerBlock("sweetheart_sink",
            () -> new DoubleSinkBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(DyeColor.BROWN).noOcclusion()));
    public static final RegistrySupplier<Block> SWEETHEART_TABLE = registerBlock("sweetheart_table",
            () -> new TableBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(DyeColor.BROWN).noOcclusion()));
    public static final RegistrySupplier<Block> WEDDING_ARCH = registerBlock("wedding_arch",
            () -> new WeddingArchBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(DyeColor.BROWN).noOcclusion()));

    //TODO
    public static final RegistrySupplier<Block> CUPID_BENCH = registerBlock("cupid_bench",
            () -> new CupidBenchBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BLOCK).mapColor(DyeColor.WHITE).noOcclusion()));
    public static final RegistrySupplier<Block> SEWING_CLUTTER = registerBlock("sewing_clutter",
            () -> new SewingClutterBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.PINK_CARPET).mapColor(DyeColor.GREEN).noOcclusion().lightLevel(p -> 10)));
    public static final RegistrySupplier<Block> PASTRY_DISPLAY_CASE = registerBlock("pastry_display_case",
            () -> new PastryDisplayCaseBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS).mapColor(DyeColor.BLACK).noOcclusion()));
    public static final RegistrySupplier<Block> IMPERIAL_CHAIR = registerBlock("imperial_chair",
            () -> new CottageChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(DyeColor.BLACK)));


    //TABLES
    public static final RegistrySupplier<Block> TABLE_PLAIN = registerBlock("table",
            () -> new TableBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(DyeColor.BROWN)));
    public static final RegistrySupplier<Block> TABLE_TABLECLOTH = registerBlock("table_with_white_tablecloth",
            () -> new TableBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(DyeColor.WHITE)));

    public static final RegistrySupplier<Block> SEWING_TABLE = registerBlock("sewing_table_with_tablecloth",
            () -> new SewingTableBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(DyeColor.BROWN)));
    public static final RegistrySupplier<Block> IMPERIAL_TABLE = registerBlock("imperial_table",
            () -> new ImperialTableBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(DyeColor.BLACK)));
    public static final RegistrySupplier<Block> LUNAR_OBSERVATORY_TABLE = registerBlock("lunar_observatory_table",
            () -> new LunarObservatoryTableBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(DyeColor.BROWN)));

    public static final RegistrySupplier<Block> CONFECTIONERY_TABLE_PINK = registerBlock("confectionery_table_pink",
            () -> new ConfectioneryTableBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(DyeColor.BROWN).noOcclusion()));
    public static final RegistrySupplier<Block> CONFECTIONERY_TABLE_BLUE = registerBlock("confectionery_table_blue",
            () -> new ConfectioneryTableBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(DyeColor.BROWN).noOcclusion()));


    //BIKES
    public static final RegistrySupplier<Block> BIKE_YELLOW = registerBlock("bicycle_yellow",
            () -> new BicycleBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK).mapColor(DyeColor.YELLOW).noOcclusion()));
    public static final RegistrySupplier<Block> BIKE_BLUE = registerBlock("bicycle_blue",
            () -> new BicycleBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK).mapColor(DyeColor.BLUE).noOcclusion()));
    public static final RegistrySupplier<Block> BIKE_PURPLE = registerBlock("bicycle_purple",
            () -> new BicycleBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK).mapColor(DyeColor.PURPLE).noOcclusion()));
    public static final RegistrySupplier<Block> BIKE_PINK = registerBlock("bicycle_pink",
            () -> new BicycleBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK).mapColor(DyeColor.PINK).noOcclusion()));
    public static final RegistrySupplier<Block> BIKE_YELLOW_FLOWERS = registerBlock("bicycle_with_flowers_yellow",
            () -> new BicycleBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK).mapColor(DyeColor.YELLOW).noOcclusion()));
    public static final RegistrySupplier<Block> BIKE_BLUE_FLOWERS = registerBlock("bicycle_with_flowers_blue",
            () -> new BicycleBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK).mapColor(DyeColor.BLUE).noOcclusion()));
    public static final RegistrySupplier<Block> BIKE_PURPLE_FLOWERS = registerBlock("bicycle_with_flowers_purple",
            () -> new BicycleBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK).mapColor(DyeColor.PURPLE).noOcclusion()));
    public static final RegistrySupplier<Block> BIKE_PINK_FLOWERS = registerBlock("bicycle_with_flowers_pink",
            () -> new BicycleBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK).mapColor(DyeColor.PINK).noOcclusion()));

    //LAMPS
    public static final RegistrySupplier<Block> ANTIQUE_STANDING_LAMP = registerBlock("antique_standing_lamp",
            () -> new AntiqueLampBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS).mapColor(DyeColor.BROWN).lightLevel(p -> 15)));

    //CHAIRS
    public static final RegistrySupplier<Block> LOVELY_LOVE_SEAT = registerBlock("lovely_love_seat_basic",
            () -> new LovelyLoveSeatBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.PINK_WOOL).noOcclusion()));
    public static final RegistrySupplier<Block> LOVELY_LOVE_SEAT_BLACK = registerBlock("lovely_love_seat_black",
            () -> new LovelyLoveSeatBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.PINK_WOOL).noOcclusion()));

    //ARMCHAIRS
    public static final RegistrySupplier<Block> ARMCHAIR_BLACK = registerBlock("armchair_black",
            () -> new ArmchairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BLACK_WOOL).noOcclusion()));
    public static final RegistrySupplier<Block> ARMCHAIR_BLACK_CAT = registerBlock("armchair_black_cat",
            () -> new ArmchairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BLACK_WOOL).noOcclusion()));
    public static final RegistrySupplier<Block> ARMCHAIR_BLUE = registerBlock("armchair_blue",
            () -> new ArmchairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BLUE_WOOL).noOcclusion()));
    public static final RegistrySupplier<Block> ARMCHAIR_BROWN = registerBlock("armchair_brown",
            () -> new ArmchairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BROWN_WOOL).noOcclusion()));
    public static final RegistrySupplier<Block> ARMCHAIR_CYAN = registerBlock("armchair_cyan",
            () -> new ArmchairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CYAN_WOOL).noOcclusion()));
    public static final RegistrySupplier<Block> ARMCHAIR_FLOWER = registerBlock("armchair_flower",
            () -> new ArmchairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.PINK_WOOL).noOcclusion()));
    public static final RegistrySupplier<Block> ARMCHAIR_FUCHSIA = registerBlock("armchair_fuchsia",
            () -> new ArmchairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.MAGENTA_WOOL).noOcclusion()));
    public static final RegistrySupplier<Block> ARMCHAIR_GRAY = registerBlock("armchair_gray",
            () -> new ArmchairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GRAY_WOOL).noOcclusion()));
    public static final RegistrySupplier<Block> ARMCHAIR_GREEN = registerBlock("armchair_green",
            () -> new ArmchairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GREEN_WOOL).noOcclusion()));
    public static final RegistrySupplier<Block> ARMCHAIR_HEART = registerBlock("armchair_heart",
            () -> new ArmchairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.PINK_WOOL).noOcclusion()));
    public static final RegistrySupplier<Block> ARMCHAIR_IVORY = registerBlock("armchair_ivory",
            () -> new ArmchairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.WHITE_WOOL).noOcclusion()));
    public static final RegistrySupplier<Block> ARMCHAIR_LEMON = registerBlock("armchair_lemon",
            () -> new ArmchairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.LIME_WOOL).noOcclusion()));
    public static final RegistrySupplier<Block> ARMCHAIR_LIGHT_BLUE = registerBlock("armchair_light_blue",
            () -> new ArmchairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.LIGHT_BLUE_WOOL).noOcclusion()));
    public static final RegistrySupplier<Block> ARMCHAIR_LIGHT_GRAY = registerBlock("armchair_light_gray",
            () -> new ArmchairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.LIGHT_GRAY_WOOL).noOcclusion()));
    public static final RegistrySupplier<Block> ARMCHAIR_LIME = registerBlock("armchair_lime",
            () -> new ArmchairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.LIME_WOOL).noOcclusion()));
    public static final RegistrySupplier<Block> ARMCHAIR_MAGENTA = registerBlock("armchair_magenta",
            () -> new ArmchairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BLACK_WOOL).noOcclusion()));
    public static final RegistrySupplier<Block> ARMCHAIR_ORANGE = registerBlock("armchair_orange",
            () -> new ArmchairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.ORANGE_WOOL).noOcclusion()));
    public static final RegistrySupplier<Block> ARMCHAIR_PINK = registerBlock("armchair_pink",
            () -> new ArmchairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.PINK_WOOL).noOcclusion()));
    public static final RegistrySupplier<Block> ARMCHAIR_PURPLE = registerBlock("armchair_purple",
            () -> new ArmchairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.PURPLE_WOOL).noOcclusion()));
    public static final RegistrySupplier<Block> ARMCHAIR_RED = registerBlock("armchair_red",
            () -> new ArmchairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.RED_WOOL).noOcclusion()));
    public static final RegistrySupplier<Block> ARMCHAIR_STARRY = registerBlock("armchair_starry",
            () -> new ArmchairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BLUE_WOOL).noOcclusion()));
    public static final RegistrySupplier<Block> ARMCHAIR_STRAWBERRY = registerBlock("armchair_strawberry",
            () -> new ArmchairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.PINK_WOOL).noOcclusion()));
    public static final RegistrySupplier<Block> ARMCHAIR_WATERMELON = registerBlock("armchair_watermelon",
            () -> new ArmchairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.LIME_WOOL).noOcclusion()));
    public static final RegistrySupplier<Block> ARMCHAIR_WHITE = registerBlock("armchair_white",
            () -> new ArmchairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.WHITE_WOOL).noOcclusion()));
    public static final RegistrySupplier<Block> ARMCHAIR_YELLOW = registerBlock("armchair_yellow",
            () -> new ArmchairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.YELLOW_WOOL).noOcclusion()));

    public static final RegistrySupplier<Block> COTTAGE_ARMCHAIR = registerBlock("cottage_armchair",
            () -> new CottageArmchairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.WHITE_WOOL).noOcclusion()));


    //3.1 UPDATE CONTENT

    //ROSE CHALCEDONY SET
    public static final RegistrySupplier<Block> ROSE_CHALCEDONY = registerBlock("rose_chalcedony_raw",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BLOCK).mapColor(DyeColor.PINK)));
    public static final RegistrySupplier<Block> ROSE_CHALCEDONY_STAIRS = registerBlock("rose_chalcedony_stairs",
            () -> new StairBlock(BlockRegistration.ROSE_CHALCEDONY.get().defaultBlockState(),
                    BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_STAIRS).mapColor(DyeColor.PINK)));
    public static final RegistrySupplier<Block> ROSE_CHALCEDONY_SLAB = registerBlock("rose_chalcedony_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_SLAB).mapColor(DyeColor.PINK)));
    public static final RegistrySupplier<Block> ROSE_CHALCEDONY_BRICKS = registerBlock("rose_chalcedony_bricks",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BRICKS).mapColor(DyeColor.PINK)));
    public static final RegistrySupplier<Block> ROSE_CHALCEDONY_BRICK_STAIRS = registerBlock("rose_chalcedony_brick_stairs",
            () -> new StairBlock(BlockRegistration.ROSE_CHALCEDONY.get().defaultBlockState(),
                    BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_STAIRS).mapColor(DyeColor.PINK)));
    public static final RegistrySupplier<Block> ROSE_CHALCEDONY_BRICK_SLAB = registerBlock("rose_chalcedony_brick_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_SLAB).mapColor(DyeColor.PINK)));
    public static final RegistrySupplier<Block> ROSE_CHALCEDONY_TILES = registerBlock("rose_chalcedony_tiles",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BRICKS).mapColor(DyeColor.PINK)));
    public static final RegistrySupplier<Block> ROSE_CHALCEDONY_SMALL_TILES = registerBlock("rose_chalcedony_subway_tiles",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BRICKS).mapColor(DyeColor.PINK)));
    public static final RegistrySupplier<Block> ROSE_POLISHED_CHALCEDONY = registerBlock("rose_chalcedony_polished",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BRICKS).mapColor(DyeColor.PINK)));
    public static final RegistrySupplier<Block> ROSE_CHISELED_CHALCEDONY = registerBlock("rose_chalcedony_chiseled_block",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BRICKS).mapColor(DyeColor.PINK)));
    public static final RegistrySupplier<Block> ROSE_CHALCEDONY_BORDER = registerBlock("rose_chalcedony_border",
            () -> new CustomHorizontalBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BRICKS).mapColor(DyeColor.PINK)));
    public static final RegistrySupplier<Block> ROSE_CHALCEDONY_ACANTHUS = registerBlock("rose_chalcedony_acanthus",
            () -> new CustomHorizontalBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BRICKS).mapColor(DyeColor.PINK)));
    public static final RegistrySupplier<Block> ROSE_CHALCEDONY_HELIX = registerBlock("rose_chalcedony_helix",
            () -> new CustomHorizontalBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BRICKS).mapColor(DyeColor.PINK)));
    public static final RegistrySupplier<Block> ROSE_CHALCEDONY_MEANDER = registerBlock("rose_chalcedony_meander",
            () -> new CustomHorizontalBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BRICKS).mapColor(DyeColor.PINK)));
    public static final RegistrySupplier<Block> ROSE_STARRY_CHISELED_CHALCEDONY = registerBlock("rose_chalcedony_sun_block",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BRICKS).mapColor(DyeColor.PINK).lightLevel(p -> 15)));
    public static final RegistrySupplier<Block> ROSE_CHALCEDONY_PILLAR = registerBlock("rose_chalcedony_pillar",
            () -> new RotatedPillarBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_PILLAR).mapColor(DyeColor.PINK)));
    public static final RegistrySupplier<Block> ROSE_CHALCEDONY_PILLAR_BASE = registerBlock("rose_chalcedony_pillar_base",
            () -> new DirectionalPillarBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_PILLAR).mapColor(DyeColor.PINK)));
    public static final RegistrySupplier<Block> ROSE_CHALCEDONY_PILLAR_DORIC = registerBlock("rose_chalcedony_pillar_doric",
            () -> new DirectionalPillarBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_PILLAR).mapColor(DyeColor.PINK)));
    public static final RegistrySupplier<Block> ROSE_CHALCEDONY_PILLAR_IONIC = registerBlock("rose_chalcedony_pillar_ionic",
            () -> new DirectionalPillarBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_PILLAR).mapColor(DyeColor.PINK)));
    public static final RegistrySupplier<Block> ROSE_STARRY_CHALCEDONY_PILLAR = registerBlock("rose_chalcedony_pillar_starry",
            () -> new RotatedPillarBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_PILLAR).mapColor(DyeColor.PINK).lightLevel(p -> 5)));
    public static final RegistrySupplier<Block> ROSE_STARRY_CHALCEDONY_PILLAR_BASE = registerBlock("rose_chalcedony_pillar_starry_base",
            () -> new DirectionalPillarBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_PILLAR).mapColor(DyeColor.PINK).lightLevel(p -> 5)));
    public static final RegistrySupplier<Block> ROSE_STARRY_CHALCEDONY_PILLAR_DORIC = registerBlock("rose_chalcedony_pillar_starry_doric",
            () -> new DirectionalPillarBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_PILLAR).mapColor(DyeColor.PINK).lightLevel(p -> 5)));
    public static final RegistrySupplier<Block> ROSE_STARRY_CHALCEDONY_PILLAR_IONIC = registerBlock("rose_chalcedony_pillar_starry_ionic",
            () -> new DirectionalPillarBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_PILLAR).mapColor(DyeColor.PINK).lightLevel(p -> 5)));
    public static final RegistrySupplier<Block> ROSE_CHALCEDONY_TEXTILES = registerBlock("rose_chalcedony_textile_block",
            () -> new CustomHorizontalBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BRICKS).mapColor(DyeColor.PINK)));

    public static final RegistrySupplier<Block> ROSE_CHALCEDONY_BRACKET_VICTORIAN = registerBlock("rose_chalcedony_victorian_bracket",
            () -> new BracketBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BLOCK).mapColor(DyeColor.PINK).noOcclusion()));
    public static final RegistrySupplier<Block> ROSE_CHALCEDONY_BRACKET_BOW = registerBlock("rose_chalcedony_victorian_bracket_bow",
            () -> new BracketBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BLOCK).mapColor(DyeColor.PINK).noOcclusion()));
    public static final RegistrySupplier<Block> ROSE_CHALCEDONY_BRACKET_BOW_SCROLL = registerBlock("rose_chalcedony_victorian_bracket_bow_scroll",
            () -> new BracketBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BLOCK).mapColor(DyeColor.PINK).noOcclusion()));
    public static final RegistrySupplier<Block> ROSE_CHALCEDONY_BRACKET_SCROLL = registerBlock("rose_chalcedony_victorian_bracket_scroll",
            () -> new BracketBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BLOCK).mapColor(DyeColor.PINK).noOcclusion()));
    public static final RegistrySupplier<Block> ROSE_CHALCEDONY_BRACKET_STAR = registerBlock("rose_chalcedony_victorian_bracket_star",
            () -> new BracketBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BLOCK).mapColor(DyeColor.PINK).noOcclusion()));
    public static final RegistrySupplier<Block> ROSE_CHALCEDONY_BRACKET_STAR_SCROLL = registerBlock("rose_chalcedony_victorian_bracket_star_scroll",
            () -> new BracketBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BLOCK).mapColor(DyeColor.PINK).noOcclusion()));
    public static final RegistrySupplier<Block> ROSE_CHALCEDONY_BRACKET_SCROLL_SHELF = registerBlock("rose_chalcedony_victorian_bracket_scroll_shelf",
            () -> new BracketBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BLOCK).mapColor(DyeColor.PINK).noOcclusion()));


    public static final RegistrySupplier<Block> ROSE_CHALCEDONY_WINDOW = registerBlock("rose_chalcedony_window",
            () -> new CustomGlassBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS).mapColor(DyeColor.PINK)));
    public static final RegistrySupplier<Block> ROSE_CHALCEDONY_WINDOW_PANE = registerBlock("rose_chalcedony_window_pane",
            () -> new IronBarsBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS).mapColor(DyeColor.PINK)));

    public static final RegistrySupplier<Block> ROSE_CHALCEDONY_BALUSTRADE = registerBlock("rose_chalcedony_balustrade",
            () -> new FenceBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.STONE_BRICK_WALL).mapColor(DyeColor.PINK)));
    public static final RegistrySupplier<Block> ROSE_CHALCEDONY_PICKET_FENCE = registerBlock("rose_chalcedony_picket_fence",
            () -> new FenceBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.STONE_BRICK_WALL).mapColor(DyeColor.PINK)));
    public static final RegistrySupplier<Block> ROSE_CHALCEDONY_PICKET_FENCE_GATE = registerBlock("rose_chalcedony_picket_fence_gate",
            () -> new PicketFenceGateBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.STONE_BRICK_WALL).mapColor(DyeColor.PINK)));

    //ALPHABET BLOCKS
    public static final RegistrySupplier<Block> LETTER_BLOCK_A = registerBlock("alphabet_block_a",
            () -> new CustomHorizontalBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(DyeColor.RED)));
    public static final RegistrySupplier<Block> LETTER_BLOCK_B = registerBlock("alphabet_block_b",
            () -> new CustomHorizontalBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(DyeColor.BLUE)));
    public static final RegistrySupplier<Block> LETTER_BLOCK_C = registerBlock("alphabet_block_c",
            () -> new CustomHorizontalBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(DyeColor.YELLOW)));
    public static final RegistrySupplier<Block> LETTER_BLOCK_D = registerBlock("alphabet_block_d",
            () -> new CustomHorizontalBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(DyeColor.ORANGE)));
    public static final RegistrySupplier<Block> LETTER_BLOCK_E = registerBlock("alphabet_block_e",
            () -> new CustomHorizontalBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(DyeColor.YELLOW)));
    public static final RegistrySupplier<Block> LETTER_BLOCK_F = registerBlock("alphabet_block_f",
            () -> new CustomHorizontalBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(DyeColor.ORANGE)));
    public static final RegistrySupplier<Block> LETTER_BLOCK_G = registerBlock("alphabet_block_g",
            () -> new CustomHorizontalBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(DyeColor.PURPLE)));
    public static final RegistrySupplier<Block> LETTER_BLOCK_H = registerBlock("alphabet_block_h",
            () -> new CustomHorizontalBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(DyeColor.PURPLE)));
    public static final RegistrySupplier<Block> LETTER_BLOCK_I = registerBlock("alphabet_block_i",
            () -> new CustomHorizontalBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(DyeColor.GREEN)));
    public static final RegistrySupplier<Block> LETTER_BLOCK_J = registerBlock("alphabet_block_j",
            () -> new CustomHorizontalBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(DyeColor.RED)));
    public static final RegistrySupplier<Block> LETTER_BLOCK_K = registerBlock("alphabet_block_k",
            () -> new CustomHorizontalBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(DyeColor.GREEN)));
    public static final RegistrySupplier<Block> LETTER_BLOCK_L = registerBlock("alphabet_block_l",
            () -> new CustomHorizontalBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(DyeColor.YELLOW)));
    public static final RegistrySupplier<Block> LETTER_BLOCK_M = registerBlock("alphabet_block_m",
            () -> new CustomHorizontalBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(DyeColor.BLUE)));
    public static final RegistrySupplier<Block> LETTER_BLOCK_N = registerBlock("alphabet_block_n",
            () -> new CustomHorizontalBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(DyeColor.YELLOW)));
    public static final RegistrySupplier<Block> LETTER_BLOCK_O = registerBlock("alphabet_block_o",
            () -> new CustomHorizontalBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(DyeColor.ORANGE)));
    public static final RegistrySupplier<Block> LETTER_BLOCK_P = registerBlock("alphabet_block_p",
            () -> new CustomHorizontalBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(DyeColor.ORANGE)));
    public static final RegistrySupplier<Block> LETTER_BLOCK_Q = registerBlock("alphabet_block_q",
            () -> new CustomHorizontalBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(DyeColor.PURPLE)));
    public static final RegistrySupplier<Block> LETTER_BLOCK_R = registerBlock("alphabet_block_r",
            () -> new CustomHorizontalBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(DyeColor.RED)));
    public static final RegistrySupplier<Block> LETTER_BLOCK_S = registerBlock("alphabet_block_s",
            () -> new CustomHorizontalBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(DyeColor.PURPLE)));
    public static final RegistrySupplier<Block> LETTER_BLOCK_T = registerBlock("alphabet_block_t",
            () -> new CustomHorizontalBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(DyeColor.GREEN)));
    public static final RegistrySupplier<Block> LETTER_BLOCK_U = registerBlock("alphabet_block_u",
            () -> new CustomHorizontalBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(DyeColor.BLUE)));
    public static final RegistrySupplier<Block> LETTER_BLOCK_V = registerBlock("alphabet_block_v",
            () -> new CustomHorizontalBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(DyeColor.RED)));
    public static final RegistrySupplier<Block> LETTER_BLOCK_W = registerBlock("alphabet_block_w",
            () -> new CustomHorizontalBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(DyeColor.BLUE)));
    public static final RegistrySupplier<Block> LETTER_BLOCK_X = registerBlock("alphabet_block_x",
            () -> new CustomHorizontalBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(DyeColor.YELLOW)));
    public static final RegistrySupplier<Block> LETTER_BLOCK_Y = registerBlock("alphabet_block_y",
            () -> new CustomHorizontalBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(DyeColor.PURPLE)));
    public static final RegistrySupplier<Block> LETTER_BLOCK_Z = registerBlock("alphabet_block_z",
            () -> new CustomHorizontalBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(DyeColor.GREEN)));

    public static final RegistrySupplier<Block> SMOOTH_PLANKS_WILLOW = registerFuelBlock("willow_planks_smooth",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(DyeColor.PURPLE)), 300);
    public static final RegistrySupplier<Block> SMOOTH_PLANKS_CRABAPPLE = registerFuelBlock("crabapple_planks_smooth",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(DyeColor.PINK)), 300);
    public static final RegistrySupplier<Block> SMOOTH_PLANKS_POPLAR = registerFuelBlock("poplar_planks_smooth",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(DyeColor.YELLOW)), 300);
    public static final RegistrySupplier<Block> SMOOTH_PLANKS_SYCAMORE = registerFuelBlock("sycamore_planks_smooth",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(DyeColor.GREEN)), 300);
    public static final RegistrySupplier<Block> SMOOTH_PLANKS_MAPLE = registerFuelBlock("fluorescent_maple_planks_smooth",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(DyeColor.LIGHT_BLUE).lightLevel(p -> 4)), 300);
    public static final RegistrySupplier<Block> SMOOTH_PLANKS_BLUE_MUSHROOM = registerFuelBlock("blue_mushroom_planks_smooth",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(DyeColor.WHITE)), 300);
    public static final RegistrySupplier<Block> SMOOTH_PLANKS_RED_MUSHROOM = registerFuelBlock("red_mushroom_planks_smooth",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(DyeColor.WHITE)), 300);



    public static final RegistrySupplier<Block> CHALCEDONY_FRENCH_DOOR = registerBlock("chalcedony_french_door",
            () -> new DoorBlock(BlockSetType.STONE, BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_DOOR).mapColor(DyeColor.WHITE)));
    public static final RegistrySupplier<Block> CHALCEDONY_STARRY_DOOR = registerBlock("chalcedony_starry_door",
            () -> new DoorBlock(BlockSetType.STONE, BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_DOOR).mapColor(DyeColor.WHITE)));
    public static final RegistrySupplier<Block> CHALCEDONY_DIAMOND_TILES = registerBlock("chalcedony_small_diamond_tiles",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BLOCK).mapColor(DyeColor.WHITE)));
    public static final RegistrySupplier<Block> CHALCEDONY_DIAMOND_TILES_TOP = registerBlock("chalcedony_small_diamond_tiles_top",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BLOCK).mapColor(DyeColor.WHITE)));
    public static final RegistrySupplier<Block> CHALCEDONY_DIAMOND_TILES_BOTTOM = registerBlock("chalcedony_small_diamond_tiles_bottom",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BLOCK).mapColor(DyeColor.WHITE)));
    public static final RegistrySupplier<Block> CHALCEDONY_MULTICOLOR_DIAMOND_TILES = registerBlock("chalcedony_multicolor_small_diamond_tiles",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BLOCK).mapColor(DyeColor.WHITE)));
    public static final RegistrySupplier<Block> CHALCEDONY_MULTICOLOR_DIAMOND_TILES_TOP = registerBlock("chalcedony_multicolor_small_diamond_tiles_top",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BLOCK).mapColor(DyeColor.WHITE)));
    public static final RegistrySupplier<Block> CHALCEDONY_MULTICOLOR_DIAMOND_TILES_BOTTOM = registerBlock("chalcedony_multicolor_small_diamond_tiles_bottom",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BLOCK).mapColor(DyeColor.WHITE)));
    public static final RegistrySupplier<Block> CHALCEDONY_ZEROJOINT = registerBlock("chalcedony_bricks_zero_joint",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BLOCK).mapColor(DyeColor.WHITE)));
    public static final RegistrySupplier<Block> CHALCEDONY_MULTICOLOR_TILES = registerBlock("chalcedony_multicolor_tiles",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BLOCK).mapColor(DyeColor.WHITE)));
    public static final RegistrySupplier<Block> CHALCEDONY_BORDER_TILES = registerBlock("chalcedony_geometric_tile_border",
            () -> new CustomHorizontalBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BLOCK).mapColor(DyeColor.WHITE)));
    public static final RegistrySupplier<Block> CHALCEDONY_BORDER_TILES_CORNER = registerBlock("chalcedony_geometric_tile_border_corner",
            () -> new CustomHorizontalBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BLOCK).mapColor(DyeColor.WHITE)));


    public static final RegistrySupplier<Block> DEEP_CHALCEDONY_FRENCH_DOOR = registerBlock("deep_chalcedony_french_door",
            () -> new DoorBlock(BlockSetType.STONE, BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_DOOR).mapColor(DyeColor.BLUE)));
    public static final RegistrySupplier<Block> DEEP_CHALCEDONY_STARRY_DOOR = registerBlock("deep_chalcedony_starry_door",
            () -> new DoorBlock(BlockSetType.STONE, BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_DOOR).mapColor(DyeColor.BLUE)));
    public static final RegistrySupplier<Block> DEEP_CHALCEDONY_DIAMOND_TILES = registerBlock("deep_chalcedony_small_diamond_tiles",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BLOCK).mapColor(DyeColor.BLUE)));
    public static final RegistrySupplier<Block> DEEP_CHALCEDONY_DIAMOND_TILES_TOP = registerBlock("deep_chalcedony_small_diamond_tiles_top",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BLOCK).mapColor(DyeColor.BLUE)));
    public static final RegistrySupplier<Block> DEEP_CHALCEDONY_DIAMOND_TILES_BOTTOM = registerBlock("deep_chalcedony_small_diamond_tiles_bottom",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BLOCK).mapColor(DyeColor.BLUE)));
    public static final RegistrySupplier<Block> DEEP_CHALCEDONY_MULTICOLOR_DIAMOND_TILES = registerBlock("deep_chalcedony_multicolor_small_diamond_tiles",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BLOCK).mapColor(DyeColor.BLUE)));
    public static final RegistrySupplier<Block> DEEP_CHALCEDONY_MULTICOLOR_DIAMOND_TILES_TOP = registerBlock("deep_chalcedony_multicolor_small_diamond_tiles_top",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BLOCK).mapColor(DyeColor.BLUE)));
    public static final RegistrySupplier<Block> DEEP_CHALCEDONY_MULTICOLOR_DIAMOND_TILES_BOTTOM = registerBlock("deep_chalcedony_multicolor_small_diamond_tiles_bottom",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BLOCK).mapColor(DyeColor.BLUE)));
    public static final RegistrySupplier<Block> DEEP_CHALCEDONY_ZEROJOINT = registerBlock("deep_chalcedony_bricks_zero_joint",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BLOCK).mapColor(DyeColor.BLUE)));
    public static final RegistrySupplier<Block> DEEP_CHALCEDONY_MULTICOLOR_TILES = registerBlock("deep_chalcedony_multicolor_tiles",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BLOCK).mapColor(DyeColor.BLUE)));
    public static final RegistrySupplier<Block> DEEP_CHALCEDONY_BORDER_TILES = registerBlock("deep_chalcedony_geometric_tile_border",
            () -> new CustomHorizontalBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BLOCK).mapColor(DyeColor.BLUE)));
    public static final RegistrySupplier<Block> DEEP_CHALCEDONY_BORDER_TILES_CORNER = registerBlock("deep_chalcedony_geometric_tile_border_corner",
            () -> new CustomHorizontalBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BLOCK).mapColor(DyeColor.BLUE)));


    public static final RegistrySupplier<Block> ROSE_CHALCEDONY_FRENCH_DOOR = registerBlock("rose_chalcedony_french_door",
            () -> new DoorBlock(BlockSetType.STONE, BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_DOOR).mapColor(DyeColor.PINK)));
    public static final RegistrySupplier<Block> ROSE_CHALCEDONY_STARRY_DOOR = registerBlock("rose_chalcedony_starry_door",
            () -> new DoorBlock(BlockSetType.STONE, BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_DOOR).mapColor(DyeColor.PINK)));
    public static final RegistrySupplier<Block> ROSE_CHALCEDONY_DIAMOND_TILES = registerBlock("rose_chalcedony_small_diamond_tiles",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BLOCK).mapColor(DyeColor.PINK)));
    public static final RegistrySupplier<Block> ROSE_CHALCEDONY_DIAMOND_TILES_TOP = registerBlock("rose_chalcedony_small_diamond_tiles_top",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BLOCK).mapColor(DyeColor.PINK)));
    public static final RegistrySupplier<Block> ROSE_CHALCEDONY_DIAMOND_TILES_BOTTOM = registerBlock("rose_chalcedony_small_diamond_tiles_bottom",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BLOCK).mapColor(DyeColor.PINK)));
    public static final RegistrySupplier<Block> ROSE_CHALCEDONY_MULTICOLOR_DIAMOND_TILES = registerBlock("rose_chalcedony_multicolor_small_diamond_tiles",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BLOCK).mapColor(DyeColor.PINK)));
    public static final RegistrySupplier<Block> ROSE_CHALCEDONY_MULTICOLOR_DIAMOND_TILES_TOP = registerBlock("rose_chalcedony_multicolor_small_diamond_tiles_top",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BLOCK).mapColor(DyeColor.PINK)));
    public static final RegistrySupplier<Block> ROSE_CHALCEDONY_MULTICOLOR_DIAMOND_TILES_BOTTOM = registerBlock("rose_chalcedony_multicolor_small_diamond_tiles_bottom",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BLOCK).mapColor(DyeColor.PINK)));
    public static final RegistrySupplier<Block> ROSE_CHALCEDONY_ZEROJOINT = registerBlock("rose_chalcedony_bricks_zero_joint",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BLOCK).mapColor(DyeColor.PINK)));
    public static final RegistrySupplier<Block> ROSE_CHALCEDONY_MULTICOLOR_TILES = registerBlock("rose_chalcedony_multicolor_tiles",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BLOCK).mapColor(DyeColor.PINK)));
    public static final RegistrySupplier<Block> ROSE_CHALCEDONY_BORDER_TILES = registerBlock("rose_chalcedony_geometric_tile_border",
            () -> new CustomHorizontalBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BLOCK).mapColor(DyeColor.PINK)));
    public static final RegistrySupplier<Block> ROSE_CHALCEDONY_BORDER_TILES_CORNER = registerBlock("rose_chalcedony_geometric_tile_border_corner",
            () -> new CustomHorizontalBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BLOCK).mapColor(DyeColor.PINK)));


    public static final RegistrySupplier<Block> MARBLE_STARRY_DOOR = registerBlock("marble_starry_door",
            () -> new DoorBlock(BlockSetType.STONE, BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_DOOR).mapColor(DyeColor.WHITE)));
    public static final RegistrySupplier<Block> MARBLE_DIAMOND_TILES = registerBlock("marble_small_diamond_tiles",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BLOCK).mapColor(DyeColor.WHITE)));
    public static final RegistrySupplier<Block> MARBLE_DIAMOND_TILES_TOP = registerBlock("marble_small_diamond_tiles_top",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BLOCK).mapColor(DyeColor.WHITE)));
    public static final RegistrySupplier<Block> MARBLE_DIAMOND_TILES_BOTTOM = registerBlock("marble_small_diamond_tiles_bottom",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BLOCK).mapColor(DyeColor.WHITE)));
    public static final RegistrySupplier<Block> MARBLE_ZEROJOINT = registerBlock("marble_bricks_zero_joint",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BLOCK).mapColor(DyeColor.WHITE)));
    public static final RegistrySupplier<Block> MARBLE_BORDER_TILES = registerBlock("marble_geometric_tile_border",
            () -> new CustomHorizontalBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BLOCK).mapColor(DyeColor.WHITE)));
    public static final RegistrySupplier<Block> MARBLE_BORDER_TILES_CORNER = registerBlock("marble_geometric_tile_border_corner",
            () -> new CustomHorizontalBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BLOCK).mapColor(DyeColor.WHITE)));


    public static final RegistrySupplier<Block> FRUIT_VINE_WALLPAPER = registerBlock("fruit_vine_wallpaper",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GREEN_WOOL).sound(SoundType.SPORE_BLOSSOM)));
    public static final RegistrySupplier<Block> FRUIT_VINE_WALLPAPER_BOTTOM = registerBlock("fruit_vine_wallpaper_lower_trim",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GREEN_WOOL).sound(SoundType.SPORE_BLOSSOM)));
    public static final RegistrySupplier<Block> FRUIT_VINE_WALLPAPER_TOP = registerBlock("fruit_vine_wallpaper_upper_trim",
            () -> new CustomWoodBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GREEN_WOOL).sound(SoundType.SPORE_BLOSSOM)));


    public static void init() {
        BLOCKS.register();
        BLOCK_ITEMS.register();
    }

    @ExpectPlatform
    public static <T extends Block> RegistrySupplier<T> registerBed(String name, String bed, BlockBehaviour.Properties properties){
        throw new AssertionError();
    }

    public static <T extends Block> RegistrySupplier<T> registerBlock(String name, Supplier<T> block){
        RegistrySupplier<T> toReturn = BLOCKS.register(ResourceLocation.tryBuild(Cluttered.MOD_ID, name), block);
        BLOCK_ITEMS.register(name, () -> new BlockItem(toReturn.get(), new Item.Properties()));
        return toReturn;
    }

    public static <T extends Block> RegistrySupplier<T> registerFuelBlock(String name, Supplier<T> block, int burnTime){
        RegistrySupplier<T> toReturn = BLOCKS.register(ResourceLocation.fromNamespaceAndPath(Cluttered.MOD_ID, name), block);
        BLOCK_ITEMS.register(name, () -> new BlockItem(toReturn.get(), new Item.Properties()));
        FUEL_BLOCKS.put((RegistrySupplier<Block>) toReturn, burnTime);

        return toReturn;
    }
}
