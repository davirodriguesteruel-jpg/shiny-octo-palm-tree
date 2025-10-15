package net.mcreator.seulobatos.procedures;

import net.neoforged.neoforge.items.ItemHandlerHelper;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;

import net.mcreator.seulobatos.init.SeuLobatosModItems;

public class TreinadoporsenseiEffectStartedappliedProcedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		if (!hasEntityInInventory(entity, new ItemStack(SeuLobatosModItems.ROUNDHOUSESENSEI.get()))) {
			if (entity instanceof Player _player) {
				ItemStack _setstack = new ItemStack(SeuLobatosModItems.ROUNDHOUSESENSEI.get()).copy();
				_setstack.setCount(1);
				ItemHandlerHelper.giveItemToPlayer(_player, _setstack);
			}
		}
		if (!hasEntityInInventory(entity, new ItemStack(SeuLobatosModItems.COUNTERDOSENSEI.get()))) {
			if (entity instanceof Player _player) {
				ItemStack _setstack = new ItemStack(SeuLobatosModItems.COUNTERDOSENSEI.get()).copy();
				_setstack.setCount(1);
				ItemHandlerHelper.giveItemToPlayer(_player, _setstack);
			}
		}
		if (!hasEntityInInventory(entity, new ItemStack(SeuLobatosModItems.SOCOSDOSENSEI.get()))) {
			if (entity instanceof Player _player) {
				ItemStack _setstack = new ItemStack(SeuLobatosModItems.SOCOSDOSENSEI.get()).copy();
				_setstack.setCount(1);
				ItemHandlerHelper.giveItemToPlayer(_player, _setstack);
			}
		}
	}

	private static boolean hasEntityInInventory(Entity entity, ItemStack itemstack) {
		if (entity instanceof Player player)
			return player.getInventory().contains(stack -> !stack.isEmpty() && ItemStack.isSameItem(stack, itemstack));
		return false;
	}
}