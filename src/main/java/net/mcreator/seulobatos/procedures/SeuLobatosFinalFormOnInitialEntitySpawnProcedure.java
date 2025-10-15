package net.mcreator.seulobatos.procedures;

import net.minecraft.world.level.LevelAccessor;

import net.mcreator.seulobatos.network.SeuLobatosModVariables;

public class SeuLobatosFinalFormOnInitialEntitySpawnProcedure {
	public static void execute(LevelAccessor world) {
		SeuLobatosModVariables.MapVariables.get(world).SLFFHpExtra = Math.pow(2, 53);
		SeuLobatosModVariables.MapVariables.get(world).syncData(world);
	}
}