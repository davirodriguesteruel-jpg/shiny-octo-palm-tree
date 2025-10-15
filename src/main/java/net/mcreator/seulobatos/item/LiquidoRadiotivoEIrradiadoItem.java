package net.mcreator.seulobatos.item;

import net.neoforged.api.distmarker.OnlyIn;
import net.neoforged.api.distmarker.Dist;

import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.BucketItem;
import net.minecraft.network.chat.Component;

import net.mcreator.seulobatos.init.SeuLobatosModFluids;

import java.util.List;

public class LiquidoRadiotivoEIrradiadoItem extends BucketItem {
	public LiquidoRadiotivoEIrradiadoItem(Item.Properties properties) {
		super(SeuLobatosModFluids.LIQUIDO_RADIOTIVO_E_IRRADIADO.get(), properties.craftRemainder(Items.BUCKET).stacksTo(1).rarity(Rarity.EPIC));
	}

	@Override
	@OnlyIn(Dist.CLIENT)
	public void appendHoverText(ItemStack itemstack, Item.TooltipContext context, List<Component> list, TooltipFlag flag) {
		super.appendHoverText(itemstack, context, list, flag);
		list.add(Component.translatable("item.seu_lobatos.liquido_radiotivo_e_irradiado_bucket.description_0"));
	}
}