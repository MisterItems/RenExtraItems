package net.renextraitems.item;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.JukeboxSong;
import net.minecraft.world.item.equipment.trim.TrimPattern;
import net.minecraft.world.level.block.entity.DecoratedPotPattern;
import net.renextraitems.RenExtraItems;

public class ModItemIds {

    public static final ResourceKey<Item> RAW_PLATINUM = create("raw_platinum");
    public static final ResourceKey<Item> PLATINUM_INGOT = create("platinum_ingot");
    public static final ResourceKey<Item> PLATINUM_NUGGET = create("platinum_nugget");
    public static final ResourceKey<Item> PLATINUM_ROD = create("platinum_rod");
    public static final ResourceKey<Item> PLATINUM_SWORD = create("platinum_sword");
    public static final ResourceKey<Item> PLATINUM_SHOVEL = create("platinum_shovel");
    public static final ResourceKey<Item> PLATINUM_PICKAXE = create("platinum_pickaxe");
    public static final ResourceKey<Item> PLATINUM_AXE = create("platinum_axe");
    public static final ResourceKey<Item> PLATINUM_HOE = create("platinum_hoe");
    public static final ResourceKey<Item> PLATINUM_SPEAR = create("platinum_spear");

    public static final ResourceKey<Item> RAW_TIN = create("raw_tin");
    public static final ResourceKey<Item> TIN_INGOT = create("tin_ingot");
    public static final ResourceKey<Item> TIN_NUGGET = create("tin_nugget");

    public static final ResourceKey<Item> RAW_TITANIUM = create("raw_titanium");
    public static final ResourceKey<Item> TITANIUM_INGOT = create("titanium_ingot");
    public static final ResourceKey<Item> TITANIUM_NUGGET = create("titanium_nugget");

    public static final ResourceKey<Item> WOODEN_SHIV = create("wooden_shiv");
    public static final ResourceKey<Item> STONE_SHIV = create("stone_shiv");
    public static final ResourceKey<Item> COPPER_SHIV = create("copper_shiv");
    public static final ResourceKey<Item> GOLDEN_SHIV = create("golden_shiv");
    public static final ResourceKey<Item> IRON_SHIV = create("iron_shiv");
    public static final ResourceKey<Item> PLATINUM_SHIV = create("platinum_shiv");
    public static final ResourceKey<Item> DIAMOND_SHIV = create("diamond_shiv");
    public static final ResourceKey<Item> NETHERITE_SHIV = create("netherite_shiv");


    private static ResourceKey<Item> create(final String name) {
        return ResourceKey.create(Registries.ITEM, RenExtraItems.id(name));
    }

    private static ResourceKey<Item> createPotterySherd(final ResourceKey<DecoratedPotPattern> sherd) {
        return sherd.dependent(Registries.ITEM, "_pottery_sherd");
    }

    private static ResourceKey<Item> createArmorTrimSmithingTemplate(final ResourceKey<TrimPattern> template) {
        return template.dependent(Registries.ITEM, "_armor_trim_smithing_template");
    }

    private static ResourceKey<Item> createMusicDisc(final ResourceKey<JukeboxSong> music) {
        return music.dependent(Registries.ITEM, path -> "music_disc_" + path);
    }

    private static ResourceKey<Item> createSpawnEgg(final ResourceKey<EntityType<?>> entity) {
        return entity.dependent(Registries.ITEM, "_spawn_egg");
    }
}
