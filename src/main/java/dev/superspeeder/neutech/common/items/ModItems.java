package dev.superspeeder.neutech.common.items;

import dev.superspeeder.neutech.NeuTech;
import dev.superspeeder.neutech.common.blocks.ModBlocks;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTabs;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(NeuTech.MODID);

    public static final DeferredItem<BlockItem> STAND = ITEMS.registerSimpleBlockItem(ModBlocks.STAND);

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);

        eventBus.addListener(ModItems::buildCreativeTabContents);
    }

    public static void buildCreativeTabContents(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.FUNCTIONAL_BLOCKS) {
            event.accept(STAND.get());
        }
    }
}
