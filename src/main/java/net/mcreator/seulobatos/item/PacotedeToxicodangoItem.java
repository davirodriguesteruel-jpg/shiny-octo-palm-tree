package net.mcreator.seulobatos.item;

import net.minecraft.world.level.Level;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;

import net.mcreator.seulobatos.procedures.PacotedeToxicodangoPlayerFinishesUsingItemProcedure;
import net.mcreator.seulobatos.procedures.PacotedeToxicodangoOnPlayerStoppedUsingProcedure;
import net.mcreator.seulobatos.procedures.PacotedeToxicodangoItemInInventoryTickProcedure;

public class PacotedeToxicodangoItem extends Item {
	public PacotedeToxicodangoItem(Item.Properties properties) {
		super(properties.food((new FoodProperties.Builder()).nutrition(-999).saturationModifier(0.3f).alwaysEdible().build()));
	}

	@Override
	public ItemStack finishUsingItem(ItemStack itemstack, Level world, LivingEntity entity) {
		ItemStack retval = super.finishUsingItem(itemstack, world, entity);
		PacotedeToxicodangoPlayerFinishesUsingItemProcedure.execute(world, entity.getX(), entity.getY(), entity.getZ(), entity);
		return retval;
	}

	@Override
	public void inventoryTick(ItemStack itemstack, Level world, Entity entity, int slot, boolean selected) {
		super.inventoryTick(itemstack, world, entity, slot, selected);
		if (selected)
			PacotedeToxicodangoItemInInventoryTickProcedure.execute(entity);
	}

	@Override
	public boolean releaseUsing(ItemStack itemstack, Level world, LivingEntity entity, int time) {
		PacotedeToxicodangoOnPlayerStoppedUsingProcedure.execute(world, entity.getX(), entity.getY(), entity.getZ());
		return super.releaseUsing(itemstack, world, entity, time);
	}
}