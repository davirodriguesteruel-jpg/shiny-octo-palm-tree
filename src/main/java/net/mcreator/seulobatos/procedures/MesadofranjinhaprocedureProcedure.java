package net.mcreator.seulobatos.procedures;

import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;

import net.mcreator.seulobatos.init.SeuLobatosModMenus;
import net.mcreator.seulobatos.init.SeuLobatosModItems;
import net.mcreator.seulobatos.init.SeuLobatosModBlocks;

public class MesadofranjinhaprocedureProcedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		if ((entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof SeuLobatosModMenus.MenuAccessor _menu0 ? _menu0.getSlots().get(0).getItem() : ItemStack.EMPTY).getItem() == Items.DIAMOND_SWORD
				&& (entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof SeuLobatosModMenus.MenuAccessor _menu2 ? _menu2.getSlots().get(1).getItem() : ItemStack.EMPTY).getItem() == SeuLobatosModItems.GOSMADOFRANJINHA.get()
				&& (entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof SeuLobatosModMenus.MenuAccessor _menu4 ? _menu4.getSlots().get(2).getItem() : ItemStack.EMPTY).getItem() == SeuLobatosModItems.FLORDOLORENZOITEM.get()
				&& (entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof SeuLobatosModMenus.MenuAccessor _menu6 ? _menu6.getSlots().get(3).getItem() : ItemStack.EMPTY).getItem() == Items.ENDER_EYE
				&& (entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof SeuLobatosModMenus.MenuAccessor _menu8 ? _menu8.getSlots().get(4).getItem() : ItemStack.EMPTY).getItem() == Blocks.LIGHTNING_ROD.asItem()
				&& (entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof SeuLobatosModMenus.MenuAccessor _menu10 ? _menu10.getSlots().get(5).getItem() : ItemStack.EMPTY)
						.getItem() == SeuLobatosModItems.LIQUIDO_SUPERTOXICO_BUCKET.get()) {
			if (entity instanceof Player _player && _player.containerMenu instanceof SeuLobatosModMenus.MenuAccessor _menu) {
				ItemStack _setstack = new ItemStack(Blocks.AIR).copy();
				_setstack.setCount(1);
				_menu.getSlots().get(0).set(_setstack);
				_player.containerMenu.broadcastChanges();
			}
			if (entity instanceof Player _player && _player.containerMenu instanceof SeuLobatosModMenus.MenuAccessor _menu) {
				ItemStack _setstack = new ItemStack(Blocks.AIR).copy();
				_setstack.setCount(1);
				_menu.getSlots().get(1).set(_setstack);
				_player.containerMenu.broadcastChanges();
			}
			if (entity instanceof Player _player && _player.containerMenu instanceof SeuLobatosModMenus.MenuAccessor _menu) {
				ItemStack _setstack = new ItemStack(Blocks.AIR).copy();
				_setstack.setCount(1);
				_menu.getSlots().get(2).set(_setstack);
				_player.containerMenu.broadcastChanges();
			}
			if (entity instanceof Player _player && _player.containerMenu instanceof SeuLobatosModMenus.MenuAccessor _menu) {
				ItemStack _setstack = new ItemStack(Blocks.AIR).copy();
				_setstack.setCount(1);
				_menu.getSlots().get(3).set(_setstack);
				_player.containerMenu.broadcastChanges();
			}
			if (entity instanceof Player _player && _player.containerMenu instanceof SeuLobatosModMenus.MenuAccessor _menu) {
				ItemStack _setstack = new ItemStack(Blocks.AIR).copy();
				_setstack.setCount(1);
				_menu.getSlots().get(4).set(_setstack);
				_player.containerMenu.broadcastChanges();
			}
			if (entity instanceof Player _player && _player.containerMenu instanceof SeuLobatosModMenus.MenuAccessor _menu) {
				ItemStack _setstack = new ItemStack(Items.BUCKET).copy();
				_setstack.setCount(1);
				_menu.getSlots().get(5).set(_setstack);
				_player.containerMenu.broadcastChanges();
			}
			if (entity instanceof Player _player && _player.containerMenu instanceof SeuLobatosModMenus.MenuAccessor _menu) {
				ItemStack _setstack = new ItemStack(SeuLobatosModItems.ESPADEDOFRANJINHANORMAL.get()).copy();
				_setstack.setCount(1);
				_menu.getSlots().get(6).set(_setstack);
				_player.containerMenu.broadcastChanges();
			}
		} else {
			if ((entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof SeuLobatosModMenus.MenuAccessor _menu19 ? _menu19.getSlots().get(0).getItem() : ItemStack.EMPTY).getItem() == Items.DIAMOND_PICKAXE
					&& (entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof SeuLobatosModMenus.MenuAccessor _menu21 ? _menu21.getSlots().get(1).getItem() : ItemStack.EMPTY).getItem() == SeuLobatosModItems.GOSMADOFRANJINHA
							.get()
					&& (entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof SeuLobatosModMenus.MenuAccessor _menu23 ? _menu23.getSlots().get(2).getItem() : ItemStack.EMPTY).getItem() == Items.DIAMOND_AXE
					&& (entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof SeuLobatosModMenus.MenuAccessor _menu25 ? _menu25.getSlots().get(3).getItem() : ItemStack.EMPTY).getItem() == Items.DIAMOND_SHOVEL
					&& (entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof SeuLobatosModMenus.MenuAccessor _menu27 ? _menu27.getSlots().get(4).getItem() : ItemStack.EMPTY).getItem() == Items.DIAMOND_HOE) {
				if (entity instanceof Player _player && _player.containerMenu instanceof SeuLobatosModMenus.MenuAccessor _menu) {
					ItemStack _setstack = new ItemStack(Blocks.AIR).copy();
					_setstack.setCount(1);
					_menu.getSlots().get(0).set(_setstack);
					_player.containerMenu.broadcastChanges();
				}
				if (entity instanceof Player _player && _player.containerMenu instanceof SeuLobatosModMenus.MenuAccessor _menu) {
					ItemStack _setstack = new ItemStack(Blocks.AIR).copy();
					_setstack.setCount(1);
					_menu.getSlots().get(1).set(_setstack);
					_player.containerMenu.broadcastChanges();
				}
				if (entity instanceof Player _player && _player.containerMenu instanceof SeuLobatosModMenus.MenuAccessor _menu) {
					ItemStack _setstack = new ItemStack(SeuLobatosModItems.FRANJINHAPICKAXE.get()).copy();
					_setstack.setCount(1);
					_menu.getSlots().get(6).set(_setstack);
					_player.containerMenu.broadcastChanges();
				}
				if (entity instanceof Player _player && _player.containerMenu instanceof SeuLobatosModMenus.MenuAccessor _menu) {
					ItemStack _setstack = new ItemStack(Blocks.AIR).copy();
					_setstack.setCount(1);
					_menu.getSlots().get(2).set(_setstack);
					_player.containerMenu.broadcastChanges();
				}
				if (entity instanceof Player _player && _player.containerMenu instanceof SeuLobatosModMenus.MenuAccessor _menu) {
					ItemStack _setstack = new ItemStack(Blocks.AIR).copy();
					_setstack.setCount(1);
					_menu.getSlots().get(3).set(_setstack);
					_player.containerMenu.broadcastChanges();
				}
				if (entity instanceof Player _player && _player.containerMenu instanceof SeuLobatosModMenus.MenuAccessor _menu) {
					ItemStack _setstack = new ItemStack(Blocks.AIR).copy();
					_setstack.setCount(1);
					_menu.getSlots().get(4).set(_setstack);
					_player.containerMenu.broadcastChanges();
				}
			} else {
				if ((entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof SeuLobatosModMenus.MenuAccessor _menu35 ? _menu35.getSlots().get(0).getItem() : ItemStack.EMPTY).getItem() == SeuLobatosModItems.USB.get()
						&& (entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof SeuLobatosModMenus.MenuAccessor _menu37 ? _menu37.getSlots().get(1).getItem() : ItemStack.EMPTY)
								.getItem() == SeuLobatosModItems.SKIBIDI_ZILLA_LAZER.get()) {
					if (entity instanceof Player _player && _player.containerMenu instanceof SeuLobatosModMenus.MenuAccessor _menu) {
						ItemStack _setstack = new ItemStack(Blocks.AIR).copy();
						_setstack.setCount(1);
						_menu.getSlots().get(0).set(_setstack);
						_player.containerMenu.broadcastChanges();
					}
					if (entity instanceof Player _player && _player.containerMenu instanceof SeuLobatosModMenus.MenuAccessor _menu) {
						ItemStack _setstack = new ItemStack(Blocks.AIR).copy();
						_setstack.setCount(1);
						_menu.getSlots().get(1).set(_setstack);
						_player.containerMenu.broadcastChanges();
					}
					if (entity instanceof Player _player && _player.containerMenu instanceof SeuLobatosModMenus.MenuAccessor _menu) {
						ItemStack _setstack = new ItemStack(SeuLobatosModItems.VIRUSDOSKIBIDIZILLA.get()).copy();
						_setstack.setCount(1);
						_menu.getSlots().get(6).set(_setstack);
						_player.containerMenu.broadcastChanges();
					}
				} else if ((entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof SeuLobatosModMenus.MenuAccessor _menu42 ? _menu42.getSlots().get(0).getItem() : ItemStack.EMPTY)
						.getItem() == SeuLobatosModItems.TRES_IMAS_BATERIA_E_FIO_DE_COBRE_ENTORTADO.get()
						&& (entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof SeuLobatosModMenus.MenuAccessor _menu44 ? _menu44.getSlots().get(1).getItem() : ItemStack.EMPTY).getItem() == Items.COMPARATOR
						&& (entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof SeuLobatosModMenus.MenuAccessor _menu46 ? _menu46.getSlots().get(2).getItem() : ItemStack.EMPTY).getItem() == SeuLobatosModItems.CHIPLOBATAL
								.get()
						&& (entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof SeuLobatosModMenus.MenuAccessor _menu48 ? _menu48.getSlots().get(3).getItem() : ItemStack.EMPTY)
								.getItem() == SeuLobatosModBlocks.QUANTUM_P_CTRACKING.get().asItem()
						&& (entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof SeuLobatosModMenus.MenuAccessor _menu50 ? _menu50.getSlots().get(4).getItem() : ItemStack.EMPTY)
								.getItem() == SeuLobatosModBlocks.COMPRESSEDIRON.get().asItem()) {
					if (entity instanceof Player _player && _player.containerMenu instanceof SeuLobatosModMenus.MenuAccessor _menu) {
						ItemStack _setstack = new ItemStack(Blocks.AIR).copy();
						_setstack.setCount(1);
						_menu.getSlots().get(0).set(_setstack);
						_player.containerMenu.broadcastChanges();
					}
					if (entity instanceof Player _player && _player.containerMenu instanceof SeuLobatosModMenus.MenuAccessor _menu) {
						ItemStack _setstack = new ItemStack(Blocks.AIR).copy();
						_setstack.setCount(1);
						_menu.getSlots().get(1).set(_setstack);
						_player.containerMenu.broadcastChanges();
					}
					if (entity instanceof Player _player && _player.containerMenu instanceof SeuLobatosModMenus.MenuAccessor _menu) {
						ItemStack _setstack = new ItemStack(SeuLobatosModItems.PORTA_UGANDA.get()).copy();
						_setstack.setCount(1);
						_menu.getSlots().get(6).set(_setstack);
						_player.containerMenu.broadcastChanges();
					}
					if (entity instanceof Player _player && _player.containerMenu instanceof SeuLobatosModMenus.MenuAccessor _menu) {
						ItemStack _setstack = new ItemStack(Blocks.AIR).copy();
						_setstack.setCount(1);
						_menu.getSlots().get(2).set(_setstack);
						_player.containerMenu.broadcastChanges();
					}
					if (entity instanceof Player _player && _player.containerMenu instanceof SeuLobatosModMenus.MenuAccessor _menu) {
						ItemStack _setstack = new ItemStack(Blocks.AIR).copy();
						_setstack.setCount(1);
						_menu.getSlots().get(3).set(_setstack);
						_player.containerMenu.broadcastChanges();
					}
					if (entity instanceof Player _player && _player.containerMenu instanceof SeuLobatosModMenus.MenuAccessor _menu) {
						ItemStack _setstack = new ItemStack(Blocks.AIR).copy();
						_setstack.setCount(1);
						_menu.getSlots().get(4).set(_setstack);
						_player.containerMenu.broadcastChanges();
					}
				}
			}
		}
	}
}