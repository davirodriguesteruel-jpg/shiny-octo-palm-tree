package net.mcreator.seulobatos.procedures;

import net.minecraft.world.entity.Entity;

import net.mcreator.seulobatos.network.SeuLobatosModVariables;

public class DivergentfistItemInHandTickProcedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		if (entity.getData(SeuLobatosModVariables.PLAYER_VARIABLES).cursed_energy_item > 20) {
			{
				SeuLobatosModVariables.PlayerVariables _vars = entity.getData(SeuLobatosModVariables.PLAYER_VARIABLES);
				_vars.cursed_energy_item = 20;
				_vars.syncPlayerVariables(entity);
			}
		}
	}
}