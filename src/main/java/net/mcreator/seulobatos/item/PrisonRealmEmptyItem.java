package net.mcreator.seulobatos.item;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item;
import net.minecraft.world.entity.LivingEntity;

import net.mcreator.seulobatos.procedures.PrisonRealmEmptyLivingEntityIsHitWithItemProcedure;

public class PrisonRealmEmptyItem extends Item {
	public PrisonRealmEmptyItem(Item.Properties properties) {
		super(properties.stacksTo(1));
	}

	@Override
	public boolean hurtEnemy(ItemStack itemstack, LivingEntity entity, LivingEntity sourceentity) {
		boolean retval = super.hurtEnemy(itemstack, entity, sourceentity);
		PrisonRealmEmptyLivingEntityIsHitWithItemProcedure.execute(entity.level(), entity.getX(), entity.getY(), entity.getZ(), entity, sourceentity);
		return retval;
	}
}