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

import net.mcreator.seulobatos.procedures.LiquidoSupertoxicoMobplayerCollidesBlockProcedure;
import net.mcreator.seulobatos.init.SeuLobatosModFluids;

public class LiquidoSupertoxicoBlock extends LiquidBlock {
	public LiquidoSupertoxicoBlock(BlockBehaviour.Properties properties) {
		super(SeuLobatosModFluids.LIQUIDO_SUPERTOXICO.get(), properties.mapColor(MapColor.FIRE).strength(1200f).hasPostProcess((bs, br, bp) -> true).emissiveRendering((bs, br, bp) -> true).noCollission().noLootTable().liquid()
				.pushReaction(PushReaction.DESTROY).sound(SoundType.EMPTY).replaceable());
	}

	@Override
	public void entityInside(BlockState blockstate, Level world, BlockPos pos, Entity entity) {
		super.entityInside(blockstate, world, pos, entity);
		LiquidoSupertoxicoMobplayerCollidesBlockProcedure.execute(entity);
	}
}