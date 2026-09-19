package nicusha.maize.data;

import net.minecraft.advancements.Advancement;
import net.minecraft.data.recipes.*;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.world.item.crafting.CookingBookCategory;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.level.ItemLike;
import nicusha.maize.registry.ItemRegistry;

import static nicusha.maize.MaizeMod.MODID;

public class ModRecipeProvider extends RecipeProvider {

    public ModRecipeProvider(BootstrapContext<Recipe<?>> recipeOutput, BootstrapContext<Advancement> advancementOutput) {
        super(recipeOutput, advancementOutput);
    }

    @Override
    protected void buildRecipes() {
        smelting(ItemRegistry.corn_flour, ItemRegistry.corn_bread.get(), RecipeCategory.FOOD, CookingBookCategory.FOOD, 0.2f, 200, "bread_maize_from_smelting");
        shapeless(ItemRegistry.corn.get(), 2, ItemRegistry.corn_flour.get(), RecipeCategory.MISC, 1, "corn_flour_from_shapeless");
        shapeless(ItemRegistry.corn.get(), 1, ItemRegistry.corn_seed.get(), RecipeCategory.MISC, 1, "corn_seed_from_corn");
    }

    private void smelting(ItemLike input, ItemLike result, RecipeCategory category, CookingBookCategory bookCategory, float experience, int cookingTime, String path) {
        SimpleCookingRecipeBuilder.smelting(Ingredient.of(input), category, bookCategory, result, experience, cookingTime).unlockedBy(getHasName(input), has(input)).save(output, MODID + ":" + path);
    }

    private void shapeless(ItemLike input, int inputCount, ItemLike result, RecipeCategory category, int resultCount, String path) {
        ShapelessRecipeBuilder.shapeless(items, category, result, resultCount).requires(input, inputCount).unlockedBy(getHasName(input), has(input)).save(output, MODID + ":" + path);
    }
}