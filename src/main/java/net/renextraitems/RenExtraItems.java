package net.renextraitems;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.renextraitems.block.ModBlocks;
import net.renextraitems.block.entity.ModBlockEntities;
import net.renextraitems.entity.ModEntities;
import net.renextraitems.item.ModCreativeModeTabs;
import net.renextraitems.item.ModItems;
import net.renextraitems.item.ModLootTableModifiers;
import net.renextraitems.item.enchantment.ModEnchantmentEffects;
import net.renextraitems.item.enchantment.RazorHandler;
import net.renextraitems.worldgen.ModFeatureTypes;
import net.renextraitems.worldgen.ModOrePlacements;

public class RenExtraItems implements ModInitializer {
    public static final String MOD_ID = "renextraitems";

    @Override
    public void onInitialize() {
        ModBlocks.init();
        ModBlockEntities.init();
        ModItems.init();
        ModEntities.init();
        ModFeatureTypes.initAndRegister();
        ModCreativeModeTabs.init();
        ModEnchantmentEffects.init();
        RazorHandler.init();
        ModLootTableModifiers.init();

        BiomeModifications.addFeature(BiomeSelectors.foundInOverworld(),
                GenerationStep.Decoration.UNDERGROUND_ORES,
                ModOrePlacements.ORE_PLATINUM_MIDDLE);
        BiomeModifications.addFeature(BiomeSelectors.foundInOverworld(),
                GenerationStep.Decoration.UNDERGROUND_ORES,
                ModOrePlacements.ORE_PLATINUM_SMALL);

        BiomeModifications.addFeature(BiomeSelectors.foundInOverworld(),
                GenerationStep.Decoration.UNDERGROUND_ORES,
                ModOrePlacements.ORE_TIN_MIDDLE);
        BiomeModifications.addFeature(BiomeSelectors.foundInOverworld(),
                GenerationStep.Decoration.UNDERGROUND_ORES,
                ModOrePlacements.ORE_TIN_SMALL);

        BiomeModifications.addFeature(BiomeSelectors.foundInOverworld(),
                GenerationStep.Decoration.UNDERGROUND_ORES,
                ModOrePlacements.ORE_TITANIUM);
    }

    public static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(MOD_ID, path);
    }
}
