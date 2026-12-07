package net.renextraitems.client.data;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootSubProvider;
import net.minecraft.core.HolderLookup;
import net.renextraitems.block.ModBlocks;
import net.renextraitems.item.ModItems;

import java.util.concurrent.CompletableFuture;

public class ModBlockLootProvider extends FabricBlockLootSubProvider {
    protected ModBlockLootProvider(FabricPackOutput packOutput, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(packOutput, registriesFuture);
    }

    @Override
    public void generate() {
        this.add(ModBlocks.PLATINUM_ORE, block -> this.createOreDrop(block, ModItems.RAW_PLATINUM));
        this.add(ModBlocks.DEEPSLATE_PLATINUM_ORE, block -> this.createOreDrop(block, ModItems.RAW_PLATINUM));
        this.dropSelf(ModBlocks.PLATINUM_BLOCK);
        this.dropSelf(ModBlocks.RAW_PLATINUM_BLOCK);

        this.add(ModBlocks.TIN_ORE, block -> this.createOreDrop(block, ModItems.RAW_TIN));
        this.add(ModBlocks.DEEPSLATE_TIN_ORE, block -> this.createOreDrop(block, ModItems.RAW_TIN));
        this.dropSelf(ModBlocks.TIN_BLOCK);
        this.dropSelf(ModBlocks.RAW_TIN_BLOCK);

        this.add(ModBlocks.TITANIUM_ORE, block -> this.createOreDrop(block, ModItems.RAW_TITANIUM));
        this.add(ModBlocks.DEEPSLATE_TITANIUM_ORE, block -> this.createOreDrop(block, ModItems.RAW_TITANIUM));
        this.dropSelf(ModBlocks.TITANIUM_BLOCK);
        this.dropSelf(ModBlocks.RAW_TITANIUM_BLOCK);
    }
}
