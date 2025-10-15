/*
 *	MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.seulobatos.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.event.entity.living.MobEffectEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.core.registries.Registries;

import net.mcreator.seulobatos.procedures.UltraIrradiacaoEffectExpiresProcedure;
import net.mcreator.seulobatos.procedures.TreinadoporsenseiEffectExpiresProcedure;
import net.mcreator.seulobatos.procedures.SuperirradiacaoEffectExpiresProcedure;
import net.mcreator.seulobatos.procedures.DordepulmaoEffectExpiresProcedure;
import net.mcreator.seulobatos.procedures.DordeestomagoEffectExpiresProcedure;
import net.mcreator.seulobatos.procedures.DordecabecaEffectExpiresProcedure;
import net.mcreator.seulobatos.procedures.CuriosLightPossedEffectExpiresProcedure;
import net.mcreator.seulobatos.procedures.BanishredEffectExpiresProcedure;
import net.mcreator.seulobatos.potion.UnlimitedFlexOverlayShowMobEffect;
import net.mcreator.seulobatos.potion.UltraparryMobEffect;
import net.mcreator.seulobatos.potion.UltrairradiacaoMobEffect;
import net.mcreator.seulobatos.potion.UltraInstinctMobEffect;
import net.mcreator.seulobatos.potion.TreinadoporsenseiMobEffect;
import net.mcreator.seulobatos.potion.TertasinfectionMobEffect;
import net.mcreator.seulobatos.potion.SurdezMobEffect;
import net.mcreator.seulobatos.potion.SuperirradiacaoMobEffect;
import net.mcreator.seulobatos.potion.SkibidiSyndromeMobEffect;
import net.mcreator.seulobatos.potion.ShotgunparryMobEffect;
import net.mcreator.seulobatos.potion.ShotgunParryLobatalMobEffect;
import net.mcreator.seulobatos.potion.ShockMobEffect;
import net.mcreator.seulobatos.potion.SSJ2MobEffect;
import net.mcreator.seulobatos.potion.RageMobEffect;
import net.mcreator.seulobatos.potion.PedranorimeffectMobEffect;
import net.mcreator.seulobatos.potion.ParryMobEffect;
import net.mcreator.seulobatos.potion.MischeviousbanishpotionMobEffect;
import net.mcreator.seulobatos.potion.MentalIllnessMobEffect;
import net.mcreator.seulobatos.potion.MasteredUltraInstinctMobEffect;
import net.mcreator.seulobatos.potion.MalevolenciaMobEffect;
import net.mcreator.seulobatos.potion.LightningCounterMobEffect;
import net.mcreator.seulobatos.potion.Killstreak50100MobEffect;
import net.mcreator.seulobatos.potion.Killstreak3040MobEffect;
import net.mcreator.seulobatos.potion.InfinityMobEffect;
import net.mcreator.seulobatos.potion.InferiorInstinctMobEffect;
import net.mcreator.seulobatos.potion.ImmortalityMobEffect;
import net.mcreator.seulobatos.potion.IRRADIACAOMobEffect;
import net.mcreator.seulobatos.potion.GuidinglightpossesedMobEffect;
import net.mcreator.seulobatos.potion.GrelhaMobEffect;
import net.mcreator.seulobatos.potion.GojoTechMobEffect;
import net.mcreator.seulobatos.potion.FlexWorksParticleMobEffect;
import net.mcreator.seulobatos.potion.EsquistossomodoencaMobEffect;
import net.mcreator.seulobatos.potion.EfeitosantuarioMobEffect;
import net.mcreator.seulobatos.potion.DordepulmaoMobEffect;
import net.mcreator.seulobatos.potion.DordeestomagoMobEffect;
import net.mcreator.seulobatos.potion.DordecabecaMobEffect;
import net.mcreator.seulobatos.potion.DiabetesMobEffect;
import net.mcreator.seulobatos.potion.DFEPMobEffect;
import net.mcreator.seulobatos.potion.CuriosLightPossedMobEffect;
import net.mcreator.seulobatos.potion.CounterdosenseieffectMobEffect;
import net.mcreator.seulobatos.potion.ClearMobEffect;
import net.mcreator.seulobatos.potion.BlockEffectMobEffect;
import net.mcreator.seulobatos.potion.BleedingMobEffect;
import net.mcreator.seulobatos.potion.BlackflashparticlesMobEffect;
import net.mcreator.seulobatos.potion.BlackflashlikelinessMobEffect;
import net.mcreator.seulobatos.potion.BenevolenteMobEffect;
import net.mcreator.seulobatos.potion.BanishredMobEffect;
import net.mcreator.seulobatos.potion.BanishnormalMobEffect;
import net.mcreator.seulobatos.potion.BanishCuriospotionMobEffect;
import net.mcreator.seulobatos.potion.AntiirradiacaoMobEffect;
import net.mcreator.seulobatos.potion.AntidomainMobEffect;
import net.mcreator.seulobatos.potion.AlienXVideospOtionMobEffect;
import net.mcreator.seulobatos.potion.AbsorbedLightningMobEffect;
import net.mcreator.seulobatos.SeuLobatosMod;

@EventBusSubscriber
public class SeuLobatosModMobEffects {
	public static final DeferredRegister<MobEffect> REGISTRY = DeferredRegister.create(Registries.MOB_EFFECT, SeuLobatosMod.MODID);
	public static final DeferredHolder<MobEffect, MobEffect> SKIBIDI_SYNDROME = REGISTRY.register("skibidi_syndrome", () -> new SkibidiSyndromeMobEffect());
	public static final DeferredHolder<MobEffect, MobEffect> IRRADIACAO = REGISTRY.register("irradiacao", () -> new IRRADIACAOMobEffect());
	public static final DeferredHolder<MobEffect, MobEffect> CLEAR = REGISTRY.register("clear", () -> new ClearMobEffect());
	public static final DeferredHolder<MobEffect, MobEffect> MALEVOLENCIA = REGISTRY.register("malevolencia", () -> new MalevolenciaMobEffect());
	public static final DeferredHolder<MobEffect, MobEffect> BENEVOLENTE = REGISTRY.register("benevolente", () -> new BenevolenteMobEffect());
	public static final DeferredHolder<MobEffect, MobEffect> BLEEDING = REGISTRY.register("bleeding", () -> new BleedingMobEffect());
	public static final DeferredHolder<MobEffect, MobEffect> SUPERIRRADIACAO = REGISTRY.register("superirradiacao", () -> new SuperirradiacaoMobEffect());
	public static final DeferredHolder<MobEffect, MobEffect> GRELHA = REGISTRY.register("grelha", () -> new GrelhaMobEffect());
	public static final DeferredHolder<MobEffect, MobEffect> ANTIIRRADIACAO = REGISTRY.register("antiirradiacao", () -> new AntiirradiacaoMobEffect());
	public static final DeferredHolder<MobEffect, MobEffect> DORDEESTOMAGO = REGISTRY.register("dordeestomago", () -> new DordeestomagoMobEffect());
	public static final DeferredHolder<MobEffect, MobEffect> BLACKFLASHLIKELINESS = REGISTRY.register("blackflashlikeliness", () -> new BlackflashlikelinessMobEffect());
	public static final DeferredHolder<MobEffect, MobEffect> EFEITOSANTUARIO = REGISTRY.register("efeitosantuario", () -> new EfeitosantuarioMobEffect());
	public static final DeferredHolder<MobEffect, MobEffect> ANTIDOMAIN = REGISTRY.register("antidomain", () -> new AntidomainMobEffect());
	public static final DeferredHolder<MobEffect, MobEffect> DIABETES = REGISTRY.register("diabetes", () -> new DiabetesMobEffect());
	public static final DeferredHolder<MobEffect, MobEffect> SURDEZ = REGISTRY.register("surdez", () -> new SurdezMobEffect());
	public static final DeferredHolder<MobEffect, MobEffect> PEDRANORIMEFFECT = REGISTRY.register("pedranorimeffect", () -> new PedranorimeffectMobEffect());
	public static final DeferredHolder<MobEffect, MobEffect> TREINADOPORSENSEI = REGISTRY.register("treinadoporsensei", () -> new TreinadoporsenseiMobEffect());
	public static final DeferredHolder<MobEffect, MobEffect> COUNTERDOSENSEIEFFECT = REGISTRY.register("counterdosenseieffect", () -> new CounterdosenseieffectMobEffect());
	public static final DeferredHolder<MobEffect, MobEffect> KILLSTREAK_3040 = REGISTRY.register("killstreak_3040", () -> new Killstreak3040MobEffect());
	public static final DeferredHolder<MobEffect, MobEffect> KILLSTREAK_50100 = REGISTRY.register("killstreak_50100", () -> new Killstreak50100MobEffect());
	public static final DeferredHolder<MobEffect, MobEffect> RAGE = REGISTRY.register("rage", () -> new RageMobEffect());
	public static final DeferredHolder<MobEffect, MobEffect> SHOCK = REGISTRY.register("shock", () -> new ShockMobEffect());
	public static final DeferredHolder<MobEffect, MobEffect> ESQUISTOSSOMODOENCA = REGISTRY.register("esquistossomodoenca", () -> new EsquistossomodoencaMobEffect());
	public static final DeferredHolder<MobEffect, MobEffect> IMMORTALITY = REGISTRY.register("immortality", () -> new ImmortalityMobEffect());
	public static final DeferredHolder<MobEffect, MobEffect> BANISHNORMAL = REGISTRY.register("banishnormal", () -> new BanishnormalMobEffect());
	public static final DeferredHolder<MobEffect, MobEffect> BANISHRED = REGISTRY.register("banishred", () -> new BanishredMobEffect());
	public static final DeferredHolder<MobEffect, MobEffect> BANISH_CURIOSPOTION = REGISTRY.register("banish_curiospotion", () -> new BanishCuriospotionMobEffect());
	public static final DeferredHolder<MobEffect, MobEffect> MISCHEVIOUSBANISHPOTION = REGISTRY.register("mischeviousbanishpotion", () -> new MischeviousbanishpotionMobEffect());
	public static final DeferredHolder<MobEffect, MobEffect> BLACKFLASHPARTICLES = REGISTRY.register("blackflashparticles", () -> new BlackflashparticlesMobEffect());
	public static final DeferredHolder<MobEffect, MobEffect> GUIDINGLIGHTPOSSESED = REGISTRY.register("guidinglightpossesed", () -> new GuidinglightpossesedMobEffect());
	public static final DeferredHolder<MobEffect, MobEffect> CURIOS_LIGHT_POSSED = REGISTRY.register("curios_light_possed", () -> new CuriosLightPossedMobEffect());
	public static final DeferredHolder<MobEffect, MobEffect> SSJ_2 = REGISTRY.register("ssj_2", () -> new SSJ2MobEffect());
	public static final DeferredHolder<MobEffect, MobEffect> FLEX_WORKS_PARTICLE = REGISTRY.register("flex_works_particle", () -> new FlexWorksParticleMobEffect());
	public static final DeferredHolder<MobEffect, MobEffect> UNLIMITED_FLEX_OVERLAY_SHOW = REGISTRY.register("unlimited_flex_overlay_show", () -> new UnlimitedFlexOverlayShowMobEffect());
	public static final DeferredHolder<MobEffect, MobEffect> ABSORBED_LIGHTNING = REGISTRY.register("absorbed_lightning", () -> new AbsorbedLightningMobEffect());
	public static final DeferredHolder<MobEffect, MobEffect> LIGHTNING_COUNTER = REGISTRY.register("lightning_counter", () -> new LightningCounterMobEffect());
	public static final DeferredHolder<MobEffect, MobEffect> ULTRA_INSTINCT = REGISTRY.register("ultra_instinct", () -> new UltraInstinctMobEffect());
	public static final DeferredHolder<MobEffect, MobEffect> MASTERED_ULTRA_INSTINCT = REGISTRY.register("mastered_ultra_instinct", () -> new MasteredUltraInstinctMobEffect());
	public static final DeferredHolder<MobEffect, MobEffect> INFERIOR_INSTINCT = REGISTRY.register("inferior_instinct", () -> new InferiorInstinctMobEffect());
	public static final DeferredHolder<MobEffect, MobEffect> INFINITY = REGISTRY.register("infinity", () -> new InfinityMobEffect());
	public static final DeferredHolder<MobEffect, MobEffect> GOJO_TECH = REGISTRY.register("gojo_tech", () -> new GojoTechMobEffect());
	public static final DeferredHolder<MobEffect, MobEffect> TERTASINFECTION = REGISTRY.register("tertasinfection", () -> new TertasinfectionMobEffect());
	public static final DeferredHolder<MobEffect, MobEffect> PARRY = REGISTRY.register("parry", () -> new ParryMobEffect());
	public static final DeferredHolder<MobEffect, MobEffect> DORDECABECA = REGISTRY.register("dordecabeca", () -> new DordecabecaMobEffect());
	public static final DeferredHolder<MobEffect, MobEffect> BLOCK_EFFECT = REGISTRY.register("block_effect", () -> new BlockEffectMobEffect());
	public static final DeferredHolder<MobEffect, MobEffect> ALIEN_X_VIDEOSP_OTION = REGISTRY.register("alien_x_videosp_otion", () -> new AlienXVideospOtionMobEffect());
	public static final DeferredHolder<MobEffect, MobEffect> ULTRAPARRY = REGISTRY.register("ultraparry", () -> new UltraparryMobEffect());
	public static final DeferredHolder<MobEffect, MobEffect> SHOTGUNPARRY = REGISTRY.register("shotgunparry", () -> new ShotgunparryMobEffect());
	public static final DeferredHolder<MobEffect, MobEffect> SHOTGUN_PARRY_LOBATAL = REGISTRY.register("shotgun_parry_lobatal", () -> new ShotgunParryLobatalMobEffect());
	public static final DeferredHolder<MobEffect, MobEffect> MENTAL_ILLNESS = REGISTRY.register("mental_illness", () -> new MentalIllnessMobEffect());
	public static final DeferredHolder<MobEffect, MobEffect> DFEP = REGISTRY.register("dfep", () -> new DFEPMobEffect());
	public static final DeferredHolder<MobEffect, MobEffect> ULTRAIRRADIACAO = REGISTRY.register("ultrairradiacao", () -> new UltrairradiacaoMobEffect());
	public static final DeferredHolder<MobEffect, MobEffect> DORDEPULMAO = REGISTRY.register("dordepulmao", () -> new DordepulmaoMobEffect());

	@SubscribeEvent
	public static void onEffectRemoved(MobEffectEvent.Remove event) {
		MobEffectInstance effectInstance = event.getEffectInstance();
		if (effectInstance != null) {
			expireEffects(event.getEntity(), effectInstance);
		}
	}

	@SubscribeEvent
	public static void onEffectExpired(MobEffectEvent.Expired event) {
		MobEffectInstance effectInstance = event.getEffectInstance();
		if (effectInstance != null) {
			expireEffects(event.getEntity(), effectInstance);
		}
	}

	private static void expireEffects(Entity entity, MobEffectInstance effectInstance) {
		if (effectInstance.getEffect().is(SUPERIRRADIACAO)) {
			SuperirradiacaoEffectExpiresProcedure.execute(entity.level(), entity.getX(), entity.getY(), entity.getZ(), entity);
		} else if (effectInstance.getEffect().is(DORDEESTOMAGO)) {
			DordeestomagoEffectExpiresProcedure.execute(entity);
		} else if (effectInstance.getEffect().is(TREINADOPORSENSEI)) {
			TreinadoporsenseiEffectExpiresProcedure.execute(entity);
		} else if (effectInstance.getEffect().is(BANISHRED)) {
			BanishredEffectExpiresProcedure.execute(entity.level(), entity);
		} else if (effectInstance.getEffect().is(BLACKFLASHPARTICLES)) {
			BanishredEffectExpiresProcedure.execute(entity.level(), entity);
		} else if (effectInstance.getEffect().is(CURIOS_LIGHT_POSSED)) {
			CuriosLightPossedEffectExpiresProcedure.execute(entity);
		} else if (effectInstance.getEffect().is(DORDECABECA)) {
			DordecabecaEffectExpiresProcedure.execute(entity);
		} else if (effectInstance.getEffect().is(ULTRAIRRADIACAO)) {
			UltraIrradiacaoEffectExpiresProcedure.execute(entity.level(), entity.getX(), entity.getY(), entity.getZ(), entity);
		} else if (effectInstance.getEffect().is(DORDEPULMAO)) {
			DordepulmaoEffectExpiresProcedure.execute(entity);
		}
	}
}