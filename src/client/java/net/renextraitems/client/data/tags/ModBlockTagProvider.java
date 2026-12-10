package net.renextraitems.client.data.tags;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.tags.BlockTags;
import net.renextraitems.ModBlockTags;
import net.renextraitems.block.ModBlockItemIds;

import java.util.concurrent.CompletableFuture;

public class ModBlockTagProvider extends FabricTagsProvider.BlockTagsProvider {
    public ModBlockTagProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        builder(BlockTags.MINEABLE_WITH_PICKAXE)
                .add(
                        ModBlockItemIds.PLATINUM_ORE,
                        ModBlockItemIds.DEEPSLATE_PLATINUM_ORE,
                        ModBlockItemIds.PLATINUM_BLOCK,
                        ModBlockItemIds.RAW_PLATINUM_BLOCK,

                        ModBlockItemIds.TIN_ORE,
                        ModBlockItemIds.DEEPSLATE_TIN_ORE,
                        ModBlockItemIds.TIN_BLOCK,
                        ModBlockItemIds.RAW_TIN_BLOCK,

                        ModBlockItemIds.TITANIUM_ORE,
                        ModBlockItemIds.DEEPSLATE_TITANIUM_ORE,
                        ModBlockItemIds.TITANIUM_BLOCK,
                        ModBlockItemIds.RAW_TITANIUM_BLOCK
                );
        builder(BlockTags.NEEDS_STONE_TOOL)
                .add(
                        ModBlockItemIds.TIN_ORE,
                        ModBlockItemIds.DEEPSLATE_TIN_ORE,
                        ModBlockItemIds.TIN_BLOCK,
                        ModBlockItemIds.RAW_TIN_BLOCK
                );
        builder(BlockTags.NEEDS_IRON_TOOL)
                .add(
                        ModBlockItemIds.PLATINUM_ORE,
                        ModBlockItemIds.DEEPSLATE_PLATINUM_ORE,
                        ModBlockItemIds.PLATINUM_BLOCK,
                        ModBlockItemIds.RAW_PLATINUM_BLOCK
                );
        builder(ModBlockTags.NEEDS_NETHERITE_TOOL)
                .add(
                        ModBlockItemIds.TITANIUM_ORE,
                        ModBlockItemIds.DEEPSLATE_TITANIUM_ORE,
                        ModBlockItemIds.TITANIUM_BLOCK,
                        ModBlockItemIds.RAW_TITANIUM_BLOCK
                );
        builder(BlockTags.INCORRECT_FOR_DIAMOND_TOOL)
                .addTag(ModBlockTags.NEEDS_NETHERITE_TOOL);
    }
}
