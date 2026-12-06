package net.renextraitems.client.data;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricLanguageProvider;
import net.minecraft.core.HolderLookup;
import net.renextraitems.block.ModBlocks;
import net.renextraitems.item.ModCreativeModeTabs;
import net.renextraitems.item.ModItems;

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

        builder.add(ModItems.WOODEN_SHIV, "Wooden Shiv");
        builder.add(ModItems.STONE_SHIV, "Stone Shiv");
        builder.add(ModItems.COPPER_SHIV, "Copper Shiv");
        builder.add(ModItems.IRON_SHIV, "Iron Shiv");
        builder.add(ModItems.GOLDEN_SHIV, "Golden Shiv");
        builder.add(ModItems.PLATINUM_SHIV, "Platinum Shiv");
        builder.add(ModItems.DIAMOND_SHIV, "Diamond Shiv");
        builder.add(ModItems.NETHERITE_SHIV, "Netherite Shiv");
    }
}
