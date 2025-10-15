package net.mcreator.seulobatos.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.core.BlockPos;

import net.mcreator.seulobatos.init.SeuLobatosModBlocks;

public class LiquidoengineBlockDestroyedByPlayerProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z) {
		world.setBlock(BlockPos.containing(x, y, z), SeuLobatosModBlocks.LIQUIDO_RADIOTIVO_E_IRRADIADO.get().defaultBlockState(), 3);
	}
}