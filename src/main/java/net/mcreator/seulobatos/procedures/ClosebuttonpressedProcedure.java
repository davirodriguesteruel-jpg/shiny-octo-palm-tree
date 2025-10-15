package net.mcreator.seulobatos.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;
import net.minecraft.tags.ItemTags;
import net.minecraft.resources.ResourceLocation;

import net.mcreator.seulobatos.init.SeuLobatosModMenus;
import net.mcreator.seulobatos.init.SeuLobatosModItems;
import net.mcreator.seulobatos.SeuLobatosMod;

public class ClosebuttonpressedProcedure {
	public static void execute(LevelAccessor world, Entity entity) {
		if (entity == null)
			return;
		if ((entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof SeuLobatosModMenus.MenuAccessor _menu0 ? _menu0.getSlots().get(0).getItem() : ItemStack.EMPTY)
				.is(ItemTags.create(ResourceLocation.parse("minecraft:flowers")))) {
			if (entity instanceof Player _player && _player.containerMenu instanceof SeuLobatosModMenus.MenuAccessor _menu) {
				ItemStack _setstack = new ItemStack(SeuLobatosModItems.FLORDOLEONARDO.get()).copy();
				_setstack.setCount(1);
				_menu.getSlots().get(0).set(_setstack);
				_player.containerMenu.broadcastChanges();
			}
			SeuLobatosMod.queueServerWork(1, () -> {
				if (entity instanceof Player _player)
					_player.closeContainer();
			});
		} else {
			if (entity instanceof Player _player)
				_player.closeContainer();
		}
	}
}