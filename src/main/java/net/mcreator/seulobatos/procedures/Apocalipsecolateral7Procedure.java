package net.mcreator.seulobatos.procedures;

import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.bus.api.Event;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.world.InteractionHand;

import net.mcreator.seulobatos.network.SeuLobatosModVariables;

import javax.annotation.Nullable;

@EventBusSubscriber
public class Apocalipsecolateral7Procedure {
	@SubscribeEvent
	public static void onRightClickBlock(PlayerInteractEvent.RightClickBlock event) {
		if (event.getHand() != InteractionHand.MAIN_HAND)
			return;
		execute(event, event.getLevel(), event.getPos().getX(), event.getPos().getY(), event.getPos().getZ());
	}

	public static void execute(LevelAccessor world, double x, double y, double z) {
		execute(null, world, x, y, z);
	}

	private static void execute(@Nullable Event event, LevelAccessor world, double x, double y, double z) {
		if (SeuLobatosModVariables.MapVariables.get(world).Apocalipse_acontecendo == 1) {
			if (Math.random() < 0.5) {
				if (world instanceof Level _level && !_level.isClientSide())
					_level.explode(null, x, y, z, 8, Level.ExplosionInteraction.TNT);
			}
		}
	}
}