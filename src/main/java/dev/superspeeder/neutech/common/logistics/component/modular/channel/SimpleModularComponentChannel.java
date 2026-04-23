package dev.superspeeder.neutech.common.logistics.component.modular.channel;

import dev.superspeeder.neutech.NeuTech;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemInstance;

import java.util.function.Predicate;

public class SimpleModularComponentChannel extends ModularComponentChannel {
    private final Predicate<ItemInstance> validItemPredicate;

    public SimpleModularComponentChannel(ResourceKey<ModularComponentChannel> id, Predicate<ItemInstance> validItemPredicate) {
        super(id);
        this.validItemPredicate = validItemPredicate;
    }

    public SimpleModularComponentChannel(Identifier id, Predicate<ItemInstance> validItemPredicate) {
        this(ResourceKey.create(NeuTech.MODULAR_COMPONENT_CHANNELS_REGISTRY_KEY, id), validItemPredicate);
    }

    public SimpleModularComponentChannel(ResourceKey<ModularComponentChannel> id, TagKey<Item> tag) {
        this(id, item -> item.is(tag));
    }

    public SimpleModularComponentChannel(Identifier id, TagKey<Item> tag) {
        this(id, item -> item.is(tag));
    }

    @Override
    public boolean isValidItem(ItemInstance item) {
        return validItemPredicate.test(item);
    }
}
