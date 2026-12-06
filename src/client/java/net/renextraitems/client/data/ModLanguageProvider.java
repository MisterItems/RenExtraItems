package net.renextraitems.client.data;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricLanguageProvider;
import net.minecraft.core.HolderLookup;
import net.renextraitems.block.ModBlocks;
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
        builder.add(ModBlocks.PLATINUM_ORE, "Platinum Ore");
        builder.add(ModBlocks.DEEPSLATE_PLATINUM_ORE, "Deepslate Platinum Ore");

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
    }
}
