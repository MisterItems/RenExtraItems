package net.renextraitems.block;

import net.minecraft.references.BlockItemId;
import net.minecraft.resources.Identifier;
import net.renextraitems.RenExtraItems;

public class ModBlockItemIds {
    public static final BlockItemId PLATINUM_ORE = create("platinum_ore");
    public static final BlockItemId DEEPSLATE_PLATINUM_ORE = create("deepslate_platinum_ore");
    public static final BlockItemId PLATINUM_BLOCK = create("platinum_block");
    public static final BlockItemId RAW_PLATINUM_BLOCK = create("raw_platinum_block");

    public static final BlockItemId TIN_ORE = create("tin_ore");
    public static final BlockItemId DEEPSLATE_TIN_ORE = create("deepslate_tin_ore");
    public static final BlockItemId TIN_BLOCK = create("tin_block");
    public static final BlockItemId RAW_TIN_BLOCK = create("raw_tin_block");

    public static final BlockItemId TITANIUM_ORE = create("titanium_ore");
    public static final BlockItemId DEEPSLATE_TITANIUM_ORE = create("deepslate_titanium_ore");
    public static final BlockItemId TITANIUM_BLOCK = create("titanium_block");
    public static final BlockItemId RAW_TITANIUM_BLOCK = create("raw_titanium_block");

    public static BlockItemId create(final String name) {
        Identifier id = RenExtraItems.id(name);
        return BlockItemId.create(id, id);
    }

    public static BlockItemId create(final String blockName, final String itemName) {
        return BlockItemId.create(RenExtraItems.id(blockName), RenExtraItems.id(itemName));
    }

}
