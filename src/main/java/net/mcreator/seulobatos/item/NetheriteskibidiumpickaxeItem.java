package net.mcreator.seulobatos.item;

import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.PickaxeItem;
import net.minecraft.world.item.Item;
import net.minecraft.tags.TagKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.registries.Registries;

public class NetheriteskibidiumpickaxeItem extends PickaxeItem {
	private static final ToolMaterial TOOL_MATERIAL = new ToolMaterial(BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 3042, 9f, 0, 15, TagKey.create(Registries.ITEM, ResourceLocation.parse("seu_lobatos:netheriteskibidiumpickaxe_repair_items")));

	public NetheriteskibidiumpickaxeItem(Item.Properties properties) {
		super(TOOL_MATERIAL, 3f, -2.8f, properties.fireResistant());
	}
}