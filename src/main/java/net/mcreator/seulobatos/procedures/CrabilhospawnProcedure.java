package net.mcreator.seulobatos.procedures;

import net.minecraft.world.level.LevelAccessor;

import net.mcreator.seulobatos.network.SeuLobatosModVariables;

public class CrabilhospawnProcedure {
	public static boolean execute(LevelAccessor world) {
		if (SeuLobatosModVariables.MapVariables.get(world).crabilho_spawn == true) {
			return true;
		}
		return false;
	}
}