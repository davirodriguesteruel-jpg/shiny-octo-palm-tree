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
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.network.chat.Component;
import net.minecraft.core.BlockPos;
import net.minecraft.advancements.AdvancementProgress;
import net.minecraft.advancements.AdvancementHolder;

import net.mcreator.seulobatos.network.SeuLobatosModVariables;
import net.mcreator.seulobatos.init.SeuLobatosModItems;
import net.mcreator.seulobatos.entity.SeuLobatosFinalFormEntity;
import net.mcreator.seulobatos.SeuLobatosMod;

public class MultiversalprisonLivingEntityIsHitWithItemProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity, Entity sourceentity) {
		if (entity == null || sourceentity == null)
			return;
		if (entity instanceof SeuLobatosFinalFormEntity) {
			if (sourceentity.getData(SeuLobatosModVariables.PLAYER_VARIABLES).PlayerHitSeuLobatosWithPrison == 3) {
				if (!entity.level().isClientSide())
					entity.discard();
				if (sourceentity instanceof Player _player) {
					ItemStack _stktoremove = new ItemStack(SeuLobatosModItems.MULTIVERSALPRISON.get());
					_player.getInventory().clearOrCountMatchingItems(p -> _stktoremove.getItem() == p.getItem(), 1, _player.inventoryMenu.getCraftSlots());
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
						ItemStack _setstack = new ItemStack(SeuLobatosModItems.SEULOBATOSCONTIDO.get()).copy();
						_setstack.setCount(1);
						ItemHandlerHelper.giveItemToPlayer(_player, _setstack);
					}
				});
				if (sourceentity instanceof ServerPlayer _player) {
					AdvancementHolder _adv = _player.server.getAdvancements().get(ResourceLocation.parse("seu_lobatos:selaradv"));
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
					_vars.PlayerHitSeuLobatosWithPrison = 0;
					_vars.syncPlayerVariables(sourceentity);
				}
			} else {
				{
					SeuLobatosModVariables.PlayerVariables _vars = sourceentity.getData(SeuLobatosModVariables.PLAYER_VARIABLES);
					_vars.PlayerHitSeuLobatosWithPrison = sourceentity.getData(SeuLobatosModVariables.PLAYER_VARIABLES).PlayerHitSeuLobatosWithPrison + 1;
					_vars.syncPlayerVariables(sourceentity);
				}
				if (!world.isClientSide() && world.getServer() != null)
					world.getServer().getPlayerList().broadcastSystemMessage(Component.literal("Seu Lobatos Recusou entrar em sua Prisao... Tente selar ele Mais!!"), false);
			}
		}
	}
}