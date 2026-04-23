package dev.superspeeder.neutech.common.logistics.component.modular.channel;

import dev.superspeeder.neutech.ModItemTags;
import dev.superspeeder.neutech.NeuTech;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModularComponentChannels {
    public static final DeferredRegister<ModularComponentChannel> MODULAR_COMPONENT_CHANNELS = DeferredRegister.create(NeuTech.MODULAR_COMPONENT_CHANNELS, NeuTech.MODID);

    public static final DeferredHolder<ModularComponentChannel, ModularComponentChannel> ROLLER = MODULAR_COMPONENT_CHANNELS.register(
            "roller",
            identifier -> new SimpleModularComponentChannel(identifier, ModItemTags.ROLLERS)
    );

    public static void register(IEventBus modEventBus) {
        MODULAR_COMPONENT_CHANNELS.register(modEventBus);
    }
}
