package net.mcreator.seulobatos.item;

import net.neoforged.neoforge.event.ModifyDefaultComponentsEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;

import net.minecraft.world.level.Level;
import net.minecraft.world.item.component.UseRemainder;
import net.minecraft.world.item.component.Consumables;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.core.component.DataComponents;

import net.mcreator.seulobatos.procedures.EquistossomoevoluidoPlayerFinishesUsingItemProcedure;
import net.mcreator.seulobatos.procedures.EquistossomoevoluidoItemIsCraftedsmeltedProcedure;
import net.mcreator.seulobatos.init.SeuLobatosModItems;

@EventBusSubscriber(bus = EventBusSubscriber.Bus.MOD)
public class EquistossomoevoluidoItem extends Item {
	public EquistossomoevoluidoItem(Item.Properties properties) {
		super(properties.rarity(Rarity.EPIC).stacksTo(16).food((new FoodProperties.Builder()).nutrition(0).saturationModifier(0f).alwaysEdible().build(), Consumables.DEFAULT_DRINK));
	}

	@SubscribeEvent
	public static void modifyItemComponents(ModifyDefaultComponentsEvent event) {
		event.modify(SeuLobatosModItems.EQUISTOSSOMOEVOLUIDO.get(), builder -> builder.set(DataComponents.USE_REMAINDER, new UseRemainder(new ItemStack(SeuLobatosModItems.TUBOCIENTIFICO.get()))));
	}

	@Override
	public ItemStack finishUsingItem(ItemStack itemstack, Level world, LivingEntity entity) {
		ItemStack retval = super.finishUsingItem(itemstack, world, entity);
		EquistossomoevoluidoPlayerFinishesUsingItemProcedure.execute(world, entity.getX(), entity.getY(), entity.getZ(), entity);
		return retval;
	}

	@Override
	public void onCraftedBy(ItemStack itemstack, Level world, Player entity) {
		super.onCraftedBy(itemstack, world, entity);
		EquistossomoevoluidoItemIsCraftedsmeltedProcedure.execute(world, entity.getX(), entity.getY(), entity.getZ());
	}
}