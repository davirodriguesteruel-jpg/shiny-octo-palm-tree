package net.mcreator.seulobatos.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.tags.TagKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.resources.ResourceKey;
import net.minecraft.core.registries.Registries;

import net.mcreator.seulobatos.init.SeuLobatosModMobEffects;

public class UltrairradiacaoOnEffectActiveTickProcedure {
	public static void execute(LevelAccessor world, Entity entity) {
		if (entity == null)
			return;
		if (!entity.getType().is(TagKey.create(Registries.ENTITY_TYPE, ResourceLocation.parse("minecraft:superliqimune")))) {
			if (!(entity instanceof LivingEntity _livEnt1 && _livEnt1.hasEffect(SeuLobatosModMobEffects.ANTIIRRADIACAO))) {
				entity.hurt(new DamageSource(world.holderOrThrow(ResourceKey.create(Registries.DAMAGE_TYPE, ResourceLocation.parse("seu_lobatos:liquido_toxico_e_irradiado")))),
						(entity instanceof LivingEntity _livEnt ? _livEnt.getMaxHealth() : -1) * (entity instanceof LivingEntity _livEnt ? _livEnt.getMaxHealth() : -1) * 10);
			}
		}
	}
}