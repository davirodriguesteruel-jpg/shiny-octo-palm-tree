package net.mcreator.seulobatos.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;

import net.mcreator.seulobatos.SeuLobatosMod;

public class GargantuanLeviathanJuvenileOnInitialEntitySpawnProcedure {
	public static void execute(LevelAccessor world, Entity entity) {
		if (entity == null)
			return;
		if (entity instanceof LivingEntity _livingEntity0 && _livingEntity0.getAttributes().hasAttribute(Attributes.MAX_HEALTH))
			_livingEntity0.getAttribute(Attributes.MAX_HEALTH).setBaseValue(10000);
		SeuLobatosMod.queueServerWork(1, () -> {
			if (entity instanceof LivingEntity _entity)
				_entity.setHealth(10000);
		});
	}
}