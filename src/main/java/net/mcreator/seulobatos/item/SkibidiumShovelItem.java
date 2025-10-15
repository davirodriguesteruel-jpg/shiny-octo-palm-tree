package net.mcreator.seulobatos.item;

import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.ShovelItem;
import net.minecraft.world.item.Item;
import net.minecraft.tags.TagKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.registries.Registries;

public class SkibidiumShovelItem extends ShovelItem {
	private static final ToolMaterial TOOL_MATERIAL = new ToolMaterial(BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 3064, 16f, 0, 70, TagKey.create(Registries.ITEM, ResourceLocation.parse("seu_lobatos:skibidium_shovel_repair_items")));

	public SkibidiumShovelItem(Item.Properties properties) {
		super(TOOL_MATERIAL, 10f, -3f, properties);
	}
}