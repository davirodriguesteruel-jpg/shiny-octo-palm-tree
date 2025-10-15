package net.mcreator.seulobatos.potion;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.server.level.ServerLevel;

import net.mcreator.seulobatos.procedures.GrelhaOnEffectActiveTickProcedure;
import net.mcreator.seulobatos.procedures.GrelhaEffectStartedappliedProcedure;

public class GrelhaMobEffect extends MobEffect {
	public GrelhaMobEffect() {
		super(MobEffectCategory.NEUTRAL, -26368);
	}

	@Override
	public void onEffectStarted(LivingEntity entity, int amplifier) {
		GrelhaEffectStartedappliedProcedure.execute(entity.level(), entity.getX(), entity.getY(), entity.getZ());
	}

	@Override
	public boolean shouldApplyEffectTickThisTick(int duration, int amplifier) {
		return true;
	}

	@Override
	public boolean applyEffectTick(ServerLevel level, LivingEntity entity, int amplifier) {
		GrelhaOnEffectActiveTickProcedure.execute(level, entity);
		return super.applyEffectTick(level, entity, amplifier);
	}
}