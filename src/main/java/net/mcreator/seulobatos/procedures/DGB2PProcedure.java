package net.mcreator.seulobatos.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.Entity;
import net.minecraft.network.chat.Component;

import net.mcreator.seulobatos.network.SeuLobatosModVariables;

public class DGB2PProcedure {
	public static void execute(LevelAccessor world, Entity entity) {
		if (entity == null)
			return;
		if (entity.getData(SeuLobatosModVariables.PLAYER_VARIABLES).Is_worth_of_true_espada_lobatal == true) {
			{
				SeuLobatosModVariables.PlayerVariables _vars = entity.getData(SeuLobatosModVariables.PLAYER_VARIABLES);
				_vars.Is_worth_of_true_espada_lobatal = false;
				_vars.syncPlayerVariables(entity);
			}
			if (!world.isClientSide() && world.getServer() != null)
				world.getServer().getPlayerList().broadcastSystemMessage(Component.literal("voc\u00EA n\u00E3o \u00E9 mais digno da espada lobatal"), false);
		} else {
			{
				SeuLobatosModVariables.PlayerVariables _vars = entity.getData(SeuLobatosModVariables.PLAYER_VARIABLES);
				_vars.Is_worth_of_true_espada_lobatal = true;
				_vars.syncPlayerVariables(entity);
			}
			if (!world.isClientSide() && world.getServer() != null)
				world.getServer().getPlayerList().broadcastSystemMessage(Component.literal("voc\u00EA \u00E9 digno da espada lobatal agora"), false);
		}
	}
}