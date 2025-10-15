package net.mcreator.seulobatos.procedures;

import net.minecraft.world.level.LevelAccessor;

import net.mcreator.seulobatos.network.SeuLobatosModVariables;

public class GrumbleEntityDiesProcedure {
	public static void execute(LevelAccessor world) {
		SeuLobatosModVariables.WorldVariables.get(world).grumbles_spawned = SeuLobatosModVariables.WorldVariables.get(world).grumbles_spawned - 1;
		SeuLobatosModVariables.WorldVariables.get(world).syncData(world);
	}
}