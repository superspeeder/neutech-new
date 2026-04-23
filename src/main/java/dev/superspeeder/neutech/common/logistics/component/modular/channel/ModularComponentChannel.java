package dev.superspeeder.neutech.common.logistics.component.modular.channel;

import dev.superspeeder.neutech.NeuTech;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.ItemInstance;

public abstract class ModularComponentChannel {
    private final ResourceKey<ModularComponentChannel> id;

    public ModularComponentChannel(ResourceKey<ModularComponentChannel> id) {
        this.id = id;
    }

    public ModularComponentChannel(Identifier id) {
        this(ResourceKey.create(NeuTech.MODULAR_COMPONENT_CHANNELS_REGISTRY_KEY, id));
    }

    /**
     * Check if the provided item is valid for this channel.
     */
    public abstract boolean isValidItem(ItemInstance item);

    public Component getDisplayName() {
        return Component.translatable(id.identifier().toLanguageKey("neutech.modular_component_channel"));
    }
}
