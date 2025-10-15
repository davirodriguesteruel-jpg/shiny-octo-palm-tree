package net.mcreator.seulobatos.procedures;

import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;

import net.mcreator.seulobatos.entity.SeuLobatosFinalFormEntity;

import java.util.Comparator;

public class SLFFBBPProcedure {
	public static String execute(LevelAccessor world, double x, double y, double z) {
		String Bossbar = "";
		Bossbar = "";
		for (int index0 = 0; index0 < (int) (121 * (((findEntityInWorldRange(world, SeuLobatosFinalFormEntity.class, x, y, z, 2000)) instanceof LivingEntity _livEnt ? _livEnt.getHealth() : -1)
				/ ((findEntityInWorldRange(world, SeuLobatosFinalFormEntity.class, x, y, z, 2000)) instanceof LivingEntity _livEnt ? _livEnt.getMaxHealth() : -1))); index0++) {
			Bossbar = Bossbar + "|";
		}
		return Bossbar;
	}

	private static Entity findEntityInWorldRange(LevelAccessor world, Class<? extends Entity> clazz, double x, double y, double z, double range) {
		return (Entity) world.getEntitiesOfClass(clazz, AABB.ofSize(new Vec3(x, y, z), range, range, range), e -> true).stream().sorted(Comparator.comparingDouble(e -> e.distanceToSqr(x, y, z))).findFirst().orElse(null);
	}
}