package net.mcreator.seulobatos.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.resources.ResourceLocation;

public class ShotgunloadedSpecialInformationProcedure {
	public static String execute(Entity entity) {
		if (entity == null)
			return "";
		if (entity instanceof ServerPlayer _plr0 && _plr0.level() instanceof ServerLevel && _plr0.getAdvancements().getOrStartProgress(_plr0.server.getAdvancements().get(ResourceLocation.parse("seu_lobatos:parry_adv"))).isDone()) {
			return " Shift Right-Click for a \u00A7cShotgun Parry";
		}
		return " [LOCKED]";
	}
}