package net.renextraitems.worldgen;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.renextraitems.RenExtraItems;

public class ModFeatureTypes {
    public static void initAndRegister() {

    }

    public static void register(String name, MapCodec<? extends Feature> codec) {
        Registry.register(BuiltInRegistries.FEATURE_TYPE, RenExtraItems.id(name), codec);
    }
}
