package net.mcreator.seulobatos.block;

import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.Level;
import net.minecraft.core.BlockPos;

import net.mcreator.seulobatos.procedures.WitherSummonerBlockAddedProcedure;

public class WitherSummonerBlock extends Block {
	public WitherSummonerBlock(BlockBehaviour.Properties properties) {
		super(properties.sound(SoundType.HANGING_SIGN).strength(1f, 10f).instrument(NoteBlockInstrument.BASEDRUM));
	}

	@Override
	public int getLightBlock(BlockState state) {
		return 15;
	}

	@Override
	public void onPlace(BlockState blockstate, Level world, BlockPos pos, BlockState oldState, boolean moving) {
		super.onPlace(blockstate, world, pos, oldState, moving);
		WitherSummonerBlockAddedProcedure.execute(world, pos.getX(), pos.getY(), pos.getZ());
	}
}