package net.mcreator.seulobatos.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;

public class OppenhimeraereaprocedureProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z) {
		if (world instanceof Level _level && !_level.isClientSide())
			_level.explode(null, x, y, z, 30, Level.ExplosionInteraction.TNT);
		if (world instanceof Level _level && !_level.isClientSide())
			_level.explode(null, (x + 1), y, z, 30, Level.ExplosionInteraction.TNT);
		if (world instanceof Level _level && !_level.isClientSide())
			_level.explode(null, x, y, (z + 1), 30, Level.ExplosionInteraction.TNT);
		if (world instanceof Level _level && !_level.isClientSide())
			_level.explode(null, x, (y + 1), z, 30, Level.ExplosionInteraction.TNT);
		if (world instanceof Level _level && !_level.isClientSide())
			_level.explode(null, (x + 1), y, (z + 1), 30, Level.ExplosionInteraction.TNT);
		if (world instanceof Level _level && !_level.isClientSide())
			_level.explode(null, (x - 1), y, (z - 1), 30, Level.ExplosionInteraction.TNT);
		if (world instanceof Level _level && !_level.isClientSide())
			_level.explode(null, (x + 1), y, (z - 1), 30, Level.ExplosionInteraction.TNT);
		if (world instanceof Level _level && !_level.isClientSide())
			_level.explode(null, (x - 1), y, (z + 1), 30, Level.ExplosionInteraction.TNT);
	}
}