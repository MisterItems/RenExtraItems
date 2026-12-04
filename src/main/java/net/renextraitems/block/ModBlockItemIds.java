package net.renextraitems.block;

import net.minecraft.references.BlockItemId;
import net.minecraft.resources.Identifier;
import net.renextraitems.RenExtraItems;

public class ModBlockItemIds {
    public static BlockItemId create(final String name) {
        Identifier id = RenExtraItems.id(name);
        return BlockItemId.create(id, id);
    }

    public static BlockItemId create(final String blockName, final String itemName) {
        return BlockItemId.create(RenExtraItems.id(blockName), RenExtraItems.id(itemName));
    }
}
