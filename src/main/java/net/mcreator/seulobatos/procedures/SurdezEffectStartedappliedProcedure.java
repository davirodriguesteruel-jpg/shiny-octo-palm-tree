package net.mcreator.seulobatos.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.resources.ResourceKey;
import net.minecraft.core.registries.Registries;

import net.mcreator.seulobatos.init.SeuLobatosModMobEffects;

public class SurdezEffectStartedappliedProcedure {
	public static void execute(LevelAccessor world, Entity entity) {
		if (entity == null)
			return;
		entity.hurt(new DamageSource(world.holderOrThrow(ResourceKey.create(Registries.DAMAGE_TYPE, ResourceLocation.parse("seu_lobatos:timpanosestourados")))),
				(entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(SeuLobatosModMobEffects.SURDEZ) ? _livEnt.getEffect(SeuLobatosModMobEffects.SURDEZ).getAmplifier() : 0) + 1);
	}
}