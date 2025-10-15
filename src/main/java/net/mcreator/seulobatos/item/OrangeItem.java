package net.mcreator.seulobatos.item;

import net.minecraft.world.item.Item;
import net.minecraft.world.food.FoodProperties;

public class OrangeItem extends Item {
	public OrangeItem(Item.Properties properties) {
		super(properties.food((new FoodProperties.Builder()).nutrition(8).saturationModifier(0.6f).alwaysEdible().build()));
	}
}