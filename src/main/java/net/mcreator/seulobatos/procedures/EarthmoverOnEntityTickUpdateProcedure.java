package net.mcreator.seulobatos.procedures;

import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.sounds.SoundSource;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.BlockPos;

import net.mcreator.seulobatos.network.SeuLobatosModVariables;
import net.mcreator.seulobatos.SeuLobatosMod;

import java.util.Comparator;

public class EarthmoverOnEntityTickUpdateProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		if (!((entity instanceof Mob _mobEnt ? (Entity) _mobEnt.getTarget() : null) == null)) {
			if (Math.random() < 0.1) {
				if (Math.random() < 0.2) {
					if (Math.random() < 0.4) {
						{
							final Vec3 _center = new Vec3(x, y, z);
							for (Entity entityiterator : world.getEntitiesOfClass(Entity.class, new AABB(_center, _center).inflate(1200 / 2d), e -> true).stream().sorted(Comparator.comparingDouble(_entcnd -> _entcnd.distanceToSqr(_center)))
									.toList()) {
								if (entityiterator instanceof ServerPlayer || entityiterator instanceof Player) {
									{
										SeuLobatosModVariables.PlayerVariables _vars = entityiterator.getData(SeuLobatosModVariables.PLAYER_VARIABLES);
										_vars.coisadabombaparecendo = 1;
										_vars.syncPlayerVariables(entityiterator);
									}
									for (int index0 = 0; index0 < 10; index0++) {
										if (world instanceof Level _level) {
											if (!_level.isClientSide()) {
												_level.playSound(null, BlockPos.containing(entityiterator.getX(), entityiterator.getY(), entityiterator.getZ()),
														BuiltInRegistries.SOUND_EVENT.getValue(ResourceLocation.parse("entity.lightning_bolt.thunder")), SoundSource.NEUTRAL, 1, 1);
											} else {
												_level.playLocalSound((entityiterator.getX()), (entityiterator.getY()), (entityiterator.getZ()), BuiltInRegistries.SOUND_EVENT.getValue(ResourceLocation.parse("entity.lightning_bolt.thunder")),
														SoundSource.NEUTRAL, 1, 1, false);
											}
										}
									}
									SeuLobatosMod.queueServerWork(50, () -> {
										{
											SeuLobatosModVariables.PlayerVariables _vars = entityiterator.getData(SeuLobatosModVariables.PLAYER_VARIABLES);
											_vars.coisadabombaparecendo = 0;
											_vars.syncPlayerVariables(entityiterator);
										}
									});
								}
							}
						}
						for (int index1 = 0; index1 < 10; index1++) {
							if (world instanceof Level _level) {
								if (!_level.isClientSide()) {
									_level.playSound(null, BlockPos.containing(x, y, z), BuiltInRegistries.SOUND_EVENT.getValue(ResourceLocation.parse("entity.lightning_bolt.thunder")), SoundSource.NEUTRAL, 1, 1);
								} else {
									_level.playLocalSound(x, y, z, BuiltInRegistries.SOUND_EVENT.getValue(ResourceLocation.parse("entity.lightning_bolt.thunder")), SoundSource.NEUTRAL, 1, 1, false);
								}
							}
						}
						(entity instanceof Mob _mobEnt ? (Entity) _mobEnt.getTarget() : null).hurt(new DamageSource(world.holderOrThrow(DamageTypes.LIGHTNING_BOLT)), 3000000);
						if (world instanceof Level _level && !_level.isClientSide())
							_level.explode(null, ((entity instanceof Mob _mobEnt ? (Entity) _mobEnt.getTarget() : null).getX()), ((entity instanceof Mob _mobEnt ? (Entity) _mobEnt.getTarget() : null).getY()),
									((entity instanceof Mob _mobEnt ? (Entity) _mobEnt.getTarget() : null).getZ()), 25, Level.ExplosionInteraction.TNT);
					}
				}
			}
		}
	}
}