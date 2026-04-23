package dev.superspeeder.neutech.data;

import dev.superspeeder.neutech.NeuTech;
import dev.superspeeder.neutech.common.blocks.ModBlocks;
import dev.superspeeder.neutech.common.items.ModItems;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.LanguageProvider;

public class ModLangProvider extends LanguageProvider {
    public ModLangProvider(PackOutput output) {
        super(output, NeuTech.MODID, "en_us");
    }

    @Override
    protected void addTranslations() {
        addBlock(ModBlocks.STAND, "Stand");
    }
}
