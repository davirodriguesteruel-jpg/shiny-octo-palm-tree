package net.mcreator.seulobatos.item;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item;
import net.minecraft.world.entity.LivingEntity;

import net.mcreator.seulobatos.procedures.SeekinabottleLivingEntityIsHitWithItemProcedure;

public class SeekinabottleItem extends Item {
	public SeekinabottleItem(Item.Properties properties) {
		super(properties.stacksTo(1));
	}

	@Override
	public boolean hurtEnemy(ItemStack itemstack, LivingEntity entity, LivingEntity sourceentity) {
		boolean retval = super.hurtEnemy(itemstack, entity, sourceentity);
		SeekinabottleLivingEntityIsHitWithItemProcedure.execute(entity.level(), entity, sourceentity);
		return retval;
	}
}