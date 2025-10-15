package net.mcreator.seulobatos.potion;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.server.level.ServerLevel;

import net.mcreator.seulobatos.procedures.SurdezOnEffectActiveTickProcedure;
import net.mcreator.seulobatos.procedures.SurdezEffectStartedappliedProcedure;

public class SurdezMobEffect extends MobEffect {
	public SurdezMobEffect() {
		super(MobEffectCategory.HARMFUL, -3407872);
	}

	@Override
	public void onEffectStarted(LivingEntity entity, int amplifier) {
		SurdezEffectStartedappliedProcedure.execute(entity.level(), entity);
	}

	@Override
	public boolean shouldApplyEffectTickThisTick(int duration, int amplifier) {
		return true;
	}

	@Override
	public boolean applyEffectTick(ServerLevel level, LivingEntity entity, int amplifier) {
		SurdezOnEffectActiveTickProcedure.execute(entity);
		return super.applyEffectTick(level, entity, amplifier);
	}
}