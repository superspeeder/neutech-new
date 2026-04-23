package dev.superspeeder.neutech.client.render.blockentity;

import dev.superspeeder.neutech.common.blockentities.ModBlockEntities;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;

public class ModBlockEntityRenderers {
    public static void register(IEventBus eventBus) {
        eventBus.addListener(ModBlockEntityRenderers::registerRenderers);
    }

    private static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerBlockEntityRenderer(ModBlockEntities.STAND.get(), StandBlockEntityRenderer::new);
    }
}
