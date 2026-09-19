package nicusha.maize.data;

import net.minecraft.advancements.predicates.StatePropertiesPredicate;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.loot.*;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.storage.loot.*;
import net.minecraft.world.level.storage.loot.entries.*;
import net.minecraft.world.level.storage.loot.functions.LootItemConditionalFunction;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.predicates.*;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;
import nicusha.maize.registry.*;

import java.util.Collections;
import java.util.Set;

public class ModBlockLootProvider extends BlockLootSubProvider {

    public ModBlockLootProvider(LootTableSubProvider.Context context) {
        super(Collections.emptySet(), FeatureFlags.REGISTRY.allFlags(), context);
    }

    @Override
    protected void generate() {
        StatePropertiesPredicate.Builder isFullyGrown = StatePropertiesPredicate.Builder.properties().hasProperty(BlockStateProperties.AGE_7, 7);
        LootItemCondition.Builder cropFullyGrownCondition = MatchBlock.blockMatches(BuiltInRegistries.BLOCK, BlockRegistry.maize_crop.get(), isFullyGrown);
        LootItemConditionalFunction.Builder<?> cornDrop = SetItemCountFunction.setCount(ContextIntProviders.between(1, 3));
        LootItemConditionalFunction.Builder<?> seedDrop = SetItemCountFunction.setCount(ContextIntProviders.exactly(1));
        LootPoolEntryContainer.Builder<?> fullyGrownLoot = LootItem.lootTableItem(ItemRegistry.corn.get()).apply(cornDrop);
        LootPoolEntryContainer.Builder<?> defaultLoot = LootItem.lootTableItem(ItemRegistry.corn_seed.get()).apply(seedDrop);

        this.add(BlockRegistry.maize_crop.get(), applyExplosionDecay(BlockRegistry.maize_crop.get(), LootTable.lootTable().withPool(LootPool.lootPool().add(AlternativesEntry.alternatives(fullyGrownLoot.when(cropFullyGrownCondition), defaultLoot)))));
    }

    @Override
    protected Iterable<Block> getKnownBlocks() {
        return Set.of(BlockRegistry.maize_crop.get());
    }
}