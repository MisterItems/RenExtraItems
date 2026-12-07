package net.renextraitems.client.data;

import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.renextraitems.block.ModBlocks;
import net.renextraitems.item.ModItems;

public class ModModelProvider extends FabricModelProvider {
    public ModModelProvider(FabricPackOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockModelGenerators generator) {
        generator.createTrivialCube(ModBlocks.PLATINUM_ORE);
        generator.createTrivialCube(ModBlocks.DEEPSLATE_PLATINUM_ORE);
        generator.createTrivialCube(ModBlocks.PLATINUM_BLOCK);
        generator.createTrivialCube(ModBlocks.RAW_PLATINUM_BLOCK);

        generator.createTrivialCube(ModBlocks.TIN_ORE);
        generator.createTrivialCube(ModBlocks.DEEPSLATE_TIN_ORE);
        generator.createTrivialCube(ModBlocks.TIN_BLOCK);
        generator.createTrivialCube(ModBlocks.RAW_TIN_BLOCK);

        generator.createTrivialCube(ModBlocks.TITANIUM_ORE);
        generator.createTrivialCube(ModBlocks.DEEPSLATE_TITANIUM_ORE);
        generator.createTrivialCube(ModBlocks.TITANIUM_BLOCK);
        generator.createTrivialCube(ModBlocks.RAW_TITANIUM_BLOCK);
    }

    @Override
    public void generateItemModels(ItemModelGenerators generator) {
        generator.generateFlatItem(ModItems.RAW_PLATINUM, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.PLATINUM_INGOT, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.PLATINUM_NUGGET, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.PLATINUM_ROD, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.PLATINUM_SWORD, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.PLATINUM_SHOVEL, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.PLATINUM_AXE, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.PLATINUM_PICKAXE, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.PLATINUM_HOE, ModelTemplates.FLAT_ITEM);
        generator.generateSpear(ModItems.PLATINUM_SPEAR);

        generator.generateFlatItem(ModItems.RAW_TIN, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.TIN_INGOT, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.TIN_NUGGET, ModelTemplates.FLAT_ITEM);

        generator.generateFlatItem(ModItems.RAW_TITANIUM, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.TITANIUM_INGOT, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.TITANIUM_NUGGET, ModelTemplates.FLAT_ITEM);

        generator.generateFlatItem(ModItems.WOODEN_SHIV, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.STONE_SHIV, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.COPPER_SHIV, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.IRON_SHIV, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.GOLDEN_SHIV, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.PLATINUM_SHIV, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.DIAMOND_SHIV, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ModItems.NETHERITE_SHIV, ModelTemplates.FLAT_ITEM);
    }
}
