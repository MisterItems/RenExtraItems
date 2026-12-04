package net.renextraitems;

import net.fabricmc.api.ModInitializer;
import net.minecraft.resources.Identifier;
import net.renextraitems.block.ModBlocks;
import net.renextraitems.block.entity.ModBlockEntities;
import net.renextraitems.entity.ModEntities;
import net.renextraitems.item.ModItems;
import net.renextraitems.worldgen.ModFeatureTypes;

public class RenExtraItems implements ModInitializer {
    public static final String MOD_ID = "renextraitems";

    @Override
    public void onInitialize() {
        ModBlocks.init();
        ModBlockEntities.init();
        ModItems.init();
        ModEntities.init();
        ModFeatureTypes.initAndRegister();
    }

    public static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(MOD_ID, path);
    }
}
