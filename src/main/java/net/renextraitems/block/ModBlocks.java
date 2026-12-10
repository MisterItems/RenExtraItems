package net.renextraitems.block;

import net.minecraft.util.valueproviders.ConstantInt;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.DropExperienceBlock;
import net.minecraft.world.level.block.sounds.BlockSoundSets;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.material.MapColor;

import static net.minecraft.world.level.block.Blocks.register;

public class ModBlocks {
    public static final Block PLATINUM_ORE = register(
            ModBlockItemIds.PLATINUM_ORE,
            p -> new DropExperienceBlock(ConstantInt.of(0), p),
            BlockBehaviour.Properties.of().mapColor(MapColor.STONE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(3.5F, 3.0F)
    );
    public static final Block DEEPSLATE_PLATINUM_ORE = register(
            ModBlockItemIds.DEEPSLATE_PLATINUM_ORE,
            p -> new DropExperienceBlock(ConstantInt.of(0), p),
            BlockBehaviour.Properties.ofLegacyCopy(PLATINUM_ORE).mapColor(MapColor.DEEPSLATE).strength(5F, 3.0F).sound(BlockSoundSets.DEEPSLATE)
    );
    public static final Block PLATINUM_BLOCK = register(
            ModBlockItemIds.PLATINUM_BLOCK,
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.METAL)
                    .instrument(NoteBlockInstrument.IRON_XYLOPHONE)
                    .requiresCorrectToolForDrops()
                    .strength(5.5F, 6.0F)
                    .sound(BlockSoundSets.IRON)
    );
    public static final Block RAW_PLATINUM_BLOCK = register(
            ModBlockItemIds.RAW_PLATINUM_BLOCK,
            BlockBehaviour.Properties.of().mapColor(MapColor.RAW_IRON).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(5.5F, 6.0F)
    );

    public static final Block TIN_ORE = register(
            ModBlockItemIds.TIN_ORE,
            p -> new DropExperienceBlock(ConstantInt.of(0), p),
            BlockBehaviour.Properties.of().mapColor(MapColor.STONE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(3.0F, 3.0F)
    );
    public static final Block DEEPSLATE_TIN_ORE = register(
            ModBlockItemIds.DEEPSLATE_TIN_ORE,
            p -> new DropExperienceBlock(ConstantInt.of(0), p),
            BlockBehaviour.Properties.ofLegacyCopy(TIN_ORE).mapColor(MapColor.DEEPSLATE).strength(5F, 3.5F).sound(BlockSoundSets.DEEPSLATE)
    );
    public static final Block TIN_BLOCK = register(
            ModBlockItemIds.TIN_BLOCK,
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.METAL)
                    .instrument(NoteBlockInstrument.IRON_XYLOPHONE)
                    .requiresCorrectToolForDrops()
                    .strength(4.0F, 6.0F)
                    .sound(BlockSoundSets.IRON)
    );
    public static final Block RAW_TIN_BLOCK = register(
            ModBlockItemIds.RAW_TIN_BLOCK,
            BlockBehaviour.Properties.of().mapColor(MapColor.RAW_IRON).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(4.0F, 6.0F)
    );

    public static final Block TITANIUM_ORE = register(
            ModBlockItemIds.TITANIUM_ORE,
            p -> new DropExperienceBlock(ConstantInt.of(0), p),
            BlockBehaviour.Properties.of().mapColor(MapColor.STONE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(20.0F, 3.0F)
    );
    public static final Block DEEPSLATE_TITANIUM_ORE = register(
            ModBlockItemIds.DEEPSLATE_TITANIUM_ORE,
            p -> new DropExperienceBlock(ConstantInt.of(0), p),
            BlockBehaviour.Properties.ofLegacyCopy(TITANIUM_ORE).mapColor(MapColor.DEEPSLATE).strength(50.0F, 3.0F).sound(BlockSoundSets.DEEPSLATE)
    );
    public static final Block TITANIUM_BLOCK = register(
            ModBlockItemIds.TITANIUM_BLOCK,
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.METAL)
                    .instrument(NoteBlockInstrument.IRON_XYLOPHONE)
                    .requiresCorrectToolForDrops()
                    .strength(50.0F, 6.0F)
                    .sound(BlockSoundSets.IRON)
    );
    public static final Block RAW_TITANIUM_BLOCK = register(
            ModBlockItemIds.RAW_TITANIUM_BLOCK,
            BlockBehaviour.Properties.of().mapColor(MapColor.RAW_IRON).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(50.0F, 6.0F)
    );

    public static void init() {
    }
}
