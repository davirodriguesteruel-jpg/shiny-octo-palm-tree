package net.mcreator.seulobatos.item;

import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.Item;
import net.minecraft.world.food.FoodProperties;

public class PewdiepieplacaItem extends Item {
	public PewdiepieplacaItem(Item.Properties properties) {
		super(properties.rarity(Rarity.EPIC).food((new FoodProperties.Builder()).nutrition(80).saturationModifier(1000f).alwaysEdible().build()));
	}
}