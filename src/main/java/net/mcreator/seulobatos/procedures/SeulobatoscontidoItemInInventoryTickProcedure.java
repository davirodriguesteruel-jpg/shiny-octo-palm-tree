package net.mcreator.seulobatos.procedures;

import net.neoforged.neoforge.items.ItemHandlerHelper;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.Entity;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.network.chat.Component;
import net.minecraft.core.BlockPos;

import net.mcreator.seulobatos.init.SeuLobatosModItems;
import net.mcreator.seulobatos.init.SeuLobatosModEntities;
import net.mcreator.seulobatos.SeuLobatosMod;

public class SeulobatoscontidoItemInInventoryTickProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		if (Math.random() < 0.2) {
			if (Math.random() < 0.2) {
				if (Math.random() < 0.1) {
					if (Math.random() < 0.1) {
						if (entity instanceof Player _player) {
							ItemStack _stktoremove = new ItemStack(SeuLobatosModItems.SEULOBATOSCONTIDO.get());
							_player.getInventory().clearOrCountMatchingItems(p -> _stktoremove.getItem() == p.getItem(), 1, _player.inventoryMenu.getCraftSlots());
						}
						if (!world.isClientSide() && world.getServer() != null)
							world.getServer().getPlayerList().broadcastSystemMessage(Component.literal("\u00A74\u00A7lSEU LOBATOS\u00A7r: Essa pris\u00E3o"), false);
						SeuLobatosMod.queueServerWork(40, () -> {
							if (!world.isClientSide() && world.getServer() != null)
								world.getServer().getPlayerList().broadcastSystemMessage(Component.literal("\u00A74\u00A7lSEU LOBATOS\u00A7r: pra conter"), false);
							SeuLobatosMod.queueServerWork(40, () -> {
								if (!world.isClientSide() && world.getServer() != null)
									world.getServer().getPlayerList().broadcastSystemMessage(Component.literal("\u00A74\u00A7lSEU LOBATOS\u00A7r: EU?"), false);
								SeuLobatosMod.queueServerWork(20, () -> {
									if (entity instanceof Player _player) {
										ItemStack _setstack = new ItemStack(SeuLobatosModItems.MULTIVERSALPRISON.get()).copy();
										_setstack.setCount(1);
										ItemHandlerHelper.giveItemToPlayer(_player, _setstack);
									}
									if (world instanceof ServerLevel _level) {
										Entity entityToSpawn = SeuLobatosModEntities.SEU_LOBATOS_FINAL_FORM.get().spawn(_level, BlockPos.containing(x, y, z), EntitySpawnReason.MOB_SUMMONED);
										if (entityToSpawn != null) {
											entityToSpawn.setDeltaMovement(0, 0, 0);
										}
									}
									if (!world.isClientSide() && world.getServer() != null)
										world.getServer().getPlayerList().broadcastSystemMessage(Component.literal("\u00A74\u00A7lSEU LOBATOS\u00A7r: Pat\u00E9tico."), false);
								});
							});
						});
					}
				}
			}
		}
	}
}