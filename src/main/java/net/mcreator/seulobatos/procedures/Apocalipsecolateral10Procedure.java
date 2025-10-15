package net.mcreator.seulobatos.procedures;

import net.neoforged.neoforge.event.tick.LevelTickEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.bus.api.Event;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.server.level.ServerLevel;

import net.mcreator.seulobatos.network.SeuLobatosModVariables;

import javax.annotation.Nullable;

@EventBusSubscriber
public class Apocalipsecolateral10Procedure {
	@SubscribeEvent
	public static void onWorldTick(LevelTickEvent.Post event) {
		execute(event, event.getLevel());
	}

	public static void execute(LevelAccessor world) {
		execute(null, world);
	}

	private static void execute(@Nullable Event event, LevelAccessor world) {
		if (SeuLobatosModVariables.MapVariables.get(world).Apocalipse_acontecendo == 1) {
			if (world instanceof Level _lvl0 && _lvl0.isDay()) {
				if (world instanceof ServerLevel _level)
					_level.setDayTime(40000);
			}
		}
	}
}