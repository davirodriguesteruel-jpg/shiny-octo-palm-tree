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

import net.mcreator.seulobatos.procedures.CombatknifeLivingEntityIsHitWithToolProcedure;

public class ObamiumKnifeItem extends SwordItem {
	private static final ToolMaterial TOOL_MATERIAL = new ToolMaterial(BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 2301, 16f, 0, 70, TagKey.create(Registries.ITEM, ResourceLocation.parse("seu_lobatos:obamium_knife_repair_items")));

	public ObamiumKnifeItem(Item.Properties properties) {
		super(TOOL_MATERIAL, 12f, 16f, properties);
	}

	@Override
	public boolean hurtEnemy(ItemStack itemstack, LivingEntity entity, LivingEntity sourceentity) {
		boolean retval = super.hurtEnemy(itemstack, entity, sourceentity);
		CombatknifeLivingEntityIsHitWithToolProcedure.execute(entity);
		return retval;
	}
}