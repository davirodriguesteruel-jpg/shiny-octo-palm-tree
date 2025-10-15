package net.mcreator.seulobatos.procedures;

import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;

public class FranjinhaFinalOnEntityTickUpdateProcedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		if (!((entity.getVehicle()) == null)) {
			if (!((entity instanceof Mob _mobEnt ? (Entity) _mobEnt.getTarget() : null) == null)) {
				if (!(((entity.getVehicle()) instanceof Mob _mobEnt ? (Entity) _mobEnt.getTarget() : null) == (entity instanceof Mob _mobEnt ? (Entity) _mobEnt.getTarget() : null))) {
					if ((entity.getVehicle()) instanceof Mob _entity && (entity instanceof Mob _mobEnt ? (Entity) _mobEnt.getTarget() : null) instanceof LivingEntity _ent)
						_entity.setTarget(_ent);
				}
			}
		}
	}
}