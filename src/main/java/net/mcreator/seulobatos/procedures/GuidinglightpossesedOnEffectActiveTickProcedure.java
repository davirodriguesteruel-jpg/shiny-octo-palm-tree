package net.mcreator.seulobatos.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.util.RandomSource;
import net.minecraft.util.Mth;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.core.particles.SimpleParticleType;

import net.mcreator.seulobatos.init.SeuLobatosModParticleTypes;

public class GuidinglightpossesedOnEffectActiveTickProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z) {
		if (Math.random() < 0.1) {
			if (world instanceof ServerLevel _level)
				_level.sendParticles((SimpleParticleType) (SeuLobatosModParticleTypes.BANISHNORMALPARTICLE.get()), x, y, z, (int) Mth.nextDouble(RandomSource.create(), 50, 150), 1, 1, 1, 1);
		}
	}
}