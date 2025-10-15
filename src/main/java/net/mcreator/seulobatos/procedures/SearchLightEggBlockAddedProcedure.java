package net.mcreator.seulobatos.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.Entity;
import net.minecraft.util.RandomSource;
import net.minecraft.util.Mth;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.core.BlockPos;

import net.mcreator.seulobatos.init.SeuLobatosModEntities;
import net.mcreator.seulobatos.init.SeuLobatosModBlocks;
import net.mcreator.seulobatos.SeuLobatosMod;

public class SearchLightEggBlockAddedProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z) {
		SeuLobatosMod.queueServerWork((int) Mth.nextDouble(RandomSource.create(), 2400, 6000), () -> {
			if ((world.getBlockState(BlockPos.containing(x, y, z))).getBlock() == SeuLobatosModBlocks.SEARCH_LIGHT_EGG.get()) {
				world.destroyBlock(BlockPos.containing(x, y, z), false);
				if (world instanceof ServerLevel _level) {
					Entity entityToSpawn = SeuLobatosModEntities.SEARCHLIGHTS_BABY.get().spawn(_level, BlockPos.containing(x, y, z), EntitySpawnReason.MOB_SUMMONED);
					if (entityToSpawn != null) {
						entityToSpawn.setDeltaMovement(0, 0, 0);
					}
				}
			}
		});
	}
}