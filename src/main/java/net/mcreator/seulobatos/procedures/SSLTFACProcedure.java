package net.mcreator.seulobatos.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.Entity;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.network.chat.Component;
import net.minecraft.core.BlockPos;
import net.minecraft.advancements.AdvancementProgress;
import net.minecraft.advancements.AdvancementHolder;

import net.mcreator.seulobatos.init.SeuLobatosModBlocks;

public class SSLTFACProcedure {
	public static void execute(LevelAccessor world, Entity entity) {
		if (entity == null)
			return;
		world.setBlock(BlockPos.containing(entity.getX() - 2, entity.getY(), entity.getZ() - 2), SeuLobatosModBlocks.ESTONIANALTARFILLED.get().defaultBlockState(), 3);
		world.setBlock(BlockPos.containing(entity.getX(), entity.getY(), entity.getZ() + 3), SeuLobatosModBlocks.FRANGUSALTARFILLED.get().defaultBlockState(), 3);
		world.setBlock(BlockPos.containing(entity.getX(), entity.getY(), entity.getZ() - 3), SeuLobatosModBlocks.FRANJINHAALTARFILLED.get().defaultBlockState(), 3);
		world.setBlock(BlockPos.containing(entity.getX() + 3, entity.getY(), entity.getZ()), SeuLobatosModBlocks.PORCELAINALTARFILLED.get().defaultBlockState(), 3);
		world.setBlock(BlockPos.containing(entity.getX() - 3, entity.getY(), entity.getZ()), SeuLobatosModBlocks.IPALTARFILLED.get().defaultBlockState(), 3);
		world.setBlock(BlockPos.containing(entity.getX() + 2, entity.getY(), entity.getZ() - 2), SeuLobatosModBlocks.POALTARFILLED.get().defaultBlockState(), 3);
		world.setBlock(BlockPos.containing(entity.getX() - 2, entity.getY(), entity.getZ() + 2), SeuLobatosModBlocks.URANIUMALTARFILLED.get().defaultBlockState(), 3);
		world.setBlock(BlockPos.containing(entity.getX() + 2, entity.getY(), entity.getZ() + 2), SeuLobatosModBlocks.PATINHASALTARFILLED.get().defaultBlockState(), 3);
		world.setBlock(BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), SeuLobatosModBlocks.TRUEFORMSUMMONER.get().defaultBlockState(), 3);
		if (entity instanceof ServerPlayer _player) {
			AdvancementHolder _adv = _player.server.getAdvancements().get(ResourceLocation.parse("seu_lobatos:apocalipse"));
			if (_adv != null) {
				AdvancementProgress _ap = _player.getAdvancements().getOrStartProgress(_adv);
				if (!_ap.isDone()) {
					for (String criteria : _ap.getRemainingCriteria())
						_player.getAdvancements().award(_adv, criteria);
				}
			}
		}
		if (entity instanceof ServerPlayer _player) {
			AdvancementHolder _adv = _player.server.getAdvancements().get(ResourceLocation.parse("seu_lobatos:fimdoapocalipse"));
			if (_adv != null) {
				AdvancementProgress _ap = _player.getAdvancements().getOrStartProgress(_adv);
				if (!_ap.isDone()) {
					for (String criteria : _ap.getRemainingCriteria())
						_player.getAdvancements().award(_adv, criteria);
				}
			}
		}
		if (entity instanceof ServerPlayer _player) {
			AdvancementHolder _adv = _player.server.getAdvancements().get(ResourceLocation.parse("seu_lobatos:ultimaesperanca"));
			if (_adv != null) {
				AdvancementProgress _ap = _player.getAdvancements().getOrStartProgress(_adv);
				if (!_ap.isDone()) {
					for (String criteria : _ap.getRemainingCriteria())
						_player.getAdvancements().award(_adv, criteria);
				}
			}
		}
		if (entity instanceof ServerPlayer _player) {
			AdvancementHolder _adv = _player.server.getAdvancements().get(ResourceLocation.parse("seu_lobatos:consertador_subspacial"));
			if (_adv != null) {
				AdvancementProgress _ap = _player.getAdvancements().getOrStartProgress(_adv);
				if (!_ap.isDone()) {
					for (String criteria : _ap.getRemainingCriteria())
						_player.getAdvancements().award(_adv, criteria);
				}
			}
		}
		if (!world.isClientSide() && world.getServer() != null)
			world.getServer().getPlayerList().broadcastSystemMessage(Component.literal("Altar Spawned"), false);
	}
}