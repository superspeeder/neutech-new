package dev.superspeeder.neutech.data;

import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.neoforged.neoforge.data.event.GatherDataEvent;

import java.util.List;
import java.util.Set;

public class ModData {
    public static void gatherDataClient(GatherDataEvent.Client event) {
        event.createProvider(ModLangProvider::new);
        event.createProvider((output, lookupProvider) -> new LootTableProvider(output, Set.of(), List.of(new LootTableProvider.SubProviderEntry(ModBlockLootTableProvider::new, LootContextParamSets.BLOCK)), lookupProvider));
        event.createProvider(ModRecipes.Runner::new);
        event.createProvider(ModTagData::new);
        event.createProvider(ModModelProvider::new);
    }

    public static void gatherDataServer(GatherDataEvent.Server event) {
        event.createProvider((output, lookupProvider) -> new LootTableProvider(output, Set.of(), List.of(new LootTableProvider.SubProviderEntry(ModBlockLootTableProvider::new, LootContextParamSets.BLOCK)), lookupProvider));
        event.createProvider(ModRecipes.Runner::new);
        event.createProvider(ModTagData::new);
    }
}
