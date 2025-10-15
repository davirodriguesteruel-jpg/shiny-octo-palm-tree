package net.mcreator.seulobatos.item;

import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.PickaxeItem;
import net.minecraft.world.item.Item;
import net.minecraft.tags.TagKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.registries.Registries;

public class ThemonkeymotivatorItem extends PickaxeItem {
	private static final ToolMaterial TOOL_MATERIAL = new ToolMaterial(BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 131, 9f, 0, 2, TagKey.create(Registries.ITEM, ResourceLocation.parse("seu_lobatos:themonkeymotivator_repair_items")));

	public ThemonkeymotivatorItem(Item.Properties properties) {
		super(TOOL_MATERIAL, 3f, -2.2f, properties);
	}
}