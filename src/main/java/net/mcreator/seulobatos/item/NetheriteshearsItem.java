package net.mcreator.seulobatos.item;

import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.item.ShearsItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item;

public class NetheriteshearsItem extends ShearsItem {
	public NetheriteshearsItem(Item.Properties properties) {
		super(properties.durability(2031).fireResistant().enchantable(15));
	}

	@Override
	public float getDestroySpeed(ItemStack stack, BlockState blockstate) {
		return 4f;
	}
}