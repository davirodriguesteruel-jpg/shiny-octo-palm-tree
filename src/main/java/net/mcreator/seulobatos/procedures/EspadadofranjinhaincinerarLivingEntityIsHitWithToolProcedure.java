package net.mcreator.seulobatos.procedures;

import net.minecraft.world.entity.Entity;

public class EspadadofranjinhaincinerarLivingEntityIsHitWithToolProcedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		entity.igniteForSeconds(20);
	}
}