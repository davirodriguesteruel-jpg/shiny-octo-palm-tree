package net.mcreator.seulobatos.procedures;

import net.neoforged.neoforge.event.tick.PlayerTickEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.bus.api.Event;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.advancements.AdvancementProgress;
import net.minecraft.advancements.AdvancementHolder;

import net.mcreator.seulobatos.init.SeuLobatosModMobEffects;

import javax.annotation.Nullable;

@EventBusSubscriber
public class MaisdoqueummedicoprocedureProcedure {
	@SubscribeEvent
	public static void onPlayerTick(PlayerTickEvent.Post event) {
		execute(event, event.getEntity());
	}

	public static void execute(Entity entity) {
		execute(null, entity);
	}

	private static void execute(@Nullable Event event, Entity entity) {
		if (entity == null)
			return;
		if (entity instanceof LivingEntity _livEnt0 && _livEnt0.hasEffect(SeuLobatosModMobEffects.BENEVOLENTE) && entity instanceof LivingEntity _livEnt1 && _livEnt1.hasEffect(SeuLobatosModMobEffects.MALEVOLENCIA)
				&& entity instanceof LivingEntity _livEnt2 && _livEnt2.hasEffect(SeuLobatosModMobEffects.IRRADIACAO) && entity instanceof LivingEntity _livEnt3 && _livEnt3.hasEffect(SeuLobatosModMobEffects.SUPERIRRADIACAO)
				&& entity instanceof LivingEntity _livEnt4 && _livEnt4.hasEffect(SeuLobatosModMobEffects.SKIBIDI_SYNDROME) && entity instanceof LivingEntity _livEnt5 && _livEnt5.hasEffect(SeuLobatosModMobEffects.BLEEDING)) {
			if (entity instanceof ServerPlayer _player) {
				AdvancementHolder _adv = _player.server.getAdvancements().get(ResourceLocation.parse("seu_lobatos:maisdoqueummedico"));
				if (_adv != null) {
					AdvancementProgress _ap = _player.getAdvancements().getOrStartProgress(_adv);
					if (!_ap.isDone()) {
						for (String criteria : _ap.getRemainingCriteria())
							_player.getAdvancements().award(_adv, criteria);
					}
				}
			}
		}
	}
}