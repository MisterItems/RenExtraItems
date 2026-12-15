package net.renextraitems.item.enchantment;

import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.enchantment.LevelBasedValue;

public class ModEnchantmentEffects {

    // The value is the damage multiplier applied to the original hit
    public static final DataComponentType<LevelBasedValue> RAZOR = Registry.register(
            BuiltInRegistries.ENCHANTMENT_EFFECT_COMPONENT_TYPE,
            Identifier.fromNamespaceAndPath("renextraitems", "razor"),
            DataComponentType.<LevelBasedValue>builder()
                    .persistent(LevelBasedValue.CODEC)
                    .build()
    );

    // Calling this loads the class, which registers the component
    public static void init() {
    }
}