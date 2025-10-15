package net.mcreator.seulobatos.procedures;

import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.sounds.SoundSource;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.resources.ResourceKey;
import net.minecraft.core.registries.Registries;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.BlockPos;

import net.mcreator.seulobatos.init.SeuLobatosModItems;
import net.mcreator.seulobatos.init.SeuLobatosModEntities;
import net.mcreator.seulobatos.entity.AmigoEntity;
import net.mcreator.seulobatos.SeuLobatosMod;

import java.util.Comparator;

public class AmigosLivingEntityIsHitWithItemProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity, Entity sourceentity) {
		if (entity == null || sourceentity == null)
			return;
		if (sourceentity instanceof Player _player) {
			ItemStack _stktoremove = new ItemStack(SeuLobatosModItems.AMIGOS.get());
			_player.getInventory().clearOrCountMatchingItems(p -> _stktoremove.getItem() == p.getItem(), 1, _player.inventoryMenu.getCraftSlots());
		}
		if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
			_entity.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 240, 254, false, false));
		if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
			_entity.addEffect(new MobEffectInstance(MobEffects.DIG_SLOWDOWN, 240, 254, false, false));
		if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
			_entity.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, 240, 254, false, false));
		if (sourceentity instanceof LivingEntity _entity && !_entity.level().isClientSide())
			_entity.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 240, 254, false, false));
		if (sourceentity instanceof LivingEntity _entity && !_entity.level().isClientSide())
			_entity.addEffect(new MobEffectInstance(MobEffects.DIG_SLOWDOWN, 240, 254, false, false));
		if (sourceentity instanceof LivingEntity _entity && !_entity.level().isClientSide())
			_entity.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, 240, 254, false, false));
		if (world instanceof ServerLevel _level) {
			Entity entityToSpawn = SeuLobatosModEntities.AMIGO.get().spawn(_level, BlockPos.containing(sourceentity.getX() + 1, sourceentity.getY(), sourceentity.getZ()), EntitySpawnReason.MOB_SUMMONED);
			if (entityToSpawn != null) {
				entityToSpawn.setYRot(sourceentity.getYRot());
				entityToSpawn.setYBodyRot(sourceentity.getYRot());
				entityToSpawn.setYHeadRot(sourceentity.getYRot());
				entityToSpawn.setXRot(sourceentity.getXRot());
				entityToSpawn.setDeltaMovement((sourceentity.getLookAngle().x), (sourceentity.getLookAngle().x), (sourceentity.getLookAngle().z));
			}
		}
		if (world instanceof ServerLevel _level) {
			Entity entityToSpawn = SeuLobatosModEntities.AMIGO.get().spawn(_level, BlockPos.containing(sourceentity.getX() - 1, sourceentity.getY(), sourceentity.getZ()), EntitySpawnReason.MOB_SUMMONED);
			if (entityToSpawn != null) {
				entityToSpawn.setYRot(sourceentity.getYRot());
				entityToSpawn.setYBodyRot(sourceentity.getYRot());
				entityToSpawn.setYHeadRot(sourceentity.getYRot());
				entityToSpawn.setXRot(sourceentity.getXRot());
				entityToSpawn.setDeltaMovement((sourceentity.getLookAngle().x), (sourceentity.getLookAngle().x), (sourceentity.getLookAngle().z));
			}
		}
		if (world instanceof Level _level) {
			if (!_level.isClientSide()) {
				_level.playSound(null, BlockPos.containing(x, y, z), BuiltInRegistries.SOUND_EVENT.getValue(ResourceLocation.parse("seu_lobatos:amigos")), SoundSource.NEUTRAL, 1, 1);
			} else {
				_level.playLocalSound(x, y, z, BuiltInRegistries.SOUND_EVENT.getValue(ResourceLocation.parse("seu_lobatos:amigos")), SoundSource.NEUTRAL, 1, 1, false);
			}
		}
		SeuLobatosMod.queueServerWork(190, () -> {
			entity.hurt(new DamageSource(world.holderOrThrow(ResourceKey.create(Registries.DAMAGE_TYPE, ResourceLocation.parse("seu_lobatos:medo")))), 100000);
			if (sourceentity instanceof LivingEntity _entity)
				_entity.removeAllEffects();
			{
				final Vec3 _center = new Vec3(x, y, z);
				for (Entity entityiterator : world.getEntitiesOfClass(Entity.class, new AABB(_center, _center).inflate(10 / 2d), e -> true).stream().sorted(Comparator.comparingDouble(_entcnd -> _entcnd.distanceToSqr(_center))).toList()) {
					if (entityiterator instanceof AmigoEntity) {
						if (!entityiterator.level().isClientSide())
							entityiterator.discard();
					}
				}
			}
			if (!(sourceentity.getDisplayName().getString()).equals("Dev")) {
				if (!(sourceentity.getDisplayName().getString()).equals("Mant776")) {
					SeuLobatosMod.queueServerWork(40, () -> {
						if (world instanceof Level _level) {
							if (!_level.isClientSide()) {
								_level.playSound(null, BlockPos.containing(x, y, z), BuiltInRegistries.SOUND_EVENT.getValue(ResourceLocation.parse("seu_lobatos:gritaum")), SoundSource.NEUTRAL, 1, 1);
							} else {
								_level.playLocalSound(x, y, z, BuiltInRegistries.SOUND_EVENT.getValue(ResourceLocation.parse("seu_lobatos:gritaum")), SoundSource.NEUTRAL, 1, 1, false);
							}
						}
					});
				}
			}
		});
	}
}