package net.mcreator.seulobatos.item;

import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.Item;

public class MikeItem extends Item {
	public MikeItem(Item.Properties properties) {
		super(properties.rarity(Rarity.UNCOMMON));
	}
}