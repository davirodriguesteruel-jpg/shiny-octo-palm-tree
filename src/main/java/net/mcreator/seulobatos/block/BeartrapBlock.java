package net.mcreator.seulobatos.block;

import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.entity.Entity;
import net.minecraft.core.BlockPos;

import net.mcreator.seulobatos.procedures.BeartrapEntityWalksOnTheBlockProcedure;

public class BeartrapBlock extends Block {
	public BeartrapBlock(BlockBehaviour.Properties properties) {
		super(properties.sound(SoundType.METAL).strength(5f, 6f).requiresCorrectToolForDrops().noOcclusion().isRedstoneConductor((bs, br, bp) -> false).instrument(NoteBlockInstrument.BASEDRUM));
	}

	@Override
	public boolean propagatesSkylightDown(BlockState state) {
		return true;
	}

	@Override
	public int getLightBlock(BlockState state) {
		return 0;
	}

	@Override
	public VoxelShape getVisualShape(BlockState state, BlockGetter world, BlockPos pos, CollisionContext context) {
		return Shapes.empty();
	}

	@Override
	public VoxelShape getShape(BlockState state, BlockGetter world, BlockPos pos, CollisionContext context) {
		return Shapes.or(box(5, 0, 5, 11, 1, 11), box(2, 0, 0, 14, 1, 1), box(2, 0, 15, 14, 1, 16), box(1, 0, 1, 2, 1, 2), box(1, 0, 14, 2, 1, 15), box(14, 0, 1, 15, 1, 2), box(14, 0, 14, 15, 1, 15), box(12, 1, 15, 13, 2, 16),
				box(10, 1, 15, 11, 2, 16), box(8, 1, 15, 9, 2, 16), box(6, 1, 15, 7, 2, 16), box(4, 1, 15, 5, 2, 16), box(2, 1, 15, 3, 2, 16), box(0, 1, 12, 1, 2, 13), box(0, 1, 10, 1, 2, 11), box(0, 1, 6, 1, 2, 7), box(0, 1, 8, 1, 2, 9),
				box(0, 1, 2, 1, 2, 3), box(0, 1, 4, 1, 2, 5), box(15, 1, 2, 16, 2, 3), box(15, 1, 4, 16, 2, 5), box(15, 1, 12, 16, 2, 13), box(15, 1, 10, 16, 2, 11), box(15, 1, 8, 16, 2, 9), box(15, 1, 6, 16, 2, 7), box(2, 1, 0, 3, 2, 1),
				box(12, 1, 0, 13, 2, 1), box(10, 1, 0, 11, 2, 1), box(8, 1, 0, 9, 2, 1), box(6, 1, 0, 7, 2, 1), box(4, 1, 0, 5, 2, 1), box(15, 0, 2, 16, 1, 14), box(0, 0, 2, 1, 1, 14), box(1, 0, 7, 5, 1, 9), box(11, 0, 7, 15, 1, 9));
	}

	@Override
	public void entityInside(BlockState blockstate, Level world, BlockPos pos, Entity entity) {
		super.entityInside(blockstate, world, pos, entity);
		BeartrapEntityWalksOnTheBlockProcedure.execute(world, pos.getX(), pos.getY(), pos.getZ(), entity);
	}

	@Override
	public void stepOn(Level world, BlockPos pos, BlockState blockstate, Entity entity) {
		super.stepOn(world, pos, blockstate, entity);
		BeartrapEntityWalksOnTheBlockProcedure.execute(world, pos.getX(), pos.getY(), pos.getZ(), entity);
	}
}