package net.mcreator.seulobatos.block;

import net.minecraft.world.level.material.PushReaction;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.Level;
import net.minecraft.world.entity.Entity;
import net.minecraft.core.BlockPos;

import net.mcreator.seulobatos.procedures.SeekfluidMobplayerCollidesBlockProcedure;
import net.mcreator.seulobatos.init.SeuLobatosModFluids;

public class SeekfluidBlock extends LiquidBlock {
	public SeekfluidBlock(BlockBehaviour.Properties properties) {
		super(SeuLobatosModFluids.SEEKFLUID.get(), properties.mapColor(MapColor.FIRE).strength(100f).noCollission().noLootTable().liquid().pushReaction(PushReaction.DESTROY).sound(SoundType.EMPTY).replaceable());
	}

	@Override
	public void entityInside(BlockState blockstate, Level world, BlockPos pos, Entity entity) {
		super.entityInside(blockstate, world, pos, entity);
		SeekfluidMobplayerCollidesBlockProcedure.execute(world, entity);
	}
}