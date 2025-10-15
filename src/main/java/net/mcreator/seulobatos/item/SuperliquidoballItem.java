package net.mcreator.seulobatos.item;

import net.minecraft.world.level.Level;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item;
import net.minecraft.world.entity.Entity;

import net.mcreator.seulobatos.procedures.SuperliquidoballItemInHandTickProcedure;

public class SuperliquidoballItem extends Item {
	public SuperliquidoballItem(Item.Properties properties) {
		super(properties);
	}

	@Override
	public void inventoryTick(ItemStack itemstack, Level world, Entity entity, int slot, boolean selected) {
		super.inventoryTick(itemstack, world, entity, slot, selected);
		if (selected)
			SuperliquidoballItemInHandTickProcedure.execute(entity);
	}
}