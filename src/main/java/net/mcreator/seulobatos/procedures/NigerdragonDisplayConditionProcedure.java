package net.mcreator.seulobatos.procedures;

import net.minecraft.world.entity.Entity;

import net.mcreator.seulobatos.entity.NigerdragonEntity;

public class NigerdragonDisplayConditionProcedure {
	public static boolean execute(Entity entity) {
		if (entity == null)
			return false;
		if ((entity instanceof NigerdragonEntity _datEntL0 && _datEntL0.getEntityData().get(NigerdragonEntity.DATA_Saddled)) == true) {
			return true;
		}
		return false;
	}
}