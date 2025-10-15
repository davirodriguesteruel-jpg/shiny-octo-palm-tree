package net.mcreator.seulobatos.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.core.particles.SimpleParticleType;

import net.mcreator.seulobatos.init.SeuLobatosModParticleTypes;

public class InferiorInstinctParticleProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z) {
		if (Math.random() < 0.2) {
			if (world instanceof ServerLevel _level)
				_level.sendParticles((SimpleParticleType) (SeuLobatosModParticleTypes.INFERIOR_INSITNCT_PARTICLE.get()), x, y, z, 2, 0.5, 1, 0.5, 0.2);
		}
	}
}