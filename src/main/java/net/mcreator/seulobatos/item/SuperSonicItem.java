package net.mcreator.seulobatos.item;

import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.Item;

public class SuperSonicItem extends Item {
	public SuperSonicItem(Item.Properties properties) {
		super(properties.rarity(Rarity.RARE).stacksTo(1).fireResistant());
	}
}