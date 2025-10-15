package net.mcreator.seulobatos.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.Entity;

import net.mcreator.seulobatos.network.SeuLobatosModVariables;

public class GrumbleOnInitialEntitySpawnProcedure {
	public static void execute(LevelAccessor world, Entity entity) {
		if (entity == null)
			return;
		if (SeuLobatosModVariables.WorldVariables.get(world).grumbles_spawned == 3) {
			if (!entity.level().isClientSide())
				entity.discard();
		} else {
			SeuLobatosModVariables.WorldVariables.get(world).grumbles_spawned = SeuLobatosModVariables.WorldVariables.get(world).grumbles_spawned + 1;
			SeuLobatosModVariables.WorldVariables.get(world).syncData(world);
		}
	}
}