/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.seulobatos.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.items.wrapper.SidedInvWrapper;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;

import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.Block;
import net.minecraft.core.registries.BuiltInRegistries;

import net.mcreator.seulobatos.block.entity.WinrarblockBlockEntity;
import net.mcreator.seulobatos.block.entity.WastebarrelBlockEntity;
import net.mcreator.seulobatos.block.entity.TrashcanBlockEntity;
import net.mcreator.seulobatos.block.entity.ShopeetotemBlockEntity;
import net.mcreator.seulobatos.block.entity.NullblockBlockEntity;
import net.mcreator.seulobatos.block.entity.MesadofranjinhaBlockEntity;
import net.mcreator.seulobatos.block.entity.MapedinoBlockEntity;
import net.mcreator.seulobatos.block.entity.GeladeiraBlockEntity;
import net.mcreator.seulobatos.SeuLobatosMod;

@EventBusSubscriber(bus = EventBusSubscriber.Bus.MOD)
public class SeuLobatosModBlockEntities {
	public static final DeferredRegister<BlockEntityType<?>> REGISTRY = DeferredRegister.create(BuiltInRegistries.BLOCK_ENTITY_TYPE, SeuLobatosMod.MODID);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<WinrarblockBlockEntity>> WINRARBLOCK = register("winrarblock", SeuLobatosModBlocks.WINRARBLOCK, WinrarblockBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<NullblockBlockEntity>> NULLBLOCK = register("nullblock", SeuLobatosModBlocks.NULLBLOCK, NullblockBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<MesadofranjinhaBlockEntity>> MESADOFRANJINHA = register("mesadofranjinha", SeuLobatosModBlocks.MESADOFRANJINHA, MesadofranjinhaBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<GeladeiraBlockEntity>> GELADEIRA = register("geladeira", SeuLobatosModBlocks.GELADEIRA, GeladeiraBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<ShopeetotemBlockEntity>> SHOPEETOTEM = register("shopeetotem", SeuLobatosModBlocks.SHOPEETOTEM, ShopeetotemBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<MapedinoBlockEntity>> MAPEDINO = register("mapedino", SeuLobatosModBlocks.MAPEDINO, MapedinoBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<WastebarrelBlockEntity>> WASTEBARREL = register("wastebarrel", SeuLobatosModBlocks.WASTEBARREL, WastebarrelBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<TrashcanBlockEntity>> TRASHCAN = register("trashcan", SeuLobatosModBlocks.TRASHCAN, TrashcanBlockEntity::new);

	// Start of user code block custom block entities
	// End of user code block custom block entities
	private static <T extends BlockEntity> DeferredHolder<BlockEntityType<?>, BlockEntityType<T>> register(String registryname, DeferredHolder<Block, Block> block, BlockEntityType.BlockEntitySupplier<T> supplier) {
		return REGISTRY.register(registryname, () -> new BlockEntityType(supplier, block.get()));
	}

	@SubscribeEvent
	public static void registerCapabilities(RegisterCapabilitiesEvent event) {
		event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, WINRARBLOCK.get(), SidedInvWrapper::new);
		event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, NULLBLOCK.get(), SidedInvWrapper::new);
		event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, MESADOFRANJINHA.get(), SidedInvWrapper::new);
		event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, GELADEIRA.get(), SidedInvWrapper::new);
		event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, SHOPEETOTEM.get(), SidedInvWrapper::new);
		event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, MAPEDINO.get(), SidedInvWrapper::new);
		event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, WASTEBARREL.get(), SidedInvWrapper::new);
		event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, TRASHCAN.get(), SidedInvWrapper::new);
	}
}