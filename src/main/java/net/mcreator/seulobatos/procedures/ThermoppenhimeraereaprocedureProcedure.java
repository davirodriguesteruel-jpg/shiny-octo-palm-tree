package net.mcreator.seulobatos.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;

public class ThermoppenhimeraereaprocedureProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z) {
		if (world instanceof Level _level && !_level.isClientSide())
			_level.explode(null, x, y, z, 120, Level.ExplosionInteraction.TNT);
		if (world instanceof Level _level && !_level.isClientSide())
			_level.explode(null, (x + 20), y, z, 120, Level.ExplosionInteraction.TNT);
		if (world instanceof Level _level && !_level.isClientSide())
			_level.explode(null, x, y, (z + 20), 120, Level.ExplosionInteraction.TNT);
		if (world instanceof Level _level && !_level.isClientSide())
			_level.explode(null, x, (y + 20), z, 120, Level.ExplosionInteraction.TNT);
		if (world instanceof Level _level && !_level.isClientSide())
			_level.explode(null, (x + 20), y, (z + 20), 120, Level.ExplosionInteraction.TNT);
		if (world instanceof Level _level && !_level.isClientSide())
			_level.explode(null, (x - 20), y, (z - 20), 120, Level.ExplosionInteraction.TNT);
		if (world instanceof Level _level && !_level.isClientSide())
			_level.explode(null, (x + 20), y, (z - 20), 120, Level.ExplosionInteraction.TNT);
		if (world instanceof Level _level && !_level.isClientSide())
			_level.explode(null, (x - 20), y, (z + 20), 120, Level.ExplosionInteraction.TNT);
	}
}