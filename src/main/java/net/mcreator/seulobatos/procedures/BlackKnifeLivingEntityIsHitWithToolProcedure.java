package net.mcreator.seulobatos.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.core.particles.SimpleParticleType;

import net.mcreator.seulobatos.init.SeuLobatosModParticleTypes;

public class BlackKnifeLivingEntityIsHitWithToolProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
			_entity.addEffect(new MobEffectInstance(MobEffects.DARKNESS, 100, 254, false, false));
		if (world instanceof ServerLevel _level)
			_level.sendParticles((SimpleParticleType) (SeuLobatosModParticleTypes.DARK_PARTICLE.get()), x, y, z, 50, 0, 0, 0, 1);
	}
}