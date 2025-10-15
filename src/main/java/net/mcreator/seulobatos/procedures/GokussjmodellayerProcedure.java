package net.mcreator.seulobatos.procedures;

import net.minecraft.world.entity.Entity;

import net.mcreator.seulobatos.entity.GokuEntity;

public class GokussjmodellayerProcedure {
	public static boolean execute(Entity entity) {
		if (entity == null)
			return false;
		if ((entity instanceof GokuEntity _datEntL0 && _datEntL0.getEntityData().get(GokuEntity.DATA_SSJ)) == true) {
			return true;
		}
		return false;
	}
}