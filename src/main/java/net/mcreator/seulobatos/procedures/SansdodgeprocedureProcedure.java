package net.mcreator.seulobatos.procedures;

import net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.bus.api.ICancellableEvent;
import net.neoforged.bus.api.Event;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;
import net.minecraft.util.RandomSource;
import net.minecraft.util.Mth;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.network.chat.Component;

import net.mcreator.seulobatos.entity.SansEntity;

import javax.annotation.Nullable;

@EventBusSubscriber
public class SansdodgeprocedureProcedure {
	@SubscribeEvent
	public static void onEntityAttacked(LivingIncomingDamageEvent event) {
		if (event.getEntity() != null) {
			execute(event, event.getEntity(), event.getSource().getEntity());
		}
	}

	public static void execute(Entity entity, Entity sourceentity) {
		execute(null, entity, sourceentity);
	}

	private static void execute(@Nullable Event event, Entity entity, Entity sourceentity) {
		if (entity == null || sourceentity == null)
			return;
		if (entity instanceof SansEntity) {
			if (Math.random() < 0.9) {
				if (event instanceof ICancellableEvent _cancellable) {
					_cancellable.setCanceled(true);
				}
				{
					Entity _ent = entity;
					_ent.teleportTo((entity.getX() + Mth.nextDouble(RandomSource.create(), -3, 3)), (entity.getY()), (entity.getZ() + Mth.nextDouble(RandomSource.create(), -3, 3)));
					if (_ent instanceof ServerPlayer _serverPlayer)
						_serverPlayer.connection.teleport((entity.getX() + Mth.nextDouble(RandomSource.create(), -3, 3)), (entity.getY()), (entity.getZ() + Mth.nextDouble(RandomSource.create(), -3, 3)), _ent.getYRot(), _ent.getXRot());
				}
				if (sourceentity instanceof Player _player && !_player.level().isClientSide())
					_player.displayClientMessage(Component.literal("MISS"), true);
			}
		}
	}
}