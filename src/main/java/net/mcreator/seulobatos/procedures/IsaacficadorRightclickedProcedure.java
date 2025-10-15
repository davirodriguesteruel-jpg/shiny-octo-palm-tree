package net.mcreator.seulobatos.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;

import net.mcreator.seulobatos.SeuLobatosMod;

public class IsaacficadorRightclickedProcedure {
	public static void execute(LevelAccessor world, Entity entity) {
		if (entity == null)
			return;
		if ((entity instanceof LivingEntity _livingEntity0 && _livingEntity0.getAttributes().hasAttribute(Attributes.SCALE) ? _livingEntity0.getAttribute(Attributes.SCALE).getBaseValue() : 0) == 0.1) {
			if (entity instanceof LivingEntity _livingEntity1 && _livingEntity1.getAttributes().hasAttribute(Attributes.SCALE))
				_livingEntity1.getAttribute(Attributes.SCALE).setBaseValue(1);
		} else {
			if (entity instanceof LivingEntity _livingEntity2 && _livingEntity2.getAttributes().hasAttribute(Attributes.SCALE))
				_livingEntity2.getAttribute(Attributes.SCALE).setBaseValue(2);
			SeuLobatosMod.queueServerWork(1200, () -> {
				if (entity instanceof LivingEntity _livingEntity3 && _livingEntity3.getAttributes().hasAttribute(Attributes.SCALE))
					_livingEntity3.getAttribute(Attributes.SCALE).setBaseValue(1);
			});
		}
	}
}