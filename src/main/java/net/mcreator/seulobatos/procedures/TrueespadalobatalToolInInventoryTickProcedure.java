package net.mcreator.seulobatos.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;
import net.minecraft.network.chat.Component;

import net.mcreator.seulobatos.network.SeuLobatosModVariables;
import net.mcreator.seulobatos.init.SeuLobatosModItems;

public class TrueespadalobatalToolInInventoryTickProcedure {
	public static void execute(LevelAccessor world, Entity entity) {
		if (entity == null)
			return;
		if (entity.getData(SeuLobatosModVariables.PLAYER_VARIABLES).Is_worth_of_true_espada_lobatal == false) {
			if (entity instanceof Player _player) {
				ItemStack _stktoremove = new ItemStack(SeuLobatosModItems.TRUEESPADALOBATAL.get());
				_player.getInventory().clearOrCountMatchingItems(p -> _stktoremove.getItem() == p.getItem(), 1, _player.inventoryMenu.getCraftSlots());
			}
			if (!world.isClientSide() && world.getServer() != null)
				world.getServer().getPlayerList().broadcastSystemMessage(Component.literal("Voc\u00EA n\u00E3o \u00E9 digno de tanto poder assim"), false);
		}
	}
}