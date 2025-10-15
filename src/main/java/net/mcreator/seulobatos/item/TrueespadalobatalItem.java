package net.mcreator.seulobatos.item;

import net.neoforged.neoforge.event.ModifyDefaultComponentsEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.api.distmarker.OnlyIn;
import net.neoforged.api.distmarker.Dist;

import net.minecraft.world.level.Level;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionHand;
import net.minecraft.tags.TagKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.network.chat.Component;
import net.minecraft.core.registries.Registries;
import net.minecraft.core.component.DataComponents;

import net.mcreator.seulobatos.procedures.TrueespadalobatalToolInInventoryTickProcedure;
import net.mcreator.seulobatos.procedures.TrueespadalobatalRightclickedProcedure;
import net.mcreator.seulobatos.procedures.TrueespadalobatalLivingEntityIsHitWithToolProcedure;
import net.mcreator.seulobatos.init.SeuLobatosModItems;

import java.util.List;

@EventBusSubscriber(bus = EventBusSubscriber.Bus.MOD)
public class TrueespadalobatalItem extends SwordItem {
	private static final ToolMaterial TOOL_MATERIAL = new ToolMaterial(BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 0, 1000f, 0, 1, TagKey.create(Registries.ITEM, ResourceLocation.parse("seu_lobatos:trueespadalobatal_repair_items")));

	public TrueespadalobatalItem(Item.Properties properties) {
		super(TOOL_MATERIAL, 99999f, 96f, properties.fireResistant());
	}

	@SubscribeEvent
	public static void handleToolDamage(ModifyDefaultComponentsEvent event) {
		event.modify(SeuLobatosModItems.TRUEESPADALOBATAL.get(), builder -> builder.remove(DataComponents.MAX_DAMAGE));
	}

	@Override
	public boolean hurtEnemy(ItemStack itemstack, LivingEntity entity, LivingEntity sourceentity) {
		boolean retval = super.hurtEnemy(itemstack, entity, sourceentity);
		TrueespadalobatalLivingEntityIsHitWithToolProcedure.execute(entity.level(), entity.getX(), entity.getY(), entity.getZ(), entity);
		return retval;
	}

	@Override
	public InteractionResult use(Level world, Player entity, InteractionHand hand) {
		InteractionResult ar = super.use(world, entity, hand);
		TrueespadalobatalRightclickedProcedure.execute(world, entity.getX(), entity.getY(), entity.getZ(), entity);
		return ar;
	}

	@Override
	@OnlyIn(Dist.CLIENT)
	public void appendHoverText(ItemStack itemstack, Item.TooltipContext context, List<Component> list, TooltipFlag flag) {
		super.appendHoverText(itemstack, context, list, flag);
		list.add(Component.translatable("item.seu_lobatos.trueespadalobatal.description_0"));
		list.add(Component.translatable("item.seu_lobatos.trueespadalobatal.description_1"));
		list.add(Component.translatable("item.seu_lobatos.trueespadalobatal.description_2"));
		list.add(Component.translatable("item.seu_lobatos.trueespadalobatal.description_3"));
		list.add(Component.translatable("item.seu_lobatos.trueespadalobatal.description_4"));
		list.add(Component.translatable("item.seu_lobatos.trueespadalobatal.description_5"));
		list.add(Component.translatable("item.seu_lobatos.trueespadalobatal.description_6"));
		list.add(Component.translatable("item.seu_lobatos.trueespadalobatal.description_7"));
		list.add(Component.translatable("item.seu_lobatos.trueespadalobatal.description_8"));
	}

	@Override
	public void inventoryTick(ItemStack itemstack, Level world, Entity entity, int slot, boolean selected) {
		super.inventoryTick(itemstack, world, entity, slot, selected);
		TrueespadalobatalToolInInventoryTickProcedure.execute(world, entity);
	}

	@Override
	@OnlyIn(Dist.CLIENT)
	public boolean isFoil(ItemStack itemstack) {
		return true;
	}
}