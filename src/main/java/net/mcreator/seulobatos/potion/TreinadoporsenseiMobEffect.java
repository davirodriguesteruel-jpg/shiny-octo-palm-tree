package net.mcreator.seulobatos.potion;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffect;

import net.mcreator.seulobatos.procedures.TreinadoporsenseiEffectStartedappliedProcedure;

public class TreinadoporsenseiMobEffect extends MobEffect {
	public TreinadoporsenseiMobEffect() {
		super(MobEffectCategory.BENEFICIAL, -1);
	}

	@Override
	public void onEffectStarted(LivingEntity entity, int amplifier) {
		TreinadoporsenseiEffectStartedappliedProcedure.execute(entity);
	}
}