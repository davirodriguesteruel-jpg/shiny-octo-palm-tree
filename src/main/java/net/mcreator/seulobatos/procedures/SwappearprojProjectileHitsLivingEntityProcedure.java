package net.mcreator.seulobatos.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.world.entity.Entity;
import net.minecraft.sounds.SoundSource;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.BlockPos;

import net.mcreator.seulobatos.network.SeuLobatosModVariables;
import net.mcreator.seulobatos.SeuLobatosMod;

public class SwappearprojProjectileHitsLivingEntityProcedure {
	public static void execute(LevelAccessor world, Entity entity, Entity sourceentity) {
		if (entity == null || sourceentity == null)
			return;
		SeuLobatosModVariables.MapVariables.get(world).swap_pearl_x = sourceentity.getX();
		SeuLobatosModVariables.MapVariables.get(world).syncData(world);
		SeuLobatosModVariables.MapVariables.get(world).swap_pearl_y = sourceentity.getY();
		SeuLobatosModVariables.MapVariables.get(world).syncData(world);
		SeuLobatosModVariables.MapVariables.get(world).swap_pearl_z = sourceentity.getZ();
		SeuLobatosModVariables.MapVariables.get(world).syncData(world);
		SeuLobatosMod.queueServerWork(1, () -> {
			{
				Entity _ent = sourceentity;
				_ent.teleportTo((entity.getX()), (entity.getY()), (entity.getZ()));
				if (_ent instanceof ServerPlayer _serverPlayer)
					_serverPlayer.connection.teleport((entity.getX()), (entity.getY()), (entity.getZ()), _ent.getYRot(), _ent.getXRot());
			}
			{
				Entity _ent = entity;
				_ent.teleportTo(SeuLobatosModVariables.MapVariables.get(world).swap_pearl_x, SeuLobatosModVariables.MapVariables.get(world).swap_pearl_y, SeuLobatosModVariables.MapVariables.get(world).swap_pearl_z);
				if (_ent instanceof ServerPlayer _serverPlayer)
					_serverPlayer.connection.teleport(SeuLobatosModVariables.MapVariables.get(world).swap_pearl_x, SeuLobatosModVariables.MapVariables.get(world).swap_pearl_y, SeuLobatosModVariables.MapVariables.get(world).swap_pearl_z,
							_ent.getYRot(), _ent.getXRot());
			}
			SeuLobatosMod.queueServerWork(2, () -> {
				if (world instanceof Level _level) {
					if (!_level.isClientSide()) {
						_level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), BuiltInRegistries.SOUND_EVENT.getValue(ResourceLocation.parse("entity.enderman.teleport")), SoundSource.NEUTRAL, 1, 1);
					} else {
						_level.playLocalSound((entity.getX()), (entity.getY()), (entity.getZ()), BuiltInRegistries.SOUND_EVENT.getValue(ResourceLocation.parse("entity.enderman.teleport")), SoundSource.NEUTRAL, 1, 1, false);
					}
				}
				if (world instanceof Level _level) {
					if (!_level.isClientSide()) {
						_level.playSound(null, BlockPos.containing(SeuLobatosModVariables.MapVariables.get(world).swap_pearl_x, SeuLobatosModVariables.MapVariables.get(world).swap_pearl_y, SeuLobatosModVariables.MapVariables.get(world).swap_pearl_z),
								BuiltInRegistries.SOUND_EVENT.getValue(ResourceLocation.parse("entity.enderman.teleport")), SoundSource.NEUTRAL, 1, 1);
					} else {
						_level.playLocalSound(SeuLobatosModVariables.MapVariables.get(world).swap_pearl_x, SeuLobatosModVariables.MapVariables.get(world).swap_pearl_y, SeuLobatosModVariables.MapVariables.get(world).swap_pearl_z,
								BuiltInRegistries.SOUND_EVENT.getValue(ResourceLocation.parse("entity.enderman.teleport")), SoundSource.NEUTRAL, 1, 1, false);
					}
				}
			});
		});
	}
}