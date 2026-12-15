package net.renextraitems.client.data.tags;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.tags.ItemTags;
import net.renextraitems.ModItemTags;
import net.renextraitems.item.ModItemIds;

import java.util.concurrent.CompletableFuture;

public class ModItemTagProvider extends FabricTagsProvider.ItemTagsProvider {
    public ModItemTagProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture, BlockTagsProvider blockTagProvider) {
        super(output, registriesFuture, blockTagProvider);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        builder(ModItemTags.PLATINUM_TOOL_MATERIALS)
                .add(
                        ModItemIds.PLATINUM_INGOT
                );
        builder(ItemTags.CLUSTER_MAX_HARVESTABLES)
                .add(
                        ModItemIds.PLATINUM_PICKAXE
                );
        builder(ItemTags.SWORDS)
                .add(
                        ModItemIds.PLATINUM_SWORD,
                        ModItemIds.WOODEN_SHIV,
                        ModItemIds.STONE_SHIV,
                        ModItemIds.COPPER_SHIV,
                        ModItemIds.IRON_SHIV,
                        ModItemIds.GOLDEN_SHIV,
                        ModItemIds.PLATINUM_SHIV,
                        ModItemIds.DIAMOND_SHIV,
                        ModItemIds.NETHERITE_SHIV
                );
        builder(ItemTags.SHOVELS)
                .add(
                        ModItemIds.PLATINUM_SHOVEL
                );
        builder(ItemTags.PICKAXES)
                .add(
                        ModItemIds.PLATINUM_PICKAXE
                );
        builder(ItemTags.AXES)
                .add(
                        ModItemIds.PLATINUM_AXE
                );
        builder(ItemTags.HOES)
                .add(
                        ModItemIds.PLATINUM_HOE
                );
        builder(ItemTags.SPEARS)
                .add(
                        ModItemIds.PLATINUM_SPEAR
                );

        builder(ModItemTags.MAINHAND_ENCHANTABLE)
                .addTag(ItemTags.SWORDS)
                .addTag(ItemTags.PICKAXES)
                .addTag(ItemTags.SHOVELS)
                .addTag(ItemTags.HOES)
                .addTag(ItemTags.AXES)
                .addTag(ItemTags.SPEARS);
    }
}
