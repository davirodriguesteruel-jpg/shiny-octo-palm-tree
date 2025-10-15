package net.mcreator.seulobatos.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.Entity;
import net.minecraft.network.chat.Component;

import net.mcreator.seulobatos.network.SeuLobatosModVariables;

public class SGFTriggerProcedure {
	public static void execute(LevelAccessor world, Entity entity) {
		if (entity == null)
			return;
		{
			SeuLobatosModVariables.PlayerVariables _vars = entity.getData(SeuLobatosModVariables.PLAYER_VARIABLES);
			_vars.TimesSTFSummoned = 5;
			_vars.syncPlayerVariables(entity);
		}
		if (!world.isClientSide() && world.getServer() != null)
			world.getServer().getPlayerList().broadcastSystemMessage(Component.literal("Command Worked Properly"), false);
	}
}