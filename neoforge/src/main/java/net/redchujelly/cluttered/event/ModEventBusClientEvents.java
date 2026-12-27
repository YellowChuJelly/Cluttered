package net.redchujelly.cluttered.event;

import net.minecraft.client.renderer.blockentity.HangingSignRenderer;
import net.minecraft.client.renderer.blockentity.SignRenderer;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.redchujelly.cluttered.Cluttered;
import net.redchujelly.cluttered.blocks.entity.BlockEntityRegistration;
import net.redchujelly.cluttered.client.ChairEntityRenderer;
import net.redchujelly.cluttered.client.ClutteredClient;
import net.redchujelly.cluttered.entity.EntityTypeRegistration;

@EventBusSubscriber(modid = Cluttered.MOD_ID,value = Dist.CLIENT)
public class ModEventBusClientEvents {

    @SubscribeEvent
    public static void clientStart(EntityRenderersEvent.RegisterRenderers event){
        event.registerBlockEntityRenderer(BlockEntityRegistration.CLUTTERED_SIGN_BE.get(), SignRenderer::new);
        event.registerBlockEntityRenderer(BlockEntityRegistration.CLUTTERED_HANGING_SIGN_BE.get(), HangingSignRenderer::new);
        event.registerEntityRenderer(EntityTypeRegistration.CHAIR_ENTITY.get(), ChairEntityRenderer::new);

        ClutteredClient.init();
    }
}
