package net.renextraitems.block;

import net.minecraft.references.BlockItemId;
import net.minecraft.resources.Identifier;
import net.renextraitems.RenExtraItems;

public class ModBlockItemIds {
    public static final BlockItemId PLATINUM_ORE = create("platinum_ore");
    public static final BlockItemId DEEPSLATE_PLATINUM_ORE = create("deepslate_platinum_ore");
    public static final BlockItemId PLATINUM_BLOCK = create("platinum_block");
    public static final BlockItemId RAW_PLATINUM_BLOCK = create("raw_platinum_block");

    public static BlockItemId create(final String name) {
        Identifier id = RenExtraItems.id(name);
        return BlockItemId.create(id, id);
    }

    public static BlockItemId create(final String blockName, final String itemName) {
        return BlockItemId.create(RenExtraItems.id(blockName), RenExtraItems.id(itemName));
    }

}
