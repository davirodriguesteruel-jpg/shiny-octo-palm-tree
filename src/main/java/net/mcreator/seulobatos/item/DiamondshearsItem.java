package net.mcreator.seulobatos.item;

import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.item.ShearsItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item;

public class DiamondshearsItem extends ShearsItem {
	public DiamondshearsItem(Item.Properties properties) {
		super(properties.durability(1561).enchantable(10));
	}

	@Override
	public float getDestroySpeed(ItemStack stack, BlockState blockstate) {
		return 4f;
	}
}