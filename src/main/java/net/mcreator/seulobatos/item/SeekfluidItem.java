package net.mcreator.seulobatos.item;

import net.minecraft.world.item.Items;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.BucketItem;

import net.mcreator.seulobatos.init.SeuLobatosModFluids;

public class SeekfluidItem extends BucketItem {
	public SeekfluidItem(Item.Properties properties) {
		super(SeuLobatosModFluids.SEEKFLUID.get(), properties.craftRemainder(Items.BUCKET).stacksTo(1)

		);
	}
}