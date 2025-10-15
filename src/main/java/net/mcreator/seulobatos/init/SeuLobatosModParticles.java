/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.seulobatos.init;

import net.neoforged.neoforge.client.event.RegisterParticleProvidersEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.api.distmarker.Dist;

import net.mcreator.seulobatos.client.particle.UnlimitedFlexParticleParticle;
import net.mcreator.seulobatos.client.particle.UIparticleParticle;
import net.mcreator.seulobatos.client.particle.UIdodgeparticleParticle;
import net.mcreator.seulobatos.client.particle.SubspaceParticleParticle;
import net.mcreator.seulobatos.client.particle.SsjparticleParticle;
import net.mcreator.seulobatos.client.particle.RedCeParticle;
import net.mcreator.seulobatos.client.particle.PortaUgandaParticleParticle;
import net.mcreator.seulobatos.client.particle.ParticulaRadioativaParticle;
import net.mcreator.seulobatos.client.particle.KJparticleParticle;
import net.mcreator.seulobatos.client.particle.InferiorInsitnctParticleParticle;
import net.mcreator.seulobatos.client.particle.DarkParticleParticle;
import net.mcreator.seulobatos.client.particle.CoinParticle;
import net.mcreator.seulobatos.client.particle.CobblestoneparticleParticle;
import net.mcreator.seulobatos.client.particle.BloodparticleParticle;
import net.mcreator.seulobatos.client.particle.BlackflashParticle;
import net.mcreator.seulobatos.client.particle.BlackHoleParticleParticle;
import net.mcreator.seulobatos.client.particle.BanishredparticleParticle;
import net.mcreator.seulobatos.client.particle.BanishnormalparticleParticle;
import net.mcreator.seulobatos.client.particle.BanishcuriosparticleParticle;

@EventBusSubscriber(bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class SeuLobatosModParticles {
	@SubscribeEvent
	public static void registerParticles(RegisterParticleProvidersEvent event) {
		event.registerSpriteSet(SeuLobatosModParticleTypes.PARTICULA_RADIOATIVA.get(), ParticulaRadioativaParticle::provider);
		event.registerSpriteSet(SeuLobatosModParticleTypes.BLACKFLASH.get(), BlackflashParticle::provider);
		event.registerSpriteSet(SeuLobatosModParticleTypes.BLOODPARTICLE.get(), BloodparticleParticle::provider);
		event.registerSpriteSet(SeuLobatosModParticleTypes.COBBLESTONEPARTICLE.get(), CobblestoneparticleParticle::provider);
		event.registerSpriteSet(SeuLobatosModParticleTypes.SSJPARTICLE.get(), SsjparticleParticle::provider);
		event.registerSpriteSet(SeuLobatosModParticleTypes.U_IPARTICLE.get(), UIparticleParticle::provider);
		event.registerSpriteSet(SeuLobatosModParticleTypes.BANISHNORMALPARTICLE.get(), BanishnormalparticleParticle::provider);
		event.registerSpriteSet(SeuLobatosModParticleTypes.BANISHREDPARTICLE.get(), BanishredparticleParticle::provider);
		event.registerSpriteSet(SeuLobatosModParticleTypes.BANISHCURIOSPARTICLE.get(), BanishcuriosparticleParticle::provider);
		event.registerSpriteSet(SeuLobatosModParticleTypes.UNLIMITED_FLEX_PARTICLE.get(), UnlimitedFlexParticleParticle::provider);
		event.registerSpriteSet(SeuLobatosModParticleTypes.K_JPARTICLE.get(), KJparticleParticle::provider);
		event.registerSpriteSet(SeuLobatosModParticleTypes.U_IDODGEPARTICLE.get(), UIdodgeparticleParticle::provider);
		event.registerSpriteSet(SeuLobatosModParticleTypes.INFERIOR_INSITNCT_PARTICLE.get(), InferiorInsitnctParticleParticle::provider);
		event.registerSpriteSet(SeuLobatosModParticleTypes.RED_CE.get(), RedCeParticle::provider);
		event.registerSpriteSet(SeuLobatosModParticleTypes.SUBSPACE_PARTICLE.get(), SubspaceParticleParticle::provider);
		event.registerSpriteSet(SeuLobatosModParticleTypes.BLACK_HOLE_PARTICLE.get(), BlackHoleParticleParticle::provider);
		event.registerSpriteSet(SeuLobatosModParticleTypes.PORTA_UGANDA_PARTICLE.get(), PortaUgandaParticleParticle::provider);
		event.registerSpriteSet(SeuLobatosModParticleTypes.COIN.get(), CoinParticle::provider);
		event.registerSpriteSet(SeuLobatosModParticleTypes.DARK_PARTICLE.get(), DarkParticleParticle::provider);
	}
}