package net.mcreator.seulobatos.item;

import net.minecraft.world.item.Items;
import net.minecraft.world.item.Item;
import net.minecraft.world.food.FoodProperties;

public class BastaoextraleiteItem extends Item {
	public BastaoextraleiteItem(Item.Properties properties) {
		super(properties.food((new FoodProperties.Builder()).nutrition(200).saturationModifier(200f).build()).usingConvertsTo(Items.PAPER));
	}
}