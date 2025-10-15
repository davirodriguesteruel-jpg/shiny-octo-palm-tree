package net.mcreator.seulobatos.procedures;

import net.neoforged.neoforge.items.ItemHandlerHelper;

import net.minecraft.world.phys.Vec3;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.LightningBolt;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.Entity;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.network.chat.Component;
import net.minecraft.core.BlockPos;

import net.mcreator.seulobatos.init.SeuLobatosModItems;
import net.mcreator.seulobatos.entity.SeuLobatosFinalFormEntity;
import net.mcreator.seulobatos.entity.ClebinhoEntity;
import net.mcreator.seulobatos.SeuLobatosMod;

public class VoidPrisonSelarProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity, Entity sourceentity) {
		if (entity == null || sourceentity == null)
			return;
		if (entity instanceof SeuLobatosFinalFormEntity) {
			if (sourceentity instanceof Player _player) {
				ItemStack _stktoremove = new ItemStack(SeuLobatosModItems.VOID_PRISON.get());
				_player.getInventory().clearOrCountMatchingItems(p -> _stktoremove.getItem() == p.getItem(), 1, _player.inventoryMenu.getCraftSlots());
			}
			if (!world.isClientSide() && world.getServer() != null)
				world.getServer().getPlayerList().broadcastSystemMessage(Component.literal("\u00A74\u00A7lSeu Lobatos\u00A7r: N\u00E3o \u00E9 forte o suficiente"), false);
		} else if (entity instanceof ClebinhoEntity) {
			if (!entity.level().isClientSide())
				entity.discard();
			if (sourceentity instanceof Player _player) {
				ItemStack _stktoremove = new ItemStack(SeuLobatosModItems.VOID_PRISON.get());
				_player.getInventory().clearOrCountMatchingItems(p -> _stktoremove.getItem() == p.getItem(), 1, _player.inventoryMenu.getCraftSlots());
			}
			if (!world.isClientSide() && world.getServer() != null)
				world.getServer().getPlayerList().broadcastSystemMessage(Component.literal("\u00A75\u00A7lClebinho\u00A7r: NO, THIS CAN'T BE..."), false);
			if (world instanceof ServerLevel _level) {
				LightningBolt entityToSpawn = EntityType.LIGHTNING_BOLT.create(_level, EntitySpawnReason.TRIGGERED);
				entityToSpawn.moveTo(Vec3.atBottomCenterOf(BlockPos.containing(x, y, z)));;
				_level.addFreshEntity(entityToSpawn);
			}
			if (world instanceof ServerLevel _level) {
				LightningBolt entityToSpawn = EntityType.LIGHTNING_BOLT.create(_level, EntitySpawnReason.TRIGGERED);
				entityToSpawn.moveTo(Vec3.atBottomCenterOf(BlockPos.containing(x, y, z)));;
				_level.addFreshEntity(entityToSpawn);
			}
			if (world instanceof ServerLevel _level) {
				LightningBolt entityToSpawn = EntityType.LIGHTNING_BOLT.create(_level, EntitySpawnReason.TRIGGERED);
				entityToSpawn.moveTo(Vec3.atBottomCenterOf(BlockPos.containing(x, y, z)));;
				_level.addFreshEntity(entityToSpawn);
			}
			if (world instanceof Level _level && !_level.isClientSide())
				_level.explode(null, x, y, z, 10, Level.ExplosionInteraction.NONE);
			if (world instanceof Level _level && !_level.isClientSide())
				_level.explode(null, (x + 2), y, z, 10, Level.ExplosionInteraction.NONE);
			if (world instanceof Level _level && !_level.isClientSide())
				_level.explode(null, (x - 2), y, (z + 2), 10, Level.ExplosionInteraction.NONE);
			if (world instanceof Level _level && !_level.isClientSide())
				_level.explode(null, (x - 2), y, (z - 2), 10, Level.ExplosionInteraction.NONE);
			SeuLobatosMod.queueServerWork(1, () -> {
				if (sourceentity instanceof Player _player) {
					ItemStack _setstack = new ItemStack(SeuLobatosModItems.CLEBINHO_CONTIDO.get()).copy();
					_setstack.setCount(1);
					ItemHandlerHelper.giveItemToPlayer(_player, _setstack);
				}
			});
		}
	}
}