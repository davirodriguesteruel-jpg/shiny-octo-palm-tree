package net.mcreator.seulobatos.procedures;

import net.minecraft.world.level.LevelAccessor;

import net.mcreator.seulobatos.network.SeuLobatosModVariables;

public class DarkFountainMainEntityDiesProcedure {
	public static void execute(LevelAccessor world) {
		SeuLobatosModVariables.WorldVariables.get(world).Dark_fountains = SeuLobatosModVariables.WorldVariables.get(world).Dark_fountains - 1;
		SeuLobatosModVariables.WorldVariables.get(world).syncData(world);
	}
}