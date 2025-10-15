package net.mcreator.seulobatos.procedures;

import net.neoforged.neoforge.items.ItemHandlerHelper;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.util.RandomSource;
import net.minecraft.util.Mth;
import net.minecraft.sounds.SoundSource;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.BlockPos;

import net.mcreator.seulobatos.init.SeuLobatosModItems;
import net.mcreator.seulobatos.SeuLobatosMod;

public class FantajackpotPlayerFinishesUsingItemProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		SeuLobatosMod.queueServerWork(1, () -> {
			if (Math.random() < 0.8) {
				entity.hurt(new DamageSource(world.holderOrThrow(DamageTypes.OUTSIDE_BORDER)), 4);
				if (world instanceof Level _level) {
					if (!_level.isClientSide()) {
						_level.playSound(null, BlockPos.containing(x, y, z), BuiltInRegistries.SOUND_EVENT.getValue(ResourceLocation.parse("seu_lobatos:som_do_tigrinho_sendo_malefico")), SoundSource.NEUTRAL, 2, 1);
					} else {
						_level.playLocalSound(x, y, z, BuiltInRegistries.SOUND_EVENT.getValue(ResourceLocation.parse("seu_lobatos:som_do_tigrinho_sendo_malefico")), SoundSource.NEUTRAL, 2, 1, false);
					}
				}
			} else {
				if (world instanceof Level _level) {
					if (!_level.isClientSide()) {
						_level.playSound(null, BlockPos.containing(x, y, z), BuiltInRegistries.SOUND_EVENT.getValue(ResourceLocation.parse("seu_lobatos:se_ferrou_tigrinho_kkkkkkkk")), SoundSource.NEUTRAL, 2, 1);
					} else {
						_level.playLocalSound(x, y, z, BuiltInRegistries.SOUND_EVENT.getValue(ResourceLocation.parse("seu_lobatos:se_ferrou_tigrinho_kkkkkkkk")), SoundSource.NEUTRAL, 2, 1, false);
					}
				}
				for (int index0 = 0; index0 < (int) Mth.nextDouble(RandomSource.create(), 0, 5); index0++) {
					if (entity instanceof Player _player) {
						ItemStack _setstack = new ItemStack(SeuLobatosModItems.MILIONDOLLARS.get()).copy();
						_setstack.setCount(1);
						ItemHandlerHelper.giveItemToPlayer(_player, _setstack);
					}
				}
				for (int index1 = 0; index1 < (int) Mth.nextDouble(RandomSource.create(), 0, 5); index1++) {
					if (entity instanceof Player _player) {
						ItemStack _setstack = new ItemStack(Items.EMERALD).copy();
						_setstack.setCount(1);
						ItemHandlerHelper.giveItemToPlayer(_player, _setstack);
					}
				}
				for (int index2 = 0; index2 < (int) Mth.nextDouble(RandomSource.create(), 1, 10); index2++) {
					if (entity instanceof Player _player) {
						ItemStack _setstack = new ItemStack(SeuLobatosModItems.ONE_THOUSAND_DOLLARS.get()).copy();
						_setstack.setCount(1);
						ItemHandlerHelper.giveItemToPlayer(_player, _setstack);
					}
				}
			}
		});
	}
}