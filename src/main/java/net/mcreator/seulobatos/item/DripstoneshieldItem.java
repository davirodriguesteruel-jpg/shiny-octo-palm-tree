package net.mcreator.seulobatos.item;

import net.minecraft.world.item.ShieldItem;
import net.minecraft.world.item.Item;
import net.minecraft.tags.TagKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.registries.Registries;

public class DripstoneshieldItem extends ShieldItem {
	public DripstoneshieldItem(Item.Properties properties) {
		super(properties.durability(336).repairable(TagKey.create(Registries.ITEM, ResourceLocation.parse("seu_lobatos:dripstoneshield_repair_items"))));
	}
}