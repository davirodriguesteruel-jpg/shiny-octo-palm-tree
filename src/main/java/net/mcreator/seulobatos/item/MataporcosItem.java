package net.mcreator.seulobatos.item;

import net.minecraft.world.level.Level;
import net.minecraft.world.item.component.Consumables;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.entity.LivingEntity;

import net.mcreator.seulobatos.procedures.MataporcosPlayerFinishesUsingItemProcedure;

public class MataporcosItem extends Item {
	public MataporcosItem(Item.Properties properties) {
		super(properties.rarity(Rarity.RARE).stacksTo(16).food((new FoodProperties.Builder()).nutrition(0).saturationModifier(0f).build(), Consumables.DEFAULT_DRINK));
	}

	@Override
	public ItemStack finishUsingItem(ItemStack itemstack, Level world, LivingEntity entity) {
		ItemStack retval = super.finishUsingItem(itemstack, world, entity);
		MataporcosPlayerFinishesUsingItemProcedure.execute(world, entity);
		return retval;
	}
}