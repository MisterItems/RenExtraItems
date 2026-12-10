package net.renextraitems;

import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;

public class ModBlockTags {
    public static final TagKey<Block> NEEDS_NETHERITE_TOOL = create("needs_netherite_tool");

    private static TagKey<Block> create(final String name) {
        return TagKey.create(Registries.BLOCK, RenExtraItems.id(name));
    }
}
