package dev.superspeeder.neutech;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;

public class ModItemTags {
    public static TagKey<Item> ROLLERS = TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(NeuTech.MODID, "rollers"));
}
