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
    }
}
