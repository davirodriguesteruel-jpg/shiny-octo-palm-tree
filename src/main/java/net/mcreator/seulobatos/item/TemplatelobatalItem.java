package net.mcreator.seulobatos.item;

import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.Item;

public class TemplatelobatalItem extends Item {
	public TemplatelobatalItem(Item.Properties properties) {
		super(properties.rarity(Rarity.RARE));
	}
}