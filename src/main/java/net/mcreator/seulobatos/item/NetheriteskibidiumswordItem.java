package net.mcreator.seulobatos.item;

import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.Item;
import net.minecraft.tags.TagKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.registries.Registries;

public class NetheriteskibidiumswordItem extends SwordItem {
	private static final ToolMaterial TOOL_MATERIAL = new ToolMaterial(BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 3042, 9f, 0, 15, TagKey.create(Registries.ITEM, ResourceLocation.parse("seu_lobatos:netheriteskibidiumsword_repair_items")));

	public NetheriteskibidiumswordItem(Item.Properties properties) {
		super(TOOL_MATERIAL, 7f, -2.4f, properties.fireResistant());
	}
}