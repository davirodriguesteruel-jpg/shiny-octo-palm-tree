package net.mcreator.seulobatos.item;

import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.Item;

public class DragonballItem extends Item {
	public DragonballItem(Item.Properties properties) {
		super(properties.rarity(Rarity.EPIC).stacksTo(7).fireResistant());
	}
}