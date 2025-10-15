package net.mcreator.seulobatos.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.GameType;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.network.chat.Component;

public class SeuLobatosFinalFormEntityIsHurtProcedure {
	public static void execute(LevelAccessor world, DamageSource damagesource, Entity sourceentity) {
		if (damagesource == null || sourceentity == null)
			return;
		if (damagesource.isCreativePlayer()) {
			if (sourceentity instanceof ServerPlayer _player)
				_player.setGameMode(GameType.SURVIVAL);
			if (!world.isClientSide() && world.getServer() != null)
				world.getServer().getPlayerList().broadcastSystemMessage(Component.literal("\u00A7lSEU LOBATOS\u00A7r: Voc\u00EA ousa me atacar no modo felipe neto? pat\u00E9tico."), false);
		}
	}
}