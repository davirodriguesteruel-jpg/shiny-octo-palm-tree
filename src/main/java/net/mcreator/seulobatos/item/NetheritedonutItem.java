package net.mcreator.seulobatos.item;

import net.neoforged.neoforge.event.ModifyDefaultComponentsEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;

import net.minecraft.world.level.Level;
import net.minecraft.world.item.component.UseRemainder;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.core.component.DataComponents;

import net.mcreator.seulobatos.procedures.NetheritedonutPlayerFinishesUsingItemProcedure;
import net.mcreator.seulobatos.init.SeuLobatosModItems;

@EventBusSubscriber(bus = EventBusSubscriber.Bus.MOD)
public class NetheritedonutItem extends Item {
	public NetheritedonutItem(Item.Properties properties) {
		super(properties.fireResistant().food((new FoodProperties.Builder()).nutrition(0).saturationModifier(0f).alwaysEdible().build()));
	}

	@SubscribeEvent
	public static void modifyItemComponents(ModifyDefaultComponentsEvent event) {
		event.modify(SeuLobatosModItems.NETHERITEDONUT.get(), builder -> builder.set(DataComponents.USE_REMAINDER, new UseRemainder(new ItemStack(SeuLobatosModItems.NETHERITEDONUT.get()))));
	}

	@Override
	public ItemStack finishUsingItem(ItemStack itemstack, Level world, LivingEntity entity) {
		ItemStack retval = super.finishUsingItem(itemstack, world, entity);
		NetheritedonutPlayerFinishesUsingItemProcedure.execute(world, entity);
		return retval;
	}
}