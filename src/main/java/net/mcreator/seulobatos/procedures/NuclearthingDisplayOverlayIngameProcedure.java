package net.mcreator.seulobatos.procedures;

import net.minecraft.world.entity.Entity;

import net.mcreator.seulobatos.network.SeuLobatosModVariables;

public class NuclearthingDisplayOverlayIngameProcedure {
	public static boolean execute(Entity entity) {
		if (entity == null)
			return false;
		if (entity.getData(SeuLobatosModVariables.PLAYER_VARIABLES).coisadabombaparecendo == 1) {
			return true;
		}
		return false;
	}
}