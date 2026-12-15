package net.renextraitems.client.data;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricDynamicRegistryProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import org.jetbrains.annotations.NotNull;

import java.util.concurrent.CompletableFuture;

public class ModDynamicRegistryProvider extends FabricDynamicRegistryProvider {
    public ModDynamicRegistryProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected void configure(HolderLookup.Provider registries, Entries entries) {
//        entries.addAll(registries.lookupOrThrow(Registries.DIMENSION_TYPE));
//        entries.addAll(registries.lookupOrThrow(Registries.LEVEL_STEM));
//        entries.addAll(registries.lookupOrThrow(Registries.NOISE_SETTINGS));
//        entries.addAll(registries.lookupOrThrow(Registries.DENSITY_FUNCTION));
//        entries.addAll(registries.lookupOrThrow(Registries.MATERIAL_RULE));
        entries.addAll(registries.lookupOrThrow(Registries.BIOME));
        entries.addAll(registries.lookupOrThrow(Registries.FEATURE));
        entries.addAll(registries.lookupOrThrow(Registries.PLACED_FEATURE));
        entries.addAll(registries.lookupOrThrow(Registries.STRUCTURE));
        entries.addAll(registries.lookupOrThrow(Registries.ENCHANTMENT));
    }

    @NotNull
    @Override
    public String getName() {
        return "Registry Provider";
    }
}
