package net.mcreator.seulobatos.block;

import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.Level;
import net.minecraft.core.BlockPos;

import net.mcreator.seulobatos.procedures.Thermoppenhimeraereav2Procedure;

public class ThermoppenhimeraereaBlock extends Block {
	public ThermoppenhimeraereaBlock(BlockBehaviour.Properties properties) {
		super(properties.sound(SoundType.GRASS).strength(0f, 10f).instrument(NoteBlockInstrument.BASEDRUM));
	}

	@Override
	public int getLightBlock(BlockState state) {
		return 15;
	}

	@Override
	public void onPlace(BlockState blockstate, Level world, BlockPos pos, BlockState oldState, boolean moving) {
		super.onPlace(blockstate, world, pos, oldState, moving);
		Thermoppenhimeraereav2Procedure.execute(world, pos.getX(), pos.getY(), pos.getZ());
	}
}