package net.mcreator.seulobatos.procedures;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;

import net.mcreator.seulobatos.init.SeuLobatosModMobEffects;
import net.mcreator.seulobatos.init.SeuLobatosModItems;

public class Killstreak50100OnEffectActiveTickProcedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		if (!((entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() == SeuLobatosModItems.KILLSTREAKSWORD.get())) {
			if (entity instanceof LivingEntity _entity)
				_entity.removeEffect(SeuLobatosModMobEffects.KILLSTREAK_50100);
		}
	}
}