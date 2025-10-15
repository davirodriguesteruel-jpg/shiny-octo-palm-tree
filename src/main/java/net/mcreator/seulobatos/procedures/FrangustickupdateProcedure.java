package net.mcreator.seulobatos.procedures;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.InteractionHand;

import net.mcreator.seulobatos.init.SeuLobatosModItems;

public class FrangustickupdateProcedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		if (Math.random() < 0.1) {
			if (Math.random() < 0.25) {
				if (entity instanceof LivingEntity _entity) {
					ItemStack _setstack = new ItemStack(SeuLobatosModItems.ESPADADOFRANGUS.get()).copy();
					_setstack.setCount(1);
					_entity.setItemInHand(InteractionHand.MAIN_HAND, _setstack);
					if (_entity instanceof Player _player)
						_player.getInventory().setChanged();
				}
			} else {
				if (Math.random() < 0.25) {
					if (entity instanceof LivingEntity _entity) {
						ItemStack _setstack = new ItemStack(SeuLobatosModItems.AQUATICAESPADAFRANGUS.get()).copy();
						_setstack.setCount(1);
						_entity.setItemInHand(InteractionHand.MAIN_HAND, _setstack);
						if (_entity instanceof Player _player)
							_player.getInventory().setChanged();
					}
				} else {
					if (Math.random() < 0.25) {
						if (entity instanceof LivingEntity _entity) {
							ItemStack _setstack = new ItemStack(SeuLobatosModItems.NETHERESPADAFRANGUS.get()).copy();
							_setstack.setCount(1);
							_entity.setItemInHand(InteractionHand.MAIN_HAND, _setstack);
							if (_entity instanceof Player _player)
								_player.getInventory().setChanged();
						}
					} else {
						if (Math.random() < 0.25) {
							if (entity instanceof LivingEntity _entity) {
								ItemStack _setstack = new ItemStack(SeuLobatosModItems.ESPADAPOSEIDONFRANGUS.get()).copy();
								_setstack.setCount(1);
								_entity.setItemInHand(InteractionHand.MAIN_HAND, _setstack);
								if (_entity instanceof Player _player)
									_player.getInventory().setChanged();
							}
						} else {
							if (Math.random() < 0.25) {
								if (entity instanceof LivingEntity _entity) {
									ItemStack _setstack = new ItemStack(SeuLobatosModItems.FRANGUSSWORDLIQUIDO.get()).copy();
									_setstack.setCount(1);
									_entity.setItemInHand(InteractionHand.MAIN_HAND, _setstack);
									if (_entity instanceof Player _player)
										_player.getInventory().setChanged();
								}
							}
						}
					}
				}
			}
		}
	}
}