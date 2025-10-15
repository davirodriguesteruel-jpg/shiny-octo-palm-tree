package net.mcreator.seulobatos.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.damagesource.DamageSource;

import net.mcreator.seulobatos.init.SeuLobatosModMobEffects;

public class EfeitosantuarioOnEffectActiveTickProcedure {
	public static void execute(LevelAccessor world, Entity entity) {
		if (entity == null)
			return;
		if (!(entity instanceof LivingEntity _livEnt0 && _livEnt0.hasEffect(SeuLobatosModMobEffects.ANTIDOMAIN))) {
			entity.hurt(new DamageSource(world.holderOrThrow(DamageTypes.OUTSIDE_BORDER)), 10);
		}
	}
}