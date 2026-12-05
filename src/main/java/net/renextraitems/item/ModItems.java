package net.renextraitems.item;

import net.minecraft.world.item.Item;
import net.renextraitems.block.ModBlockItemIds;
import net.renextraitems.block.ModBlocks;

import static net.minecraft.world.item.Items.registerBlock;
import static net.minecraft.world.item.Items.registerItem;

public class ModItems {

    public static final Item PLATINUM_ORE = registerBlock(ModBlockItemIds.PLATINUM_ORE, ModBlocks.PLATINUM_ORE);
    public static final Item DEEPSLATE_PLATINUM_ORE = registerBlock(ModBlockItemIds.DEEPSLATE_PLATINUM_ORE, ModBlocks.DEEPSLATE_PLATINUM_ORE);

    public static final Item RAW_PLATINUM = registerItem(ModItemIds.RAW_PLATINUM);

    public static void init() {
    }
}
