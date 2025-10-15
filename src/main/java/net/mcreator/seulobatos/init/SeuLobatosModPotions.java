/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.seulobatos.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;

import net.minecraft.world.item.alchemy.Potion;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.core.registries.Registries;

import net.mcreator.seulobatos.SeuLobatosMod;

public class SeuLobatosModPotions {
	public static final DeferredRegister<Potion> REGISTRY = DeferredRegister.create(Registries.POTION, SeuLobatosMod.MODID);
	public static final DeferredHolder<Potion, Potion> TOXICO_E_IRRADIADO = REGISTRY.register("toxico_e_irradiado", () -> new Potion("toxico_e_irradiado", new MobEffectInstance(SeuLobatosModMobEffects.IRRADIACAO, 3600, 100, false, true)));
	public static final DeferredHolder<Potion, Potion> CLEARR = REGISTRY.register("clearr", () -> new Potion("clearr", new MobEffectInstance(SeuLobatosModMobEffects.CLEAR, 40, 0, false, true)));
	public static final DeferredHolder<Potion, Potion> SUPER_IRRADIACAOO = REGISTRY.register("super_irradiacaoo", () -> new Potion("super_irradiacaoo", new MobEffectInstance(SeuLobatosModMobEffects.SUPERIRRADIACAO, 1000, 100, false, true)));
}