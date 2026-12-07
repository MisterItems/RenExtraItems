package net.renextraitems.item;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.ToolMaterial;
import net.renextraitems.block.ModBlockItemIds;
import net.renextraitems.block.ModBlocks;

import static net.minecraft.world.item.Items.registerBlock;
import static net.minecraft.world.item.Items.registerItem;

public class ModItems {

    public static final Item PLATINUM_ORE = registerBlock(ModBlockItemIds.PLATINUM_ORE, ModBlocks.PLATINUM_ORE);
    public static final Item DEEPSLATE_PLATINUM_ORE = registerBlock(ModBlockItemIds.DEEPSLATE_PLATINUM_ORE, ModBlocks.DEEPSLATE_PLATINUM_ORE);
    public static final Item PLATINUM_BLOCK = registerBlock(ModBlockItemIds.PLATINUM_BLOCK, ModBlocks.PLATINUM_BLOCK);
    public static final Item RAW_PLATINUM_BLOCK = registerBlock(ModBlockItemIds.RAW_PLATINUM_BLOCK, ModBlocks.RAW_PLATINUM_BLOCK);

    public static final Item TIN_ORE = registerBlock(ModBlockItemIds.TIN_ORE, ModBlocks.TIN_ORE);
    public static final Item DEEPSLATE_TIN_ORE = registerBlock(ModBlockItemIds.DEEPSLATE_TIN_ORE, ModBlocks.DEEPSLATE_TIN_ORE);
    public static final Item TIN_BLOCK = registerBlock(ModBlockItemIds.TIN_BLOCK, ModBlocks.TIN_BLOCK);
    public static final Item RAW_TIN_BLOCK = registerBlock(ModBlockItemIds.RAW_TIN_BLOCK, ModBlocks.RAW_TIN_BLOCK);

    public static final Item TITANIUM_ORE = registerBlock(ModBlockItemIds.TITANIUM_ORE, ModBlocks.TITANIUM_ORE);
    public static final Item DEEPSLATE_TITANIUM_ORE = registerBlock(ModBlockItemIds.DEEPSLATE_TITANIUM_ORE, ModBlocks.DEEPSLATE_TITANIUM_ORE);
    public static final Item TITANIUM_BLOCK = registerBlock(ModBlockItemIds.TITANIUM_BLOCK, ModBlocks.TITANIUM_BLOCK);
    public static final Item RAW_TITANIUM_BLOCK = registerBlock(ModBlockItemIds.RAW_TITANIUM_BLOCK, ModBlocks.RAW_TITANIUM_BLOCK);

    public static final Item RAW_PLATINUM = registerItem(ModItemIds.RAW_PLATINUM);
    public static final Item PLATINUM_INGOT = registerItem(ModItemIds.PLATINUM_INGOT);
    public static final Item PLATINUM_NUGGET = registerItem(ModItemIds.PLATINUM_NUGGET);
    public static final Item PLATINUM_ROD = registerItem(ModItemIds.PLATINUM_ROD);
    public static final Item PLATINUM_SWORD = registerItem(ModItemIds.PLATINUM_SWORD, new Item.Properties().sword(ModToolMaterials.PLATINUM, 3.0F, -2.4F));
    public static final Item PLATINUM_SHOVEL = registerItem(ModItemIds.PLATINUM_SHOVEL, new Item.Properties().shovel(ModToolMaterials.PLATINUM, 1.5F, -3.0F));
    public static final Item PLATINUM_PICKAXE = registerItem(ModItemIds.PLATINUM_PICKAXE, new Item.Properties().pickaxe(ModToolMaterials.PLATINUM, 1.0F, -2.8F));
    public static final Item PLATINUM_AXE = registerItem(ModItemIds.PLATINUM_AXE, new Item.Properties().axe(ModToolMaterials.PLATINUM, 6.0F, -3.1F));
    public static final Item PLATINUM_HOE = registerItem(ModItemIds.PLATINUM_HOE, new Item.Properties().hoe(ModToolMaterials.PLATINUM, -2.0F, -1.0F));
    public static final Item PLATINUM_SPEAR = registerItem(
            ModItemIds.PLATINUM_SPEAR, new Item.Properties().spear(ModToolMaterials.PLATINUM, 1.0F, 1.025F, 0.55F, 2.75F, 10.5F, 6.6F, 5.1F, 11.0F, 4.6F)
    );

    public static final Item RAW_TIN = registerItem(ModItemIds.RAW_TIN);
    public static final Item TIN_INGOT = registerItem(ModItemIds.TIN_INGOT);
    public static final Item TIN_NUGGET = registerItem(ModItemIds.TIN_NUGGET);

    public static final Item RAW_TITANIUM = registerItem(ModItemIds.RAW_TITANIUM);
    public static final Item TITANIUM_INGOT = registerItem(ModItemIds.TITANIUM_INGOT);
    public static final Item TITANIUM_NUGGET = registerItem(ModItemIds.TITANIUM_NUGGET);

    public static final Item WOODEN_SHIV = registerItem(ModItemIds.WOODEN_SHIV, new Item.Properties().sword(ToolMaterial.WOOD, 1.5F, -1.8F));
    public static final Item STONE_SHIV = registerItem(ModItemIds.STONE_SHIV, new Item.Properties().sword(ToolMaterial.STONE, 1.5F, -1.8F));
    public static final Item COPPER_SHIV = registerItem(ModItemIds.COPPER_SHIV, new Item.Properties().sword(ToolMaterial.COPPER, 1.5F, -1.8F));
    public static final Item IRON_SHIV = registerItem(ModItemIds.IRON_SHIV, new Item.Properties().sword(ToolMaterial.IRON, 1.5F, -1.8F));
    public static final Item GOLDEN_SHIV = registerItem(ModItemIds.GOLDEN_SHIV, new Item.Properties().sword(ToolMaterial.GOLD, 1.5F, -1.8F));
    public static final Item PLATINUM_SHIV = registerItem(ModItemIds.PLATINUM_SHIV, new Item.Properties().sword(ModToolMaterials.PLATINUM, 1.5F, -1.8F));
    public static final Item DIAMOND_SHIV = registerItem(ModItemIds.DIAMOND_SHIV, new Item.Properties().sword(ToolMaterial.DIAMOND, 1.5F, -1.8F));
    public static final Item NETHERITE_SHIV = registerItem(ModItemIds.NETHERITE_SHIV, new Item.Properties().sword(ToolMaterial.NETHERITE, 1.5F, -1.8F));


    public static void init() {
    }
}
