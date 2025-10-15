package net.mcreator.seulobatos.item;

import net.neoforged.neoforge.event.ModifyDefaultComponentsEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;

import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.Item;
import net.minecraft.tags.TagKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.registries.Registries;
import net.minecraft.core.component.DataComponents;

import net.mcreator.seulobatos.init.SeuLobatosModItems;

@EventBusSubscriber(bus = EventBusSubscriber.Bus.MOD)
public class BedrockSwordItem extends SwordItem {
	private static final ToolMaterial TOOL_MATERIAL = new ToolMaterial(BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 0, 10f, 0, 1, TagKey.create(Registries.ITEM, ResourceLocation.parse("seu_lobatos:bedrock_sword_repair_items")));

	public BedrockSwordItem(Item.Properties properties) {
		super(TOOL_MATERIAL, 19f, -2.8f, properties);
	}

	@SubscribeEvent
	public static void handleToolDamage(ModifyDefaultComponentsEvent event) {
		event.modify(SeuLobatosModItems.BEDROCK_SWORD.get(), builder -> builder.remove(DataComponents.MAX_DAMAGE));
	}
}