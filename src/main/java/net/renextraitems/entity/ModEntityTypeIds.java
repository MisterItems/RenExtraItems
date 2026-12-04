package net.renextraitems.entity;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.renextraitems.RenExtraItems;

public class ModEntityTypeIds {
    private static ResourceKey<EntityType<?>> create(final String name) {
        return ResourceKey.create(Registries.ENTITY_TYPE, RenExtraItems.id(name));
    }
}
