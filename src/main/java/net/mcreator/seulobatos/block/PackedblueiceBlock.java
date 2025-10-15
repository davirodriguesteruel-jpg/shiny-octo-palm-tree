package net.mcreator.seulobatos.block;

import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.Block;

public class PackedblueiceBlock extends Block {
	public PackedblueiceBlock(BlockBehaviour.Properties properties) {
		super(properties.sound(SoundType.GLASS).strength(15f, 20f).requiresCorrectToolForDrops().friction(1f).instrument(NoteBlockInstrument.BASEDRUM));
	}

	@Override
	public int getLightBlock(BlockState state) {
		return 15;
	}
}