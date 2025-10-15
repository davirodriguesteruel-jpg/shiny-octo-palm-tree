package net.mcreator.seulobatos.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.Entity;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.core.BlockPos;

import net.mcreator.seulobatos.init.SeuLobatosModGameRules;
import net.mcreator.seulobatos.init.SeuLobatosModEntities;

public class StrongestmimosaOnInitialEntitySpawnProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z) {
		if ((world instanceof ServerLevel _serverLevelGR0 && _serverLevelGR0.getGameRules().getBoolean(SeuLobatosModGameRules.DOES_ZEUS_HAVE_BEEF_WITH_MIMOSAS)) == true) {
			if (world instanceof ServerLevel _level) {
				Entity entityToSpawn = SeuLobatosModEntities.ZEUS.get().spawn(_level, BlockPos.containing(x + 3, y, z), EntitySpawnReason.MOB_SUMMONED);
				if (entityToSpawn != null) {
					entityToSpawn.setDeltaMovement(0, 0, 0);
				}
			}
		}
	}
}