package net.renextraitems.client.data.tags;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.EnchantmentTags;
import net.minecraft.world.item.enchantment.Enchantment;
import net.renextraitems.item.enchantment.ModEnchantments;

import java.util.concurrent.CompletableFuture;

public class ModEnchantmentTagProvider extends FabricTagsProvider<Enchantment> {
    public ModEnchantmentTagProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, Registries.ENCHANTMENT, registriesFuture);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        builder(EnchantmentTags.TREASURE)
                .add(
                        ModEnchantments.WITHERING,
                        ModEnchantments.RAZOR,
                        ModEnchantments.ERUPTION,
                        ModEnchantments.NATURAL_MENDING,
                        ModEnchantments.BURIED_CURSE

                );
//        builder(EnchantmentTags.NON_TREASURE)
//                .add(
//                );
        builder(EnchantmentTags.CURSE)
                .add(
                        ModEnchantments.BURIED_CURSE
                );

        builder(EnchantmentTags.DAMAGE_EXCLUSIVE)
                .add(
                        ModEnchantments.RAZOR
                );
        builder(EnchantmentTags.RIPTIDE_EXCLUSIVE)
                .add(
                        ModEnchantments.ERUPTION
                );
        builder(EnchantmentTags.ON_RANDOM_LOOT)
                .add(
                        ModEnchantments.BURIED_CURSE
                );
        builder(EnchantmentTags.ON_MOB_SPAWN_EQUIPMENT)
                .add(
                        ModEnchantments.BURIED_CURSE
                );
    }
}
