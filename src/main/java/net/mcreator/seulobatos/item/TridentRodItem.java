package net.mcreator.seulobatos.item;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.FishingRodItem;
import net.minecraft.tags.TagKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.registries.Registries;

public class TridentRodItem extends FishingRodItem {
	public TridentRodItem(Item.Properties properties) {
		super(properties.durability(4200).repairable(TagKey.create(Registries.ITEM, ResourceLocation.parse("seu_lobatos:trident_rod_repair_items"))).enchantable(20));
	}
}