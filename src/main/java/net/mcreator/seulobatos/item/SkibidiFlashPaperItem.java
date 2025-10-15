package net.mcreator.seulobatos.item;

import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.item.Item;
import net.minecraft.world.InteractionResult;

import net.mcreator.seulobatos.procedures.SkibidiFlashPaperRightclickedOnBlockProcedure;

public class SkibidiFlashPaperItem extends Item {
	public SkibidiFlashPaperItem(Item.Properties properties) {
		super(properties);
	}

	@Override
	public InteractionResult useOn(UseOnContext context) {
		super.useOn(context);
		SkibidiFlashPaperRightclickedOnBlockProcedure.execute(context.getLevel(), context.getClickedPos().getX(), context.getClickedPos().getY(), context.getClickedPos().getZ());
		return InteractionResult.SUCCESS;
	}
}