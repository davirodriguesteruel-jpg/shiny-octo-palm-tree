package net.mcreator.seulobatos.item;

import net.minecraft.world.level.Level;
import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.tags.TagKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.registries.Registries;

import net.mcreator.seulobatos.procedures.BrokenArrowToolInHandTickProcedure;
import net.mcreator.seulobatos.procedures.BrokenArrowSuperLiquidoLivingEntityIsHitWithToolProcedure;

public class BrokenArrowSuperLiquidoItem extends SwordItem {
	private static final ToolMaterial TOOL_MATERIAL = new ToolMaterial(BlockTags.INCORRECT_FOR_STONE_TOOL, 30, 4f, 0, 30, TagKey.create(Registries.ITEM, ResourceLocation.parse("seu_lobatos:broken_arrow_super_liquido_repair_items")));

	public BrokenArrowSuperLiquidoItem(Item.Properties properties) {
		super(TOOL_MATERIAL, 3f, -1.6f, properties.fireResistant());
	}

	@Override
	public boolean hurtEnemy(ItemStack itemstack, LivingEntity entity, LivingEntity sourceentity) {
		boolean retval = super.hurtEnemy(itemstack, entity, sourceentity);
		BrokenArrowSuperLiquidoLivingEntityIsHitWithToolProcedure.execute(entity);
		return retval;
	}

	@Override
	public void inventoryTick(ItemStack itemstack, Level world, Entity entity, int slot, boolean selected) {
		super.inventoryTick(itemstack, world, entity, slot, selected);
		if (selected)
			BrokenArrowToolInHandTickProcedure.execute(world, itemstack);
	}
}