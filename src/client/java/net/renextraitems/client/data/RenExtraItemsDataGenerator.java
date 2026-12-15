package net.renextraitems.client.data;

import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.Registries;
import net.renextraitems.client.data.tags.ModBlockTagProvider;
import net.renextraitems.client.data.tags.ModDamageTypeTagProvider;
import net.renextraitems.client.data.tags.ModEnchantmentTagProvider;
import net.renextraitems.client.data.tags.ModItemTagProvider;
import net.renextraitems.item.enchantment.ModEnchantments;
import net.renextraitems.worldgen.ModBiomes;
import net.renextraitems.worldgen.ModFeatures;
import net.renextraitems.worldgen.ModPlacements;
import net.renextraitems.worldgen.ModStructures;

public class RenExtraItemsDataGenerator implements DataGeneratorEntrypoint {
    @Override
    public void onInitializeDataGenerator(FabricDataGenerator generator) {
        FabricDataGenerator.Pack pack = generator.createPack();
        pack.addProvider(ModDynamicRegistryProvider::new);
        pack.addProvider(ModModelProvider::new);
        pack.addProvider(ModBlockLootProvider::new);
        pack.addProvider(ModRecipeProvider::new);
        ModBlockTagProvider blockTagProvider = pack.addProvider(ModBlockTagProvider::new);
        pack.addProvider((output, lookup) -> new ModItemTagProvider(output, lookup, blockTagProvider));
        pack.addProvider(ModEnchantmentTagProvider::new);
        pack.addProvider(ModDamageTypeTagProvider::new);
        pack.addProvider(ModLanguageProvider::new);
        pack.addProvider((FabricDataGenerator.Pack.Factory<ModEquipmentAssetProvider>) ModEquipmentAssetProvider::new);
    }

    @Override
    public void buildRegistry(RegistrySetBuilder builder) {
//        builder.add(Registries.DIMENSION_TYPE, ModDimensionTypes::bootstrap);
//        builder.add(Registries.LEVEL_STEM, ModLevelStem::bootstrap);
//        builder.add(Registries.NOISE_SETTINGS, ModNoiseGeneratorSettings::bootstrap);
//        builder.add(Registries.DENSITY_FUNCTION, ModNoiseRouterData::bootstrap);
//        builder.add(Registries.MATERIAL_RULE, DeepestVoidMaterialRules::bootstrap);
        builder.add(Registries.BIOME, ModBiomes::bootstrap);
        builder.add(Registries.FEATURE, ModFeatures::bootstrap);
        builder.add(Registries.PLACED_FEATURE, ModPlacements::bootstrap);
        builder.add(Registries.STRUCTURE, ModStructures::bootstrap);
        builder.add(Registries.ENCHANTMENT, ModEnchantments::bootstrap);
    }
}
