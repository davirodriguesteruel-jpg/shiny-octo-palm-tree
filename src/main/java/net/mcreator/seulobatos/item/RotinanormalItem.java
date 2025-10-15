package net.mcreator.seulobatos.item;

import net.neoforged.api.distmarker.OnlyIn;
import net.neoforged.api.distmarker.Dist;

import net.minecraft.world.level.Level;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionHand;
import net.minecraft.network.chat.Component;

import net.mcreator.seulobatos.procedures.RotinanormalRightclickedProcedure;

import java.util.List;

public class RotinanormalItem extends Item {
	public RotinanormalItem(Item.Properties properties) {
		super(properties.rarity(Rarity.RARE));
	}

	@Override
	@OnlyIn(Dist.CLIENT)
	public void appendHoverText(ItemStack itemstack, Item.TooltipContext context, List<Component> list, TooltipFlag flag) {
		super.appendHoverText(itemstack, context, list, flag);
		list.add(Component.translatable("item.seu_lobatos.rotinanormal.description_0"));
		list.add(Component.translatable("item.seu_lobatos.rotinanormal.description_1"));
		list.add(Component.translatable("item.seu_lobatos.rotinanormal.description_2"));
		list.add(Component.translatable("item.seu_lobatos.rotinanormal.description_3"));
		list.add(Component.translatable("item.seu_lobatos.rotinanormal.description_4"));
		list.add(Component.translatable("item.seu_lobatos.rotinanormal.description_5"));
		list.add(Component.translatable("item.seu_lobatos.rotinanormal.description_6"));
		list.add(Component.translatable("item.seu_lobatos.rotinanormal.description_7"));
		list.add(Component.translatable("item.seu_lobatos.rotinanormal.description_8"));
		list.add(Component.translatable("item.seu_lobatos.rotinanormal.description_9"));
	}

	@Override
	public InteractionResult use(Level world, Player entity, InteractionHand hand) {
		InteractionResult ar = super.use(world, entity, hand);
		RotinanormalRightclickedProcedure.execute(entity);
		return ar;
	}
}