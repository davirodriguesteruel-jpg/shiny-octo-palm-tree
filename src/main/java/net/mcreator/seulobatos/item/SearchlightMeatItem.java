package net.mcreator.seulobatos.item;

import net.minecraft.world.level.Level;
import net.minecraft.world.item.component.Consumables;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.entity.LivingEntity;

import net.mcreator.seulobatos.procedures.SearchlightMeatPlayerFinishesUsingItemProcedure;

public class SearchlightMeatItem extends Item {
	public SearchlightMeatItem(Item.Properties properties) {
		super(properties.food((new FoodProperties.Builder()).nutrition(20).saturationModifier(10f).alwaysEdible().build(), Consumables.defaultFood().consumeSeconds(3.2F).build()));
	}

	@Override
	public ItemStack finishUsingItem(ItemStack itemstack, Level world, LivingEntity entity) {
		ItemStack retval = super.finishUsingItem(itemstack, world, entity);
		SearchlightMeatPlayerFinishesUsingItemProcedure.execute(entity);
		return retval;
	}
}