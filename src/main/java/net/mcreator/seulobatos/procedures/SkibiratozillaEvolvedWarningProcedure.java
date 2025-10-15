package net.mcreator.seulobatos.procedures;

import net.neoforged.neoforge.event.entity.EntityJoinLevelEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.bus.api.Event;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;
import net.minecraft.network.chat.Component;

import net.mcreator.seulobatos.entity.SkibiratozillaEvoluidoEntity;

import javax.annotation.Nullable;

import java.util.ArrayList;

@EventBusSubscriber
public class SkibiratozillaEvolvedWarningProcedure {
	@SubscribeEvent
	public static void onEntitySpawned(EntityJoinLevelEvent event) {
		execute(event, event.getLevel(), event.getEntity());
	}

	public static void execute(LevelAccessor world, Entity entity) {
		execute(null, world, entity);
	}

	private static void execute(@Nullable Event event, LevelAccessor world, Entity entity) {
		if (entity == null)
			return;
		if (entity instanceof SkibiratozillaEvoluidoEntity) {
			for (Entity entityiterator : new ArrayList<>(world.players())) {
				if (entityiterator instanceof Player _player && !_player.level().isClientSide())
					_player.displayClientMessage(
							Component.literal("\u00A7LAviso: Se voc\u00EA falar que a textura dessa entidade (Skibiratozilla Evoluido) tem alguma similaridade com a bandeira trans, voc\u00EA esta permanentemente banido de jogar esse mod"), false);
			}
		}
	}
}