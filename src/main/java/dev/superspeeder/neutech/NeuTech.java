package dev.superspeeder.neutech;

import dev.superspeeder.neutech.common.blockentities.ModBlockEntities;
import dev.superspeeder.neutech.common.blocks.ModBlocks;
import dev.superspeeder.neutech.common.items.ModItems;
import dev.superspeeder.neutech.common.logistics.component.modular.channel.ModularComponentChannel;
import dev.superspeeder.neutech.common.logistics.component.modular.channel.ModularComponentChannels;
import dev.superspeeder.neutech.data.ModData;
import net.minecraft.core.Registry;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.neoforged.neoforge.registries.*;
import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.ModContainer;

// The value here should match an entry in the META-INF/neoforge.mods.toml file
@Mod(NeuTech.MODID)
public class NeuTech {
    public static final String MODID  = "neutech";
    public static final Logger LOGGER = LogUtils.getLogger();

    public static final ResourceKey<Registry<ModularComponentChannel>> MODULAR_COMPONENT_CHANNELS_REGISTRY_KEY = ResourceKey.createRegistryKey(Identifier.fromNamespaceAndPath(MODID, "modular_component_channels"));
    public static final Registry<ModularComponentChannel>              MODULAR_COMPONENT_CHANNELS              = new RegistryBuilder<>(MODULAR_COMPONENT_CHANNELS_REGISTRY_KEY)
            .sync(true)
            .create();

    public NeuTech(IEventBus modEventBus, ModContainer modContainer) {
        ModItems.register(modEventBus);
        ModBlocks.register(modEventBus);
        ModBlockEntities.register(modEventBus);
        ModularComponentChannels.register(modEventBus);

        modContainer.registerConfig(ModConfig.Type.COMMON, Config.SPEC);
        modEventBus.addListener(ModData::gatherDataClient);
        modEventBus.addListener(ModData::gatherDataServer);
        modEventBus.addListener(this::registerRegistries);
    }

    private void registerRegistries(NewRegistryEvent event) {
        event.register(MODULAR_COMPONENT_CHANNELS);
    }
}
