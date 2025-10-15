package net.mcreator.seulobatos.procedures;

import net.minecraft.world.level.LevelAccessor;

import net.mcreator.seulobatos.network.SeuLobatosModVariables;

public class ClebinhoEHHDProcedure {
	public static String execute(LevelAccessor world) {
		return "\u00A7l" + (new java.text.DecimalFormat("##########").format(SeuLobatosModVariables.MapVariables.get(world).ClebinhoHPExtra) + " / 42 Trillion");
	}
}