package net.renextraitems.worldgen;

import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.renextraitems.RenExtraItems;

public class ModFeatures {
    public static ResourceKey<Feature> createKey(final String name) {
        return ResourceKey.create(Registries.FEATURE, RenExtraItems.id(name));
    }

    public static void bootstrap(final BootstrapContext<Feature> context) {
        ModOreFeatures.bootstrap(context);
    }
}
