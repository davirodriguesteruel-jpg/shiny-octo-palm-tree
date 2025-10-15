package net.mcreator.seulobatos.item;

import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item;
import net.minecraft.world.entity.LivingEntity;

import net.mcreator.seulobatos.procedures.SiringaEquistossomoProcedure;

public class SiringacomEquistossomoItem extends Item {
	public SiringacomEquistossomoItem(Item.Properties properties) {
		super(properties.rarity(Rarity.RARE).stacksTo(1));
	}

	@Override
	public boolean hurtEnemy(ItemStack itemstack, LivingEntity entity, LivingEntity sourceentity) {
		boolean retval = super.hurtEnemy(itemstack, entity, sourceentity);
		SiringaEquistossomoProcedure.execute(entity.level(), entity, sourceentity);
		return retval;
	}
}