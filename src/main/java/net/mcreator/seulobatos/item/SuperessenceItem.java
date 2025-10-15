package net.mcreator.seulobatos.item;

import net.minecraft.world.level.Level;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.Item;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionHand;

import net.mcreator.seulobatos.procedures.SuperessenceRightclickedProcedure;

public class SuperessenceItem extends Item {
	public SuperessenceItem(Item.Properties properties) {
		super(properties.rarity(Rarity.RARE).fireResistant());
	}

	@Override
	public InteractionResult use(Level world, Player entity, InteractionHand hand) {
		InteractionResult ar = super.use(world, entity, hand);
		SuperessenceRightclickedProcedure.execute(world);
		return ar;
	}
}