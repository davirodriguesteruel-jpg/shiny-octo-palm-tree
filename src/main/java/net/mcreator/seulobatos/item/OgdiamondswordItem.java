package net.mcreator.seulobatos.item;

import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.Item;
import net.minecraft.tags.TagKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.registries.Registries;

public class OgdiamondswordItem extends SwordItem {
	private static final ToolMaterial TOOL_MATERIAL = new ToolMaterial(BlockTags.INCORRECT_FOR_DIAMOND_TOOL, 1562, 4f, 0, 10, TagKey.create(Registries.ITEM, ResourceLocation.parse("seu_lobatos:ogdiamondsword_repair_items")));

	public OgdiamondswordItem(Item.Properties properties) {
		super(TOOL_MATERIAL, 6f, 96f, properties);
	}
}