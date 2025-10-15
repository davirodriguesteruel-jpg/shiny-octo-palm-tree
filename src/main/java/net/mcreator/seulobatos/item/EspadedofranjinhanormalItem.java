package net.mcreator.seulobatos.item;

import net.minecraft.world.level.Level;
import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionHand;
import net.minecraft.tags.TagKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.registries.Registries;

import net.mcreator.seulobatos.procedures.EspadedofranjinhanormalRightclickedProcedure;

public class EspadedofranjinhanormalItem extends SwordItem {
	private static final ToolMaterial TOOL_MATERIAL = new ToolMaterial(BlockTags.INCORRECT_FOR_STONE_TOOL, 100000, 4f, 0, 1, TagKey.create(Registries.ITEM, ResourceLocation.parse("seu_lobatos:espadedofranjinhanormal_repair_items")));

	public EspadedofranjinhanormalItem(Item.Properties properties) {
		super(TOOL_MATERIAL, 9f, -2.2f, properties.fireResistant());
	}

	@Override
	public InteractionResult use(Level world, Player entity, InteractionHand hand) {
		InteractionResult ar = super.use(world, entity, hand);
		EspadedofranjinhanormalRightclickedProcedure.execute(world, entity);
		return ar;
	}
}