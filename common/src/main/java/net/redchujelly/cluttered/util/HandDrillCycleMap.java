package net.redchujelly.cluttered.util;

import net.minecraft.world.level.block.Block;
import net.redchujelly.cluttered.blocks.BlockRegistration;

import java.util.HashMap;
import java.util.Map;

public class HandDrillCycleMap {
    public static final Map<Block, Block> BLOCK_CYCLE_MAP = new HashMap<>(){{
        put(BlockRegistration.WILLOW_BOOKSHELF_BLACK_CAT.get(), BlockRegistration.WILLOW_BOOKSHELF_CALICO_CAT.get());
        put(BlockRegistration.WILLOW_BOOKSHELF_CALICO_CAT.get(), BlockRegistration.WILLOW_BOOKSHELF_BOTTLES.get());
        put(BlockRegistration.WILLOW_BOOKSHELF_BOTTLES.get(), BlockRegistration.WILLOW_BOOKSHELF_VASE.get());
        put(BlockRegistration.WILLOW_BOOKSHELF_VASE.get(), BlockRegistration.WILLOW_BOOKSHELF_COBWEB.get());
        put(BlockRegistration.WILLOW_BOOKSHELF_COBWEB.get(), BlockRegistration.WILLOW_BOOKSHELF_BLACK_CAT.get());

        put(BlockRegistration.CHALCEDONY_PILLAR.get(), BlockRegistration.CHALCEDONY_PILLAR_BASE.get());
        put(BlockRegistration.CHALCEDONY_PILLAR_BASE.get(), BlockRegistration.CHALCEDONY_PILLAR_DORIC.get());
        put(BlockRegistration.CHALCEDONY_PILLAR_DORIC.get(), BlockRegistration.CHALCEDONY_PILLAR_IONIC.get());
        put(BlockRegistration.CHALCEDONY_PILLAR_IONIC.get(), BlockRegistration.CHALCEDONY_PILLAR.get());

        put(BlockRegistration.DEEP_CHALCEDONY_PILLAR.get(), BlockRegistration.DEEP_CHALCEDONY_PILLAR_BASE.get());
        put(BlockRegistration.DEEP_CHALCEDONY_PILLAR_BASE.get(), BlockRegistration.DEEP_CHALCEDONY_PILLAR_DORIC.get());
        put(BlockRegistration.DEEP_CHALCEDONY_PILLAR_DORIC.get(), BlockRegistration.DEEP_CHALCEDONY_PILLAR_IONIC.get());
        put(BlockRegistration.DEEP_CHALCEDONY_PILLAR_IONIC.get(), BlockRegistration.DEEP_CHALCEDONY_PILLAR.get());

        put(BlockRegistration.STARRY_CHALCEDONY_PILLAR.get(), BlockRegistration.STARRY_CHALCEDONY_PILLAR_BASE.get());
        put(BlockRegistration.STARRY_CHALCEDONY_PILLAR_BASE.get(), BlockRegistration.STARRY_CHALCEDONY_PILLAR_DORIC.get());
        put(BlockRegistration.STARRY_CHALCEDONY_PILLAR_DORIC.get(), BlockRegistration.STARRY_CHALCEDONY_PILLAR_IONIC.get());
        put(BlockRegistration.STARRY_CHALCEDONY_PILLAR_IONIC.get(), BlockRegistration.STARRY_CHALCEDONY_PILLAR.get());

        put(BlockRegistration.DEEP_STARRY_CHALCEDONY_PILLAR.get(), BlockRegistration.DEEP_STARRY_CHALCEDONY_PILLAR_BASE.get());
        put(BlockRegistration.DEEP_STARRY_CHALCEDONY_PILLAR_BASE.get(), BlockRegistration.DEEP_STARRY_CHALCEDONY_PILLAR_DORIC.get());
        put(BlockRegistration.DEEP_STARRY_CHALCEDONY_PILLAR_DORIC.get(), BlockRegistration.DEEP_STARRY_CHALCEDONY_PILLAR_IONIC.get());
        put(BlockRegistration.DEEP_STARRY_CHALCEDONY_PILLAR_IONIC.get(), BlockRegistration.DEEP_STARRY_CHALCEDONY_PILLAR.get());

        put(BlockRegistration.MARBLE_PILLAR.get(), BlockRegistration.MARBLE_PILLAR_BASE.get());
        put(BlockRegistration.MARBLE_PILLAR_BASE.get(), BlockRegistration.MARBLE_PILLAR_DORIC.get());
        put(BlockRegistration.MARBLE_PILLAR_DORIC.get(), BlockRegistration.MARBLE_PILLAR_IONIC.get());
        put(BlockRegistration.MARBLE_PILLAR_IONIC.get(), BlockRegistration.MARBLE_PILLAR.get());

        put(BlockRegistration.COLOSSEO_PILLAR.get(), BlockRegistration.COLOSSEO_PILLAR_BASE.get());
        put(BlockRegistration.COLOSSEO_PILLAR_BASE.get(), BlockRegistration.COLOSSEO_PILLAR_TOP.get());
        put(BlockRegistration.COLOSSEO_PILLAR_TOP.get(), BlockRegistration.COLOSSEO_PILLAR.get());

        put(BlockRegistration.CHALCEDONY_BORDER.get(), BlockRegistration.CHALCEDONY_ACANTHUS.get());
        put(BlockRegistration.CHALCEDONY_ACANTHUS.get(), BlockRegistration.CHALCEDONY_HELIX.get());
        put(BlockRegistration.CHALCEDONY_HELIX.get(), BlockRegistration.CHALCEDONY_MEANDER.get());
        put(BlockRegistration.CHALCEDONY_MEANDER.get(), BlockRegistration.CHALCEDONY_TEXTILES.get());
        put(BlockRegistration.CHALCEDONY_TEXTILES.get(), BlockRegistration.CHALCEDONY_BORDER.get());

        put(BlockRegistration.DEEP_CHALCEDONY_BORDER.get(), BlockRegistration.DEEP_CHALCEDONY_ACANTHUS.get());
        put(BlockRegistration.DEEP_CHALCEDONY_ACANTHUS.get(), BlockRegistration.DEEP_CHALCEDONY_HELIX.get());
        put(BlockRegistration.DEEP_CHALCEDONY_HELIX.get(), BlockRegistration.DEEP_CHALCEDONY_MEANDER.get());
        put(BlockRegistration.DEEP_CHALCEDONY_MEANDER.get(), BlockRegistration.DEEP_CHALCEDONY_TEXTILES.get());
        put(BlockRegistration.DEEP_CHALCEDONY_TEXTILES.get(), BlockRegistration.DEEP_CHALCEDONY_BORDER.get());

        put(BlockRegistration.MARBLE_BORDER.get(), BlockRegistration.MARBLE_ACANTHUS.get());
        put(BlockRegistration.MARBLE_ACANTHUS.get(), BlockRegistration.MARBLE_HELIX.get());
        put(BlockRegistration.MARBLE_HELIX.get(), BlockRegistration.MARBLE_MEANDER.get());
        put(BlockRegistration.MARBLE_MEANDER.get(), BlockRegistration.MARBLE_TEXTILES.get());
        put(BlockRegistration.MARBLE_TEXTILES.get(), BlockRegistration.MARBLE_BORDER.get());

        put(BlockRegistration.STARRY_WALLPAPER.get(), BlockRegistration.STARRY_WALLPAPER_BOTTOM.get());
        put(BlockRegistration.STARRY_WALLPAPER_BOTTOM.get(), BlockRegistration.STARRY_WALLPAPER_TOP.get());
        put(BlockRegistration.STARRY_WALLPAPER_TOP.get(), BlockRegistration.STARRY_WALLPAPER.get());

        put(BlockRegistration.DARK_STARRY_WALLPAPER.get(), BlockRegistration.DARK_STARRY_WALLPAPER_BOTTOM.get());
        put(BlockRegistration.DARK_STARRY_WALLPAPER_BOTTOM.get(), BlockRegistration.DARK_STARRY_WALLPAPER_TOP.get());
        put(BlockRegistration.DARK_STARRY_WALLPAPER_TOP.get(), BlockRegistration.DARK_STARRY_WALLPAPER.get());

        put(BlockRegistration.CHECKERED_GREEN_WALLPAPER.get(), BlockRegistration.CHECKERED_GREEN_STRAWBERRY_WALLPAPER.get());
        put(BlockRegistration.CHECKERED_GREEN_STRAWBERRY_WALLPAPER.get(), BlockRegistration.CHECKERED_GREEN_WALLPAPER.get());

        put(BlockRegistration.CHECKERED_PINK_WALLPAPER.get(), BlockRegistration.CHECKERED_PINK_STRAWBERRY_WALLPAPER.get());
        put(BlockRegistration.CHECKERED_PINK_STRAWBERRY_WALLPAPER.get(), BlockRegistration.CHECKERED_PINK_WALLPAPER.get());

        put(BlockRegistration.CHIC_WALLPAPER.get(), BlockRegistration.CHIC_WALLPAPER_LOWER_TRIM.get());
        put(BlockRegistration.CHIC_WALLPAPER_LOWER_TRIM.get(), BlockRegistration.CHIC_WALLPAPER_UPPER_TRIM.get());
        put(BlockRegistration.CHIC_WALLPAPER_UPPER_TRIM.get(), BlockRegistration.CHIC_WALLPAPER.get());

        put(BlockRegistration.GHOST_WALLPAPER.get(), BlockRegistration.GHOST_WALLPAPER_TRIM.get());
        put(BlockRegistration.GHOST_WALLPAPER_TRIM.get(), BlockRegistration.GHOST_WALLPAPER_WAINSCOTING.get());
        put(BlockRegistration.GHOST_WALLPAPER_WAINSCOTING.get(), BlockRegistration.GHOST_WALLPAPER_BOTTOM.get());
        put(BlockRegistration.GHOST_WALLPAPER_BOTTOM.get(), BlockRegistration.GHOST_WALLPAPER_TOP.get());
        put(BlockRegistration.GHOST_WALLPAPER_TOP.get(), BlockRegistration.GHOST_WALLPAPER.get());

        put(BlockRegistration.HALLOWEEN_WALLPAPER.get(), BlockRegistration.HALLOWEEN_WALLPAPER_BOTTOM.get());
        put(BlockRegistration.HALLOWEEN_WALLPAPER_BOTTOM.get(), BlockRegistration.HALLOWEEN_WALLPAPER_TOP.get());
        put(BlockRegistration.HALLOWEEN_WALLPAPER_TOP.get(), BlockRegistration.HALLOWEEN_WAINSCOTING.get());
        put(BlockRegistration.HALLOWEEN_WAINSCOTING.get(), BlockRegistration.HALLOWEEN_WALLPAPER.get());

        put(BlockRegistration.PINK_STRIPE_WALLPAPER.get(), BlockRegistration.PINK_STRIPE_WALLPAPER_LOWER_TRIM.get());
        put(BlockRegistration.PINK_STRIPE_WALLPAPER_LOWER_TRIM.get(), BlockRegistration.PINK_STRIPE_WALLPAPER_UPPER_TRIM.get());
        put(BlockRegistration.PINK_STRIPE_WALLPAPER_UPPER_TRIM.get(), BlockRegistration.PINK_STRIPE_WALLPAPER.get());

        put(BlockRegistration.MARIGOLD_WALLPAPER.get(), BlockRegistration.MARIGOLD_WALLPAPER_BOTTOM.get());
        put(BlockRegistration.MARIGOLD_WALLPAPER_BOTTOM.get(), BlockRegistration.MARIGOLD_WALLPAPER_TOP.get());
        put(BlockRegistration.MARIGOLD_WALLPAPER_TOP.get(), BlockRegistration.MARIGOLD_WALLPAPER.get());

        put(BlockRegistration.RIALTO_GOLD_WALLPAPER.get(), BlockRegistration.RIALTO_GOLD_WALLPAPER_BOTTOM.get());
        put(BlockRegistration.RIALTO_GOLD_WALLPAPER_BOTTOM.get(), BlockRegistration.RIALTO_GOLD_WALLPAPER_TOP.get());
        put(BlockRegistration.RIALTO_GOLD_WALLPAPER_TOP.get(), BlockRegistration.RIALTO_GOLD_WALLPAPER.get());

        put(BlockRegistration.BLUE_ROSE_STRIPED_WALLPAPER.get(), BlockRegistration.BLUE_ROSE_STRIPED_WALLPAPER_BOTTOM.get());
        put(BlockRegistration.BLUE_ROSE_STRIPED_WALLPAPER_BOTTOM.get(), BlockRegistration.BLUE_ROSE_STRIPED_WALLPAPER_TOP.get());
        put(BlockRegistration.BLUE_ROSE_STRIPED_WALLPAPER_TOP.get(), BlockRegistration.BLUE_ROSE_STRIPED_WALLPAPER.get());

        put(BlockRegistration.CONFECTIONARY_WALLPAPER.get(), BlockRegistration.CONFECTIONARY_WALLPAPER_BOTTOM.get());
        put(BlockRegistration.CONFECTIONARY_WALLPAPER_BOTTOM.get(), BlockRegistration.CONFECTIONARY_WALLPAPER_TOP.get());
        put(BlockRegistration.CONFECTIONARY_WALLPAPER_TOP.get(), BlockRegistration.BLUE_WAINSCOTING.get());
        put(BlockRegistration.BLUE_WAINSCOTING.get(), BlockRegistration.CONFECTIONARY_WALLPAPER.get());

        put(BlockRegistration.MINT_WALLPAPER.get(), BlockRegistration.MINT_WALLPAPER_BOTTOM.get());
        put(BlockRegistration.MINT_WALLPAPER_BOTTOM.get(), BlockRegistration.MINT_WALLPAPER_TOP.get());
        put(BlockRegistration.MINT_WALLPAPER_TOP.get(), BlockRegistration.BROWN_WAINSCOTING.get());
        put(BlockRegistration.BROWN_WAINSCOTING.get(), BlockRegistration.MINT_WALLPAPER.get());

        put(BlockRegistration.STRIPED_FLORAL_WALLPAPER.get(), BlockRegistration.STRIPED_FLORAL_WALLPAPER_BOTTOM.get());
        put(BlockRegistration.STRIPED_FLORAL_WALLPAPER_BOTTOM.get(), BlockRegistration.STRIPED_FLORAL_WALLPAPER_TOP.get());
        put(BlockRegistration.STRIPED_FLORAL_WALLPAPER_TOP.get(), BlockRegistration.STRIPED_FLORAL_WALLPAPER.get());

        put(BlockRegistration.FLORAL_BERRY_WALLPAPER.get(), BlockRegistration.FLORAL_BERRY_WALLPAPER_BOTTOM.get());
        put(BlockRegistration.FLORAL_BERRY_WALLPAPER_BOTTOM.get(), BlockRegistration.FLORAL_BERRY_WALLPAPER_TOP.get());
        put(BlockRegistration.FLORAL_BERRY_WALLPAPER_TOP.get(), BlockRegistration.FLORAL_BERRY_WALLPAPER.get());

        put(BlockRegistration.DIAMOND_WALLPAPER_APPLE.get(), BlockRegistration.DIAMOND_WALLPAPER_APPLE_BOTTOM_BROWN.get());
        put(BlockRegistration.DIAMOND_WALLPAPER_APPLE_BOTTOM_BROWN.get(), BlockRegistration.DIAMOND_WALLPAPER_APPLE_TOP_BROWN.get());
        put(BlockRegistration.DIAMOND_WALLPAPER_APPLE_TOP_BROWN.get(), BlockRegistration.DIAMOND_WALLPAPER_APPLE_BOTTOM_WHITE.get());
        put(BlockRegistration.DIAMOND_WALLPAPER_APPLE_BOTTOM_WHITE.get(), BlockRegistration.DIAMOND_WALLPAPER_APPLE_TOP_WHITE.get());
        put(BlockRegistration.DIAMOND_WALLPAPER_APPLE_TOP_WHITE.get(), BlockRegistration.DIAMOND_WALLPAPER_APPLE_BOTTOM_COLOR.get());
        put(BlockRegistration.DIAMOND_WALLPAPER_APPLE_BOTTOM_COLOR.get(), BlockRegistration.DIAMOND_WALLPAPER_APPLE_TOP_COLOR.get());
        put(BlockRegistration.DIAMOND_WALLPAPER_APPLE_TOP_COLOR.get(), BlockRegistration.DIAMOND_WALLPAPER_APPLE.get());

        put(BlockRegistration.DIAMOND_WALLPAPER_BLACKBERRY.get(), BlockRegistration.DIAMOND_WALLPAPER_BLACKBERRY_BOTTOM_BROWN.get());
        put(BlockRegistration.DIAMOND_WALLPAPER_BLACKBERRY_BOTTOM_BROWN.get(), BlockRegistration.DIAMOND_WALLPAPER_BLACKBERRY_TOP_BROWN.get());
        put(BlockRegistration.DIAMOND_WALLPAPER_BLACKBERRY_TOP_BROWN.get(), BlockRegistration.DIAMOND_WALLPAPER_BLACKBERRY_BOTTOM_WHITE.get());
        put(BlockRegistration.DIAMOND_WALLPAPER_BLACKBERRY_BOTTOM_WHITE.get(), BlockRegistration.DIAMOND_WALLPAPER_BLACKBERRY_TOP_WHITE.get());
        put(BlockRegistration.DIAMOND_WALLPAPER_BLACKBERRY_TOP_WHITE.get(), BlockRegistration.DIAMOND_WALLPAPER_BLACKBERRY_BOTTOM_COLOR.get());
        put(BlockRegistration.DIAMOND_WALLPAPER_BLACKBERRY_BOTTOM_COLOR.get(), BlockRegistration.DIAMOND_WALLPAPER_BLACKBERRY_TOP_COLOR.get());
        put(BlockRegistration.DIAMOND_WALLPAPER_BLACKBERRY_TOP_COLOR.get(), BlockRegistration.DIAMOND_WALLPAPER_BLACKBERRY.get());

        put(BlockRegistration.DIAMOND_WALLPAPER_BLUEBERRY.get(), BlockRegistration.DIAMOND_WALLPAPER_BLUEBERRY_BOTTOM_BROWN.get());
        put(BlockRegistration.DIAMOND_WALLPAPER_BLUEBERRY_BOTTOM_BROWN.get(), BlockRegistration.DIAMOND_WALLPAPER_BLUEBERRY_TOP_BROWN.get());
        put(BlockRegistration.DIAMOND_WALLPAPER_BLUEBERRY_TOP_BROWN.get(), BlockRegistration.DIAMOND_WALLPAPER_BLUEBERRY_BOTTOM_WHITE.get());
        put(BlockRegistration.DIAMOND_WALLPAPER_BLUEBERRY_BOTTOM_WHITE.get(), BlockRegistration.DIAMOND_WALLPAPER_BLUEBERRY_TOP_WHITE.get());
        put(BlockRegistration.DIAMOND_WALLPAPER_BLUEBERRY_TOP_WHITE.get(), BlockRegistration.DIAMOND_WALLPAPER_BLUEBERRY_BOTTOM_COLOR.get());
        put(BlockRegistration.DIAMOND_WALLPAPER_BLUEBERRY_BOTTOM_COLOR.get(), BlockRegistration.DIAMOND_WALLPAPER_BLUEBERRY_TOP_COLOR.get());
        put(BlockRegistration.DIAMOND_WALLPAPER_BLUEBERRY_TOP_COLOR.get(), BlockRegistration.DIAMOND_WALLPAPER_BLUEBERRY.get());

        put(BlockRegistration.DIAMOND_WALLPAPER_BONES.get(), BlockRegistration.DIAMOND_WALLPAPER_BONES_BOTTOM_BROWN.get());
        put(BlockRegistration.DIAMOND_WALLPAPER_BONES_BOTTOM_BROWN.get(), BlockRegistration.DIAMOND_WALLPAPER_BONES_TOP_BROWN.get());
        put(BlockRegistration.DIAMOND_WALLPAPER_BONES_TOP_BROWN.get(), BlockRegistration.DIAMOND_WALLPAPER_BONES_BOTTOM_WHITE.get());
        put(BlockRegistration.DIAMOND_WALLPAPER_BONES_BOTTOM_WHITE.get(), BlockRegistration.DIAMOND_WALLPAPER_BONES_TOP_WHITE.get());
        put(BlockRegistration.DIAMOND_WALLPAPER_BONES_TOP_WHITE.get(), BlockRegistration.DIAMOND_WALLPAPER_BONES.get());

        put(BlockRegistration.DIAMOND_WALLPAPER_BOUQUET.get(), BlockRegistration.DIAMOND_WALLPAPER_BOUQUET_BOTTOM_BROWN.get());
        put(BlockRegistration.DIAMOND_WALLPAPER_BOUQUET_BOTTOM_BROWN.get(), BlockRegistration.DIAMOND_WALLPAPER_BOUQUET_TOP_BROWN.get());
        put(BlockRegistration.DIAMOND_WALLPAPER_BOUQUET_TOP_BROWN.get(), BlockRegistration.DIAMOND_WALLPAPER_BOUQUET_BOTTOM_WHITE.get());
        put(BlockRegistration.DIAMOND_WALLPAPER_BOUQUET_BOTTOM_WHITE.get(), BlockRegistration.DIAMOND_WALLPAPER_BOUQUET_TOP_WHITE.get());
        put(BlockRegistration.DIAMOND_WALLPAPER_BOUQUET_TOP_WHITE.get(), BlockRegistration.DIAMOND_WALLPAPER_BOUQUET_BOTTOM_COLOR.get());
        put(BlockRegistration.DIAMOND_WALLPAPER_BOUQUET_BOTTOM_COLOR.get(), BlockRegistration.DIAMOND_WALLPAPER_BOUQUET_TOP_COLOR.get());
        put(BlockRegistration.DIAMOND_WALLPAPER_BOUQUET_TOP_COLOR.get(), BlockRegistration.DIAMOND_WALLPAPER_BOUQUET.get());

        put(BlockRegistration.DIAMOND_WALLPAPER_BROWN_MUSHROOM.get(), BlockRegistration.DIAMOND_WALLPAPER_BROWN_MUSHROOM_BOTTOM_BROWN.get());
        put(BlockRegistration.DIAMOND_WALLPAPER_BROWN_MUSHROOM_BOTTOM_BROWN.get(), BlockRegistration.DIAMOND_WALLPAPER_BROWN_MUSHROOM_TOP_BROWN.get());
        put(BlockRegistration.DIAMOND_WALLPAPER_BROWN_MUSHROOM_TOP_BROWN.get(), BlockRegistration.DIAMOND_WALLPAPER_BROWN_MUSHROOM_BOTTOM_WHITE.get());
        put(BlockRegistration.DIAMOND_WALLPAPER_BROWN_MUSHROOM_BOTTOM_WHITE.get(), BlockRegistration.DIAMOND_WALLPAPER_BROWN_MUSHROOM_TOP_WHITE.get());
        put(BlockRegistration.DIAMOND_WALLPAPER_BROWN_MUSHROOM_TOP_WHITE.get(), BlockRegistration.DIAMOND_WALLPAPER_BROWN_MUSHROOM_BOTTOM_COLOR.get());
        put(BlockRegistration.DIAMOND_WALLPAPER_BROWN_MUSHROOM_BOTTOM_COLOR.get(), BlockRegistration.DIAMOND_WALLPAPER_BROWN_MUSHROOM_TOP_COLOR.get());
        put(BlockRegistration.DIAMOND_WALLPAPER_BROWN_MUSHROOM_TOP_COLOR.get(), BlockRegistration.DIAMOND_WALLPAPER_BROWN_MUSHROOM.get());

        put(BlockRegistration.DIAMOND_WALLPAPER_GREEN_GRAPES.get(), BlockRegistration.DIAMOND_WALLPAPER_GREEN_GRAPES_BOTTOM_BROWN.get());
        put(BlockRegistration.DIAMOND_WALLPAPER_GREEN_GRAPES_BOTTOM_BROWN.get(), BlockRegistration.DIAMOND_WALLPAPER_GREEN_GRAPES_TOP_BROWN.get());
        put(BlockRegistration.DIAMOND_WALLPAPER_GREEN_GRAPES_TOP_BROWN.get(), BlockRegistration.DIAMOND_WALLPAPER_GREEN_GRAPES_BOTTOM_WHITE.get());
        put(BlockRegistration.DIAMOND_WALLPAPER_GREEN_GRAPES_BOTTOM_WHITE.get(), BlockRegistration.DIAMOND_WALLPAPER_GREEN_GRAPES_TOP_WHITE.get());
        put(BlockRegistration.DIAMOND_WALLPAPER_GREEN_GRAPES_TOP_WHITE.get(), BlockRegistration.DIAMOND_WALLPAPER_GREEN_GRAPES_BOTTOM_COLOR.get());
        put(BlockRegistration.DIAMOND_WALLPAPER_GREEN_GRAPES_BOTTOM_COLOR.get(), BlockRegistration.DIAMOND_WALLPAPER_GREEN_GRAPES_TOP_COLOR.get());
        put(BlockRegistration.DIAMOND_WALLPAPER_GREEN_GRAPES_TOP_COLOR.get(), BlockRegistration.DIAMOND_WALLPAPER_GREEN_GRAPES.get());

        put(BlockRegistration.DIAMOND_WALLPAPER_LEMON.get(), BlockRegistration.DIAMOND_WALLPAPER_LEMON_BOTTOM_BROWN.get());
        put(BlockRegistration.DIAMOND_WALLPAPER_LEMON_BOTTOM_BROWN.get(), BlockRegistration.DIAMOND_WALLPAPER_LEMON_TOP_BROWN.get());
        put(BlockRegistration.DIAMOND_WALLPAPER_LEMON_TOP_BROWN.get(), BlockRegistration.DIAMOND_WALLPAPER_LEMON_BOTTOM_WHITE.get());
        put(BlockRegistration.DIAMOND_WALLPAPER_LEMON_BOTTOM_WHITE.get(), BlockRegistration.DIAMOND_WALLPAPER_LEMON_TOP_WHITE.get());
        put(BlockRegistration.DIAMOND_WALLPAPER_LEMON_TOP_WHITE.get(), BlockRegistration.DIAMOND_WALLPAPER_LEMON_BOTTOM_COLOR.get());
        put(BlockRegistration.DIAMOND_WALLPAPER_LEMON_BOTTOM_COLOR.get(), BlockRegistration.DIAMOND_WALLPAPER_LEMON_TOP_COLOR.get());
        put(BlockRegistration.DIAMOND_WALLPAPER_LEMON_TOP_COLOR.get(), BlockRegistration.DIAMOND_WALLPAPER_LEMON.get());

        put(BlockRegistration.DIAMOND_WALLPAPER_ORANGE.get(), BlockRegistration.DIAMOND_WALLPAPER_ORANGE_BOTTOM_BROWN.get());
        put(BlockRegistration.DIAMOND_WALLPAPER_ORANGE_BOTTOM_BROWN.get(), BlockRegistration.DIAMOND_WALLPAPER_ORANGE_TOP_BROWN.get());
        put(BlockRegistration.DIAMOND_WALLPAPER_ORANGE_TOP_BROWN.get(), BlockRegistration.DIAMOND_WALLPAPER_ORANGE_BOTTOM_WHITE.get());
        put(BlockRegistration.DIAMOND_WALLPAPER_ORANGE_BOTTOM_WHITE.get(), BlockRegistration.DIAMOND_WALLPAPER_ORANGE_TOP_WHITE.get());
        put(BlockRegistration.DIAMOND_WALLPAPER_ORANGE_TOP_WHITE.get(), BlockRegistration.DIAMOND_WALLPAPER_ORANGE_BOTTOM_COLOR.get());
        put(BlockRegistration.DIAMOND_WALLPAPER_ORANGE_BOTTOM_COLOR.get(), BlockRegistration.DIAMOND_WALLPAPER_ORANGE_TOP_COLOR.get());
        put(BlockRegistration.DIAMOND_WALLPAPER_ORANGE_TOP_COLOR.get(), BlockRegistration.DIAMOND_WALLPAPER_ORANGE.get());

        put(BlockRegistration.DIAMOND_WALLPAPER_PEAR.get(), BlockRegistration.DIAMOND_WALLPAPER_PEAR_BOTTOM_BROWN.get());
        put(BlockRegistration.DIAMOND_WALLPAPER_PEAR_BOTTOM_BROWN.get(), BlockRegistration.DIAMOND_WALLPAPER_PEAR_TOP_BROWN.get());
        put(BlockRegistration.DIAMOND_WALLPAPER_PEAR_TOP_BROWN.get(), BlockRegistration.DIAMOND_WALLPAPER_PEAR_BOTTOM_WHITE.get());
        put(BlockRegistration.DIAMOND_WALLPAPER_PEAR_BOTTOM_WHITE.get(), BlockRegistration.DIAMOND_WALLPAPER_PEAR_TOP_WHITE.get());
        put(BlockRegistration.DIAMOND_WALLPAPER_PEAR_TOP_WHITE.get(), BlockRegistration.DIAMOND_WALLPAPER_PEAR_BOTTOM_COLOR.get());
        put(BlockRegistration.DIAMOND_WALLPAPER_PEAR_BOTTOM_COLOR.get(), BlockRegistration.DIAMOND_WALLPAPER_PEAR_TOP_COLOR.get());
        put(BlockRegistration.DIAMOND_WALLPAPER_PEAR_TOP_COLOR.get(), BlockRegistration.DIAMOND_WALLPAPER_PEAR.get());

        put(BlockRegistration.DIAMOND_WALLPAPER_PLUM.get(), BlockRegistration.DIAMOND_WALLPAPER_PLUM_BOTTOM_BROWN.get());
        put(BlockRegistration.DIAMOND_WALLPAPER_PLUM_BOTTOM_BROWN.get(), BlockRegistration.DIAMOND_WALLPAPER_PLUM_TOP_BROWN.get());
        put(BlockRegistration.DIAMOND_WALLPAPER_PLUM_TOP_BROWN.get(), BlockRegistration.DIAMOND_WALLPAPER_PLUM_BOTTOM_WHITE.get());
        put(BlockRegistration.DIAMOND_WALLPAPER_PLUM_BOTTOM_WHITE.get(), BlockRegistration.DIAMOND_WALLPAPER_PLUM_TOP_WHITE.get());
        put(BlockRegistration.DIAMOND_WALLPAPER_PLUM_TOP_WHITE.get(), BlockRegistration.DIAMOND_WALLPAPER_PLUM_BOTTOM_COLOR.get());
        put(BlockRegistration.DIAMOND_WALLPAPER_PLUM_BOTTOM_COLOR.get(), BlockRegistration.DIAMOND_WALLPAPER_PLUM_TOP_COLOR.get());
        put(BlockRegistration.DIAMOND_WALLPAPER_PLUM_TOP_COLOR.get(), BlockRegistration.DIAMOND_WALLPAPER_PLUM.get());

        put(BlockRegistration.DIAMOND_WALLPAPER_PURPLE_GRAPES.get(), BlockRegistration.DIAMOND_WALLPAPER_PURPLE_GRAPES_BOTTOM_BROWN.get());
        put(BlockRegistration.DIAMOND_WALLPAPER_PURPLE_GRAPES_BOTTOM_BROWN.get(), BlockRegistration.DIAMOND_WALLPAPER_PURPLE_GRAPES_TOP_BROWN.get());
        put(BlockRegistration.DIAMOND_WALLPAPER_PURPLE_GRAPES_TOP_BROWN.get(), BlockRegistration.DIAMOND_WALLPAPER_PURPLE_GRAPES_BOTTOM_WHITE.get());
        put(BlockRegistration.DIAMOND_WALLPAPER_PURPLE_GRAPES_BOTTOM_WHITE.get(), BlockRegistration.DIAMOND_WALLPAPER_PURPLE_GRAPES_TOP_WHITE.get());
        put(BlockRegistration.DIAMOND_WALLPAPER_PURPLE_GRAPES_TOP_WHITE.get(), BlockRegistration.DIAMOND_WALLPAPER_PURPLE_GRAPES_BOTTOM_COLOR.get());
        put(BlockRegistration.DIAMOND_WALLPAPER_PURPLE_GRAPES_BOTTOM_COLOR.get(), BlockRegistration.DIAMOND_WALLPAPER_PURPLE_GRAPES_TOP_COLOR.get());
        put(BlockRegistration.DIAMOND_WALLPAPER_PURPLE_GRAPES_TOP_COLOR.get(), BlockRegistration.DIAMOND_WALLPAPER_PURPLE_GRAPES.get());

        put(BlockRegistration.DIAMOND_WALLPAPER_RED_MUSHROOM.get(), BlockRegistration.DIAMOND_WALLPAPER_RED_MUSHROOM_BOTTOM_BROWN.get());
        put(BlockRegistration.DIAMOND_WALLPAPER_RED_MUSHROOM_BOTTOM_BROWN.get(), BlockRegistration.DIAMOND_WALLPAPER_RED_MUSHROOM_TOP_BROWN.get());
        put(BlockRegistration.DIAMOND_WALLPAPER_RED_MUSHROOM_TOP_BROWN.get(), BlockRegistration.DIAMOND_WALLPAPER_RED_MUSHROOM_BOTTOM_WHITE.get());
        put(BlockRegistration.DIAMOND_WALLPAPER_RED_MUSHROOM_BOTTOM_WHITE.get(), BlockRegistration.DIAMOND_WALLPAPER_RED_MUSHROOM_TOP_WHITE.get());
        put(BlockRegistration.DIAMOND_WALLPAPER_RED_MUSHROOM_TOP_WHITE.get(), BlockRegistration.DIAMOND_WALLPAPER_RED_MUSHROOM_BOTTOM_COLOR.get());
        put(BlockRegistration.DIAMOND_WALLPAPER_RED_MUSHROOM_BOTTOM_COLOR.get(), BlockRegistration.DIAMOND_WALLPAPER_RED_MUSHROOM_TOP_COLOR.get());
        put(BlockRegistration.DIAMOND_WALLPAPER_RED_MUSHROOM_TOP_COLOR.get(), BlockRegistration.DIAMOND_WALLPAPER_RED_MUSHROOM.get());

        put(BlockRegistration.DIAMOND_WALLPAPER_STRAWBERRY.get(), BlockRegistration.DIAMOND_WALLPAPER_STRAWBERRY_BOTTOM_BROWN.get());
        put(BlockRegistration.DIAMOND_WALLPAPER_STRAWBERRY_BOTTOM_BROWN.get(), BlockRegistration.DIAMOND_WALLPAPER_STRAWBERRY_TOP_BROWN.get());
        put(BlockRegistration.DIAMOND_WALLPAPER_STRAWBERRY_TOP_BROWN.get(), BlockRegistration.DIAMOND_WALLPAPER_STRAWBERRY_BOTTOM_WHITE.get());
        put(BlockRegistration.DIAMOND_WALLPAPER_STRAWBERRY_BOTTOM_WHITE.get(), BlockRegistration.DIAMOND_WALLPAPER_STRAWBERRY_TOP_WHITE.get());
        put(BlockRegistration.DIAMOND_WALLPAPER_STRAWBERRY_TOP_WHITE.get(), BlockRegistration.DIAMOND_WALLPAPER_STRAWBERRY_BOTTOM_COLOR.get());
        put(BlockRegistration.DIAMOND_WALLPAPER_STRAWBERRY_BOTTOM_COLOR.get(), BlockRegistration.DIAMOND_WALLPAPER_STRAWBERRY_TOP_COLOR.get());
        put(BlockRegistration.DIAMOND_WALLPAPER_STRAWBERRY_TOP_COLOR.get(), BlockRegistration.DIAMOND_WALLPAPER_STRAWBERRY.get());

        put(BlockRegistration.DIAMOND_WALLPAPER_ANCHOR.get(), BlockRegistration.DIAMOND_WALLPAPER_ANCHOR_BOTTOM_BROWN.get());
        put(BlockRegistration.DIAMOND_WALLPAPER_ANCHOR_BOTTOM_BROWN.get(), BlockRegistration.DIAMOND_WALLPAPER_ANCHOR_TOP_BROWN.get());
        put(BlockRegistration.DIAMOND_WALLPAPER_ANCHOR_TOP_BROWN.get(), BlockRegistration.DIAMOND_WALLPAPER_ANCHOR_BOTTOM_WHITE.get());
        put(BlockRegistration.DIAMOND_WALLPAPER_ANCHOR_BOTTOM_WHITE.get(), BlockRegistration.DIAMOND_WALLPAPER_ANCHOR_TOP_WHITE.get());
        put(BlockRegistration.DIAMOND_WALLPAPER_ANCHOR_TOP_WHITE.get(), BlockRegistration.DIAMOND_WALLPAPER_ANCHOR.get());

        put(BlockRegistration.GINGERBREAD_BRICKS.get(), BlockRegistration.GINGERBREAD_BRICKS_TOP.get());
        put(BlockRegistration.GINGERBREAD_BRICKS_TOP.get(), BlockRegistration.GINGERBREAD_BRICKS_SIDE.get());
        put(BlockRegistration.GINGERBREAD_BRICKS_SIDE.get(), BlockRegistration.GINGERBREAD_BRICKS_TOP_CORNER.get());
        put(BlockRegistration.GINGERBREAD_BRICKS_TOP_CORNER.get(), BlockRegistration.GINGERBREAD_BRICKS.get());

        put(BlockRegistration.MARBLE_TILE.get(), BlockRegistration.MARBLE_TILE_CHISELED.get());
        put(BlockRegistration.MARBLE_TILE_CHISELED.get(), BlockRegistration.MARBLE_TILE_BORDER.get());
        put(BlockRegistration.MARBLE_TILE_BORDER.get(), BlockRegistration.MARBLE_TILE_BORDER_CIRCLE.get());
        put(BlockRegistration.MARBLE_TILE_BORDER_CIRCLE.get(), BlockRegistration.MARBLE_TILE_BORDER_DETAIL.get());
        put(BlockRegistration.MARBLE_TILE_BORDER_DETAIL.get(), BlockRegistration.MARBLE_TILE_CORNER.get());
        put(BlockRegistration.MARBLE_TILE_CORNER.get(), BlockRegistration.MARBLE_TILE_CORNER_CIRCLE.get());
        put(BlockRegistration.MARBLE_TILE_CORNER_CIRCLE.get(), BlockRegistration.MARBLE_TILE.get());

        put(BlockRegistration.VERDANT_TILE.get(), BlockRegistration.VERDANT_TILE_EDGE.get());
        put(BlockRegistration.VERDANT_TILE_EDGE.get(), BlockRegistration.VERDANT_TILE_CORNER.get());
        put(BlockRegistration.VERDANT_TILE_CORNER.get(), BlockRegistration.VERDANT_TILE.get());

        put(BlockRegistration.X_TILE_TERRACOTTA.get(), BlockRegistration.X_TILE_INVERSE_TERRACOTTA.get());
        put(BlockRegistration.X_TILE_INVERSE_TERRACOTTA.get(), BlockRegistration.X_TILE_TERRACOTTA.get());

        put(BlockRegistration.X_TILE_BLUE.get(), BlockRegistration.X_TILE_INVERSE_BLUE.get());
        put(BlockRegistration.X_TILE_INVERSE_BLUE.get(), BlockRegistration.X_TILE_BLUE.get());

        put(BlockRegistration.X_TILE_GRAY.get(), BlockRegistration.X_TILE_INVERSE_GRAY.get());
        put(BlockRegistration.X_TILE_INVERSE_GRAY.get(), BlockRegistration.X_TILE_GRAY.get());

        put(BlockRegistration.VARYING_BRICKS.get(), BlockRegistration.VARYING_BRICKS_BORDER.get());
        put(BlockRegistration.VARYING_BRICKS_BORDER.get(), BlockRegistration.VARYING_BRICKS.get());

        put(BlockRegistration.ALABASTER_WINDOW_DIVIDED.get(), BlockRegistration.GREENHOUSE_WINDOW.get());
        put(BlockRegistration.GREENHOUSE_WINDOW.get(), BlockRegistration.GREENHOUSE_WINDOW_ARCH_LEFT.get());
        put(BlockRegistration.GREENHOUSE_WINDOW_ARCH_LEFT.get(), BlockRegistration.GREENHOUSE_WINDOW_ARCH_RIGHT.get());
        put(BlockRegistration.GREENHOUSE_WINDOW_ARCH_RIGHT.get(), BlockRegistration.GREENHOUSE_WINDOW_POINT.get());
        put(BlockRegistration.GREENHOUSE_WINDOW_POINT.get(), BlockRegistration.GREENHOUSE_WINDOW_RADIAL_LEFT.get());
        put(BlockRegistration.GREENHOUSE_WINDOW_RADIAL_LEFT.get(), BlockRegistration.GREENHOUSE_WINDOW_RADIAL_RIGHT.get());
        put(BlockRegistration.GREENHOUSE_WINDOW_RADIAL_RIGHT.get(), BlockRegistration.GREENHOUSE_WINDOW_ROUNDED.get());
        put(BlockRegistration.GREENHOUSE_WINDOW_ROUNDED.get(), BlockRegistration.GREENHOUSE_WINDOW_CIRCLE.get());
        put(BlockRegistration.GREENHOUSE_WINDOW_CIRCLE.get(), BlockRegistration.ALABASTER_WINDOW_DIVIDED.get());

        put(BlockRegistration.CHALCEDONY_BRACKET_SCROLL_SHELF.get(), BlockRegistration.CHALCEDONY_BRACKET_VICTORIAN.get());
        put(BlockRegistration.CHALCEDONY_BRACKET_VICTORIAN.get(), BlockRegistration.CHALCEDONY_BRACKET_SCROLL.get());
        put(BlockRegistration.CHALCEDONY_BRACKET_SCROLL.get(), BlockRegistration.CHALCEDONY_BRACKET_BOW_SCROLL.get());
        put(BlockRegistration.CHALCEDONY_BRACKET_BOW_SCROLL.get(), BlockRegistration.CHALCEDONY_BRACKET_BOW.get());
        put(BlockRegistration.CHALCEDONY_BRACKET_BOW.get(), BlockRegistration.CHALCEDONY_BRACKET_STAR.get());
        put(BlockRegistration.CHALCEDONY_BRACKET_STAR.get(), BlockRegistration.CHALCEDONY_BRACKET_STAR_SCROLL.get());
        put(BlockRegistration.CHALCEDONY_BRACKET_STAR_SCROLL.get(), BlockRegistration.CHALCEDONY_BRACKET_SCROLL_SHELF.get());

        put(BlockRegistration.DEEP_CHALCEDONY_BRACKET_SCROLL_SHELF.get(), BlockRegistration.DEEP_CHALCEDONY_BRACKET_VICTORIAN.get());
        put(BlockRegistration.DEEP_CHALCEDONY_BRACKET_VICTORIAN.get(), BlockRegistration.DEEP_CHALCEDONY_BRACKET_SCROLL.get());
        put(BlockRegistration.DEEP_CHALCEDONY_BRACKET_SCROLL.get(), BlockRegistration.DEEP_CHALCEDONY_BRACKET_BOW_SCROLL.get());
        put(BlockRegistration.DEEP_CHALCEDONY_BRACKET_BOW_SCROLL.get(), BlockRegistration.DEEP_CHALCEDONY_BRACKET_BOW.get());
        put(BlockRegistration.DEEP_CHALCEDONY_BRACKET_BOW.get(), BlockRegistration.DEEP_CHALCEDONY_BRACKET_STAR.get());
        put(BlockRegistration.DEEP_CHALCEDONY_BRACKET_STAR.get(), BlockRegistration.DEEP_CHALCEDONY_BRACKET_STAR_SCROLL.get());
        put(BlockRegistration.DEEP_CHALCEDONY_BRACKET_STAR_SCROLL.get(), BlockRegistration.DEEP_CHALCEDONY_BRACKET_SCROLL_SHELF.get());
        
        put(BlockRegistration.MARBLE_BRACKET_SCROLL_SHELF.get(), BlockRegistration.MARBLE_BRACKET_VICTORIAN.get());
        put(BlockRegistration.MARBLE_BRACKET_VICTORIAN.get(), BlockRegistration.MARBLE_BRACKET_SCROLL.get());
        put(BlockRegistration.MARBLE_BRACKET_SCROLL.get(), BlockRegistration.MARBLE_BRACKET_BOW_SCROLL.get());
        put(BlockRegistration.MARBLE_BRACKET_BOW_SCROLL.get(), BlockRegistration.MARBLE_BRACKET_BOW.get());
        put(BlockRegistration.MARBLE_BRACKET_BOW.get(), BlockRegistration.MARBLE_BRACKET_STAR.get());
        put(BlockRegistration.MARBLE_BRACKET_STAR.get(), BlockRegistration.MARBLE_BRACKET_STAR_SCROLL.get());
        put(BlockRegistration.MARBLE_BRACKET_STAR_SCROLL.get(), BlockRegistration.MARBLE_BRACKET_SCROLL_SHELF.get());

        put(BlockRegistration.WOODEN_BRACKET_SCROLL_SHELF.get(), BlockRegistration.WOODEN_BRACKET_VICTORIAN.get());
        put(BlockRegistration.WOODEN_BRACKET_VICTORIAN.get(), BlockRegistration.WOODEN_BRACKET_SCROLL.get());
        put(BlockRegistration.WOODEN_BRACKET_SCROLL.get(), BlockRegistration.WOODEN_BRACKET_BOW_SCROLL.get());
        put(BlockRegistration.WOODEN_BRACKET_BOW_SCROLL.get(), BlockRegistration.WOODEN_BRACKET_BOW.get());
        put(BlockRegistration.WOODEN_BRACKET_BOW.get(), BlockRegistration.WOODEN_BRACKET_STAR.get());
        put(BlockRegistration.WOODEN_BRACKET_STAR.get(), BlockRegistration.WOODEN_BRACKET_STAR_SCROLL.get());
        put(BlockRegistration.WOODEN_BRACKET_STAR_SCROLL.get(), BlockRegistration.WOODEN_BRACKET_SCROLL_SHELF.get());
        
        //3.1 CONTENT 
        put(BlockRegistration.LETTER_BLOCK_A.get(), BlockRegistration.LETTER_BLOCK_B.get());
        put(BlockRegistration.LETTER_BLOCK_B.get(), BlockRegistration.LETTER_BLOCK_C.get());
        put(BlockRegistration.LETTER_BLOCK_C.get(), BlockRegistration.LETTER_BLOCK_D.get());
        put(BlockRegistration.LETTER_BLOCK_D.get(), BlockRegistration.LETTER_BLOCK_E.get());
        put(BlockRegistration.LETTER_BLOCK_E.get(), BlockRegistration.LETTER_BLOCK_F.get());
        put(BlockRegistration.LETTER_BLOCK_F.get(), BlockRegistration.LETTER_BLOCK_G.get());
        put(BlockRegistration.LETTER_BLOCK_G.get(), BlockRegistration.LETTER_BLOCK_H.get());
        put(BlockRegistration.LETTER_BLOCK_H.get(), BlockRegistration.LETTER_BLOCK_I.get());
        put(BlockRegistration.LETTER_BLOCK_I.get(), BlockRegistration.LETTER_BLOCK_J.get());
        put(BlockRegistration.LETTER_BLOCK_J.get(), BlockRegistration.LETTER_BLOCK_K.get());
        put(BlockRegistration.LETTER_BLOCK_K.get(), BlockRegistration.LETTER_BLOCK_L.get());
        put(BlockRegistration.LETTER_BLOCK_L.get(), BlockRegistration.LETTER_BLOCK_M.get());
        put(BlockRegistration.LETTER_BLOCK_M.get(), BlockRegistration.LETTER_BLOCK_N.get());
        put(BlockRegistration.LETTER_BLOCK_N.get(), BlockRegistration.LETTER_BLOCK_O.get());
        put(BlockRegistration.LETTER_BLOCK_O.get(), BlockRegistration.LETTER_BLOCK_P.get());
        put(BlockRegistration.LETTER_BLOCK_P.get(), BlockRegistration.LETTER_BLOCK_Q.get());
        put(BlockRegistration.LETTER_BLOCK_Q.get(), BlockRegistration.LETTER_BLOCK_R.get());
        put(BlockRegistration.LETTER_BLOCK_R.get(), BlockRegistration.LETTER_BLOCK_S.get());
        put(BlockRegistration.LETTER_BLOCK_S.get(), BlockRegistration.LETTER_BLOCK_T.get());
        put(BlockRegistration.LETTER_BLOCK_T.get(), BlockRegistration.LETTER_BLOCK_U.get());
        put(BlockRegistration.LETTER_BLOCK_U.get(), BlockRegistration.LETTER_BLOCK_V.get());
        put(BlockRegistration.LETTER_BLOCK_V.get(), BlockRegistration.LETTER_BLOCK_W.get());
        put(BlockRegistration.LETTER_BLOCK_W.get(), BlockRegistration.LETTER_BLOCK_X.get());
        put(BlockRegistration.LETTER_BLOCK_X.get(), BlockRegistration.LETTER_BLOCK_Y.get());
        put(BlockRegistration.LETTER_BLOCK_Y.get(), BlockRegistration.LETTER_BLOCK_Z.get());
        put(BlockRegistration.LETTER_BLOCK_Z.get(), BlockRegistration.LETTER_BLOCK_A.get());

        put(BlockRegistration.ROSE_CHALCEDONY_BORDER.get(), BlockRegistration.ROSE_CHALCEDONY_ACANTHUS.get());
        put(BlockRegistration.ROSE_CHALCEDONY_ACANTHUS.get(), BlockRegistration.ROSE_CHALCEDONY_HELIX.get());
        put(BlockRegistration.ROSE_CHALCEDONY_HELIX.get(), BlockRegistration.ROSE_CHALCEDONY_MEANDER.get());
        put(BlockRegistration.ROSE_CHALCEDONY_MEANDER.get(), BlockRegistration.ROSE_CHALCEDONY_TEXTILES.get());
        put(BlockRegistration.ROSE_CHALCEDONY_TEXTILES.get(), BlockRegistration.ROSE_CHALCEDONY_BORDER.get());

        put(BlockRegistration.ROSE_CHALCEDONY_BRACKET_SCROLL_SHELF.get(), BlockRegistration.ROSE_CHALCEDONY_BRACKET_VICTORIAN.get());
        put(BlockRegistration.ROSE_CHALCEDONY_BRACKET_VICTORIAN.get(), BlockRegistration.ROSE_CHALCEDONY_BRACKET_SCROLL.get());
        put(BlockRegistration.ROSE_CHALCEDONY_BRACKET_SCROLL.get(), BlockRegistration.ROSE_CHALCEDONY_BRACKET_BOW_SCROLL.get());
        put(BlockRegistration.ROSE_CHALCEDONY_BRACKET_BOW_SCROLL.get(), BlockRegistration.ROSE_CHALCEDONY_BRACKET_BOW.get());
        put(BlockRegistration.ROSE_CHALCEDONY_BRACKET_BOW.get(), BlockRegistration.ROSE_CHALCEDONY_BRACKET_STAR.get());
        put(BlockRegistration.ROSE_CHALCEDONY_BRACKET_STAR.get(), BlockRegistration.ROSE_CHALCEDONY_BRACKET_STAR_SCROLL.get());
        put(BlockRegistration.ROSE_CHALCEDONY_BRACKET_STAR_SCROLL.get(), BlockRegistration.ROSE_CHALCEDONY_BRACKET_SCROLL_SHELF.get());
        
        put(BlockRegistration.ROSE_STARRY_CHALCEDONY_PILLAR.get(), BlockRegistration.ROSE_STARRY_CHALCEDONY_PILLAR_BASE.get());
        put(BlockRegistration.ROSE_STARRY_CHALCEDONY_PILLAR_BASE.get(), BlockRegistration.ROSE_STARRY_CHALCEDONY_PILLAR_DORIC.get());
        put(BlockRegistration.ROSE_STARRY_CHALCEDONY_PILLAR_DORIC.get(), BlockRegistration.ROSE_STARRY_CHALCEDONY_PILLAR_IONIC.get());
        put(BlockRegistration.ROSE_STARRY_CHALCEDONY_PILLAR_IONIC.get(), BlockRegistration.ROSE_STARRY_CHALCEDONY_PILLAR.get());

        put(BlockRegistration.CHALCEDONY_DIAMOND_TILES.get(), BlockRegistration.CHALCEDONY_DIAMOND_TILES_BOTTOM.get());
        put(BlockRegistration.CHALCEDONY_DIAMOND_TILES_BOTTOM.get(), BlockRegistration.CHALCEDONY_DIAMOND_TILES_TOP.get());
        put(BlockRegistration.CHALCEDONY_DIAMOND_TILES_TOP.get(), BlockRegistration.CHALCEDONY_DIAMOND_TILES.get());
        put(BlockRegistration.CHALCEDONY_MULTICOLOR_DIAMOND_TILES.get(), BlockRegistration.CHALCEDONY_MULTICOLOR_DIAMOND_TILES_BOTTOM.get());
        put(BlockRegistration.CHALCEDONY_MULTICOLOR_DIAMOND_TILES_BOTTOM.get(), BlockRegistration.CHALCEDONY_MULTICOLOR_DIAMOND_TILES_TOP.get());
        put(BlockRegistration.CHALCEDONY_MULTICOLOR_DIAMOND_TILES_TOP.get(), BlockRegistration.CHALCEDONY_MULTICOLOR_DIAMOND_TILES.get());
        
        put(BlockRegistration.DEEP_CHALCEDONY_DIAMOND_TILES.get(), BlockRegistration.DEEP_CHALCEDONY_DIAMOND_TILES_BOTTOM.get());
        put(BlockRegistration.DEEP_CHALCEDONY_DIAMOND_TILES_BOTTOM.get(), BlockRegistration.DEEP_CHALCEDONY_DIAMOND_TILES_TOP.get());
        put(BlockRegistration.DEEP_CHALCEDONY_DIAMOND_TILES_TOP.get(), BlockRegistration.DEEP_CHALCEDONY_DIAMOND_TILES.get());
        put(BlockRegistration.DEEP_CHALCEDONY_MULTICOLOR_DIAMOND_TILES.get(), BlockRegistration.DEEP_CHALCEDONY_MULTICOLOR_DIAMOND_TILES_BOTTOM.get());
        put(BlockRegistration.DEEP_CHALCEDONY_MULTICOLOR_DIAMOND_TILES_BOTTOM.get(), BlockRegistration.DEEP_CHALCEDONY_MULTICOLOR_DIAMOND_TILES_TOP.get());
        put(BlockRegistration.DEEP_CHALCEDONY_MULTICOLOR_DIAMOND_TILES_TOP.get(), BlockRegistration.DEEP_CHALCEDONY_MULTICOLOR_DIAMOND_TILES.get());
        
//        put(BlockRegistration.ROSE_CHALCEDONY_DIAMOND_TILES.get(), BlockRegistration.ROSE_CHALCEDONY_DIAMOND_TILES_BOTTOM.get());
//        put(BlockRegistration.ROSE_CHALCEDONY_DIAMOND_TILES_BOTTOM.get(), BlockRegistration.ROSE_CHALCEDONY_DIAMOND_TILES_TOP.get());
//        put(BlockRegistration.ROSE_CHALCEDONY_DIAMOND_TILES_TOP.get(), BlockRegistration.ROSE_CHALCEDONY_DIAMOND_TILES.get());
        put(BlockRegistration.ROSE_CHALCEDONY_MULTICOLOR_DIAMOND_TILES.get(), BlockRegistration.ROSE_CHALCEDONY_MULTICOLOR_DIAMOND_TILES_BOTTOM.get());
        put(BlockRegistration.ROSE_CHALCEDONY_MULTICOLOR_DIAMOND_TILES_BOTTOM.get(), BlockRegistration.ROSE_CHALCEDONY_MULTICOLOR_DIAMOND_TILES_TOP.get());
        put(BlockRegistration.ROSE_CHALCEDONY_MULTICOLOR_DIAMOND_TILES_TOP.get(), BlockRegistration.ROSE_CHALCEDONY_MULTICOLOR_DIAMOND_TILES.get());
        
        put(BlockRegistration.MARBLE_DIAMOND_TILES.get(), BlockRegistration.MARBLE_DIAMOND_TILES_BOTTOM.get());
        put(BlockRegistration.MARBLE_DIAMOND_TILES_BOTTOM.get(), BlockRegistration.MARBLE_DIAMOND_TILES_TOP.get());
        put(BlockRegistration.MARBLE_DIAMOND_TILES_TOP.get(), BlockRegistration.MARBLE_DIAMOND_TILES.get());

    }};

}
