package net.mcreator.seulobatos.item;

import net.neoforged.api.distmarker.OnlyIn;
import net.neoforged.api.distmarker.Dist;

import net.minecraft.world.level.Level;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionHand;
import net.minecraft.tags.TagKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.registries.Registries;

import net.mcreator.seulobatos.procedures.EspadadofranjinhamodosuperliquidoRightclickedProcedure;
import net.mcreator.seulobatos.procedures.EspadadofranjinhamodosuperliquidoRightclickedOnBlockProcedure;
import net.mcreator.seulobatos.procedures.EspadadofranjinhamodosuperliquidoLivingEntityIsHitWithToolProcedure;

public class EspadadofranjinhamodosuperliquidoItem extends SwordItem {
	private static final ToolMaterial TOOL_MATERIAL = new ToolMaterial(BlockTags.INCORRECT_FOR_STONE_TOOL, 100000, 4f, 0, 1, TagKey.create(Registries.ITEM, ResourceLocation.parse("seu_lobatos:espadadofranjinhamodosuperliquido_repair_items")));

	public EspadadofranjinhamodosuperliquidoItem(Item.Properties properties) {
		super(TOOL_MATERIAL, 9f, -2.2f, properties.fireResistant());
	}

	@Override
	public boolean hurtEnemy(ItemStack itemstack, LivingEntity entity, LivingEntity sourceentity) {
		boolean retval = super.hurtEnemy(itemstack, entity, sourceentity);
		EspadadofranjinhamodosuperliquidoLivingEntityIsHitWithToolProcedure.execute(entity);
		return retval;
	}

	@Override
	public InteractionResult use(Level world, Player entity, InteractionHand hand) {
		InteractionResult ar = super.use(world, entity, hand);
		EspadadofranjinhamodosuperliquidoRightclickedProcedure.execute(world, entity);
		return ar;
	}

	@Override
	public InteractionResult useOn(UseOnContext context) {
		super.useOn(context);
		EspadadofranjinhamodosuperliquidoRightclickedOnBlockProcedure.execute(context.getLevel(), context.getClickedPos().getX(), context.getClickedPos().getY(), context.getClickedPos().getZ());
		return InteractionResult.SUCCESS;
	}

	@Override
	@OnlyIn(Dist.CLIENT)
	public boolean isFoil(ItemStack itemstack) {
		return true;
	}
}