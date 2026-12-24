package nicusha.maize.data;

import net.minecraft.core.HolderLookup;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.neoforged.neoforge.common.data.DatapackBuiltinEntriesProvider;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import nicusha.maize.MaizeMod;

import java.util.Set;
import java.util.concurrent.CompletableFuture;

import static nicusha.maize.MaizeMod.MODID;

public class DataGenerators {

    public static void genData(GatherDataEvent.Client event) {
        CompletableFuture<HolderLookup.Provider> registries = event.registries();

        String[] popularLanguages = {
                "es_es", "fr_fr", "de_de", "zh_cn", "ja_jp", "ru_ru", "hi_in", "ar_sa",
                "th_th", "tk_ph", "sv_se", "pt_pt", "it_it", "af_za", "ast_es", "az_az",
                "ba_ru", "bar", "be_by"
        };
        for (String lang : popularLanguages) {
            event.addProvider((PackOutput output) -> new ModLangProvider(output, lang));
        }
        event.addProvider((PackOutput output) -> new ModLangProvider(output, "en_us"));
        event.addProvider(ModModelProvider::new);
        event.addProvider((PackOutput output) -> new ModBlockTagsProvider(output, registries));
        event.addProvider((PackOutput output) -> new ModItemTagsProvider(output, registries));

        event.addProvider((PackOutput output) -> DatapackBuiltinEntriesProvider.forReloadableLayer(
                output,
                "Maize Reloadable",
                registries,
                registries,
                new RegistrySetBuilder().add(Registries.LOOT_TABLE, new ModLootTableProvider()),
                Set.of(MaizeMod.MODID)
        ));

        event.addProvider((PackOutput output) -> new ModLootModifierProvider(output, registries, MODID));

        event.addProvider((PackOutput output) -> DatapackBuiltinEntriesProvider.forReloadableLayer(
                output,
                "Maize Recipes",
                registries,
                registries,
                new RegistrySetBuilder().add(RecipeProvider.asBootstrap(ModRecipeProvider::new)),
                Set.of(MaizeMod.MODID)
        ));
    }
}