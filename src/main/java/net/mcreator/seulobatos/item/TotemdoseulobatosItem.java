package net.mcreator.seulobatos.item;

import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.Item;

public class TotemdoseulobatosItem extends Item {
	public TotemdoseulobatosItem(Item.Properties properties) {
		super(properties.rarity(Rarity.EPIC).durability(10).fireResistant());
	}
}