package net.mcreator.seulobatos.item;

import net.neoforged.api.distmarker.OnlyIn;
import net.neoforged.api.distmarker.Dist;

import net.minecraft.world.level.Level;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionHand;
import net.minecraft.network.chat.Component;

import net.mcreator.seulobatos.procedures.InfiniteAmmoShotgunRightClickedProcedure;

import java.util.List;

public class InfiniteAmmoShotgunItem extends Item {
	public InfiniteAmmoShotgunItem(Item.Properties properties) {
		super(properties.rarity(Rarity.EPIC).durability(200));
	}

	@Override
	@OnlyIn(Dist.CLIENT)
	public boolean isFoil(ItemStack itemstack) {
		return true;
	}

	@Override
	@OnlyIn(Dist.CLIENT)
	public void appendHoverText(ItemStack itemstack, Item.TooltipContext context, List<Component> list, TooltipFlag flag) {
		super.appendHoverText(itemstack, context, list, flag);
		list.add(Component.translatable("item.seu_lobatos.infinite_ammo_shotgun.description_0"));
		list.add(Component.translatable("item.seu_lobatos.infinite_ammo_shotgun.description_1"));
		list.add(Component.translatable("item.seu_lobatos.infinite_ammo_shotgun.description_2"));
	}

	@Override
	public InteractionResult use(Level world, Player entity, InteractionHand hand) {
		InteractionResult ar = super.use(world, entity, hand);
		InfiniteAmmoShotgunRightClickedProcedure.execute(world, entity.getX(), entity.getY(), entity.getZ(), entity, entity.getItemInHand(hand));
		return ar;
	}
}