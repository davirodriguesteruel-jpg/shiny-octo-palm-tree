package net.mcreator.seulobatos.procedures;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;

import net.mcreator.seulobatos.init.SeuLobatosModMobEffects;

public class UnlimitedFlexOverlayDisplayOverlayIngameProcedure {
	public static boolean execute(Entity entity) {
		if (entity == null)
			return false;
		if (entity instanceof LivingEntity _livEnt0 && _livEnt0.hasEffect(SeuLobatosModMobEffects.UNLIMITED_FLEX_OVERLAY_SHOW)) {
			return true;
		}
		return false;
	}
}