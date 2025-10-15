package net.mcreator.seulobatos.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.core.particles.SimpleParticleType;

import net.mcreator.seulobatos.init.SeuLobatosModParticleTypes;

public class PortaUgandaEntityOnEntityTickUpdateProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z) {
		world.addParticle((SimpleParticleType) (SeuLobatosModParticleTypes.PORTA_UGANDA_PARTICLE.get()), x, (y + 1), z, 0, 0, 0);
	}
}