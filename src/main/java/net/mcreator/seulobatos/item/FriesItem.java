package net.mcreator.seulobatos.item;

import net.minecraft.world.item.Item;
import net.minecraft.world.food.FoodProperties;

public class FriesItem extends Item {
	public FriesItem(Item.Properties properties) {
		super(properties.food((new FoodProperties.Builder()).nutrition(10).saturationModifier(2f).alwaysEdible().build()));
	}
}