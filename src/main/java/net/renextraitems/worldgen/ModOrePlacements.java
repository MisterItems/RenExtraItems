package net.renextraitems.worldgen;

import net.minecraft.core.Holder;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.data.worldgen.placement.OrePlacements;
import net.minecraft.data.worldgen.placement.PlacementUtils;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.levelgen.VerticalAnchor;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.placement.HeightRangePlacement;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.minecraft.world.level.levelgen.placement.PlacementModifier;

import java.util.List;

public class ModOrePlacements {
    public static final ResourceKey<PlacedFeature> ORE_PLATINUM_MIDDLE = ModPlacements.createKey("ore_platinum_middle");
    public static final ResourceKey<PlacedFeature> ORE_PLATINUM_SMALL = ModPlacements.createKey("ore_platinum_small");

    public static void bootstrap(final BootstrapContext<PlacedFeature> context) {
        HolderGetter<Feature> configuredFeatures = context.lookup(Registries.FEATURE);

        Holder<Feature> orePlatinum = configuredFeatures.getOrThrow(ModOreFeatures.ORE_PLATINUM);
        Holder<Feature> orePlatinumSmall = configuredFeatures.getOrThrow(ModOreFeatures.ORE_PLATINUM_SMALL);

        List<PlacementModifier> orePlatinumMiddleModifiers = OrePlacements.commonOrePlacement(
                7, HeightRangePlacement.triangle(VerticalAnchor.absolute(-64), VerticalAnchor.absolute(16))
        );
        List<PlacementModifier> orePlatinumSmallModifiers = OrePlacements.commonOrePlacement(
                5, HeightRangePlacement.uniform(VerticalAnchor.bottom(), VerticalAnchor.absolute(16)));

        PlacementUtils.register(context, ORE_PLATINUM_MIDDLE, orePlatinum, orePlatinumMiddleModifiers);
        PlacementUtils.register(context, ORE_PLATINUM_SMALL, orePlatinumSmall, orePlatinumSmallModifiers);
    }
}
