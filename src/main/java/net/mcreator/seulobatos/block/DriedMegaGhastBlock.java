package net.mcreator.seulobatos.block;

import net.neoforged.neoforge.common.util.DeferredSoundType;

import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.BlockPos;

public class DriedMegaGhastBlock extends Block {
	public DriedMegaGhastBlock(BlockBehaviour.Properties properties) {
		super(properties.sound(new DeferredSoundType(1.0f, 1.0f, () -> BuiltInRegistries.SOUND_EVENT.getValue(ResourceLocation.parse("block.soul_soil.break")), () -> BuiltInRegistries.SOUND_EVENT.getValue(ResourceLocation.parse("block.wood.step")),
				() -> BuiltInRegistries.SOUND_EVENT.getValue(ResourceLocation.parse("block.wood.place")), () -> BuiltInRegistries.SOUND_EVENT.getValue(ResourceLocation.parse("block.sculk.hit")),
				() -> BuiltInRegistries.SOUND_EVENT.getValue(ResourceLocation.parse("block.sculk.fall")))).strength(0f, 0.5f).noOcclusion().isRedstoneConductor((bs, br, bp) -> false));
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
		return Shapes.or(box(3, 0, 3, 13, 10, 13), box(0, 0, 5, 3, 1, 7), box(0, 0, 9, 3, 1, 11), box(13, 0, 5, 16, 1, 7), box(13, 0, 9, 16, 1, 11), box(9, 0, 13, 11, 1, 16), box(5, 0, 13, 7, 1, 16), box(2, 2, 9, 3, 4, 15), box(2, 7, 9, 3, 9, 15),
				box(13, 7, 9, 14, 9, 15), box(13, 2, 9, 14, 4, 15));
	}
}