package net.mcreator.seulobatos.procedures;

import net.minecraft.world.entity.Entity;

import net.mcreator.seulobatos.network.SeuLobatosModVariables;

public class BossbarcrabProcedure {
	public static boolean execute(Entity entity) {
		if (entity == null)
			return false;
		if (entity.getData(SeuLobatosModVariables.PLAYER_VARIABLES).crabilholipse == true) {
			return true;
		}
		return false;
	}
}