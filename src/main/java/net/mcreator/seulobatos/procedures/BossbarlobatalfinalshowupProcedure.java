package net.mcreator.seulobatos.procedures;

import net.minecraft.world.level.LevelAccessor;

import net.mcreator.seulobatos.network.SeuLobatosModVariables;

public class BossbarlobatalfinalshowupProcedure {
	public static boolean execute(LevelAccessor world) {
		if (SeuLobatosModVariables.WorldVariables.get(world).bossbar_lobatal_show_up == true) {
			return true;
		}
		return false;
	}
}