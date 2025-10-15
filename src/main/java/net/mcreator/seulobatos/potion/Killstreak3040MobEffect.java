package net.mcreator.seulobatos.potion;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.server.level.ServerLevel;

import net.mcreator.seulobatos.procedures.Killstreak3040OnEffectActiveTickProcedure;
import net.mcreator.seulobatos.procedures.Killstreak3040EffectStartedappliedProcedure;

public class Killstreak3040MobEffect extends MobEffect {
	public Killstreak3040MobEffect() {
		super(MobEffectCategory.NEUTRAL, -3407872);
	}

	@Override
	public void onEffectStarted(LivingEntity entity, int amplifier) {
		Killstreak3040EffectStartedappliedProcedure.execute(entity.level(), entity);
	}

	@Override
	public boolean shouldApplyEffectTickThisTick(int duration, int amplifier) {
		return true;
	}

	@Override
	public boolean applyEffectTick(ServerLevel level, LivingEntity entity, int amplifier) {
		Killstreak3040OnEffectActiveTickProcedure.execute(entity);
		return super.applyEffectTick(level, entity, amplifier);
	}
}