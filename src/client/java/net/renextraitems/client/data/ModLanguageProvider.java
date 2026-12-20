package net.renextraitems.client.data;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricLanguageProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.enchantment.Enchantment;
import net.renextraitems.block.ModBlocks;
import net.renextraitems.item.ModCreativeModeTabs;
import net.renextraitems.item.ModItems;
import net.renextraitems.item.enchantment.ModEnchantments;

import java.util.concurrent.CompletableFuture;

public class ModLanguageProvider extends FabricLanguageProvider {
    protected ModLanguageProvider(FabricPackOutput dataOutput, CompletableFuture<HolderLookup.Provider> registryLookup) {
        super(dataOutput, registryLookup);
    }

    protected ModLanguageProvider(FabricPackOutput dataOutput, String languageCode, CompletableFuture<HolderLookup.Provider> registryLookup) {
        super(dataOutput, languageCode, registryLookup);
    }

    @Override
    public void generateTranslations(HolderLookup.Provider provider, TranslationBuilder builder) {
        builder.addCreativeModeTab(ModCreativeModeTabs.REN_EXTRA_ITEMS_KEY, "Ren Extra Items");

        builder.add(ModBlocks.PLATINUM_ORE, "Platinum Ore");
        builder.add(ModBlocks.DEEPSLATE_PLATINUM_ORE, "Deepslate Platinum Ore");
        builder.add(ModBlocks.PLATINUM_BLOCK, "Platinum Block");
        builder.add(ModBlocks.RAW_PLATINUM_BLOCK, "Raw Platinum Block");

        builder.add(ModBlocks.TIN_ORE, "Tin Ore");
        builder.add(ModBlocks.DEEPSLATE_TIN_ORE, "Deepslate Tin Ore");
        builder.add(ModBlocks.TIN_BLOCK, "Tin Block");
        builder.add(ModBlocks.RAW_TIN_BLOCK, "Raw Tin Block");

        builder.add(ModBlocks.TITANIUM_ORE, "Titanium Ore");
        builder.add(ModBlocks.DEEPSLATE_TITANIUM_ORE, "Deepslate Titanium Ore");
        builder.add(ModBlocks.TITANIUM_BLOCK, "Titanium Block");
        builder.add(ModBlocks.RAW_TITANIUM_BLOCK, "Raw Titanium Block");

        builder.add(ModItems.RAW_PLATINUM, "Raw Platinum");
        builder.add(ModItems.PLATINUM_INGOT, "Platinum Ingot");
        builder.add(ModItems.PLATINUM_NUGGET, "Platinum Nugget");
        builder.add(ModItems.PLATINUM_ROD, "Platinum Rod");
        builder.add(ModItems.PLATINUM_SWORD, "Platinum Sword");
        builder.add(ModItems.PLATINUM_SHOVEL, "Platinum Shovel");
        builder.add(ModItems.PLATINUM_PICKAXE, "Platinum Pickaxe");
        builder.add(ModItems.PLATINUM_AXE, "Platinum Axe");
        builder.add(ModItems.PLATINUM_HOE, "Platinum Hoe");
        builder.add(ModItems.PLATINUM_SPEAR, "Platinum Spear");

        builder.add(ModItems.RAW_TIN, "Raw Tin");
        builder.add(ModItems.TIN_INGOT, "Tin Ingot");
        builder.add(ModItems.TIN_NUGGET, "Tin Nugget");

        builder.add(ModItems.RAW_TITANIUM, "Raw Titanium");
        builder.add(ModItems.TITANIUM_INGOT, "Titanium Ingot");
        builder.add(ModItems.TITANIUM_NUGGET, "Titanium Nugget");

        builder.add(ModItems.WOODEN_SHIV, "Wooden Shiv");
        builder.add(ModItems.STONE_SHIV, "Stone Shiv");
        builder.add(ModItems.COPPER_SHIV, "Copper Shiv");
        builder.add(ModItems.IRON_SHIV, "Iron Shiv");
        builder.add(ModItems.GOLDEN_SHIV, "Golden Shiv");
        builder.add(ModItems.PLATINUM_SHIV, "Platinum Shiv");
        builder.add(ModItems.DIAMOND_SHIV, "Diamond Shiv");
        builder.add(ModItems.NETHERITE_SHIV, "Netherite Shiv");


        builder.add(enchantment(ModEnchantments.WITHERING), "Withering");
        builder.add(enchantment(ModEnchantments.RAZOR), "Razor");
        builder.add(enchantment(ModEnchantments.ERUPTION), "Eruption");
        builder.add(enchantment(ModEnchantments.NATURAL_MENDING), "Natural Mending");
        builder.add(enchantment(ModEnchantments.BURIED_CURSE), "Curse of the Buried");
    }

    public static String enchantment(ResourceKey<Enchantment> key) {
        Identifier identifier = key.identifier();
        return "enchantment." + identifier.getNamespace() + "." + identifier.getPath();
    }
}
