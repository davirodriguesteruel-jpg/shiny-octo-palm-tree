package net.mcreator.seulobatos.item;

import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.Item;

public class SeuLobatosApocaliptoSeladoItem extends Item {
	public SeuLobatosApocaliptoSeladoItem(Item.Properties properties) {
		super(properties.rarity(Rarity.EPIC).stacksTo(1));
	}
}