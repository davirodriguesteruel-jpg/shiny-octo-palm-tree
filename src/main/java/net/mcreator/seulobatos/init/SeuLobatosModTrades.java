/*
*	MCreator note: This file will be REGENERATED on each build.
*/
package net.mcreator.seulobatos.init;

import net.neoforged.neoforge.event.village.WandererTradesEvent;
import net.neoforged.neoforge.event.village.VillagerTradesEvent;
import net.neoforged.neoforge.common.BasicItemListing;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;

import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.npc.VillagerProfession;

@EventBusSubscriber
public class SeuLobatosModTrades {
	@SubscribeEvent
	public static void registerWanderingTrades(WandererTradesEvent event) {
		event.getGenericTrades().add(new BasicItemListing(new ItemStack(SeuLobatosModItems.ONEDOLLAR.get()), new ItemStack(SeuLobatosModItems.PORCELAIN.get()), 20, 10, 0.05f));
	}

	@SubscribeEvent
	public static void registerTrades(VillagerTradesEvent event) {
		if (event.getType() == VillagerProfession.FARMER) {
			event.getTrades().get(1).add(new BasicItemListing(new ItemStack(Blocks.EMERALD_BLOCK, 64), new ItemStack(Blocks.DEEPSLATE_EMERALD_ORE, 64), new ItemStack(SeuLobatosModItems.BILLION_DOLLARS.get()), 10, 5, 0.05f));
		}
		if (event.getType() == SeuLobatosModVillagerProfessions.DISCORDMOD.get()) {
			event.getTrades().get(5).add(new BasicItemListing(new ItemStack(SeuLobatosModItems.MILIONDOLLARS.get()), new ItemStack(SeuLobatosModItems.ONEHUNDREDTHOUSANDOLLARS.get(), 7), new ItemStack(SeuLobatosModItems.PHONE.get()), 1, 200, 0.05f));
		}
		if (event.getType() == SeuLobatosModVillagerProfessions.DISCORDMOD.get()) {
			event.getTrades().get(5).add(
					new BasicItemListing(new ItemStack(SeuLobatosModItems.HUNDRED_TRILLION_DOLLARS.get(), 9), new ItemStack(SeuLobatosModItems.ONEHUNDREDBILLIONDOLLARS.get(), 7), new ItemStack(SeuLobatosModItems.IPATINHAS.get()), 10, 200, 0.05f));
		}
		if (event.getType() == VillagerProfession.LIBRARIAN) {
			event.getTrades().get(1).add(new BasicItemListing(new ItemStack(Items.PAPER), new ItemStack(Items.EMERALD), new ItemStack(SeuLobatosModItems.ONEDOLLAR.get()), 10, 5, 0.05f));
		}
		if (event.getType() == SeuLobatosModVillagerProfessions.MDONALDSWORKER.get()) {
			event.getTrades().get(1).add(new BasicItemListing(new ItemStack(SeuLobatosModItems.ONEDOLLAR.get(), 7), new ItemStack(SeuLobatosModItems.BURGER.get()), 100, 50, 0.05f));
		}
		if (event.getType() == SeuLobatosModVillagerProfessions.MDONALDSWORKER.get()) {
			event.getTrades().get(3).add(new BasicItemListing(new ItemStack(SeuLobatosModItems.ONEDOLLAR.get(), 4), new ItemStack(SeuLobatosModItems.FRIES.get()), 100, 50, 0.05f));
		}
		if (event.getType() == SeuLobatosModVillagerProfessions.MDONALDSWORKER.get()) {
			event.getTrades().get(4).add(new BasicItemListing(new ItemStack(SeuLobatosModItems.ONEDOLLAR.get()), new ItemStack(SeuLobatosModItems.COKE.get()), 100, 50, 0.05f));
		}
		if (event.getType() == SeuLobatosModVillagerProfessions.MDONALDSWORKER.get()) {
			event.getTrades().get(5).add(new BasicItemListing(new ItemStack(SeuLobatosModItems.MILIONDOLLARS.get()), new ItemStack(SeuLobatosModItems.FLORDOLORENZOITEM.get()), 1, 1000, 0.05f));
		}
		if (event.getType() == SeuLobatosModVillagerProfessions.MDONALDSWORKER.get()) {
			event.getTrades().get(2).add(new BasicItemListing(new ItemStack(SeuLobatosModItems.ONEDOLLAR.get(), 2), new ItemStack(SeuLobatosModItems.NUGGET.get()), 100, 50, 0.05f));
		}
		if (event.getType() == SeuLobatosModVillagerProfessions.MDONALDSWORKER.get()) {
			event.getTrades().get(5).add(new BasicItemListing(new ItemStack(SeuLobatosModItems.ONEDOLLAR.get()), new ItemStack(SeuLobatosModItems.BASTAOEXTRALEITE.get()), 10, 5, 0.05f));
		}
		if (event.getType() == SeuLobatosModVillagerProfessions.MDONALDSWORKER.get()) {
			event.getTrades().get(5).add(new BasicItemListing(new ItemStack(SeuLobatosModItems.FLORDOLORENZOITEM.get()), new ItemStack(SeuLobatosModBlocks.PO.get()), new ItemStack(SeuLobatosModItems.PODIMESION.get()), 10, 5, 0.05f));
		}
		if (event.getType() == VillagerProfession.FARMER) {
			event.getTrades().get(1).add(new BasicItemListing(new ItemStack(SeuLobatosModItems.ONEHUNDREDOLLARS.get(), 5), new ItemStack(SeuLobatosModBlocks.PACOTE_DO_SKIBIDIZILLA.get()), 10, 5, 0.05f));
		}
		if (event.getType() == VillagerProfession.FARMER) {
			event.getTrades().get(5).add(new BasicItemListing(new ItemStack(SeuLobatosModItems.ONE_THOUSAND_DOLLARS.get(), 20), new ItemStack(Items.DIAMOND), new ItemStack(SeuLobatosModBlocks.PACOTE_DO_SKIBIDIZILLA_DELUXE.get()), 10, 5, 0.05f));
		}
		if (event.getType() == SeuLobatosModVillagerProfessions.DISCORDMOD.get()) {
			event.getTrades().get(1).add(new BasicItemListing(new ItemStack(SeuLobatosModItems.ONEDOLLAR.get(), 2), new ItemStack(SeuLobatosModBlocks.PC.get()), new ItemStack(SeuLobatosModBlocks.P_CTRACKING.get()), 10, 5, 0.05f));
			event.getTrades().get(3).add(new BasicItemListing(new ItemStack(SeuLobatosModItems.ONEDOLLAR.get(), 10), new ItemStack(SeuLobatosModBlocks.P_CTRACKING.get()), new ItemStack(SeuLobatosModBlocks.QUANTUM_P_CTRACKING.get()), 10, 5, 0.05f));
			event.getTrades().get(5).add(new BasicItemListing(new ItemStack(SeuLobatosModBlocks.QUANTUM_P_CTRACKING.get()), new ItemStack(Blocks.EMERALD_BLOCK), new ItemStack(SeuLobatosModItems.BAN_HAMMER.get()), 10, 5, 0.05f));
			event.getTrades().get(2).add(new BasicItemListing(new ItemStack(SeuLobatosModItems.ONEDOLLAR.get(), 6), new ItemStack(Items.BREAD), new ItemStack(SeuLobatosModItems.BURGER.get()), 10, 5, 0.05f));
			event.getTrades().get(4).add(new BasicItemListing(new ItemStack(SeuLobatosModItems.USB.get()), new ItemStack(SeuLobatosModItems.ONEHUNDREDOLLARS.get(), 3), new ItemStack(SeuLobatosModItems.VIRUSDOSKIBIDIZILLA.get()), 10, 5, 0.05f));
			event.getTrades().get(4)
					.add(new BasicItemListing(new ItemStack(SeuLobatosModItems.TRILIONDOLLARS.get(), 10), new ItemStack(SeuLobatosModItems.ONEHUNDREDBILLIONDOLLARS.get(), 9), new ItemStack(SeuLobatosModItems.KINDEROVO.get()), 1, 1000, 0.05f));
			event.getTrades().get(4).add(new BasicItemListing(new ItemStack(Items.COCOA_BEANS), new ItemStack(SeuLobatosModItems.ONEHUNDREDOLLARS.get()), new ItemStack(SeuLobatosModItems.FEASTABLES.get(), 4), 10, 5, 0.05f));
		}
		if (event.getType() == SeuLobatosModVillagerProfessions.RARESTPROFESSION.get()) {
			event.getTrades().get(1).add(new BasicItemListing(new ItemStack(SeuLobatosModItems.RUBY.get(), 2), new ItemStack(Blocks.DEEPSLATE_EMERALD_ORE), 50, 5, 0.05f));
			event.getTrades().get(2).add(new BasicItemListing(new ItemStack(SeuLobatosModItems.ONEHUNDREDOLLARS.get()), new ItemStack(SeuLobatosModBlocks.QUEIMADA_COM_FOGO_E_COM_LASER_LEAVES.get()), 50, 10, 0.05f));
			event.getTrades().get(3).add(new BasicItemListing(new ItemStack(Blocks.DEEPSLATE_EMERALD_ORE), new ItemStack(SeuLobatosModItems.RUBY.get()), new ItemStack(SeuLobatosModBlocks.GLITCHEDGRASS.get()), 50, 15, 0.05f));
			event.getTrades().get(4).add(new BasicItemListing(new ItemStack(Items.DIAMOND), new ItemStack(SeuLobatosModItems.OGDIAMOND.get()), 50, 20, 0.05f));
			event.getTrades().get(5).add(new BasicItemListing(new ItemStack(Items.MINECART), new ItemStack(Blocks.DEEPSLATE_EMERALD_ORE, 10), new ItemStack(SeuLobatosModItems.GULLIBULIUM.get()), 1, 100, 0.05f));
		}
	}
}