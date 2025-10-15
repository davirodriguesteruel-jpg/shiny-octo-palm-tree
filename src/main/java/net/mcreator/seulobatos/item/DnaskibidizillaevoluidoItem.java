package net.mcreator.seulobatos.item;

import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.Item;

public class DnaskibidizillaevoluidoItem extends Item {
	public DnaskibidizillaevoluidoItem(Item.Properties properties) {
		super(properties.rarity(Rarity.EPIC).stacksTo(1));
	}
}