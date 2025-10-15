package net.mcreator.seulobatos.item;

import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.Item;

public class SiringaDeBedrockItem extends Item {
	public SiringaDeBedrockItem(Item.Properties properties) {
		super(properties.rarity(Rarity.RARE).stacksTo(16).fireResistant());
	}
}