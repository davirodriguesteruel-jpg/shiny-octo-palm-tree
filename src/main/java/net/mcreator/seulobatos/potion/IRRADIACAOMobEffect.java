package net.mcreator.seulobatos.potion;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.server.level.ServerLevel;

import net.mcreator.seulobatos.procedures.IRRADIACAOActiveTickConditionProcedure;

public class IRRADIACAOMobEffect extends MobEffect {
	public IRRADIACAOMobEffect() {
		super(MobEffectCategory.HARMFUL, -1);
	}

	@Override
	public boolean shouldApplyEffectTickThisTick(int duration, int amplifier) {
		return true;
	}

	@Override
	public boolean applyEffectTick(ServerLevel level, LivingEntity entity, int amplifier) {
		IRRADIACAOActiveTickConditionProcedure.execute(level, entity);
		return super.applyEffectTick(level, entity, amplifier);
	}
}