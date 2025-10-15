package net.mcreator.seulobatos.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.Entity;

import net.mcreator.seulobatos.network.SeuLobatosModVariables;

public class CrabilhocommandProcedure {
	public static void execute(LevelAccessor world, Entity entity) {
		if (entity == null)
			return;
		{
			SeuLobatosModVariables.PlayerVariables _vars = entity.getData(SeuLobatosModVariables.PLAYER_VARIABLES);
			_vars.crabilholipse = false;
			_vars.syncPlayerVariables(entity);
		}
		SeuLobatosModVariables.MapVariables.get(world).crabilho_spawn = false;
		SeuLobatosModVariables.MapVariables.get(world).syncData(world);
	}
}