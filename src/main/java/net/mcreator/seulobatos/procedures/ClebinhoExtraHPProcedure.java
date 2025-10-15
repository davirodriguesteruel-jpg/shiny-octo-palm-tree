package net.mcreator.seulobatos.procedures;

import net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.bus.api.Event;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;

import net.mcreator.seulobatos.network.SeuLobatosModVariables;
import net.mcreator.seulobatos.entity.ClebinhoEntity;

import javax.annotation.Nullable;

@EventBusSubscriber
public class ClebinhoExtraHPProcedure {
	@SubscribeEvent
	public static void onEntityAttacked(LivingIncomingDamageEvent event) {
		if (event.getEntity() != null) {
			execute(event, event.getEntity().level(), event.getEntity(), event.getAmount());
		}
	}

	public static void execute(LevelAccessor world, Entity entity, double amount) {
		execute(null, world, entity, amount);
	}

	private static void execute(@Nullable Event event, LevelAccessor world, Entity entity, double amount) {
		if (entity == null)
			return;
		if (entity instanceof ClebinhoEntity) {
			if (SeuLobatosModVariables.MapVariables.get(world).ClebinhoHPExtra > 0) {
				if (entity instanceof LivingEntity _entity)
					_entity.setHealth(entity instanceof LivingEntity _livEnt ? _livEnt.getMaxHealth() : -1);
				SeuLobatosModVariables.MapVariables.get(world).ClebinhoHPExtra = SeuLobatosModVariables.MapVariables.get(world).ClebinhoHPExtra - amount;
				SeuLobatosModVariables.MapVariables.get(world).syncData(world);
			}
		}
	}
}