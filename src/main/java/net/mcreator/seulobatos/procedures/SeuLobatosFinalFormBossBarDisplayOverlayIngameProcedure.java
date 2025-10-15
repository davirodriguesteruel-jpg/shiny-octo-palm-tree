package net.mcreator.seulobatos.procedures;

import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.level.LevelAccessor;

import net.mcreator.seulobatos.entity.SeuLobatosFinalFormEntity;

public class SeuLobatosFinalFormBossBarDisplayOverlayIngameProcedure {
	public static boolean execute(LevelAccessor world, double x, double y, double z) {
		if (!world.getEntitiesOfClass(SeuLobatosFinalFormEntity.class, new AABB(Vec3.ZERO, Vec3.ZERO).move(new Vec3(x, y, z)).inflate(2000 / 2d), e -> true).isEmpty()) {
			return true;
		}
		return false;
	}
}