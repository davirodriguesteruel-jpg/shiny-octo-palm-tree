package net.mcreator.seulobatos.procedures;

import net.minecraft.world.entity.Entity;

public class Killstreakproj1WhileProjectileFlyingTickProcedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		if (!entity.isNoGravity()) {
			entity.setNoGravity(true);
		}
	}
}