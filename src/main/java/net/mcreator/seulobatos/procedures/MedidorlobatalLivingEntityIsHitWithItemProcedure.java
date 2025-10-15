package net.mcreator.seulobatos.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;
import net.minecraft.network.chat.Component;

import net.mcreator.seulobatos.init.SeuLobatosModItems;
import net.mcreator.seulobatos.entity.SeulobatosawakenEntity;
import net.mcreator.seulobatos.entity.SeuLobatosTrueFormEntity;
import net.mcreator.seulobatos.entity.SeuLobatosSubspaceFormEntity;
import net.mcreator.seulobatos.entity.SeuLobatosFinalFormEntity;
import net.mcreator.seulobatos.entity.SeuLobatosEntity;

public class MedidorlobatalLivingEntityIsHitWithItemProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity, Entity sourceentity) {
		if (entity == null || sourceentity == null)
			return;
		if (entity instanceof SeuLobatosEntity) {
			if (!world.isClientSide() && world.getServer() != null)
				world.getServer().getPlayerList().broadcastSystemMessage(Component.literal("0%"), false);
		}
		if (entity instanceof SeulobatosawakenEntity) {
			if (!world.isClientSide() && world.getServer() != null)
				world.getServer().getPlayerList().broadcastSystemMessage(Component.literal("1%"), false);
		}
		if (entity instanceof SeuLobatosTrueFormEntity) {
			if (!world.isClientSide() && world.getServer() != null)
				world.getServer().getPlayerList().broadcastSystemMessage(Component.literal("20%"), false);
		}
		if (entity instanceof SeuLobatosFinalFormEntity || entity instanceof SeuLobatosSubspaceFormEntity) {
			if (sourceentity instanceof Player _player) {
				ItemStack _stktoremove = new ItemStack(SeuLobatosModItems.MEDIDORLOBATAL.get());
				_player.getInventory().clearOrCountMatchingItems(p -> _stktoremove.getItem() == p.getItem(), 1, _player.inventoryMenu.getCraftSlots());
			}
			if (world instanceof Level _level && !_level.isClientSide())
				_level.explode(null, x, y, z, 4, Level.ExplosionInteraction.TNT);
			if (!world.isClientSide() && world.getServer() != null)
				world.getServer().getPlayerList().broadcastSystemMessage(Component.literal("\u00A7kgsdhghuagbg"), false);
		}
	}
}