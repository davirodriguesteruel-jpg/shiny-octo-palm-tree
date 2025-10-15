package net.mcreator.seulobatos.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.damagesource.DamageSource;

public class FlordolorenzoitemLivingEntityIsHitWithItemProcedure {
	public static void execute(LevelAccessor world, Entity entity) {
		if (entity == null)
			return;
		entity.igniteForSeconds(2000);
		entity.hurt(new DamageSource(world.holderOrThrow(DamageTypes.ON_FIRE)), 10000);
	}
}