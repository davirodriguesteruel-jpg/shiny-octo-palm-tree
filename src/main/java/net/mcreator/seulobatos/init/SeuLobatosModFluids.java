/*
 * MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.seulobatos.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.api.distmarker.Dist;

import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.FlowingFluid;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.ItemBlockRenderTypes;

import net.mcreator.seulobatos.fluid.SeekfluidFluid;
import net.mcreator.seulobatos.fluid.LiquidoUltraToxicoFluid;
import net.mcreator.seulobatos.fluid.LiquidoSupertoxicoFluid;
import net.mcreator.seulobatos.fluid.LiquidoRadiotivoEIrradiadoFluid;
import net.mcreator.seulobatos.SeuLobatosMod;

public class SeuLobatosModFluids {
	public static final DeferredRegister<Fluid> REGISTRY = DeferredRegister.create(BuiltInRegistries.FLUID, SeuLobatosMod.MODID);
	public static final DeferredHolder<Fluid, FlowingFluid> LIQUIDO_RADIOTIVO_E_IRRADIADO = REGISTRY.register("liquido_radiotivo_e_irradiado", () -> new LiquidoRadiotivoEIrradiadoFluid.Source());
	public static final DeferredHolder<Fluid, FlowingFluid> FLOWING_LIQUIDO_RADIOTIVO_E_IRRADIADO = REGISTRY.register("flowing_liquido_radiotivo_e_irradiado", () -> new LiquidoRadiotivoEIrradiadoFluid.Flowing());
	public static final DeferredHolder<Fluid, FlowingFluid> LIQUIDO_SUPERTOXICO = REGISTRY.register("liquido_supertoxico", () -> new LiquidoSupertoxicoFluid.Source());
	public static final DeferredHolder<Fluid, FlowingFluid> FLOWING_LIQUIDO_SUPERTOXICO = REGISTRY.register("flowing_liquido_supertoxico", () -> new LiquidoSupertoxicoFluid.Flowing());
	public static final DeferredHolder<Fluid, FlowingFluid> SEEKFLUID = REGISTRY.register("seekfluid", () -> new SeekfluidFluid.Source());
	public static final DeferredHolder<Fluid, FlowingFluid> FLOWING_SEEKFLUID = REGISTRY.register("flowing_seekfluid", () -> new SeekfluidFluid.Flowing());
	public static final DeferredHolder<Fluid, FlowingFluid> LIQUIDO_ULTRA_TOXICO = REGISTRY.register("liquido_ultra_toxico", () -> new LiquidoUltraToxicoFluid.Source());
	public static final DeferredHolder<Fluid, FlowingFluid> FLOWING_LIQUIDO_ULTRA_TOXICO = REGISTRY.register("flowing_liquido_ultra_toxico", () -> new LiquidoUltraToxicoFluid.Flowing());

	@EventBusSubscriber(bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
	public static class FluidsClientSideHandler {
		@SubscribeEvent
		public static void clientSetup(FMLClientSetupEvent event) {
			ItemBlockRenderTypes.setRenderLayer(LIQUIDO_RADIOTIVO_E_IRRADIADO.get(), RenderType.translucent());
			ItemBlockRenderTypes.setRenderLayer(FLOWING_LIQUIDO_RADIOTIVO_E_IRRADIADO.get(), RenderType.translucent());
			ItemBlockRenderTypes.setRenderLayer(LIQUIDO_SUPERTOXICO.get(), RenderType.translucent());
			ItemBlockRenderTypes.setRenderLayer(FLOWING_LIQUIDO_SUPERTOXICO.get(), RenderType.translucent());
			ItemBlockRenderTypes.setRenderLayer(SEEKFLUID.get(), RenderType.translucent());
			ItemBlockRenderTypes.setRenderLayer(FLOWING_SEEKFLUID.get(), RenderType.translucent());
			ItemBlockRenderTypes.setRenderLayer(LIQUIDO_ULTRA_TOXICO.get(), RenderType.translucent());
			ItemBlockRenderTypes.setRenderLayer(FLOWING_LIQUIDO_ULTRA_TOXICO.get(), RenderType.translucent());
		}
	}
}