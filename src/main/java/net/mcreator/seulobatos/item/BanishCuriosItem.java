package net.mcreator.seulobatos.item;

import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.Item;

public class BanishCuriosItem extends Item {
	public BanishCuriosItem(Item.Properties properties) {
		super(properties.rarity(Rarity.RARE).stacksTo(1).fireResistant());
	}
}