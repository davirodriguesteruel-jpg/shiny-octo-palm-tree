package net.mcreator.seulobatos.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.core.BlockPos;

import net.mcreator.seulobatos.init.SeuLobatosModBlocks;

public class Lobataldebris4BlockDestroyedByPlayerProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z) {
		world.setBlock(BlockPos.containing(x, y, z), SeuLobatosModBlocks.LOBATALDEBRIS.get().defaultBlockState(), 3);
	}
}