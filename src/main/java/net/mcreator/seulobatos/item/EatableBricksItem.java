package net.mcreator.seulobatos.item;

import net.minecraft.world.item.Item;
import net.minecraft.world.food.FoodProperties;

public class EatableBricksItem extends Item {
	public EatableBricksItem(Item.Properties properties) {
		super(properties.food((new FoodProperties.Builder()).nutrition(3).saturationModifier(0.3f).alwaysEdible().build()));
	}
}