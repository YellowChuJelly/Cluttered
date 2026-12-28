package net.redchujelly.neoforge;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModLoadingContext;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.redchujelly.cluttered.Cluttered;
import net.redchujelly.cluttered.blocks.entity.neoforge.BlockEntityRegistrationImpl;
import net.redchujelly.cluttered.datagen.loot.ClutteredLootModifiers;
import net.redchujelly.cluttered.util.neoforge.NeoforgeClutteredFlammableBlocks;

@net.neoforged.fml.common.Mod(Cluttered.MOD_ID)
public final class ClutteredNeoForge {
    public ClutteredNeoForge() {
        IEventBus modEventBus = ModLoadingContext.get().getActiveContainer().getEventBus();


        //        EventBus.registerModEventBus(Cluttered.MOD_ID, modEventBus);
        Cluttered.init();

        BlockEntityRegistrationImpl.registerJukeboxValidBlocks(modEventBus);
        ClutteredLootModifiers.register(modEventBus);
        modEventBus.addListener(this::commonSetup);
    }

    private void commonSetup(final FMLCommonSetupEvent event){
        event.enqueueWork(() -> {
            Cluttered.afterInit();
            NeoforgeClutteredFlammableBlocks.addFlammables();
        });
    }
}
