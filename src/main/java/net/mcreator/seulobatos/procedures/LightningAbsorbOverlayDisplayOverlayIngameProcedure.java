package net.mcreator.seulobatos.procedures;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;

import net.mcreator.seulobatos.init.SeuLobatosModMobEffects;

public class LightningAbsorbOverlayDisplayOverlayIngameProcedure {
	public static boolean execute(Entity entity) {
		if (entity == null)
			return false;
		if (entity instanceof LivingEntity _livEnt0 && _livEnt0.hasEffect(SeuLobatosModMobEffects.ABSORBED_LIGHTNING) || entity instanceof LivingEntity _livEnt1 && _livEnt1.hasEffect(SeuLobatosModMobEffects.MASTERED_ULTRA_INSTINCT)
				|| entity instanceof LivingEntity _livEnt2 && _livEnt2.hasEffect(SeuLobatosModMobEffects.ULTRA_INSTINCT)) {
			return true;
		}
		return false;
	}
}