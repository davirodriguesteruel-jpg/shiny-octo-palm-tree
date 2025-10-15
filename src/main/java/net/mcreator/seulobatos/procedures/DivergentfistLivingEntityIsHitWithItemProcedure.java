package net.mcreator.seulobatos.procedures;

import net.minecraft.world.phys.Vec3;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.util.RandomSource;
import net.minecraft.util.Mth;
import net.minecraft.sounds.SoundSource;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.BlockPos;
import net.minecraft.advancements.AdvancementProgress;
import net.minecraft.advancements.AdvancementHolder;

import net.mcreator.seulobatos.network.SeuLobatosModVariables;
import net.mcreator.seulobatos.init.SeuLobatosModParticleTypes;
import net.mcreator.seulobatos.init.SeuLobatosModMobEffects;
import net.mcreator.seulobatos.SeuLobatosMod;

public class DivergentfistLivingEntityIsHitWithItemProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity, Entity sourceentity) {
		if (entity == null || sourceentity == null)
			return;
		if (sourceentity.getData(SeuLobatosModVariables.PLAYER_VARIABLES).cursed_energy_item > 0) {
			if (entity instanceof LivingEntity _livEnt0 && _livEnt0.hasEffect(SeuLobatosModMobEffects.BLACKFLASHLIKELINESS)) {
				if (Math.random() < 0.5) {
					if (sourceentity.getData(SeuLobatosModVariables.PLAYER_VARIABLES).cursed_energy_item > 19) {
						if (sourceentity instanceof ServerPlayer _player) {
							AdvancementHolder _adv = _player.server.getAdvancements().get(ResourceLocation.parse("seu_lobatos:strongblackflashadvc"));
							if (_adv != null) {
								AdvancementProgress _ap = _player.getAdvancements().getOrStartProgress(_adv);
								if (!_ap.isDone()) {
									for (String criteria : _ap.getRemainingCriteria())
										_player.getAdvancements().award(_adv, criteria);
								}
							}
						}
						if (sourceentity instanceof ServerPlayer _player) {
							AdvancementHolder _adv = _player.server.getAdvancements().get(ResourceLocation.parse("seu_lobatos:blackflashadv"));
							if (_adv != null) {
								AdvancementProgress _ap = _player.getAdvancements().getOrStartProgress(_adv);
								if (!_ap.isDone()) {
									for (String criteria : _ap.getRemainingCriteria())
										_player.getAdvancements().award(_adv, criteria);
								}
							}
						}
						{
							SeuLobatosModVariables.PlayerVariables _vars = sourceentity.getData(SeuLobatosModVariables.PLAYER_VARIABLES);
							_vars.cursed_energy_item = 0;
							_vars.syncPlayerVariables(sourceentity);
						}
						if (world instanceof Level _level) {
							if (!_level.isClientSide()) {
								_level.playSound(null, BlockPos.containing(x, y, z), BuiltInRegistries.SOUND_EVENT.getValue(ResourceLocation.parse("seu_lobatos:black_flash")), SoundSource.NEUTRAL, (float) 1.5, 1);
							} else {
								_level.playLocalSound(x, y, z, BuiltInRegistries.SOUND_EVENT.getValue(ResourceLocation.parse("seu_lobatos:black_flash")), SoundSource.NEUTRAL, (float) 1.5, 1, false);
							}
						}
						if (world instanceof ServerLevel _level)
							_level.sendParticles((SimpleParticleType) (SeuLobatosModParticleTypes.BLACKFLASH.get()), x, y, z, 350, 1, 1, 1, 1);
						if (sourceentity instanceof LivingEntity _entity && !_entity.level().isClientSide())
							_entity.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 60, 254));
						if (sourceentity instanceof LivingEntity _entity && !_entity.level().isClientSide())
							_entity.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, 60, 254));
						if (sourceentity instanceof LivingEntity _entity && !_entity.level().isClientSide())
							_entity.addEffect(new MobEffectInstance(MobEffects.DIG_SLOWDOWN, 60, 254));
						if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
							_entity.addEffect(new MobEffectInstance(SeuLobatosModMobEffects.BLACKFLASHPARTICLES, 60, 1));
						if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
							_entity.addEffect(new MobEffectInstance(MobEffects.DIG_SLOWDOWN, 60, 254));
						SeuLobatosMod.queueServerWork(40, () -> {
							if (world instanceof Level _level) {
								if (!_level.isClientSide()) {
									_level.playSound(null, BlockPos.containing(x, y, z), BuiltInRegistries.SOUND_EVENT.getValue(ResourceLocation.parse("seu_lobatos:strong_black_flash")), SoundSource.NEUTRAL, (float) 1.5, 1);
								} else {
									_level.playLocalSound(x, y, z, BuiltInRegistries.SOUND_EVENT.getValue(ResourceLocation.parse("seu_lobatos:strong_black_flash")), SoundSource.NEUTRAL, (float) 1.5, 1, false);
								}
							}
							if (world instanceof ServerLevel _level)
								_level.sendParticles((SimpleParticleType) (SeuLobatosModParticleTypes.BLACKFLASH.get()), x, y, z, 350, 1, 1, 1, 1);
							if (sourceentity instanceof LivingEntity _entity)
								_entity.removeAllEffects();
							if (entity instanceof LivingEntity _entity)
								_entity.removeAllEffects();
							entity.hurt(new DamageSource(world.holderOrThrow(DamageTypes.GENERIC)), 340);
							SeuLobatosMod.queueServerWork(1, () -> {
								if (sourceentity instanceof LivingEntity _entity && !_entity.level().isClientSide())
									_entity.addEffect(new MobEffectInstance(SeuLobatosModMobEffects.BLACKFLASHLIKELINESS, 400, 1));
							});
						});
					} else {
						{
							SeuLobatosModVariables.PlayerVariables _vars = sourceentity.getData(SeuLobatosModVariables.PLAYER_VARIABLES);
							_vars.cursed_energy_item = 0;
							_vars.syncPlayerVariables(sourceentity);
						}
						if (sourceentity instanceof ServerPlayer _player) {
							AdvancementHolder _adv = _player.server.getAdvancements().get(ResourceLocation.parse("seu_lobatos:blackflashadv"));
							if (_adv != null) {
								AdvancementProgress _ap = _player.getAdvancements().getOrStartProgress(_adv);
								if (!_ap.isDone()) {
									for (String criteria : _ap.getRemainingCriteria())
										_player.getAdvancements().award(_adv, criteria);
								}
							}
						}
						if (world instanceof Level _level) {
							if (!_level.isClientSide()) {
								_level.playSound(null, BlockPos.containing(x, y, z), BuiltInRegistries.SOUND_EVENT.getValue(ResourceLocation.parse("seu_lobatos:black_flash")), SoundSource.NEUTRAL, (float) 1.5, 1);
							} else {
								_level.playLocalSound(x, y, z, BuiltInRegistries.SOUND_EVENT.getValue(ResourceLocation.parse("seu_lobatos:black_flash")), SoundSource.NEUTRAL, (float) 1.5, 1, false);
							}
						}
						if (world instanceof ServerLevel _level)
							_level.sendParticles((SimpleParticleType) (SeuLobatosModParticleTypes.BLACKFLASH.get()), x, y, z, 350, 1, 1, 1, 1);
						entity.hurt(new DamageSource(world.holderOrThrow(DamageTypes.GENERIC)), (float) (sourceentity.getData(SeuLobatosModVariables.PLAYER_VARIABLES).cursed_energy_item * 4 + Mth.nextDouble(RandomSource.create(), 25, 50)));
						entity.setDeltaMovement(new Vec3((sourceentity.getLookAngle().x + sourceentity.getData(SeuLobatosModVariables.PLAYER_VARIABLES).cursed_energy_item * 2),
								(sourceentity.getLookAngle().y + sourceentity.getData(SeuLobatosModVariables.PLAYER_VARIABLES).cursed_energy_item * 2),
								(sourceentity.getLookAngle().z + sourceentity.getData(SeuLobatosModVariables.PLAYER_VARIABLES).cursed_energy_item * 2)));
					}
				} else {
					if (world instanceof Level _level) {
						if (!_level.isClientSide()) {
							_level.playSound(null, BlockPos.containing(x, y, z), BuiltInRegistries.SOUND_EVENT.getValue(ResourceLocation.parse("seu_lobatos:dbz_punch")), SoundSource.NEUTRAL, 1, 1);
						} else {
							_level.playLocalSound(x, y, z, BuiltInRegistries.SOUND_EVENT.getValue(ResourceLocation.parse("seu_lobatos:dbz_punch")), SoundSource.NEUTRAL, 1, 1, false);
						}
					}
					if (world instanceof Level _level) {
						if (!_level.isClientSide()) {
							_level.playSound(null, BlockPos.containing(x, y, z), BuiltInRegistries.SOUND_EVENT.getValue(ResourceLocation.parse("item.firecharge.use")), SoundSource.NEUTRAL, 2, 1);
						} else {
							_level.playLocalSound(x, y, z, BuiltInRegistries.SOUND_EVENT.getValue(ResourceLocation.parse("item.firecharge.use")), SoundSource.NEUTRAL, 2, 1, false);
						}
					}
					if (world instanceof ServerLevel _level)
						_level.sendParticles(ParticleTypes.SOUL_FIRE_FLAME, (entity.getX()), (entity.getY()), (entity.getZ()), 150, 1, 1, 1, 1);
					entity.hurt(new DamageSource(world.holderOrThrow(DamageTypes.GENERIC)), (float) (sourceentity.getData(SeuLobatosModVariables.PLAYER_VARIABLES).cursed_energy_item * Mth.nextDouble(RandomSource.create(), 4, 5)));
					{
						SeuLobatosModVariables.PlayerVariables _vars = sourceentity.getData(SeuLobatosModVariables.PLAYER_VARIABLES);
						_vars.cursed_energy_item = 0;
						_vars.syncPlayerVariables(sourceentity);
					}
					entity.setDeltaMovement(new Vec3((sourceentity.getLookAngle().x + sourceentity.getData(SeuLobatosModVariables.PLAYER_VARIABLES).cursed_energy_item * 2),
							(sourceentity.getLookAngle().y + sourceentity.getData(SeuLobatosModVariables.PLAYER_VARIABLES).cursed_energy_item * 2),
							(sourceentity.getLookAngle().z + sourceentity.getData(SeuLobatosModVariables.PLAYER_VARIABLES).cursed_energy_item * 2)));
				}
			} else {
				if (Math.random() < 0.2) {
					if (sourceentity.getData(SeuLobatosModVariables.PLAYER_VARIABLES).cursed_energy_item > 19) {
						if (sourceentity instanceof ServerPlayer _player) {
							AdvancementHolder _adv = _player.server.getAdvancements().get(ResourceLocation.parse("seu_lobatos:strongblackflashadvc"));
							if (_adv != null) {
								AdvancementProgress _ap = _player.getAdvancements().getOrStartProgress(_adv);
								if (!_ap.isDone()) {
									for (String criteria : _ap.getRemainingCriteria())
										_player.getAdvancements().award(_adv, criteria);
								}
							}
						}
						if (sourceentity instanceof ServerPlayer _player) {
							AdvancementHolder _adv = _player.server.getAdvancements().get(ResourceLocation.parse("seu_lobatos:blackflashadv"));
							if (_adv != null) {
								AdvancementProgress _ap = _player.getAdvancements().getOrStartProgress(_adv);
								if (!_ap.isDone()) {
									for (String criteria : _ap.getRemainingCriteria())
										_player.getAdvancements().award(_adv, criteria);
								}
							}
						}
						{
							SeuLobatosModVariables.PlayerVariables _vars = sourceentity.getData(SeuLobatosModVariables.PLAYER_VARIABLES);
							_vars.cursed_energy_item = 0;
							_vars.syncPlayerVariables(sourceentity);
						}
						if (world instanceof Level _level) {
							if (!_level.isClientSide()) {
								_level.playSound(null, BlockPos.containing(x, y, z), BuiltInRegistries.SOUND_EVENT.getValue(ResourceLocation.parse("seu_lobatos:black_flash")), SoundSource.NEUTRAL, (float) 1.5, 1);
							} else {
								_level.playLocalSound(x, y, z, BuiltInRegistries.SOUND_EVENT.getValue(ResourceLocation.parse("seu_lobatos:black_flash")), SoundSource.NEUTRAL, (float) 1.5, 1, false);
							}
						}
						if (world instanceof ServerLevel _level)
							_level.sendParticles((SimpleParticleType) (SeuLobatosModParticleTypes.BLACKFLASH.get()), x, y, z, 350, 1, 1, 1, 1);
						if (sourceentity instanceof LivingEntity _entity && !_entity.level().isClientSide())
							_entity.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 60, 254));
						if (sourceentity instanceof LivingEntity _entity && !_entity.level().isClientSide())
							_entity.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, 60, 254));
						if (sourceentity instanceof LivingEntity _entity && !_entity.level().isClientSide())
							_entity.addEffect(new MobEffectInstance(MobEffects.DIG_SLOWDOWN, 60, 254));
						if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
							_entity.addEffect(new MobEffectInstance(SeuLobatosModMobEffects.BLACKFLASHPARTICLES, 60, 1));
						if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
							_entity.addEffect(new MobEffectInstance(MobEffects.DIG_SLOWDOWN, 60, 254));
						SeuLobatosMod.queueServerWork(40, () -> {
							if (world instanceof Level _level) {
								if (!_level.isClientSide()) {
									_level.playSound(null, BlockPos.containing(x, y, z), BuiltInRegistries.SOUND_EVENT.getValue(ResourceLocation.parse("seu_lobatos:strong_black_flash")), SoundSource.NEUTRAL, (float) 1.5, 1);
								} else {
									_level.playLocalSound(x, y, z, BuiltInRegistries.SOUND_EVENT.getValue(ResourceLocation.parse("seu_lobatos:strong_black_flash")), SoundSource.NEUTRAL, (float) 1.5, 1, false);
								}
							}
							if (world instanceof ServerLevel _level)
								_level.sendParticles((SimpleParticleType) (SeuLobatosModParticleTypes.BLACKFLASH.get()), x, y, z, 350, 1, 1, 1, 1);
							if (sourceentity instanceof LivingEntity _entity)
								_entity.removeAllEffects();
							if (entity instanceof LivingEntity _entity)
								_entity.removeAllEffects();
							entity.hurt(new DamageSource(world.holderOrThrow(DamageTypes.GENERIC)), 340);
							SeuLobatosMod.queueServerWork(1, () -> {
								if (sourceentity instanceof LivingEntity _entity && !_entity.level().isClientSide())
									_entity.addEffect(new MobEffectInstance(SeuLobatosModMobEffects.BLACKFLASHLIKELINESS, 400, 1));
							});
						});
					} else {
						{
							SeuLobatosModVariables.PlayerVariables _vars = sourceentity.getData(SeuLobatosModVariables.PLAYER_VARIABLES);
							_vars.cursed_energy_item = 0;
							_vars.syncPlayerVariables(sourceentity);
						}
						if (sourceentity instanceof LivingEntity _entity && !_entity.level().isClientSide())
							_entity.addEffect(new MobEffectInstance(SeuLobatosModMobEffects.BLACKFLASHLIKELINESS, 100, 1));
						if (entity instanceof ServerPlayer _player) {
							AdvancementHolder _adv = _player.server.getAdvancements().get(ResourceLocation.parse("seu_lobatos:blackflashadv"));
							if (_adv != null) {
								AdvancementProgress _ap = _player.getAdvancements().getOrStartProgress(_adv);
								if (!_ap.isDone()) {
									for (String criteria : _ap.getRemainingCriteria())
										_player.getAdvancements().award(_adv, criteria);
								}
							}
						}
						if (world instanceof Level _level) {
							if (!_level.isClientSide()) {
								_level.playSound(null, BlockPos.containing(x, y, z), BuiltInRegistries.SOUND_EVENT.getValue(ResourceLocation.parse("seu_lobatos:black_flash")), SoundSource.NEUTRAL, (float) 1.5, 1);
							} else {
								_level.playLocalSound(x, y, z, BuiltInRegistries.SOUND_EVENT.getValue(ResourceLocation.parse("seu_lobatos:black_flash")), SoundSource.NEUTRAL, (float) 1.5, 1, false);
							}
						}
						if (world instanceof ServerLevel _level)
							_level.sendParticles((SimpleParticleType) (SeuLobatosModParticleTypes.BLACKFLASH.get()), x, y, z, 350, 1, 1, 1, 1);
						entity.hurt(new DamageSource(world.holderOrThrow(DamageTypes.GENERIC)), (float) (sourceentity.getData(SeuLobatosModVariables.PLAYER_VARIABLES).cursed_energy_item * 4 + Mth.nextDouble(RandomSource.create(), 25, 50)));
						entity.setDeltaMovement(new Vec3((sourceentity.getLookAngle().x + sourceentity.getData(SeuLobatosModVariables.PLAYER_VARIABLES).cursed_energy_item * 2),
								(sourceentity.getLookAngle().y + sourceentity.getData(SeuLobatosModVariables.PLAYER_VARIABLES).cursed_energy_item * 2),
								(sourceentity.getLookAngle().z + sourceentity.getData(SeuLobatosModVariables.PLAYER_VARIABLES).cursed_energy_item * 2)));
					}
				} else {
					if (world instanceof Level _level) {
						if (!_level.isClientSide()) {
							_level.playSound(null, BlockPos.containing(x, y, z), BuiltInRegistries.SOUND_EVENT.getValue(ResourceLocation.parse("seu_lobatos:dbz_punch")), SoundSource.NEUTRAL, 1, 1);
						} else {
							_level.playLocalSound(x, y, z, BuiltInRegistries.SOUND_EVENT.getValue(ResourceLocation.parse("seu_lobatos:dbz_punch")), SoundSource.NEUTRAL, 1, 1, false);
						}
					}
					if (world instanceof Level _level) {
						if (!_level.isClientSide()) {
							_level.playSound(null, BlockPos.containing(x, y, z), BuiltInRegistries.SOUND_EVENT.getValue(ResourceLocation.parse("item.firecharge.use")), SoundSource.NEUTRAL, 2, 1);
						} else {
							_level.playLocalSound(x, y, z, BuiltInRegistries.SOUND_EVENT.getValue(ResourceLocation.parse("item.firecharge.use")), SoundSource.NEUTRAL, 2, 1, false);
						}
					}
					if (world instanceof ServerLevel _level)
						_level.sendParticles(ParticleTypes.SOUL_FIRE_FLAME, (entity.getX()), (entity.getY()), (entity.getZ()), 150, 1, 1, 1, 1);
					entity.hurt(new DamageSource(world.holderOrThrow(DamageTypes.GENERIC)), (float) (sourceentity.getData(SeuLobatosModVariables.PLAYER_VARIABLES).cursed_energy_item * Mth.nextDouble(RandomSource.create(), 4, 5)));
					{
						SeuLobatosModVariables.PlayerVariables _vars = sourceentity.getData(SeuLobatosModVariables.PLAYER_VARIABLES);
						_vars.cursed_energy_item = 0;
						_vars.syncPlayerVariables(sourceentity);
					}
					entity.setDeltaMovement(new Vec3((sourceentity.getLookAngle().x + sourceentity.getData(SeuLobatosModVariables.PLAYER_VARIABLES).cursed_energy_item * 2),
							(sourceentity.getLookAngle().y + sourceentity.getData(SeuLobatosModVariables.PLAYER_VARIABLES).cursed_energy_item * 2),
							(sourceentity.getLookAngle().z + sourceentity.getData(SeuLobatosModVariables.PLAYER_VARIABLES).cursed_energy_item * 2)));
				}
			}
		} else {
			if (world instanceof Level _level) {
				if (!_level.isClientSide()) {
					_level.playSound(null, BlockPos.containing(x, y, z), BuiltInRegistries.SOUND_EVENT.getValue(ResourceLocation.parse("seu_lobatos:dbz_punch")), SoundSource.NEUTRAL, 1, 1);
				} else {
					_level.playLocalSound(x, y, z, BuiltInRegistries.SOUND_EVENT.getValue(ResourceLocation.parse("seu_lobatos:dbz_punch")), SoundSource.NEUTRAL, 1, 1, false);
				}
			}
			entity.hurt(new DamageSource(world.holderOrThrow(DamageTypes.GENERIC)), (float) Mth.nextDouble(RandomSource.create(), 2, 3));
		}
	}
}