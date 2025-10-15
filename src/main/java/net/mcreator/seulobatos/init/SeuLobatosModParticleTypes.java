/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.seulobatos.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;

import net.minecraft.core.registries.Registries;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.particles.ParticleType;

import net.mcreator.seulobatos.SeuLobatosMod;

public class SeuLobatosModParticleTypes {
	public static final DeferredRegister<ParticleType<?>> REGISTRY = DeferredRegister.create(Registries.PARTICLE_TYPE, SeuLobatosMod.MODID);
	public static final DeferredHolder<ParticleType<?>, SimpleParticleType> PARTICULA_RADIOATIVA = REGISTRY.register("particula_radioativa", () -> new SimpleParticleType(false));
	public static final DeferredHolder<ParticleType<?>, SimpleParticleType> BLACKFLASH = REGISTRY.register("blackflash", () -> new SimpleParticleType(true));
	public static final DeferredHolder<ParticleType<?>, SimpleParticleType> BLOODPARTICLE = REGISTRY.register("bloodparticle", () -> new SimpleParticleType(false));
	public static final DeferredHolder<ParticleType<?>, SimpleParticleType> COBBLESTONEPARTICLE = REGISTRY.register("cobblestoneparticle", () -> new SimpleParticleType(false));
	public static final DeferredHolder<ParticleType<?>, SimpleParticleType> SSJPARTICLE = REGISTRY.register("ssjparticle", () -> new SimpleParticleType(false));
	public static final DeferredHolder<ParticleType<?>, SimpleParticleType> U_IPARTICLE = REGISTRY.register("u_iparticle", () -> new SimpleParticleType(false));
	public static final DeferredHolder<ParticleType<?>, SimpleParticleType> BANISHNORMALPARTICLE = REGISTRY.register("banishnormalparticle", () -> new SimpleParticleType(false));
	public static final DeferredHolder<ParticleType<?>, SimpleParticleType> BANISHREDPARTICLE = REGISTRY.register("banishredparticle", () -> new SimpleParticleType(false));
	public static final DeferredHolder<ParticleType<?>, SimpleParticleType> BANISHCURIOSPARTICLE = REGISTRY.register("banishcuriosparticle", () -> new SimpleParticleType(false));
	public static final DeferredHolder<ParticleType<?>, SimpleParticleType> UNLIMITED_FLEX_PARTICLE = REGISTRY.register("unlimited_flex_particle", () -> new SimpleParticleType(false));
	public static final DeferredHolder<ParticleType<?>, SimpleParticleType> K_JPARTICLE = REGISTRY.register("k_jparticle", () -> new SimpleParticleType(false));
	public static final DeferredHolder<ParticleType<?>, SimpleParticleType> U_IDODGEPARTICLE = REGISTRY.register("u_idodgeparticle", () -> new SimpleParticleType(false));
	public static final DeferredHolder<ParticleType<?>, SimpleParticleType> INFERIOR_INSITNCT_PARTICLE = REGISTRY.register("inferior_insitnct_particle", () -> new SimpleParticleType(false));
	public static final DeferredHolder<ParticleType<?>, SimpleParticleType> RED_CE = REGISTRY.register("red_ce", () -> new SimpleParticleType(false));
	public static final DeferredHolder<ParticleType<?>, SimpleParticleType> SUBSPACE_PARTICLE = REGISTRY.register("subspace_particle", () -> new SimpleParticleType(true));
	public static final DeferredHolder<ParticleType<?>, SimpleParticleType> BLACK_HOLE_PARTICLE = REGISTRY.register("black_hole_particle", () -> new SimpleParticleType(false));
	public static final DeferredHolder<ParticleType<?>, SimpleParticleType> PORTA_UGANDA_PARTICLE = REGISTRY.register("porta_uganda_particle", () -> new SimpleParticleType(false));
	public static final DeferredHolder<ParticleType<?>, SimpleParticleType> COIN = REGISTRY.register("coin", () -> new SimpleParticleType(true));
	public static final DeferredHolder<ParticleType<?>, SimpleParticleType> DARK_PARTICLE = REGISTRY.register("dark_particle", () -> new SimpleParticleType(false));
}