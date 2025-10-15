package net.mcreator.seulobatos.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;
import net.minecraft.network.chat.Component;

import net.mcreator.seulobatos.entity.MechaMimosaEntity;

public class Deletesys32mechamimosaprocProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity, ItemStack itemstack) {
		if (entity == null)
			return;
		if ((entity.getVehicle()) instanceof MechaMimosaEntity) {
			if (entity instanceof Player _player)
				_player.getCooldowns().addCooldown(itemstack, 400);
			if (!(entity.getVehicle()).level().isClientSide())
				(entity.getVehicle()).discard();
			if (world instanceof Level _level && !_level.isClientSide())
				_level.explode(null, x, y, z, 6, Level.ExplosionInteraction.TNT);
		} else {
			if (entity instanceof Player _player && !_player.level().isClientSide())
				_player.displayClientMessage(Component.literal("You are not riding a mecha-mimosa"), true);
			if (entity instanceof Player _player)
				_player.getCooldowns().addCooldown(itemstack, 100);
		}
	}
}