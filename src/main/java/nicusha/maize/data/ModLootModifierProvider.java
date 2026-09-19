package nicusha.maize.data;

import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.storage.loot.predicates.AllOfCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemRandomChanceCondition;
import net.neoforged.neoforge.common.data.GlobalLootModifierProvider;
import net.neoforged.neoforge.common.loot.LootTableIdCondition;
import nicusha.maize.registry.ItemRegistry;

import java.util.Optional;
import java.util.concurrent.CompletableFuture;

public class ModLootModifierProvider extends GlobalLootModifierProvider {
    public ModLootModifierProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries, String modid) {
        super(output, registries, modid);
    }

    @Override
    protected void start() {
        var condition = AllOfCondition.allOf(LootTableIdCondition.builder(Identifier.withDefaultNamespace("blocks/short_grass")).or(LootTableIdCondition.builder(Identifier.withDefaultNamespace("blocks/tall_grass"))), LootItemRandomChanceCondition.randomChance(0.125f)).build();

        add("grass_corn_drop", new AddItemModifier(Optional.of(Holder.direct(condition)), 1, ItemRegistry.corn_seed.get()));
    }
}