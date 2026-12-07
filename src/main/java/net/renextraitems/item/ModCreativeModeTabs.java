package net.renextraitems.item;

import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.renextraitems.RenExtraItems;

public class ModCreativeModeTabs {
    public static final ResourceKey<CreativeModeTab> REN_EXTRA_ITEMS_KEY = ResourceKey.create(BuiltInRegistries.CREATIVE_MODE_TAB.key(), RenExtraItems.id("renextraitems"));

    public static final CreativeModeTab REN_EXTRA_ITEMS = register(REN_EXTRA_ITEMS_KEY,
            FabricCreativeModeTab.builder()
                    .title(Component.translatable("renextraitems.renextraitems"))
                    .icon(() -> new ItemStack(ModItems.PLATINUM_INGOT))
                    .displayItems((context, output) -> {
                        output.accept(ModItems.RAW_PLATINUM);
                        output.accept(ModItems.PLATINUM_INGOT);
                        output.accept(ModItems.PLATINUM_NUGGET);
                        output.accept(ModItems.PLATINUM_ORE);
                        output.accept(ModItems.DEEPSLATE_PLATINUM_ORE);
                        output.accept(ModItems.RAW_PLATINUM_BLOCK);
                        output.accept(ModItems.PLATINUM_BLOCK);

                        output.accept(ModItems.RAW_TIN);
                        output.accept(ModItems.TIN_INGOT);
                        output.accept(ModItems.TIN_NUGGET);
                        output.accept(ModItems.TIN_ORE);
                        output.accept(ModItems.DEEPSLATE_TIN_ORE);
                        output.accept(ModItems.RAW_TIN_BLOCK);
                        output.accept(ModItems.TIN_BLOCK);

                        output.accept(ModItems.RAW_TITANIUM);
                        output.accept(ModItems.TITANIUM_INGOT);
                        output.accept(ModItems.TITANIUM_NUGGET);
                        output.accept(ModItems.TITANIUM_ORE);
                        output.accept(ModItems.DEEPSLATE_TITANIUM_ORE);
                        output.accept(ModItems.RAW_TITANIUM_BLOCK);
                        output.accept(ModItems.TITANIUM_BLOCK);

                        output.accept(ModItems.PLATINUM_SWORD);
                        output.accept(ModItems.PLATINUM_PICKAXE);
                        output.accept(ModItems.PLATINUM_AXE);
                        output.accept(ModItems.PLATINUM_SHOVEL);
                        output.accept(ModItems.PLATINUM_HOE);
                        output.accept(ModItems.PLATINUM_SPEAR);

                        output.accept(ModItems.WOODEN_SHIV);
                        output.accept(ModItems.STONE_SHIV);
                        output.accept(ModItems.COPPER_SHIV);
                        output.accept(ModItems.IRON_SHIV);
                        output.accept(ModItems.GOLDEN_SHIV);
                        output.accept(ModItems.PLATINUM_SHIV);
                        output.accept(ModItems.DIAMOND_SHIV);
                        output.accept(ModItems.NETHERITE_SHIV);
                    })
                    .build()

    );

    public static CreativeModeTab register(ResourceKey<CreativeModeTab> key, CreativeModeTab tab) {
        return Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, key, tab);
    }

    public static void init() {
    }
}
