package net.mcreator.seulobatos.procedures;

import net.neoforged.neoforge.event.entity.living.LivingDeathEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.bus.api.Event;

import net.minecraft.world.entity.Entity;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.resources.ResourceKey;
import net.minecraft.core.registries.Registries;

import net.mcreator.seulobatos.network.SeuLobatosModVariables;

import javax.annotation.Nullable;

@EventBusSubscriber
public class UTexprocedureProcedure {
	@SubscribeEvent
	public static void onEntityDeath(LivingDeathEvent event) {
		if (event.getEntity() != null) {
			execute(event, event.getSource().getEntity());
		}
	}

	public static void execute(Entity sourceentity) {
		execute(null, sourceentity);
	}

	private static void execute(@Nullable Event event, Entity sourceentity) {
		if (sourceentity == null)
			return;
		if ((sourceentity.level().dimension()) == ResourceKey.create(Registries.DIMENSION, ResourceLocation.parse("seu_lobatos:deleted_mod_element"))) {
			{
				SeuLobatosModVariables.PlayerVariables _vars = sourceentity.getData(SeuLobatosModVariables.PLAYER_VARIABLES);
				_vars.EXPundertale = Math.round(sourceentity.getData(SeuLobatosModVariables.PLAYER_VARIABLES).EXPundertale + 5);
				_vars.syncPlayerVariables(sourceentity);
			}
		}
	}
}