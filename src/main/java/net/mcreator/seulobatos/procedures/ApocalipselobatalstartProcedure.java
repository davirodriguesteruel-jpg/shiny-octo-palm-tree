package net.mcreator.seulobatos.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.network.chat.Component;

import net.mcreator.seulobatos.network.SeuLobatosModVariables;

public class ApocalipselobatalstartProcedure {
	public static void execute(LevelAccessor world) {
		SeuLobatosModVariables.MapVariables.get(world).Apocalipse_acontecendo = 1;
		SeuLobatosModVariables.MapVariables.get(world).syncData(world);
		if (!world.isClientSide() && world.getServer() != null)
			world.getServer().getPlayerList().broadcastSystemMessage(Component.literal("Apocalipse come\u00E7ou"), false);
	}
}