package net.mcreator.seulobatos.procedures;

import net.neoforged.neoforge.items.ItemHandlerHelper;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.util.RandomSource;
import net.minecraft.util.Mth;

import net.mcreator.seulobatos.init.SeuLobatosModMobEffects;
import net.mcreator.seulobatos.init.SeuLobatosModItems;
import net.mcreator.seulobatos.SeuLobatosMod;

public class NetheritedonutPlayerFinishesUsingItemProcedure {
	public static void execute(LevelAccessor world, Entity entity) {
		if (entity == null)
			return;
		if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
			_entity.addEffect(new MobEffectInstance(SeuLobatosModMobEffects.BLEEDING, 200, 2, false, false));
		SeuLobatosMod.queueServerWork(1, () -> {
			if (entity instanceof Player _player) {
				ItemStack _setstack = new ItemStack(SeuLobatosModItems.DENTE.get()).copy();
				_setstack.setCount((int) Mth.nextDouble(RandomSource.create(), 2, 5));
				ItemHandlerHelper.giveItemToPlayer(_player, _setstack);
			}
		});
	}
}