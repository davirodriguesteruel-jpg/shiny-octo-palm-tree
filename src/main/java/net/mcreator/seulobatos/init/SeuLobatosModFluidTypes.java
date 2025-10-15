/*
 * MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.seulobatos.init;

import net.neoforged.neoforge.registries.NeoForgeRegistries;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.fluids.FluidType;

import net.mcreator.seulobatos.fluid.types.SeekfluidFluidType;
import net.mcreator.seulobatos.fluid.types.LiquidoUltraToxicoFluidType;
import net.mcreator.seulobatos.fluid.types.LiquidoSupertoxicoFluidType;
import net.mcreator.seulobatos.fluid.types.LiquidoRadiotivoEIrradiadoFluidType;
import net.mcreator.seulobatos.SeuLobatosMod;

public class SeuLobatosModFluidTypes {
	public static final DeferredRegister<FluidType> REGISTRY = DeferredRegister.create(NeoForgeRegistries.FLUID_TYPES, SeuLobatosMod.MODID);
	public static final DeferredHolder<FluidType, FluidType> LIQUIDO_RADIOTIVO_E_IRRADIADO_TYPE = REGISTRY.register("liquido_radiotivo_e_irradiado", () -> new LiquidoRadiotivoEIrradiadoFluidType());
	public static final DeferredHolder<FluidType, FluidType> LIQUIDO_SUPERTOXICO_TYPE = REGISTRY.register("liquido_supertoxico", () -> new LiquidoSupertoxicoFluidType());
	public static final DeferredHolder<FluidType, FluidType> SEEKFLUID_TYPE = REGISTRY.register("seekfluid", () -> new SeekfluidFluidType());
	public static final DeferredHolder<FluidType, FluidType> LIQUIDO_ULTRA_TOXICO_TYPE = REGISTRY.register("liquido_ultra_toxico", () -> new LiquidoUltraToxicoFluidType());
}