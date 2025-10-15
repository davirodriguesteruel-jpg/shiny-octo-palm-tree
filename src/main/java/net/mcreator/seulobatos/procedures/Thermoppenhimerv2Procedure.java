package net.mcreator.seulobatos.procedures;

import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.sounds.SoundSource;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.BlockPos;

import net.mcreator.seulobatos.network.SeuLobatosModVariables;
import net.mcreator.seulobatos.init.SeuLobatosModMobEffects;
import net.mcreator.seulobatos.init.SeuLobatosModEntities;
import net.mcreator.seulobatos.SeuLobatosMod;

import java.util.Comparator;

public class Thermoppenhimerv2Procedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		if ((entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() == Items.FLINT_AND_STEEL) {
			if (world instanceof Level _level) {
				if (!_level.isClientSide()) {
					_level.playSound(null, BlockPos.containing(x, y, z), BuiltInRegistries.SOUND_EVENT.getValue(ResourceLocation.parse("entity.tnt.primed")), SoundSource.NEUTRAL, 1, 1);
				} else {
					_level.playLocalSound(x, y, z, BuiltInRegistries.SOUND_EVENT.getValue(ResourceLocation.parse("entity.tnt.primed")), SoundSource.NEUTRAL, 1, 1, false);
				}
			}
			SeuLobatosMod.queueServerWork(100, () -> {
				{
					final Vec3 _center = new Vec3(x, y, z);
					for (Entity entityiterator : world.getEntitiesOfClass(Entity.class, new AABB(_center, _center).inflate(200 / 2d), e -> true).stream().sorted(Comparator.comparingDouble(_entcnd -> _entcnd.distanceToSqr(_center))).toList()) {
						if (entityiterator instanceof LivingEntity _entity && !_entity.level().isClientSide())
							_entity.addEffect(new MobEffectInstance(SeuLobatosModMobEffects.SUPERIRRADIACAO, 2400, 255));
						entityiterator.hurt(new DamageSource(world.holderOrThrow(DamageTypes.EXPLOSION)), 10000);
						{
							SeuLobatosModVariables.PlayerVariables _vars = entityiterator.getData(SeuLobatosModVariables.PLAYER_VARIABLES);
							_vars.coisadabombaparecendo = 1;
							_vars.syncPlayerVariables(entityiterator);
						}
						SeuLobatosMod.queueServerWork(60, () -> {
							{
								SeuLobatosModVariables.PlayerVariables _vars = entityiterator.getData(SeuLobatosModVariables.PLAYER_VARIABLES);
								_vars.coisadabombaparecendo = 0;
								_vars.syncPlayerVariables(entityiterator);
							}
						});
						if (world instanceof Level _level) {
							if (!_level.isClientSide()) {
								_level.playSound(null, BlockPos.containing(entityiterator.getX(), entityiterator.getY(), entityiterator.getZ()), BuiltInRegistries.SOUND_EVENT.getValue(ResourceLocation.parse("seu_lobatos:boomnuclear")),
										SoundSource.NEUTRAL, 1, 1);
							} else {
								_level.playLocalSound((entityiterator.getX()), (entityiterator.getY()), (entityiterator.getZ()), BuiltInRegistries.SOUND_EVENT.getValue(ResourceLocation.parse("seu_lobatos:boomnuclear")), SoundSource.NEUTRAL, 1, 1,
										false);
							}
						}
					}
				}
				if (world instanceof ServerLevel _level) {
					Entity entityToSpawn = SeuLobatosModEntities.NUCLEARMUSHROOM.get().spawn(_level, BlockPos.containing(x, y, z), EntitySpawnReason.MOB_SUMMONED);
					if (entityToSpawn != null) {
						entityToSpawn.setDeltaMovement(0, 0, 0);
					}
				}
				if (world instanceof Level _level && !_level.isClientSide())
					_level.explode(null, x, y, z, 120, Level.ExplosionInteraction.TNT);
				if (world instanceof Level _level && !_level.isClientSide())
					_level.explode(null, (x + 20), y, z, 120, Level.ExplosionInteraction.TNT);
				if (world instanceof Level _level && !_level.isClientSide())
					_level.explode(null, x, y, (z + 20), 120, Level.ExplosionInteraction.TNT);
				if (world instanceof Level _level && !_level.isClientSide())
					_level.explode(null, x, (y + 20), z, 120, Level.ExplosionInteraction.TNT);
				if (world instanceof Level _level && !_level.isClientSide())
					_level.explode(null, (x + 20), y, (z + 20), 120, Level.ExplosionInteraction.TNT);
				if (world instanceof Level _level && !_level.isClientSide())
					_level.explode(null, (x - 20), y, (z - 20), 120, Level.ExplosionInteraction.TNT);
				if (world instanceof Level _level && !_level.isClientSide())
					_level.explode(null, (x + 20), y, (z - 20), 120, Level.ExplosionInteraction.TNT);
				if (world instanceof Level _level && !_level.isClientSide())
					_level.explode(null, (x - 20), y, (z + 20), 120, Level.ExplosionInteraction.TNT);
				if (world instanceof Level _level && !_level.isClientSide())
					_level.explode(null, (x + 10), y, z, 100, Level.ExplosionInteraction.TNT);
				if (world instanceof Level _level && !_level.isClientSide())
					_level.explode(null, x, y, (z + 10), 100, Level.ExplosionInteraction.TNT);
				if (world instanceof Level _level && !_level.isClientSide())
					_level.explode(null, x, (y + 10), z, 100, Level.ExplosionInteraction.TNT);
				if (world instanceof Level _level && !_level.isClientSide())
					_level.explode(null, (x + 10), y, (z + 10), 100, Level.ExplosionInteraction.TNT);
				if (world instanceof Level _level && !_level.isClientSide())
					_level.explode(null, (x - 10), y, (z - 10), 100, Level.ExplosionInteraction.TNT);
				if (world instanceof Level _level && !_level.isClientSide())
					_level.explode(null, (x + 10), y, (z - 10), 100, Level.ExplosionInteraction.TNT);
				if (world instanceof Level _level && !_level.isClientSide())
					_level.explode(null, (x - 10), y, (z + 10), 100, Level.ExplosionInteraction.TNT);
			});
		}
	}
}