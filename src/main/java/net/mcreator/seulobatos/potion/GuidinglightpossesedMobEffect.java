package net.mcreator.seulobatos.potion;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.server.level.ServerLevel;

import net.mcreator.seulobatos.procedures.GuidinglightpossesedOnEffectActiveTickProcedure;
import net.mcreator.seulobatos.procedures.GuidinglightpossesedEffectStartedappliedProcedure;

public class GuidinglightpossesedMobEffect extends MobEffect {
	public GuidinglightpossesedMobEffect() {
		super(MobEffectCategory.NEUTRAL, -6684673);
	}

	@Override
	public void onEffectStarted(LivingEntity entity, int amplifier) {
		GuidinglightpossesedEffectStartedappliedProcedure.execute(entity.level(), entity.getX(), entity.getY(), entity.getZ());
	}

	@Override
	public boolean shouldApplyEffectTickThisTick(int duration, int amplifier) {
		return true;
	}

	@Override
	public boolean applyEffectTick(ServerLevel level, LivingEntity entity, int amplifier) {
		GuidinglightpossesedOnEffectActiveTickProcedure.execute(level, entity.getX(), entity.getY(), entity.getZ());
		return super.applyEffectTick(level, entity, amplifier);
	}
}