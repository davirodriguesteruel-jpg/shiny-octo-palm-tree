package net.mcreator.seulobatos.item;

import net.minecraft.world.level.Level;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.entity.LivingEntity;

import net.mcreator.seulobatos.procedures.EnlightenedporkchopPlayerFinishesUsingItemProcedure;

public class EnlightenedporkchopItem extends Item {
	public EnlightenedporkchopItem(Item.Properties properties) {
		super(properties.rarity(Rarity.EPIC).fireResistant().food((new FoodProperties.Builder()).nutrition(20).saturationModifier(20f).alwaysEdible().build()));
	}

	@Override
	public ItemStack finishUsingItem(ItemStack itemstack, Level world, LivingEntity entity) {
		ItemStack retval = super.finishUsingItem(itemstack, world, entity);
		EnlightenedporkchopPlayerFinishesUsingItemProcedure.execute(entity);
		return retval;
	}
}