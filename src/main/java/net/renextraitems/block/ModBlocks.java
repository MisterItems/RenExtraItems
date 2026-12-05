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

    public static void init() {
    }
}
