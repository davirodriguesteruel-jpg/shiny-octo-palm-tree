package net.mcreator.seulobatos.block;

import net.minecraft.world.level.block.state.properties.WoodType;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.FenceGateBlock;

public class SwaggiestfencegateeverBlock extends FenceGateBlock {
	public SwaggiestfencegateeverBlock(BlockBehaviour.Properties properties) {
		super(WoodType.OAK, properties.sound(SoundType.NETHERITE_BLOCK).strength(50f, 1200f).noOcclusion().isRedstoneConductor((bs, br, bp) -> false).instrument(NoteBlockInstrument.BASEDRUM).forceSolidOn());
	}

	@Override
	public int getLightBlock(BlockState state) {
		return 0;
	}
}