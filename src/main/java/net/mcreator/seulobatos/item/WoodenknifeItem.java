package net.mcreator.seulobatos.item;

import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.tags.TagKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.registries.Registries;

import net.mcreator.seulobatos.procedures.WoodenknifeLivingEntityIsHitWithToolProcedure;

public class WoodenknifeItem extends SwordItem {
	private static final ToolMaterial TOOL_MATERIAL = new ToolMaterial(BlockTags.INCORRECT_FOR_WOODEN_TOOL, 59, 4f, 0, 15, TagKey.create(Registries.ITEM, ResourceLocation.parse("seu_lobatos:woodenknife_repair_items")));

	public WoodenknifeItem(Item.Properties properties) {
		super(TOOL_MATERIAL, 1f, -2.1f, properties);
	}

	@Override
	public boolean hurtEnemy(ItemStack itemstack, LivingEntity entity, LivingEntity sourceentity) {
		boolean retval = super.hurtEnemy(itemstack, entity, sourceentity);
		WoodenknifeLivingEntityIsHitWithToolProcedure.execute(entity);
		return retval;
	}
}