package net.mcreator.seulobatos.item;

import net.minecraft.world.item.Item;
import net.minecraft.world.food.FoodProperties;

public class NuggetItem extends Item {
	public NuggetItem(Item.Properties properties) {
		super(properties.food((new FoodProperties.Builder()).nutrition(15).saturationModifier(3f).alwaysEdible().build()));
	}
}