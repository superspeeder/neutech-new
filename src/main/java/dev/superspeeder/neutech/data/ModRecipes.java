package dev.superspeeder.neutech.data;

import dev.superspeeder.neutech.common.items.ModItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Items;
import net.neoforged.neoforge.common.Tags;

import java.util.concurrent.CompletableFuture;

public class ModRecipes extends RecipeProvider {
    protected ModRecipes(HolderLookup.Provider registries, RecipeOutput output) {
        super(registries, output);
    }

    @Override
    protected void buildRecipes() {
        shaped(RecipeCategory.MISC, ModItems.STAND)
                .pattern("SSS")
                .pattern(" # ")
                .pattern("SSS")
                .define('S', Items.SMOOTH_STONE_SLAB)
                .define('#', ItemTags.WOODEN_FENCES)
                .unlockedBy("has_smooth_stone_slab", has(Items.SMOOTH_STONE_SLAB))
                .unlockedBy("has_wooden_fences", has(ItemTags.WOODEN_FENCES))
                .save(output);

    }

    public static class Runner extends RecipeProvider.Runner {
        // Get the parameters from the `GatherDataEvent`s.
        public Runner(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
            super(output, lookupProvider);
        }

        @Override
        protected RecipeProvider createRecipeProvider(HolderLookup.Provider provider, RecipeOutput output) {
            return new ModRecipes(provider, output);
        }

        @Override
        public String getName() {
            return "NeuTech Recipe Provider";
        }
    }
}
