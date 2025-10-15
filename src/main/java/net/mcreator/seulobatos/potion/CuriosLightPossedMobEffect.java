package net.mcreator.seulobatos.potion;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.server.level.ServerLevel;

import net.mcreator.seulobatos.procedures.CuriosLightPossesIntroProcedure;
import net.mcreator.seulobatos.procedures.CuriosLightPossedOnEffectActiveTickProcedure;

public class CuriosLightPossedMobEffect extends MobEffect {
	public CuriosLightPossedMobEffect() {
		super(MobEffectCategory.NEUTRAL, -256);
	}

	@Override
	public void onEffectStarted(LivingEntity entity, int amplifier) {
		CuriosLightPossesIntroProcedure.execute(entity.level(), entity.getX(), entity.getY(), entity.getZ(), entity);
	}

	@Override
	public boolean shouldApplyEffectTickThisTick(int duration, int amplifier) {
		return true;
	}

	@Override
	public boolean applyEffectTick(ServerLevel level, LivingEntity entity, int amplifier) {
		CuriosLightPossedOnEffectActiveTickProcedure.execute(level, entity.getX(), entity.getY(), entity.getZ());
		return super.applyEffectTick(level, entity, amplifier);
	}
}