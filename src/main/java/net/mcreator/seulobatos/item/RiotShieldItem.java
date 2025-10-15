package net.mcreator.seulobatos.item;

import net.minecraft.world.item.ShieldItem;
import net.minecraft.world.item.Item;
import net.minecraft.tags.TagKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.registries.Registries;

public class RiotShieldItem extends ShieldItem {
	public RiotShieldItem(Item.Properties properties) {
		super(properties.durability(2050).fireResistant().repairable(TagKey.create(Registries.ITEM, ResourceLocation.parse("seu_lobatos:riot_shield_repair_items"))));
	}
}