package net.mcreator.seulobatos.item;

import net.neoforged.api.distmarker.OnlyIn;
import net.neoforged.api.distmarker.Dist;

import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item;
import net.minecraft.network.chat.Component;

import java.util.List;

public class ExpiredarmortrimItem extends Item {
	public ExpiredarmortrimItem(Item.Properties properties) {
		super(properties);
	}

	@Override
	@OnlyIn(Dist.CLIENT)
	public void appendHoverText(ItemStack itemstack, Item.TooltipContext context, List<Component> list, TooltipFlag flag) {
		super.appendHoverText(itemstack, context, list, flag);
		list.add(Component.translatable("item.seu_lobatos.expiredarmortrim.description_0"));
		list.add(Component.translatable("item.seu_lobatos.expiredarmortrim.description_1"));
		list.add(Component.translatable("item.seu_lobatos.expiredarmortrim.description_2"));
		list.add(Component.translatable("item.seu_lobatos.expiredarmortrim.description_3"));
		list.add(Component.translatable("item.seu_lobatos.expiredarmortrim.description_4"));
		list.add(Component.translatable("item.seu_lobatos.expiredarmortrim.description_5"));
		list.add(Component.translatable("item.seu_lobatos.expiredarmortrim.description_6"));
		list.add(Component.translatable("item.seu_lobatos.expiredarmortrim.description_7"));
	}
}