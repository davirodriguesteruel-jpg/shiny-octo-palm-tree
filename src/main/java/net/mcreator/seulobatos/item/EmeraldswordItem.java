package net.mcreator.seulobatos.item;

import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.Item;
import net.minecraft.tags.TagKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.registries.Registries;

public class EmeraldswordItem extends SwordItem {
	private static final ToolMaterial TOOL_MATERIAL = new ToolMaterial(BlockTags.INCORRECT_FOR_DIAMOND_TOOL, 1643, 9f, 0, 2, TagKey.create(Registries.ITEM, ResourceLocation.parse("seu_lobatos:emeraldsword_repair_items")));

	public EmeraldswordItem(Item.Properties properties) {
		super(TOOL_MATERIAL, 6.8f, -2.4f, properties);
	}
}