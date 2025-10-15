package net.mcreator.seulobatos.item;

import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.Item;
import net.minecraft.tags.TagKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.registries.Registries;

public class StickswordItem extends SwordItem {
	private static final ToolMaterial TOOL_MATERIAL = new ToolMaterial(BlockTags.INCORRECT_FOR_WOODEN_TOOL, 59, 4f, 0, 2, TagKey.create(Registries.ITEM, ResourceLocation.parse("seu_lobatos:sticksword_repair_items")));

	public StickswordItem(Item.Properties properties) {
		super(TOOL_MATERIAL, 1f, -2.2f, properties);
	}
}