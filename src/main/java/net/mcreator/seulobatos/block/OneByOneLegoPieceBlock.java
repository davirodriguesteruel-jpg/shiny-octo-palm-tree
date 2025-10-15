package net.mcreator.seulobatos.block;

import net.neoforged.neoforge.common.util.DeferredSoundType;

import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.FallingBlock;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.entity.Entity;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.BlockPos;

import net.mcreator.seulobatos.procedures.OneByOneLegoPieceEntityWalksOnTheBlockProcedure;
import net.mcreator.seulobatos.procedures.CaseohtickupdateProcedure;

import com.mojang.serialization.MapCodec;

public class OneByOneLegoPieceBlock extends FallingBlock {
	public static final MapCodec<OneByOneLegoPieceBlock> CODEC = simpleCodec(OneByOneLegoPieceBlock::new);

	public MapCodec<OneByOneLegoPieceBlock> codec() {
		return CODEC;
	}

	public OneByOneLegoPieceBlock(BlockBehaviour.Properties properties) {
		super(properties
				.sound(new DeferredSoundType(1.0f, 1.0f, () -> BuiltInRegistries.SOUND_EVENT.getValue(ResourceLocation.parse("block.metal.break")), () -> BuiltInRegistries.SOUND_EVENT.getValue(ResourceLocation.parse("block.metal.step")),
						() -> BuiltInRegistries.SOUND_EVENT.getValue(ResourceLocation.parse("block.anvil.place")), () -> BuiltInRegistries.SOUND_EVENT.getValue(ResourceLocation.parse("block.metal.hit")),
						() -> BuiltInRegistries.SOUND_EVENT.getValue(ResourceLocation.parse("block.anvil.fall"))))
				.strength(3000f).requiresCorrectToolForDrops().noOcclusion().isRedstoneConductor((bs, br, bp) -> false).instrument(NoteBlockInstrument.BASEDRUM));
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
		return Shapes.or(box(4, 0, 4, 12, 8, 12), box(9, 8, 5, 11, 10, 7), box(9, 8, 9, 11, 10, 11), box(5, 8, 9, 7, 10, 11), box(5, 8, 5, 7, 10, 7));
	}

	@Override
	public void onPlace(BlockState blockstate, Level world, BlockPos pos, BlockState oldState, boolean moving) {
		super.onPlace(blockstate, world, pos, oldState, moving);
		CaseohtickupdateProcedure.execute(world, pos.getX(), pos.getY(), pos.getZ());
	}

	@Override
	public void stepOn(Level world, BlockPos pos, BlockState blockstate, Entity entity) {
		super.stepOn(world, pos, blockstate, entity);
		OneByOneLegoPieceEntityWalksOnTheBlockProcedure.execute(world, entity);
	}
}