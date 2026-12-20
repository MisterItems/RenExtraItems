package net.renextraitems.item.enchantment;

import net.minecraft.advancements.predicates.DamageSourcePredicate;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.HolderSet;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.EnchantmentTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.enchantment.*;
import net.minecraft.world.item.enchantment.effects.AddValue;
import net.minecraft.world.item.enchantment.effects.ApplyMobEffect;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.storage.loot.predicates.DamageSourceCondition;
import net.renextraitems.ModItemTags;
import net.renextraitems.RenExtraItems;

import java.util.List;

public class ModEnchantments {
    public static final ResourceKey<Enchantment> WITHERING = key("withering");
    public static final ResourceKey<Enchantment> RAZOR = key("razor");
    public static final ResourceKey<Enchantment> ERUPTION = key("eruption");
    public static final ResourceKey<Enchantment> NATURAL_MENDING = key("natural_mending");

    public static final ResourceKey<Enchantment> BURIED_CURSE = key("buried_curse");

    public static void bootstrap(final BootstrapContext<Enchantment> context) {
        HolderGetter<DamageType> damageTypes = context.lookup(Registries.DAMAGE_TYPE);
        HolderGetter<Enchantment> enchantments = context.lookup(Registries.ENCHANTMENT);
        HolderGetter<Item> items = context.lookup(Registries.ITEM);
        HolderGetter<Block> blocks = context.lookup(Registries.BLOCK);
        HolderGetter<EntityType<?>> entityTypes = context.lookup(Registries.ENTITY_TYPE);

        register(
                context,
                WITHERING,
                Enchantment.enchantment(
                                Enchantment.definition(
                                        items.getOrThrow(ItemTags.SWORDS),
                                        1,
                                        3,
                                        Enchantment.dynamicCost(99, 99),
                                        Enchantment.dynamicCost(99, 99),
                                        6,
                                        EquipmentSlotGroup.MAINHAND
                                )
                        )
                        .withEffect(
                                EnchantmentEffectComponents.POST_ATTACK,
                                EnchantmentTarget.ATTACKER,
                                EnchantmentTarget.VICTIM,
                                new ApplyMobEffect(
                                        HolderSet.direct(MobEffects.WITHER),
                                        LevelBasedValue.perLevel(5.0F, 1.0F),
                                        LevelBasedValue.perLevel(5.0F, 1.0F),
                                        LevelBasedValue.perLevel(0.0F, 1.0F),
                                        LevelBasedValue.perLevel(0.0F, 1.0F)
                                ),
                                DamageSourceCondition.hasDamageSource(
                                        DamageSourcePredicate.Builder.damageType().isDirect(true)
                                )
                        )
                        .exclusiveWith(HolderSet.direct(enchantments.getOrThrow(Enchantments.FIRE_ASPECT)))
        );
        register(
                context,
                RAZOR,
                Enchantment.enchantment(
                                Enchantment.definition(
                                        items.getOrThrow(ItemTags.WEAPON_ENCHANTABLE),
                                        1,
                                        5,
                                        Enchantment.dynamicCost(99, 99),
                                        Enchantment.dynamicCost(99, 99),
                                        10,
                                        EquipmentSlotGroup.MAINHAND
                                )
                        )
                        .withSpecialEffect(
                                ModEnchantmentEffects.RAZOR,
                                LevelBasedValue.perLevel(0.5F)
                        )
                        .exclusiveWith(enchantments.getOrThrow(EnchantmentTags.DAMAGE_EXCLUSIVE))
        );
        register(
                context,
                ERUPTION,
                Enchantment.enchantment(
                                Enchantment.definition(
                                        items.getOrThrow(ItemTags.TRIDENT_ENCHANTABLE),
                                        2,
                                        3,
                                        Enchantment.dynamicCost(99, 99),
                                        Enchantment.constantCost(99),
                                        4,
                                        EquipmentSlotGroup.HAND
                                )
                        )
                        .exclusiveWith(enchantments.getOrThrow(EnchantmentTags.RIPTIDE_EXCLUSIVE))
                        .withSpecialEffect(EnchantmentEffectComponents.TRIDENT_SPIN_ATTACK_STRENGTH, new AddValue(LevelBasedValue.perLevel(1.5F, 0.75F)))
                        .withSpecialEffect(
                                EnchantmentEffectComponents.TRIDENT_SOUND, List.of(SoundEvents.TRIDENT_RIPTIDE_1, SoundEvents.TRIDENT_RIPTIDE_2, SoundEvents.TRIDENT_RIPTIDE_3)
                        )
        );
        register(
                context,
                BURIED_CURSE,
                Enchantment.enchantment(
                        Enchantment.definition(
                                items.getOrThrow(ModItemTags.MAINHAND_ENCHANTABLE),
                                1,
                                1,
                                Enchantment.constantCost(99),
                                Enchantment.constantCost(99),
                                2,
                                EquipmentSlotGroup.MAINHAND
                        )
                )
        );
        register(
                context,
                NATURAL_MENDING,
                Enchantment.enchantment(
                                Enchantment.definition(
                                        items.getOrThrow(ItemTags.DURABILITY_ENCHANTABLE),
                                        1,
                                        1,
                                        Enchantment.constantCost(99),
                                        Enchantment.constantCost(99),
                                        3,
                                        EquipmentSlotGroup.ANY
                                )
                        )
                        .exclusiveWith(HolderSet.direct(enchantments.getOrThrow(Enchantments.MENDING)))

        );
    }

    private static void register(final BootstrapContext<Enchantment> context, final ResourceKey<Enchantment> key, final Enchantment.Builder builder) {
        context.register(key, builder.build(key.identifier()));
    }

    private static ResourceKey<Enchantment> key(final String id) {
        return ResourceKey.create(Registries.ENCHANTMENT, RenExtraItems.id(id));
    }
}
