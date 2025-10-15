package net.mcreator.seulobatos.item;

import net.minecraft.world.level.Level;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.entity.LivingEntity;

import net.mcreator.seulobatos.procedures.ECPPFUProcedure;

public class CookedEnlightenedporkchopItem extends Item {
	public CookedEnlightenedporkchopItem(Item.Properties properties) {
		super(properties.rarity(Rarity.EPIC).fireResistant().food((new FoodProperties.Builder()).nutrition(40).saturationModifier(40f).alwaysEdible().build()));
	}

	@Override
	public ItemStack finishUsingItem(ItemStack itemstack, Level world, LivingEntity entity) {
		ItemStack retval = super.finishUsingItem(itemstack, world, entity);
		ECPPFUProcedure.execute(entity);
		return retval;
	}
}