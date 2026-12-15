package net.renextraitems.client.data;

import com.google.common.collect.ImmutableList;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.advancements.Advancement;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.component.DataComponentPatch;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.CookingBookCategory;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.ItemEnchantments;
import net.minecraft.world.level.ItemLike;
import net.renextraitems.item.ModItems;
import net.renextraitems.item.enchantment.ModEnchantments;
import org.jspecify.annotations.NonNull;

import java.util.concurrent.CompletableFuture;

public class ModRecipeProvider extends FabricRecipeProvider {
    public ModRecipeProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }


    private static final ImmutableList<ItemLike> PLATINUM_SMELTABLES = ImmutableList.of(ModItems.PLATINUM_ORE, ModItems.DEEPSLATE_PLATINUM_ORE, ModItems.RAW_PLATINUM);

    @Override
    protected @NonNull RecipeProvider createRecipeProvider(HolderLookup.@NonNull Provider registries, @NonNull BootstrapContext<Recipe<?>> recipes, @NonNull BootstrapContext<Advancement> advancements) {
        return new RecipeProvider(recipes, advancements) {
            @Override
            public void buildRecipes() {
                this.oreSmelting(PLATINUM_SMELTABLES, RecipeCategory.MISC, CookingBookCategory.MISC, ModItems.PLATINUM_INGOT, 0.7F, 200, "platinum_ingot");
                this.oreBlasting(PLATINUM_SMELTABLES, RecipeCategory.MISC, CookingBookCategory.MISC, ModItems.PLATINUM_INGOT, 0.7F, 200, "platinum_ingot");

                this.nineBlockStorageRecipesWithCustomPacking(
                        RecipeCategory.MISC, ModItems.PLATINUM_NUGGET, RecipeCategory.MISC, ModItems.PLATINUM_INGOT, "platinum_ingot_from_nuggets", "platinum_ingot"
                );
                this.nineBlockStorageRecipesWithCustomPacking(
                        RecipeCategory.MISC, ModItems.PLATINUM_INGOT, RecipeCategory.MISC, ModItems.PLATINUM_BLOCK, "platinum_block_from_ingots", "platinum_block"
                );
                this.nineBlockStorageRecipesWithCustomPacking(
                        RecipeCategory.MISC, ModItems.RAW_PLATINUM, RecipeCategory.MISC, ModItems.RAW_PLATINUM_BLOCK, "raw_platinum_block_from_raw_platinum", "raw_platinum_block"
                );

                this.nineBlockStorageRecipesWithCustomPacking(
                        RecipeCategory.MISC, ModItems.TIN_NUGGET, RecipeCategory.MISC, ModItems.TIN_INGOT, "tin_ingot_from_nuggets", "tin_ingot"
                );
                this.nineBlockStorageRecipesWithCustomPacking(
                        RecipeCategory.MISC, ModItems.TIN_INGOT, RecipeCategory.MISC, ModItems.TIN_BLOCK, "tin_block_from_ingots", "tin_block"
                );
                this.nineBlockStorageRecipesWithCustomPacking(
                        RecipeCategory.MISC, ModItems.RAW_TIN, RecipeCategory.MISC, ModItems.RAW_TIN_BLOCK, "raw_tin_block_from_raw_tin", "raw_tin_block"
                );

                this.nineBlockStorageRecipesWithCustomPacking(
                        RecipeCategory.MISC, ModItems.TITANIUM_NUGGET, RecipeCategory.MISC, ModItems.TITANIUM_INGOT, "titanium_ingot_from_nuggets", "titanium_ingot"
                );
                this.nineBlockStorageRecipesWithCustomPacking(
                        RecipeCategory.MISC, ModItems.TITANIUM_INGOT, RecipeCategory.MISC, ModItems.TITANIUM_BLOCK, "titanium_block_from_ingots", "titanium_block"
                );
                this.nineBlockStorageRecipesWithCustomPacking(
                        RecipeCategory.MISC, ModItems.RAW_TITANIUM, RecipeCategory.MISC, ModItems.RAW_TITANIUM_BLOCK, "raw_titanium_block_from_raw_titanium", "raw_titanium_block"
                );


                this.shaped(RecipeCategory.MISC, ModItems.PLATINUM_ROD, 1)
                        .define('N', ModItems.PLATINUM_NUGGET)
                        .pattern("N")
                        .pattern("N")
                        .pattern("N")
                        .unlockedBy("has_platinum_ingot", this.has(ModItems.PLATINUM_INGOT))
                        .save(this.output);

                platinumToolRecipes();
                shivRecipes();
                enchantingBookRecipes();


            }

            private void enchantingBookRecipes() {
                HolderGetter<Enchantment> enchantments = this.output.lookup(Registries.ENCHANTMENT);
                ItemEnchantments.Mutable stored = new ItemEnchantments.Mutable(ItemEnchantments.EMPTY);
                stored.set(enchantments.getOrThrow(ModEnchantments.WITHERING), 1); // level I
                ItemStackTemplate witheringBook = new ItemStackTemplate(
                        Items.ENCHANTED_BOOK,
                        DataComponentPatch.builder()
                                .set(DataComponents.STORED_ENCHANTMENTS, stored.toImmutable())
                                .build()
                );
                this.shapeless(RecipeCategory.MISC, witheringBook).requires(Items.WITHER_ROSE, 3).requires(Items.BOOK).unlockedBy("has_wither_rose", this.has(Items.WITHER_ROSE)).save(this.output);
            }

            private void shivRecipes() {
                this.shaped(RecipeCategory.COMBAT, ModItems.WOODEN_SHIV, 1)
                        .define('I', ItemTags.PLANKS)
                        .define('S', Items.STICK)
                        .pattern(" I")
                        .pattern("S ")
                        .unlockedBy("has_plank_ingot", this.has(ItemTags.PLANKS))
                        .save(this.output);
                this.shaped(RecipeCategory.COMBAT, ModItems.STONE_SHIV, 1)
                        .define('I', ItemTags.STONE_TOOL_MATERIALS)
                        .define('S', Items.STICK)
                        .pattern(" I")
                        .pattern("S ")
                        .unlockedBy("has_stone_ingot", this.has(ItemTags.STONE_TOOL_MATERIALS))
                        .save(this.output);
                this.shaped(RecipeCategory.COMBAT, ModItems.COPPER_SHIV, 1)
                        .define('I', ItemTags.COPPER_TOOL_MATERIALS)
                        .define('S', Items.STICK)
                        .pattern(" I")
                        .pattern("S ")
                        .unlockedBy("has_copper_ingot", this.has(ItemTags.COPPER_TOOL_MATERIALS))
                        .save(this.output);
                this.shaped(RecipeCategory.COMBAT, ModItems.IRON_SHIV, 1)
                        .define('I', ItemTags.IRON_TOOL_MATERIALS)
                        .define('S', Items.STICK)
                        .pattern(" I")
                        .pattern("S ")
                        .unlockedBy("has_iron_ingot", this.has(ItemTags.IRON_TOOL_MATERIALS))
                        .save(this.output);
                this.shaped(RecipeCategory.COMBAT, ModItems.GOLDEN_SHIV, 1)
                        .define('I', ItemTags.GOLD_TOOL_MATERIALS)
                        .define('S', Items.STICK)
                        .pattern(" I")
                        .pattern("S ")
                        .unlockedBy("has_gold_ingot", this.has(ItemTags.GOLD_TOOL_MATERIALS))
                        .save(this.output);
                this.shaped(RecipeCategory.COMBAT, ModItems.PLATINUM_SHIV, 1)
                        .define('I', ModItems.PLATINUM_INGOT)
                        .define('S', Items.STICK)
                        .pattern(" I")
                        .pattern("S ")
                        .unlockedBy("has_platinum_ingot", this.has(ModItems.PLATINUM_INGOT))
                        .save(this.output);
                this.shaped(RecipeCategory.COMBAT, ModItems.DIAMOND_SHIV, 1)
                        .define('I', ItemTags.DIAMOND_TOOL_MATERIALS)
                        .define('S', Items.STICK)
                        .pattern(" I")
                        .pattern("S ")
                        .unlockedBy("has_diamond_ingot", this.has(ItemTags.DIAMOND_TOOL_MATERIALS))
                        .save(this.output);
                this.netheriteSmithing(ModItems.DIAMOND_SHIV, RecipeCategory.COMBAT, ModItems.NETHERITE_SHIV);
            }

            private void platinumToolRecipes() {
                this.shaped(RecipeCategory.MISC, ModItems.PLATINUM_SWORD, 1)
                        .define('I', ModItems.PLATINUM_INGOT)
                        .define('S', Items.STICK)
                        .pattern("I")
                        .pattern("I")
                        .pattern("S")
                        .unlockedBy("has_platinum_ingot", this.has(ModItems.PLATINUM_INGOT))
                        .save(this.output);
                this.shaped(RecipeCategory.MISC, ModItems.PLATINUM_SHOVEL, 1)
                        .define('I', ModItems.PLATINUM_INGOT)
                        .define('S', Items.STICK)
                        .pattern("I")
                        .pattern("S")
                        .pattern("S")
                        .unlockedBy("has_platinum_ingot", this.has(ModItems.PLATINUM_INGOT))
                        .save(this.output);
                this.shaped(RecipeCategory.MISC, ModItems.PLATINUM_PICKAXE, 1)
                        .define('I', ModItems.PLATINUM_INGOT)
                        .define('S', Items.STICK)
                        .pattern("III")
                        .pattern(" S ")
                        .pattern(" S ")
                        .unlockedBy("has_platinum_ingot", this.has(ModItems.PLATINUM_INGOT))
                        .save(this.output);
                this.shaped(RecipeCategory.MISC, ModItems.PLATINUM_AXE, 1)
                        .define('I', ModItems.PLATINUM_INGOT)
                        .define('S', Items.STICK)
                        .pattern("II")
                        .pattern("SI")
                        .pattern("S ")
                        .unlockedBy("has_platinum_ingot", this.has(ModItems.PLATINUM_INGOT))
                        .save(this.output);
                this.shaped(RecipeCategory.MISC, ModItems.PLATINUM_HOE, 1)
                        .define('I', ModItems.PLATINUM_INGOT)
                        .define('S', Items.STICK)
                        .pattern("II")
                        .pattern("S ")
                        .pattern("S ")
                        .unlockedBy("has_platinum_ingot", this.has(ModItems.PLATINUM_INGOT))
                        .save(this.output);
                this.shaped(RecipeCategory.MISC, ModItems.PLATINUM_SPEAR, 1)
                        .define('I', ModItems.PLATINUM_INGOT)
                        .define('S', Items.STICK)
                        .pattern("  I")
                        .pattern(" S ")
                        .pattern("S  ")
                        .unlockedBy("has_platinum_ingot", this.has(ModItems.PLATINUM_INGOT))
                        .save(this.output);
            }
        };
    }
}
