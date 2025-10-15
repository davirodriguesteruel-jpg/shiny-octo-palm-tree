package net.mcreator.seulobatos.procedures;

import net.minecraft.world.level.LevelAccessor;

import net.mcreator.seulobatos.network.SeuLobatosModVariables;

public class ExtraHClebinhoDisplayConditionProcedure {
	public static boolean execute(LevelAccessor world) {
		if (SeuLobatosModVariables.MapVariables.get(world).ClebinhoHPExtra > 0) {
			return true;
		}
		return false;
	}
}