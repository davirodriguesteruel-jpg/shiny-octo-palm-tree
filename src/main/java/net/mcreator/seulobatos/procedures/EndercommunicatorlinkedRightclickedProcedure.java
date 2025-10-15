package net.mcreator.seulobatos.procedures;

import net.neoforged.neoforge.items.ItemHandlerHelper;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.InteractionHand;
import net.minecraft.sounds.SoundSource;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.BlockPos;

import net.mcreator.seulobatos.network.SeuLobatosModVariables;
import net.mcreator.seulobatos.init.SeuLobatosModItems;
import net.mcreator.seulobatos.SeuLobatosMod;

public class EndercommunicatorlinkedRightclickedProcedure {
	public static void execute(LevelAccessor world, Entity entity) {
		if (entity == null)
			return;
		if (entity.isShiftKeyDown()) {
			if (entity instanceof Player _player) {
				ItemStack _stktoremove = new ItemStack(SeuLobatosModItems.ENDERCOMMUNICATORLINKED.get());
				_player.getInventory().clearOrCountMatchingItems(p -> _stktoremove.getItem() == p.getItem(), 1, _player.inventoryMenu.getCraftSlots());
			}
			SeuLobatosMod.queueServerWork(1, () -> {
				if (entity instanceof Player _player) {
					ItemStack _setstack = new ItemStack(SeuLobatosModItems.ENDERCOMUNICATOR.get()).copy();
					_setstack.setCount(1);
					ItemHandlerHelper.giveItemToPlayer(_player, _setstack);
				}
			});
		} else {
			{
				Entity _ent = entity;
				_ent.teleportTo(entity.getData(SeuLobatosModVariables.PLAYER_VARIABLES).end_comm_x, entity.getData(SeuLobatosModVariables.PLAYER_VARIABLES).end_comm_y, entity.getData(SeuLobatosModVariables.PLAYER_VARIABLES).end_comm_z);
				if (_ent instanceof ServerPlayer _serverPlayer)
					_serverPlayer.connection.teleport(entity.getData(SeuLobatosModVariables.PLAYER_VARIABLES).end_comm_x, entity.getData(SeuLobatosModVariables.PLAYER_VARIABLES).end_comm_y,
							entity.getData(SeuLobatosModVariables.PLAYER_VARIABLES).end_comm_z, _ent.getYRot(), _ent.getXRot());
			}
			if (entity instanceof LivingEntity _entity)
				_entity.swing(InteractionHand.MAIN_HAND, true);
			SeuLobatosMod.queueServerWork(20, () -> {
				if (world instanceof Level _level) {
					if (!_level.isClientSide()) {
						_level.playSound(null, BlockPos.containing(entity.getData(SeuLobatosModVariables.PLAYER_VARIABLES).end_comm_x, entity.getData(SeuLobatosModVariables.PLAYER_VARIABLES).end_comm_y,
								entity.getData(SeuLobatosModVariables.PLAYER_VARIABLES).end_comm_z), BuiltInRegistries.SOUND_EVENT.getValue(ResourceLocation.parse("entity.player.teleport")), SoundSource.NEUTRAL, 1, 1);
					} else {
						_level.playLocalSound(entity.getData(SeuLobatosModVariables.PLAYER_VARIABLES).end_comm_x, entity.getData(SeuLobatosModVariables.PLAYER_VARIABLES).end_comm_y, entity.getData(SeuLobatosModVariables.PLAYER_VARIABLES).end_comm_z,
								BuiltInRegistries.SOUND_EVENT.getValue(ResourceLocation.parse("entity.player.teleport")), SoundSource.NEUTRAL, 1, 1, false);
					}
				}
			});
		}
	}
}