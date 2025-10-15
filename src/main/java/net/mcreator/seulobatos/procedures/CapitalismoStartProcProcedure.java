package net.mcreator.seulobatos.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.Entity;

import net.mcreator.seulobatos.network.SeuLobatosModVariables;

public class CapitalismoStartProcProcedure {
	public static void execute(LevelAccessor world, Entity entity) {
		if (entity == null)
			return;
		SeuLobatosModVariables.MapVariables.get(world).revolucao_capitalista = true;
		SeuLobatosModVariables.MapVariables.get(world).syncData(world);
	}
}