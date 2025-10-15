package net.mcreator.seulobatos.item;

import net.neoforged.api.distmarker.OnlyIn;
import net.neoforged.api.distmarker.Dist;

import net.minecraft.world.level.Level;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionHand;
import net.minecraft.network.chat.Component;

import net.mcreator.seulobatos.procedures.BVturtlemasterRightclickedProcedure;

import java.util.List;

public class BVturtlemasterItem extends Item {
	public BVturtlemasterItem(Item.Properties properties) {
		super(properties.stacksTo(1));
	}

	@Override
	@OnlyIn(Dist.CLIENT)
	public void appendHoverText(ItemStack itemstack, Item.TooltipContext context, List<Component> list, TooltipFlag flag) {
		super.appendHoverText(itemstack, context, list, flag);
		list.add(Component.translatable("item.seu_lobatos.b_vturtlemaster.description_0"));
		list.add(Component.translatable("item.seu_lobatos.b_vturtlemaster.description_1"));
		list.add(Component.translatable("item.seu_lobatos.b_vturtlemaster.description_2"));
		list.add(Component.translatable("item.seu_lobatos.b_vturtlemaster.description_3"));
		list.add(Component.translatable("item.seu_lobatos.b_vturtlemaster.description_4"));
	}

	@Override
	public InteractionResult use(Level world, Player entity, InteractionHand hand) {
		InteractionResult ar = super.use(world, entity, hand);
		BVturtlemasterRightclickedProcedure.execute(world, entity.getX(), entity.getY(), entity.getZ(), entity);
		return ar;
	}
}