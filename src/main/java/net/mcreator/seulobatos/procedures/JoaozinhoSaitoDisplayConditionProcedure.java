package net.mcreator.seulobatos.procedures;

import net.minecraft.world.entity.Entity;

public class JoaozinhoSaitoDisplayConditionProcedure {
	public static boolean execute(Entity entity) {
		if (entity == null)
			return false;
		if ((entity.getDisplayName().getString()).equals("Saitama")) {
			return true;
		}
		return false;
	}
}