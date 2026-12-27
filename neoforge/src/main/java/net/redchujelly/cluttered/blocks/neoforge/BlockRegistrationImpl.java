package net.redchujelly.cluttered.blocks.neoforge;

import dev.architectury.registry.registries.RegistrySupplier;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.redchujelly.cluttered.blocks.BlockRegistration;
import net.redchujelly.cluttered.blocks.neoforge_blocks.NeoorgeDarkwoodBedBlock;
import net.redchujelly.cluttered.blocks.neoforge_blocks.NeoforgeMushroomBedBlock;
import net.redchujelly.cluttered.blocks.neoforge_blocks.NeoforgePastelBedBlock;

public class BlockRegistrationImpl extends BlockRegistration {

    //one of those things where im sure there is a better way but im not sure how!
    public static <T extends Block> RegistrySupplier<T> registerBed(String name, String bed, BlockBehaviour.Properties properties) {
        if (bed.equals("mushroom")){
            return (RegistrySupplier<T>) registerBlock(name, () -> new NeoforgeMushroomBedBlock(properties));
        }
        if (bed.equals("darkwood")){
            return (RegistrySupplier<T>) registerBlock(name, () -> new NeoorgeDarkwoodBedBlock(properties));
        }
        else{
            return (RegistrySupplier<T>) registerBlock(name, () -> new NeoforgePastelBedBlock(properties));
        }
    }
}
