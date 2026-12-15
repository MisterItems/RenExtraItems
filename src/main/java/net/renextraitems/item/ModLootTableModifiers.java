package net.renextraitems.item;

import net.fabricmc.fabric.api.loot.v3.LootTableEvents;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.util.random.WeightedList;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.level.storage.loot.BuiltInLootTables;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.SetEnchantmentsFunction;
import net.minecraft.world.level.storage.loot.predicates.LootItemRandomChanceCondition;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProvider;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;
import net.renextraitems.item.enchantment.ModEnchantments;

public class ModLootTableModifiers {
    public static void init() {
        LootTableEvents.MODIFY.register((key, tableBuilder, source, lookopProvider) -> {
            Holder<Enchantment> eruption = lookopProvider
                    .lookupOrThrow(Registries.ENCHANTMENT)
                    .getOrThrow(ModEnchantments.ERUPTION);

            if (!BuiltInLootTables.NETHER_BRIDGE.equals(key)) return;

            tableBuilder.withPool(LootPool.lootPool()
                    .setRolls(ContextIntProviders.exactly(1))
                    .when(LootItemRandomChanceCondition.randomChance(0.75F))
                    .add(LootItem.lootTableItem(Items.ENCHANTED_BOOK)
                            .apply(new SetEnchantmentsFunction.Builder()
                                    .withEnchantment(eruption, ContextIntProviders.weighted(WeightedList.<Holder<ContextIntProvider>>builder()
                                            .add(ContextIntProviders.exactly(1), 75)
                                            .add(ContextIntProviders.exactly(2), 20)
                                            .add(ContextIntProviders.exactly(3), 5)
                                            .build())))));
        });
    }
}