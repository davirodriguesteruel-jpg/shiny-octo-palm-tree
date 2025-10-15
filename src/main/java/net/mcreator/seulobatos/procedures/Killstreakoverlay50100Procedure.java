package net.mcreator.seulobatos.procedures;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;

import net.mcreator.seulobatos.network.SeuLobatosModVariables;
import net.mcreator.seulobatos.init.SeuLobatosModItems;

public class Killstreakoverlay50100Procedure {
	public static boolean execute(Entity entity) {
		if (entity == null)
			return false;
		if ((entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() == SeuLobatosModItems.KILLSTREAKSWORD.get() && entity.getData(SeuLobatosModVariables.PLAYER_VARIABLES).killstreaksword > 50
				&& entity.getData(SeuLobatosModVariables.PLAYER_VARIABLES).killstreaksword < 100) {
			return true;
		}
		return false;
	}
}