package net.mcreator.seulobatos.procedures;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;
import net.minecraft.tags.ItemTags;
import net.minecraft.resources.ResourceLocation;

import net.mcreator.seulobatos.init.SeuLobatosModMenus;

public class CleanthetrashprocedureProcedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		if (!((entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof SeuLobatosModMenus.MenuAccessor _menu0 ? _menu0.getSlots().get(0).getItem() : ItemStack.EMPTY)
				.is(ItemTags.create(ResourceLocation.parse("seu_lobatos:immune_to_trash"))))) {
			if (entity instanceof Player _player && _player.containerMenu instanceof SeuLobatosModMenus.MenuAccessor _menu) {
				_menu.getSlots().get(0).set(ItemStack.EMPTY);
				_player.containerMenu.broadcastChanges();
			}
		}
		if (!((entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof SeuLobatosModMenus.MenuAccessor _menu3 ? _menu3.getSlots().get(1).getItem() : ItemStack.EMPTY)
				.is(ItemTags.create(ResourceLocation.parse("seu_lobatos:immune_to_trash"))))) {
			if (entity instanceof Player _player && _player.containerMenu instanceof SeuLobatosModMenus.MenuAccessor _menu) {
				_menu.getSlots().get(1).set(ItemStack.EMPTY);
				_player.containerMenu.broadcastChanges();
			}
		}
		if (!((entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof SeuLobatosModMenus.MenuAccessor _menu6 ? _menu6.getSlots().get(2).getItem() : ItemStack.EMPTY)
				.is(ItemTags.create(ResourceLocation.parse("seu_lobatos:immune_to_trash"))))) {
			if (entity instanceof Player _player && _player.containerMenu instanceof SeuLobatosModMenus.MenuAccessor _menu) {
				_menu.getSlots().get(2).set(ItemStack.EMPTY);
				_player.containerMenu.broadcastChanges();
			}
		}
		if (!((entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof SeuLobatosModMenus.MenuAccessor _menu9 ? _menu9.getSlots().get(3).getItem() : ItemStack.EMPTY)
				.is(ItemTags.create(ResourceLocation.parse("seu_lobatos:immune_to_trash"))))) {
			if (entity instanceof Player _player && _player.containerMenu instanceof SeuLobatosModMenus.MenuAccessor _menu) {
				_menu.getSlots().get(3).set(ItemStack.EMPTY);
				_player.containerMenu.broadcastChanges();
			}
		}
	}
}