package net.mcreator.seulobatos.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.network.chat.Component;

public class CaracltRightClickedOnEntityProcedure {
	public static void execute(LevelAccessor world) {
		if (!world.isClientSide() && world.getServer() != null)
			world.getServer().getPlayerList().broadcastSystemMessage(Component.literal("Ola! eu tenho 10^592 trabalhos"), false);
	}
}