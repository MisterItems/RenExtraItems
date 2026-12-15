package net.renextraitems;

import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;

public class ModItemTags {
    public static final TagKey<Item> PLATINUM_TOOL_MATERIALS = create("platinum_tool_materials");
    public static final TagKey<Item> MAINHAND_ENCHANTABLE = create("mainhand_enchantable");

    private static TagKey<Item> create(final String name) {
        return TagKey.create(Registries.ITEM, RenExtraItems.id(name));
    }
}
