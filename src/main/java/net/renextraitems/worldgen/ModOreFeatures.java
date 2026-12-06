package net.renextraitems.worldgen;

import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.data.worldgen.features.OreFeatures;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.levelgen.feature.BlockReplacement;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.OreFeature;
import net.renextraitems.block.ModBlocks;

import java.util.List;

public class ModOreFeatures {
    public static final ResourceKey<Feature> ORE_PLATINUM = ModFeatures.createKey("ore_platinum");
    public static final ResourceKey<Feature> ORE_PLATINUM_SMALL = ModFeatures.createKey("ore_platinum_small");

    public static void bootstrap(final BootstrapContext<Feature> context) {
        List<BlockReplacement> orePlatinumTargetList = OreFeatures.oreTargetList(ModBlocks.PLATINUM_ORE, ModBlocks.DEEPSLATE_PLATINUM_ORE);
        OreFeature orePlatinumFeature = new OreFeature(orePlatinumTargetList, 8);
        OreFeature orePlatinumSmallFeature = new OreFeature(orePlatinumTargetList, 5);
        context.register(ORE_PLATINUM, orePlatinumFeature);
        context.register(ORE_PLATINUM_SMALL, orePlatinumSmallFeature);
    }
}
