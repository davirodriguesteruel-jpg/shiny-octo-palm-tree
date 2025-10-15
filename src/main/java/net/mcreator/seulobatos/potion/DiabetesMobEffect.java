package net.mcreator.seulobatos.potion;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.server.level.ServerLevel;

import net.mcreator.seulobatos.procedures.DiabetesOnEffectActiveTickProcedure;

public class DiabetesMobEffect extends MobEffect {
	public DiabetesMobEffect() {
		super(MobEffectCategory.HARMFUL, -12639488);
	}

	@Override
	public boolean shouldApplyEffectTickThisTick(int duration, int amplifier) {
		return true;
	}

	@Override
	public boolean applyEffectTick(ServerLevel level, LivingEntity entity, int amplifier) {
		DiabetesOnEffectActiveTickProcedure.execute(level, entity);
		return super.applyEffectTick(level, entity, amplifier);
	}
}