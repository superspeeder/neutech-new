package dev.superspeeder.neutech.common.blocks;

import dev.superspeeder.neutech.NeuTech;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(NeuTech.MODID);

    public static final DeferredBlock<StandBlock> STAND = BLOCKS.registerBlock("stand", StandBlock::new);

    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
    }
}
