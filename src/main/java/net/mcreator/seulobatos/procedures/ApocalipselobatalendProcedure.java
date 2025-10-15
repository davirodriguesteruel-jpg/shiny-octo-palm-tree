package net.mcreator.seulobatos.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.network.chat.Component;

import net.mcreator.seulobatos.network.SeuLobatosModVariables;

public class ApocalipselobatalendProcedure {
	public static void execute(LevelAccessor world) {
		SeuLobatosModVariables.MapVariables.get(world).Apocalipse_acontecendo = 0;
		SeuLobatosModVariables.MapVariables.get(world).syncData(world);
		if (world instanceof ServerLevel _level)
			_level.setDayTime(10000);
		if (!world.isClientSide() && world.getServer() != null)
			world.getServer().getPlayerList().broadcastSystemMessage(Component.literal("Apocalipse acabou"), false);
	}
}