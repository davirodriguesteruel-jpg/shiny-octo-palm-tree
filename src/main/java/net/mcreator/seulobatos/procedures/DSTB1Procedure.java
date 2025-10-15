package net.mcreator.seulobatos.procedures;

import net.minecraft.world.level.LevelAccessor;

import net.mcreator.seulobatos.network.SeuLobatosModVariables;

public class DSTB1Procedure {
	public static void execute(LevelAccessor world) {
		if (SeuLobatosModVariables.WorldVariables.get(world).bossbar_lobatal_show_up == true) {
			SeuLobatosModVariables.WorldVariables.get(world).bossbar_lobatal_show_up = false;
			SeuLobatosModVariables.WorldVariables.get(world).syncData(world);
		} else {
			SeuLobatosModVariables.WorldVariables.get(world).bossbar_lobatal_show_up = true;
			SeuLobatosModVariables.WorldVariables.get(world).syncData(world);
		}
	}
}