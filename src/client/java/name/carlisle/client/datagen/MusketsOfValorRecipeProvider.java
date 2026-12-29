package name.carlisle.client.datagen;

import name.carlisle.items.ModItems;
import name.carlisle.items.ModItemsId;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.advancements.Advancement;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;

import java.util.concurrent.CompletableFuture;

public class MusketsOfValorRecipeProvider extends FabricRecipeProvider {
    public MusketsOfValorRecipeProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected RecipeProvider createRecipeProvider(HolderLookup.Provider registries, BootstrapContext<Recipe<?>> recipeContext, BootstrapContext<Advancement> advancementContext) {
        return new RecipeProvider(recipeContext, advancementContext) {
            @Override
            public void buildRecipes() {
                HolderLookup.RegistryLookup<Item> itemLookup = registries.lookupOrThrow(Registries.ITEM);
                shaped(RecipeCategory.COMBAT, ModItems.FLINTLOCK)
                        .pattern("   ")
                        .pattern("#B ")
                        .pattern("l  ")
                        .define('l', ItemTags.LOGS)
                        .define('B', ModItems.BARREL)
                        .define('#', Items.FLINT_AND_STEEL)
                        .group("multi_bench")
                        .unlockedBy(getHasName(Items.CRAFTING_TABLE), has(Items.CRAFTING_TABLE))
                        .save(output);

                shaped(RecipeCategory.COMBAT, ModItems.MUSKET)
                        .pattern("  B")
                        .pattern("#Bb")
                        .pattern("l  ")
                        .define('l', ItemTags.LOGS)
                        .define('B', ModItems.BARREL)
                        .define('#', Items.FLINT_AND_STEEL)
                        .define('b', ModItems.BAYONET)
                        .group("multi_bench")
                        .unlockedBy(getHasName(Items.CRAFTING_TABLE), has(Items.CRAFTING_TABLE))
                        .save(output);

                shaped(RecipeCategory.COMBAT, ModItems.BLUNDERBUSS)
                        .pattern("  B")
                        .pattern("#B ")
                        .pattern("l  ")
                        .define('l', ItemTags.LOGS)
                        .define('B', ModItems.BARREL)
                        .define('#', Items.FLINT_AND_STEEL)
                        .group("multi_bench")
                        .unlockedBy(getHasName(Items.CRAFTING_TABLE), has(Items.CRAFTING_TABLE))
                        .save(output);

                shaped(RecipeCategory.COMBAT, ModItems.BULLET)
                        .pattern(" n ")
                        .pattern("n#n")
                        .pattern(" n ")
                        .define('#', Items.IRON_INGOT)
                        .define('n', Items.IRON_NUGGET)
                        .group("multi_bench")
                        .unlockedBy(getHasName(Items.CRAFTING_TABLE), has(Items.CRAFTING_TABLE))
                        .save(output);

                shapeless(RecipeCategory.MISC, ModItems.PAPER_CARTRIDGE)
                        .requires(ModItems.BULLET)
                        .requires(Items.PAPER)
                        .requires(Items.GUNPOWDER)
                        .unlockedBy(getHasName(Items.PAPER), has(Items.PAPER))
                        .save(output);

            }
        };


    }

    @Override
    public String getName() {
        return "MusketsOfValorRecipeProvider";
    }
}
