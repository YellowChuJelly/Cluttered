package net.redchujelly.cluttered.datagen;



import net.minecraft.core.HolderLookup;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.redchujelly.cluttered.Cluttered;

import java.util.concurrent.CompletableFuture;


@EventBusSubscriber(modid = Cluttered.MOD_ID)
public class DataGenerators {

    @SubscribeEvent
    public static void gatherData(GatherDataEvent event){
        DataGenerator generator = event.getGenerator();
        PackOutput packOutput = generator.getPackOutput();
        ExistingFileHelper existingFileHelper = event.getExistingFileHelper();
        CompletableFuture<HolderLookup.Provider> lookupProvider = event.getLookupProvider();


        ClutteredBlockTags blockTags = new ClutteredBlockTags(packOutput, lookupProvider, event.getExistingFileHelper());
        generator.addProvider(event.includeServer(), blockTags);
        generator.addProvider(event.includeServer(), new ClutteredItemTags(packOutput, lookupProvider, blockTags, event.getExistingFileHelper()));


        generator.addProvider(event.includeClient(), new ClutteredBlockstates(packOutput, existingFileHelper));
        generator.addProvider(event.includeClient(), new ClutteredItemModels(packOutput, existingFileHelper));

        generator.addProvider(event.includeServer(), ClutteredLootTableProvider.create(packOutput, lookupProvider));
        generator.addProvider(event.includeServer(), new ClutteredRecipes(packOutput, lookupProvider));

        generator.addProvider(event.includeServer(), new ClutteredWorldgen(packOutput, lookupProvider));
    }

}
