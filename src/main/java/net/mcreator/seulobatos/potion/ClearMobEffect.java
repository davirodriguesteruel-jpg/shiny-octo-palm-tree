package net.mcreator.seulobatos.potion;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffect;

import net.mcreator.seulobatos.procedures.ClearEffectStartedappliedProcedure;

public class ClearMobEffect extends MobEffect {
	public ClearMobEffect() {
		super(MobEffectCategory.BENEFICIAL, -16764160);
	}

	@Override
	public void onEffectStarted(LivingEntity entity, int amplifier) {
		ClearEffectStartedappliedProcedure.execute(entity.level(), entity);
	}
}