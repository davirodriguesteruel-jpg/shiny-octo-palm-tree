package net.mcreator.seulobatos.item;

import net.minecraft.world.level.Level;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.entity.LivingEntity;

import net.mcreator.seulobatos.procedures.KFCPlayerFinishesUsingItemProcedure;

public class KFCItem extends Item {
	public KFCItem(Item.Properties properties) {
		super(properties.food((new FoodProperties.Builder()).nutrition(20).saturationModifier(5f).alwaysEdible().build()).usingConvertsTo(Items.BUCKET));
	}

	@Override
	public ItemStack finishUsingItem(ItemStack itemstack, Level world, LivingEntity entity) {
		ItemStack retval = super.finishUsingItem(itemstack, world, entity);
		KFCPlayerFinishesUsingItemProcedure.execute(world, entity);
		return retval;
	}
}