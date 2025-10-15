package net.mcreator.seulobatos.block;

import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.Block;

public class EmograssBlock extends Block {
	public EmograssBlock(BlockBehaviour.Properties properties) {
		super(properties.sound(SoundType.GRASS).strength(0.6f));
	}

	@Override
	public int getLightBlock(BlockState state) {
		return 15;
	}
}