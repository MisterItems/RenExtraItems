package net.renextraitems.block.entity;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.renextraitems.RenExtraItems;

public class ModBlockEntityTypeIds {
    private static ResourceKey<BlockEntityType<?>> create(final String name) {
        return ResourceKey.create(Registries.BLOCK_ENTITY_TYPE, RenExtraItems.id(name));
    }
}
