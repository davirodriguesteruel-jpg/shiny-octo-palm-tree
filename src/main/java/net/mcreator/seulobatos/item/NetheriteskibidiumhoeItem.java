package net.mcreator.seulobatos.item;

import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.HoeItem;
import net.minecraft.tags.TagKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.registries.Registries;

public class NetheriteskibidiumhoeItem extends HoeItem {
	private static final ToolMaterial TOOL_MATERIAL = new ToolMaterial(BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 3042, 9f, 0, 15, TagKey.create(Registries.ITEM, ResourceLocation.parse("seu_lobatos:netheriteskibidiumhoe_repair_items")));

	public NetheriteskibidiumhoeItem(Item.Properties properties) {
		super(TOOL_MATERIAL, 0f, 0f, properties.fireResistant());
	}
}