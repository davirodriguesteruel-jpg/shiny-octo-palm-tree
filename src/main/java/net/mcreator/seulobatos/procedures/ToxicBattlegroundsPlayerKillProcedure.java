package net.mcreator.seulobatos.procedures;

import net.neoforged.neoforge.event.entity.living.LivingDeathEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.bus.api.Event;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;
import net.minecraft.util.RandomSource;
import net.minecraft.util.Mth;
import net.minecraft.network.chat.Component;

import net.mcreator.seulobatos.init.SeuLobatosModItems;
import net.mcreator.seulobatos.entity.ToxicBGPlayerEntity;

import javax.annotation.Nullable;

@EventBusSubscriber
public class ToxicBattlegroundsPlayerKillProcedure {
	@SubscribeEvent
	public static void onEntityDeath(LivingDeathEvent event) {
		if (event.getEntity() != null) {
			execute(event, event.getEntity().level(), event.getEntity(), event.getSource().getEntity());
		}
	}

	public static void execute(LevelAccessor world, Entity entity, Entity sourceentity) {
		execute(null, world, entity, sourceentity);
	}

	private static void execute(@Nullable Event event, LevelAccessor world, Entity entity, Entity sourceentity) {
		if (entity == null || sourceentity == null)
			return;
		if (sourceentity instanceof ToxicBGPlayerEntity) {
			if (hasEntityInInventory(entity, new ItemStack(SeuLobatosModItems.TOTEMDOSEULOBATOS.get())) || hasEntityInInventory(entity, new ItemStack(SeuLobatosModItems.TRUE_TOTEM_LOBATAL.get()))) {
				if (!world.isClientSide() && world.getServer() != null)
					world.getServer().getPlayerList().broadcastSystemMessage(Component.literal("Toxic Battlegrounds Player: Imagine needing totem lobatal \uD83D\uDC80"), false);
			} else {
				for (int index0 = 0; index0 < (int) Mth.nextDouble(RandomSource.create(), 1, 5); index0++) {
					if (!world.isClientSide() && world.getServer() != null)
						world.getServer().getPlayerList().broadcastSystemMessage(Component.literal("Toxic Battlegrounds Player: EZ EZ EZ EZ EZ EZ"), false);
				}
				for (int index1 = 0; index1 < (int) Mth.nextDouble(RandomSource.create(), 1, 2); index1++) {
					if (!world.isClientSide() && world.getServer() != null)
						world.getServer().getPlayerList().broadcastSystemMessage(Component.literal("Toxic Battlegrounds Player: Trash"), false);
				}
			}
		}
	}

	private static boolean hasEntityInInventory(Entity entity, ItemStack itemstack) {
		if (entity instanceof Player player)
			return player.getInventory().contains(stack -> !stack.isEmpty() && ItemStack.isSameItem(stack, itemstack));
		return false;
	}
}