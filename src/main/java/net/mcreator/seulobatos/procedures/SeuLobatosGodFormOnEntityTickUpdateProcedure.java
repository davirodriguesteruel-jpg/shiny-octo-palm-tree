package net.mcreator.seulobatos.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.particles.ParticleTypes;

import net.mcreator.seulobatos.init.SeuLobatosModParticleTypes;

public class SeuLobatosGodFormOnEntityTickUpdateProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		if (world instanceof ServerLevel _level)
			_level.sendParticles((SimpleParticleType) (SeuLobatosModParticleTypes.BLACKFLASH.get()), x, y, z, 5, 0, 0, 0, 1);
		if (world instanceof ServerLevel _level)
			_level.sendParticles((SimpleParticleType) (SeuLobatosModParticleTypes.BANISHNORMALPARTICLE.get()), x, y, z, 5, 0, 0, 0, 1);
		if (world instanceof ServerLevel _level)
			_level.sendParticles(ParticleTypes.SOUL_FIRE_FLAME, x, y, z, 5, 0, 0, 0, 1);
		if (world instanceof ServerLevel _level)
			_level.sendParticles(ParticleTypes.FLAME, x, y, z, 5, 0, 0, 0, 1);
		entity.setNoGravity(true);
		if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
			_entity.addEffect(new MobEffectInstance(MobEffects.LEVITATION, 900, 1, false, false));
	}
}