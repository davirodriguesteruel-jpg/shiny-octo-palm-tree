package net.mcreator.seulobatos.block;

import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.InteractionResult;
import net.minecraft.core.Direction;
import net.minecraft.core.BlockPos;

import net.mcreator.seulobatos.procedures.JeffShopOnBlockRightClickedProcedure;

public class JeffShopBlock extends Block {
	public JeffShopBlock(BlockBehaviour.Properties properties) {
		super(properties.sound(SoundType.WOOD).strength(-1, 3600000).noOcclusion().isRedstoneConductor((bs, br, bp) -> false));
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
		return Shapes.or(box(-16, 0, 0, 32, 32, 16), box(-16, 0, -9, 32, 10, 0), box(21, 10, -9, 27, 12, -3), box(-12, 10, -8, -6, 12, -2), box(1, 10, -8, 7, 12, -2), box(12, 10, -9, 18, 12, -3), box(19, 12, -7, 20, 14, -6),
				box(15, 12, -6, 20, 14, -5), box(10, 12, -8, 15, 14, -3), box(2, 12, -11, 4, 14, -2), box(-0.5, 12, -14, 1.5, 14, -12), box(-4, 12, -8.8, -2, 14, -6.8), box(2, 12, -8.8, 4, 14, -6.8), box(0, 12, -6, 6, 14, -4),
				box(-0.5, 12, -5, 1.5, 14, -3), box(24, 12, -7, 26, 16, -5), box(-10, 12, -8, -6, 14, -2));
	}

	@Override
	public InteractionResult useWithoutItem(BlockState blockstate, Level world, BlockPos pos, Player entity, BlockHitResult hit) {
		super.useWithoutItem(blockstate, world, pos, entity, hit);
		int x = pos.getX();
		int y = pos.getY();
		int z = pos.getZ();
		double hitX = hit.getLocation().x;
		double hitY = hit.getLocation().y;
		double hitZ = hit.getLocation().z;
		Direction direction = hit.getDirection();
		JeffShopOnBlockRightClickedProcedure.execute(world, x, y, z, entity);
		return InteractionResult.SUCCESS;
	}
}