package dev.superspeeder.neutech.data;

import dev.superspeeder.neutech.NeuTech;
import dev.superspeeder.neutech.common.blocks.ModBlocks;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.ModelProvider;
import net.minecraft.core.Holder;
import net.minecraft.data.PackOutput;
import net.minecraft.world.level.block.Block;

import java.util.Objects;
import java.util.Set;
import java.util.stream.Stream;

public class ModModelProvider extends ModelProvider {
    private static final Set<String> CUSTOM_MODEL_BLOCKS = Set.of("stand");

    public ModModelProvider(PackOutput output) {
        super(output, NeuTech.MODID);
    }

    @Override
    protected void registerModels(BlockModelGenerators blockModels, ItemModelGenerators itemModels) {
    }

    @Override
    protected Stream<? extends Holder<Block>> getKnownBlocks() {
        return super.getKnownBlocks().filter(blockHolder -> !CUSTOM_MODEL_BLOCKS.contains(Objects.requireNonNull(blockHolder.getKey()).identifier().getPath()));
    }
}
