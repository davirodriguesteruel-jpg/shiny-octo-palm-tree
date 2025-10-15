package net.mcreator.seulobatos.procedures;

import net.minecraft.world.entity.Entity;

import net.mcreator.seulobatos.network.SeuLobatosModVariables;

public class UIoverlaymasteryProcedure {
	public static String execute(Entity entity) {
		if (entity == null)
			return "";
		return new java.text.DecimalFormat("#####").format(entity.getData(SeuLobatosModVariables.PLAYER_VARIABLES).Ultra_Instinct_Mastery) + " / 100";
	}
}