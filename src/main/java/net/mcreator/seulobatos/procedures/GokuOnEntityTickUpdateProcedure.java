package net.mcreator.seulobatos.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.sounds.SoundSource;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.network.chat.Component;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.BlockPos;

import net.mcreator.seulobatos.init.SeuLobatosModParticleTypes;
import net.mcreator.seulobatos.init.SeuLobatosModMobEffects;
import net.mcreator.seulobatos.entity.GokuEntity;
import net.mcreator.seulobatos.SeuLobatosMod;

public class GokuOnEntityTickUpdateProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		if (entity instanceof LivingEntity _livEnt0 && _livEnt0.hasEffect(SeuLobatosModMobEffects.SSJ_2)) {
			if (world instanceof ServerLevel _level)
				_level.sendParticles((SimpleParticleType) (SeuLobatosModParticleTypes.SSJPARTICLE.get()), x, y, z, 10, 1, 1, 1, 1);
			if (entity instanceof GokuEntity _datEntSetL)
				_datEntSetL.getEntityData().set(GokuEntity.DATA_SSJ, true);
		}
		if (!((entity instanceof Mob _mobEnt ? (Entity) _mobEnt.getTarget() : null) == null)) {
			if (Math.random() < 0.1) {
				if (Math.random() < 0.1) {
					if (!(entity instanceof LivingEntity _livEnt5 && _livEnt5.hasEffect(SeuLobatosModMobEffects.SSJ_2))) {
						if (!world.isClientSide() && world.getServer() != null)
							world.getServer().getPlayerList().broadcastSystemMessage(Component.literal("Goku: hey, why don't we kick this up a notch?"), false);
						if (world instanceof Level _level) {
							if (!_level.isClientSide()) {
								_level.playSound(null, BlockPos.containing(x, y, z), BuiltInRegistries.SOUND_EVENT.getValue(ResourceLocation.parse("seu_lobatos:dbz_transform")), SoundSource.NEUTRAL, (float) 1.5, 1);
							} else {
								_level.playLocalSound(x, y, z, BuiltInRegistries.SOUND_EVENT.getValue(ResourceLocation.parse("seu_lobatos:dbz_transform")), SoundSource.NEUTRAL, (float) 1.5, 1, false);
							}
						}
						if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
							_entity.addEffect(new MobEffectInstance(SeuLobatosModMobEffects.SSJ_2, 6000, 1, false, false));
						if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
							_entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 6000, 2, false, false));
						if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
							_entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_BOOST, 6000, 3, false, false));
						if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
							_entity.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 6000, 1, false, false));
						if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
							_entity.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 6000, 2, false, false));
						if (entity instanceof LivingEntity _livingEntity13 && _livingEntity13.getAttributes().hasAttribute(Attributes.ATTACK_KNOCKBACK))
							_livingEntity13.getAttribute(Attributes.ATTACK_KNOCKBACK).setBaseValue(1);
						if (entity instanceof LivingEntity _livingEntity14 && _livingEntity14.getAttributes().hasAttribute(Attributes.MAX_HEALTH))
							_livingEntity14.getAttribute(Attributes.MAX_HEALTH).setBaseValue(80);
						if (entity instanceof LivingEntity _livingEntity15 && _livingEntity15.getAttributes().hasAttribute(Attributes.ATTACK_DAMAGE))
							_livingEntity15.getAttribute(Attributes.ATTACK_DAMAGE).setBaseValue(100);
						if (entity instanceof LivingEntity _livingEntity16 && _livingEntity16.getAttributes().hasAttribute(Attributes.KNOCKBACK_RESISTANCE))
							_livingEntity16.getAttribute(Attributes.KNOCKBACK_RESISTANCE).setBaseValue(1);
						SeuLobatosMod.queueServerWork(1, () -> {
							if (entity instanceof LivingEntity _entity)
								_entity.setHealth(80);
						});
					}
				}
			}
		}
	}
}