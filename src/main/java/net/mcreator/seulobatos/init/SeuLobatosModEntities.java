/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.seulobatos.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.event.entity.RegisterSpawnPlacementsEvent;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.bus.api.EventPriority;

import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Entity;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.resources.ResourceKey;
import net.minecraft.core.registries.Registries;

import net.mcreator.seulobatos.entity.ZeusEntity;
import net.mcreator.seulobatos.entity.YujiitadoriEntity;
import net.mcreator.seulobatos.entity.WprojEntity;
import net.mcreator.seulobatos.entity.WorstSquidwardEntity;
import net.mcreator.seulobatos.entity.WitheeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeerEntity;
import net.mcreator.seulobatos.entity.WhiteendermanEntity;
import net.mcreator.seulobatos.entity.WaterprojEntity;
import net.mcreator.seulobatos.entity.WallyWestEntity;
import net.mcreator.seulobatos.entity.VsauceEntity;
import net.mcreator.seulobatos.entity.VillageroprojEntity;
import net.mcreator.seulobatos.entity.VacatiradoraEntity;
import net.mcreator.seulobatos.entity.V1Entity;
import net.mcreator.seulobatos.entity.UraniumarrowprojEntity;
import net.mcreator.seulobatos.entity.UndertalegunbulletprojEntity;
import net.mcreator.seulobatos.entity.UltraAlienXVideosEntity;
import net.mcreator.seulobatos.entity.TurrettamedEntity;
import net.mcreator.seulobatos.entity.TurretEntity;
import net.mcreator.seulobatos.entity.TungTungSahurEntity;
import net.mcreator.seulobatos.entity.TrueLobatalShotgunProjectileEntity;
import net.mcreator.seulobatos.entity.TristezaEntity;
import net.mcreator.seulobatos.entity.TratorEntity;
import net.mcreator.seulobatos.entity.ToxicBGPlayerEntity;
import net.mcreator.seulobatos.entity.ToupeiraEntity;
import net.mcreator.seulobatos.entity.TojiFushiguroEntity;
import net.mcreator.seulobatos.entity.TntprojEntity;
import net.mcreator.seulobatos.entity.TioPatinhasPobreEntity;
import net.mcreator.seulobatos.entity.TioPatinhasEntity;
import net.mcreator.seulobatos.entity.TioPatinhasCapitalismoTotalizadoEntity;
import net.mcreator.seulobatos.entity.TioPatinhasAwakenedEntity;
import net.mcreator.seulobatos.entity.TimeguardianEntity;
import net.mcreator.seulobatos.entity.TigrinhoEntity;
import net.mcreator.seulobatos.entity.TigreEntity;
import net.mcreator.seulobatos.entity.TaserprojEntity;
import net.mcreator.seulobatos.entity.TankEntity;
import net.mcreator.seulobatos.entity.TamedGargantuanJuvenileEntity;
import net.mcreator.seulobatos.entity.TamedCreeperSaddledEntity;
import net.mcreator.seulobatos.entity.TamedCreeperEntity;
import net.mcreator.seulobatos.entity.TamedBabyGargantuanLeviathanEntity;
import net.mcreator.seulobatos.entity.TPprojEntity;
import net.mcreator.seulobatos.entity.SwappearprojEntity;
import net.mcreator.seulobatos.entity.SuperliquidoslimeEntity;
import net.mcreator.seulobatos.entity.SuperliquidoprojEntity;
import net.mcreator.seulobatos.entity.SuperliquidodragonEntity;
import net.mcreator.seulobatos.entity.SukunaEntity;
import net.mcreator.seulobatos.entity.SubspaceProjectileLobatalEntity;
import net.mcreator.seulobatos.entity.StrongestmimosaEntity;
import net.mcreator.seulobatos.entity.SquidwardEntity;
import net.mcreator.seulobatos.entity.SomEntity;
import net.mcreator.seulobatos.entity.SoildisplacerEntity;
import net.mcreator.seulobatos.entity.SniperBulletEntity;
import net.mcreator.seulobatos.entity.SkibiratozillaEvoluidoEntity;
import net.mcreator.seulobatos.entity.SkibiratozillaEntity;
import net.mcreator.seulobatos.entity.SkibiratossaurosOGEntityEntity;
import net.mcreator.seulobatos.entity.SkibiratossauroEntity;
import net.mcreator.seulobatos.entity.SkibiratossarosSupremoEntity;
import net.mcreator.seulobatos.entity.SkibifiZillaSuperCarregadoEntity;
import net.mcreator.seulobatos.entity.SkibidusbravoEntity;
import net.mcreator.seulobatos.entity.SkibidusUltimatusEntity;
import net.mcreator.seulobatos.entity.SkibidusPatinhasEntity;
import net.mcreator.seulobatos.entity.SkibidusEntity;
import net.mcreator.seulobatos.entity.SkibidizillaEvoluidoEntity;
import net.mcreator.seulobatos.entity.SkibidisoldierPatinhasEntity;
import net.mcreator.seulobatos.entity.SkibidisoldierEntity;
import net.mcreator.seulobatos.entity.SkibidicyclopEntity;
import net.mcreator.seulobatos.entity.SkibidiZillaThermoEntity;
import net.mcreator.seulobatos.entity.SkibidiZillaEntity;
import net.mcreator.seulobatos.entity.SkibidiSoldierSniperEntity;
import net.mcreator.seulobatos.entity.SkibidiSoldierShotgunEntity;
import net.mcreator.seulobatos.entity.SkibidiProjectileEntity;
import net.mcreator.seulobatos.entity.SkibidiMetralhadorEntity;
import net.mcreator.seulobatos.entity.SkibidiFlashEntity;
import net.mcreator.seulobatos.entity.SkibidiCatEntity;
import net.mcreator.seulobatos.entity.SirenheadEntity;
import net.mcreator.seulobatos.entity.ShrekEntity;
import net.mcreator.seulobatos.entity.ShotgunbulletprojEntity;
import net.mcreator.seulobatos.entity.ShopeeprojEntity;
import net.mcreator.seulobatos.entity.ShopeebossEntity;
import net.mcreator.seulobatos.entity.SharpbulletprojEntity;
import net.mcreator.seulobatos.entity.SeusebastiaoEntity;
import net.mcreator.seulobatos.entity.SeulobatosawakenEntity;
import net.mcreator.seulobatos.entity.SeuLobatosTrueFormEntity;
import net.mcreator.seulobatos.entity.SeuLobatosSubspaceFormEntity;
import net.mcreator.seulobatos.entity.SeuLobatosMecanizadorEntity;
import net.mcreator.seulobatos.entity.SeuLobatosGodFormEntity;
import net.mcreator.seulobatos.entity.SeuLobatosFinalFormEntity;
import net.mcreator.seulobatos.entity.SeuLobatosEntity;
import net.mcreator.seulobatos.entity.SeuLobatosComShotgunEntity;
import net.mcreator.seulobatos.entity.SeuLobatosComArmaduraEntity;
import net.mcreator.seulobatos.entity.SenseiEntity;
import net.mcreator.seulobatos.entity.SeekEntity;
import net.mcreator.seulobatos.entity.SearchlightsEntity;
import net.mcreator.seulobatos.entity.SearchlightsBabyEntity;
import net.mcreator.seulobatos.entity.SealingPrisonEntityEntity;
import net.mcreator.seulobatos.entity.ScreechEntity;
import net.mcreator.seulobatos.entity.ScarylarryEntity;
import net.mcreator.seulobatos.entity.Sansphase2Entity;
import net.mcreator.seulobatos.entity.SansEntity;
import net.mcreator.seulobatos.entity.RushEntity;
import net.mcreator.seulobatos.entity.RafaelEntity;
import net.mcreator.seulobatos.entity.ProjetillobatalEntity;
import net.mcreator.seulobatos.entity.ProblemsEntity;
import net.mcreator.seulobatos.entity.PotatoprojEntity;
import net.mcreator.seulobatos.entity.PosteveEntity;
import net.mcreator.seulobatos.entity.PortaUgandaPortalGunProjEntity;
import net.mcreator.seulobatos.entity.PortaUgandaEntityEntity;
import net.mcreator.seulobatos.entity.PorcusEntity;
import net.mcreator.seulobatos.entity.PobossEntity;
import net.mcreator.seulobatos.entity.PillagergunnerEntity;
import net.mcreator.seulobatos.entity.PiercerRevolverProjEntity;
import net.mcreator.seulobatos.entity.PewdiepieEntity;
import net.mcreator.seulobatos.entity.PedroexeEntity;
import net.mcreator.seulobatos.entity.PedroEntity;
import net.mcreator.seulobatos.entity.PatinhasmecanizadoEntity;
import net.mcreator.seulobatos.entity.PatinhasEntity;
import net.mcreator.seulobatos.entity.PapoilaEntity;
import net.mcreator.seulobatos.entity.OlharSugadorEntity;
import net.mcreator.seulobatos.entity.ObamaEntity;
import net.mcreator.seulobatos.entity.OGcreeperEntity;
import net.mcreator.seulobatos.entity.NuggyGunProjEntity;
import net.mcreator.seulobatos.entity.NuclearmushroomEntity;
import net.mcreator.seulobatos.entity.NigersaurusEntity;
import net.mcreator.seulobatos.entity.NigerdragonEntity;
import net.mcreator.seulobatos.entity.NPCwithSniperEntity;
import net.mcreator.seulobatos.entity.NPCwithShotgunEntity;
import net.mcreator.seulobatos.entity.NPCwithAREntity;
import net.mcreator.seulobatos.entity.MultiMimosaEntity;
import net.mcreator.seulobatos.entity.MoradordaestoniaEntity;
import net.mcreator.seulobatos.entity.MonstrodashopeevariationEntity;
import net.mcreator.seulobatos.entity.MonstrodashopeeEntity;
import net.mcreator.seulobatos.entity.MissileEntity;
import net.mcreator.seulobatos.entity.MilkprojEntity;
import net.mcreator.seulobatos.entity.MetalpipeprojEntity;
import net.mcreator.seulobatos.entity.MendigoEntity;
import net.mcreator.seulobatos.entity.MegaghastEntity;
import net.mcreator.seulobatos.entity.MegafoneEntity;
import net.mcreator.seulobatos.entity.MegafireballEntity;
import net.mcreator.seulobatos.entity.MechavillagerprojEntity;
import net.mcreator.seulobatos.entity.Mechavillagermk1Entity;
import net.mcreator.seulobatos.entity.MechatiopatinhasawakenedEntity;
import net.mcreator.seulobatos.entity.MechaTioPatinhasEntity;
import net.mcreator.seulobatos.entity.MechaMimosaHackedEntity;
import net.mcreator.seulobatos.entity.MechaMimosaEntity;
import net.mcreator.seulobatos.entity.MechaLobatoEntity;
import net.mcreator.seulobatos.entity.MechaLobatoDestroyModeEntity;
import net.mcreator.seulobatos.entity.Mant776Entity;
import net.mcreator.seulobatos.entity.MahoragaEntity;
import net.mcreator.seulobatos.entity.MRBEASTEntity;
import net.mcreator.seulobatos.entity.LiquidoslimeEntity;
import net.mcreator.seulobatos.entity.LiquidoprojEntity;
import net.mcreator.seulobatos.entity.LiquidodragonEntity;
import net.mcreator.seulobatos.entity.LazerredEntity;
import net.mcreator.seulobatos.entity.LazerEntity;
import net.mcreator.seulobatos.entity.Lazer4Entity;
import net.mcreator.seulobatos.entity.Lazer3Entity;
import net.mcreator.seulobatos.entity.Lazer2Entity;
import net.mcreator.seulobatos.entity.LarvaEntity;
import net.mcreator.seulobatos.entity.KinderovoprojEntity;
import net.mcreator.seulobatos.entity.Killstreakproj2Entity;
import net.mcreator.seulobatos.entity.Killstreakproj21Entity;
import net.mcreator.seulobatos.entity.Killstreakproj1Entity;
import net.mcreator.seulobatos.entity.KhaosejuerraawakEntity;
import net.mcreator.seulobatos.entity.KhaosejuerraEntity;
import net.mcreator.seulobatos.entity.JoseTotoyEntity;
import net.mcreator.seulobatos.entity.JoaozinhoEntity;
import net.mcreator.seulobatos.entity.JoaoEntity;
import net.mcreator.seulobatos.entity.InvincibleEntity;
import net.mcreator.seulobatos.entity.InfectedsteveEntity;
import net.mcreator.seulobatos.entity.InfectedVillagerEntity;
import net.mcreator.seulobatos.entity.HomelanderEntity;
import net.mcreator.seulobatos.entity.HerobrineEntity;
import net.mcreator.seulobatos.entity.GrumbleEntity;
import net.mcreator.seulobatos.entity.GranadeprojEntity;
import net.mcreator.seulobatos.entity.GokuUIEntity;
import net.mcreator.seulobatos.entity.GokuMUIEntity;
import net.mcreator.seulobatos.entity.GokuEntity;
import net.mcreator.seulobatos.entity.GojoHonoredEntity;
import net.mcreator.seulobatos.entity.GojoEntity;
import net.mcreator.seulobatos.entity.GiggleEntity;
import net.mcreator.seulobatos.entity.GhastCargaEntity;
import net.mcreator.seulobatos.entity.GargantuanLeviathanJuvenileEntity;
import net.mcreator.seulobatos.entity.GargantuanLeviathanBabyEntity;
import net.mcreator.seulobatos.entity.GalinhametralhadoraEntityProjectile;
import net.mcreator.seulobatos.entity.GalinhametralhadoraEntity;
import net.mcreator.seulobatos.entity.FriskEntity;
import net.mcreator.seulobatos.entity.FranjinharobotizadoEntity;
import net.mcreator.seulobatos.entity.FranjinhaFinalEntity;
import net.mcreator.seulobatos.entity.FranjinhaEntity;
import net.mcreator.seulobatos.entity.FranjinhaAttackerRobotEntity;
import net.mcreator.seulobatos.entity.FrangusrobotizadoEntity;
import net.mcreator.seulobatos.entity.FrangusEntity;
import net.mcreator.seulobatos.entity.FloweyEntity;
import net.mcreator.seulobatos.entity.FigureEntity;
import net.mcreator.seulobatos.entity.FadaDoDenteEntity;
import net.mcreator.seulobatos.entity.ExeEntity;
import net.mcreator.seulobatos.entity.EstuantesenseiEntity;
import net.mcreator.seulobatos.entity.EstonianknightheavyEntity;
import net.mcreator.seulobatos.entity.EstonianknightEntity;
import net.mcreator.seulobatos.entity.EstoniankingEntity;
import net.mcreator.seulobatos.entity.EquistossomoevoluidobacteriaEntity;
import net.mcreator.seulobatos.entity.EnaldoEntity;
import net.mcreator.seulobatos.entity.EleiraparaseuipaguaEntity;
import net.mcreator.seulobatos.entity.EarthmoverEntity;
import net.mcreator.seulobatos.entity.DynamiteprojEntity;
import net.mcreator.seulobatos.entity.DrownedKingEntity;
import net.mcreator.seulobatos.entity.DprojEntity;
import net.mcreator.seulobatos.entity.DiasEntity;
import net.mcreator.seulobatos.entity.DebugentityEntity;
import net.mcreator.seulobatos.entity.DarkFountainMainEntity;
import net.mcreator.seulobatos.entity.CuriosgeorgeEntity;
import net.mcreator.seulobatos.entity.CreepertrabalhadorEntity;
import net.mcreator.seulobatos.entity.CrabilhoEntity;
import net.mcreator.seulobatos.entity.CrabEntity;
import net.mcreator.seulobatos.entity.CopEntity;
import net.mcreator.seulobatos.entity.CoolkiddEntity;
import net.mcreator.seulobatos.entity.CoinMarksmanEntityEntity;
import net.mcreator.seulobatos.entity.CloverEntity;
import net.mcreator.seulobatos.entity.ClebinhopreawakeningEntity;
import net.mcreator.seulobatos.entity.ClebinhoEntity;
import net.mcreator.seulobatos.entity.ChifrusEntity;
import net.mcreator.seulobatos.entity.CharaEntity;
import net.mcreator.seulobatos.entity.CebolinhaEntity;
import net.mcreator.seulobatos.entity.CashProjEntity;
import net.mcreator.seulobatos.entity.CaseOhEntity;
import net.mcreator.seulobatos.entity.CaraquegastaasteclasEntity;
import net.mcreator.seulobatos.entity.CaracltEntity;
import net.mcreator.seulobatos.entity.Camman18Entity;
import net.mcreator.seulobatos.entity.CameraBBBEntity;
import net.mcreator.seulobatos.entity.BulletprojectileEntity;
import net.mcreator.seulobatos.entity.BoneprojEntity;
import net.mcreator.seulobatos.entity.BombadeliquidoprojEntity;
import net.mcreator.seulobatos.entity.BobEntity;
import net.mcreator.seulobatos.entity.BlackHoleProjEntity;
import net.mcreator.seulobatos.entity.BlackHoleEntityEntity;
import net.mcreator.seulobatos.entity.Birchman18Entity;
import net.mcreator.seulobatos.entity.BicicletarafaelrapidaEntity;
import net.mcreator.seulobatos.entity.BicicletarafaelEntity;
import net.mcreator.seulobatos.entity.BewilderbeastEntity;
import net.mcreator.seulobatos.entity.Benicio10Entity;
import net.mcreator.seulobatos.entity.BenBostaEntity;
import net.mcreator.seulobatos.entity.BaseballballprojEntity;
import net.mcreator.seulobatos.entity.BabyskibiratozillaEntity;
import net.mcreator.seulobatos.entity.BabyskibiratossaurosEntity;
import net.mcreator.seulobatos.entity.BabyBewilderbeastEntity;
import net.mcreator.seulobatos.entity.AxoloteippublicoEntity;
import net.mcreator.seulobatos.entity.AthosEntity;
import net.mcreator.seulobatos.entity.ApocalipitocloneplayersummonedEntity;
import net.mcreator.seulobatos.entity.ApocalipitocloneEntity;
import net.mcreator.seulobatos.entity.AmogusEntity;
import net.mcreator.seulobatos.entity.AmigoEntity;
import net.mcreator.seulobatos.entity.AlienXVideosEntity;
import net.mcreator.seulobatos.entity.AlienEntity;
import net.mcreator.seulobatos.entity.AdultGargantuanLeviathanTamedEntity;
import net.mcreator.seulobatos.entity.AdultGargantuanLeviathanEntity;
import net.mcreator.seulobatos.entity.ARBulletEntity;
import net.mcreator.seulobatos.SeuLobatosMod;

@EventBusSubscriber(bus = EventBusSubscriber.Bus.MOD)
public class SeuLobatosModEntities {
	public static final DeferredRegister<EntityType<?>> REGISTRY = DeferredRegister.create(Registries.ENTITY_TYPE, SeuLobatosMod.MODID);
	public static final DeferredHolder<EntityType<?>, EntityType<SkibidusEntity>> SKIBIDUS = register("skibidus",
			EntityType.Builder.<SkibidusEntity>of(SkibidusEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<TioPatinhasEntity>> TIO_PATINHAS = register("tio_patinhas",
			EntityType.Builder.<TioPatinhasEntity>of(TioPatinhasEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).fireImmune().ridingOffset(-0.6f).sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<PatinhasEntity>> PATINHAS = register("patinhas",
			EntityType.Builder.<PatinhasEntity>of(PatinhasEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.ridingOffset(-0.6f).sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<SeuLobatosEntity>> SEU_LOBATOS = register("seu_lobatos",
			EntityType.Builder.<SeuLobatosEntity>of(SeuLobatosEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).fireImmune().ridingOffset(-0.6f).sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<SkibidusbravoEntity>> SKIBIDUSBRAVO = register("skibidusbravo",
			EntityType.Builder.<SkibidusbravoEntity>of(SkibidusbravoEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<SkibidiZillaEntity>> SKIBIDI_ZILLA = register("skibidi_zilla",
			EntityType.Builder.<SkibidiZillaEntity>of(SkibidiZillaEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(120).setUpdateInterval(3).fireImmune()

					.sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<LazerEntity>> LAZER = register("lazer",
			EntityType.Builder.<LazerEntity>of(LazerEntity::new, MobCategory.MISC).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).sized(0.5f, 0.5f));
	public static final DeferredHolder<EntityType<?>, EntityType<OlharSugadorEntity>> OLHAR_SUGADOR = register("olhar_sugador",
			EntityType.Builder.<OlharSugadorEntity>of(OlharSugadorEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(120).setUpdateInterval(3).fireImmune()

					.sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<SkibidiProjectileEntity>> SKIBIDI_PROJECTILE = register("skibidi_projectile",
			EntityType.Builder.<SkibidiProjectileEntity>of(SkibidiProjectileEntity::new, MobCategory.MISC).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).sized(0.5f, 0.5f));
	public static final DeferredHolder<EntityType<?>, EntityType<UraniumarrowprojEntity>> URANIUMARROWPROJ = register("uraniumarrowproj",
			EntityType.Builder.<UraniumarrowprojEntity>of(UraniumarrowprojEntity::new, MobCategory.MISC).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).sized(0.5f, 0.5f));
	public static final DeferredHolder<EntityType<?>, EntityType<TigreEntity>> TIGRE = register("tigre",
			EntityType.Builder.<TigreEntity>of(TigreEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<TigrinhoEntity>> TIGRINHO = register("tigrinho",
			EntityType.Builder.<TigrinhoEntity>of(TigrinhoEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<SkibidiFlashEntity>> SKIBIDI_FLASH = register("skibidi_flash",
			EntityType.Builder.<SkibidiFlashEntity>of(SkibidiFlashEntity::new, MobCategory.AMBIENT).setShouldReceiveVelocityUpdates(true).setTrackingRange(120).setUpdateInterval(3).fireImmune()

					.sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<Camman18Entity>> CAMMAN_18 = register("camman_18",
			EntityType.Builder.<Camman18Entity>of(Camman18Entity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.ridingOffset(-0.6f).sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<AthosEntity>> ATHOS = register("athos",
			EntityType.Builder.<AthosEntity>of(AthosEntity::new, MobCategory.AMBIENT).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).fireImmune().ridingOffset(-0.6f).sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<SeulobatosawakenEntity>> SEULOBATOSAWAKEN = register("seulobatosawaken",
			EntityType.Builder.<SeulobatosawakenEntity>of(SeulobatosawakenEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).fireImmune().ridingOffset(-0.6f).sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<SeuLobatosTrueFormEntity>> SEU_LOBATOS_TRUE_FORM = register("seu_lobatos_true_form",
			EntityType.Builder.<SeuLobatosTrueFormEntity>of(SeuLobatosTrueFormEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(600).setUpdateInterval(3).fireImmune().ridingOffset(-0.6f).sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<TioPatinhasAwakenedEntity>> TIO_PATINHAS_AWAKENED = register("tio_patinhas_awakened",
			EntityType.Builder.<TioPatinhasAwakenedEntity>of(TioPatinhasAwakenedEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).fireImmune().ridingOffset(-0.6f).sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<SkibidiMetralhadorEntity>> SKIBIDI_METRALHADOR = register("skibidi_metralhador",
			EntityType.Builder.<SkibidiMetralhadorEntity>of(SkibidiMetralhadorEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<WitheeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeerEntity>> WITHEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEER = register(
			"witheeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeer",
			EntityType.Builder
					.<WitheeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeerEntity>of(
							WitheeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeerEntity::new, MobCategory.MONSTER)
					.setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).fireImmune()

					.sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<SkibidisoldierEntity>> SKIBIDISOLDIER = register("skibidisoldier",
			EntityType.Builder.<SkibidisoldierEntity>of(SkibidisoldierEntity::new, MobCategory.AMBIENT).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<BulletprojectileEntity>> BULLETPROJECTILE = register("bulletprojectile",
			EntityType.Builder.<BulletprojectileEntity>of(BulletprojectileEntity::new, MobCategory.MISC).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).sized(0.5f, 0.5f));
	public static final DeferredHolder<EntityType<?>, EntityType<ARBulletEntity>> AR_BULLET = register("ar_bullet",
			EntityType.Builder.<ARBulletEntity>of(ARBulletEntity::new, MobCategory.MISC).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).sized(0.5f, 0.5f));
	public static final DeferredHolder<EntityType<?>, EntityType<SniperBulletEntity>> SNIPER_BULLET = register("sniper_bullet",
			EntityType.Builder.<SniperBulletEntity>of(SniperBulletEntity::new, MobCategory.MISC).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).sized(0.5f, 0.5f));
	public static final DeferredHolder<EntityType<?>, EntityType<SkibidiSoldierSniperEntity>> SKIBIDI_SOLDIER_SNIPER = register("skibidi_soldier_sniper",
			EntityType.Builder.<SkibidiSoldierSniperEntity>of(SkibidiSoldierSniperEntity::new, MobCategory.AMBIENT).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<SkibidiSoldierShotgunEntity>> SKIBIDI_SOLDIER_SHOTGUN = register("skibidi_soldier_shotgun",
			EntityType.Builder.<SkibidiSoldierShotgunEntity>of(SkibidiSoldierShotgunEntity::new, MobCategory.AMBIENT).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<GranadeprojEntity>> GRANADEPROJ = register("granadeproj",
			EntityType.Builder.<GranadeprojEntity>of(GranadeprojEntity::new, MobCategory.MISC).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).sized(0.5f, 0.5f));
	public static final DeferredHolder<EntityType<?>, EntityType<NPCwithAREntity>> NP_CWITH_AR = register("np_cwith_ar",
			EntityType.Builder.<NPCwithAREntity>of(NPCwithAREntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.ridingOffset(-0.6f).sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<NPCwithSniperEntity>> NP_CWITH_SNIPER = register("np_cwith_sniper",
			EntityType.Builder.<NPCwithSniperEntity>of(NPCwithSniperEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.ridingOffset(-0.6f).sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<NPCwithShotgunEntity>> NP_CWITH_SHOTGUN = register("np_cwith_shotgun",
			EntityType.Builder.<NPCwithShotgunEntity>of(NPCwithShotgunEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.ridingOffset(-0.6f).sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<SeuLobatosComShotgunEntity>> SEU_LOBATOS_COM_SHOTGUN = register("seu_lobatos_com_shotgun",
			EntityType.Builder.<SeuLobatosComShotgunEntity>of(SeuLobatosComShotgunEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).fireImmune().ridingOffset(-0.6f).sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<SharpbulletprojEntity>> SHARPBULLETPROJ = register("sharpbulletproj",
			EntityType.Builder.<SharpbulletprojEntity>of(SharpbulletprojEntity::new, MobCategory.MISC).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).sized(0.5f, 0.5f));
	public static final DeferredHolder<EntityType<?>, EntityType<AmogusEntity>> AMOGUS = register("amogus",
			EntityType.Builder.<AmogusEntity>of(AmogusEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.ridingOffset(-0.6f).sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<SeuLobatosComArmaduraEntity>> SEU_LOBATOS_COM_ARMADURA = register("seu_lobatos_com_armadura",
			EntityType.Builder.<SeuLobatosComArmaduraEntity>of(SeuLobatosComArmaduraEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).fireImmune().ridingOffset(-0.6f).sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<SkibiratossarosSupremoEntity>> SKIBIRATOSSAROS_SUPREMO = register("skibiratossaros_supremo",
			EntityType.Builder.<SkibiratossarosSupremoEntity>of(SkibiratossarosSupremoEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(240).setUpdateInterval(3).fireImmune()

					.sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<SquidwardEntity>> SQUIDWARD = register("squidward",
			EntityType.Builder.<SquidwardEntity>of(SquidwardEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.ridingOffset(-0.6f).sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<MRBEASTEntity>> MRBEAST = register("mrbeast",
			EntityType.Builder.<MRBEASTEntity>of(MRBEASTEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.ridingOffset(-0.6f).sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<ShrekEntity>> SHREK = register("shrek",
			EntityType.Builder.<ShrekEntity>of(ShrekEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.sized(1f, 1f));
	public static final DeferredHolder<EntityType<?>, EntityType<CaseOhEntity>> CASE_OH = register("case_oh",
			EntityType.Builder.<CaseOhEntity>of(CaseOhEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.sized(0.6f, 0.6f));
	public static final DeferredHolder<EntityType<?>, EntityType<SkibidiCatEntity>> SKIBIDI_CAT = register("skibidi_cat",
			EntityType.Builder.<SkibidiCatEntity>of(SkibidiCatEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.sized(0.6f, 1.3f));
	public static final DeferredHolder<EntityType<?>, EntityType<BombadeliquidoprojEntity>> BOMBADELIQUIDOPROJ = register("bombadeliquidoproj",
			EntityType.Builder.<BombadeliquidoprojEntity>of(BombadeliquidoprojEntity::new, MobCategory.MISC).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).sized(0.5f, 0.5f));
	public static final DeferredHolder<EntityType<?>, EntityType<FranjinhaEntity>> FRANJINHA = register("franjinha",
			EntityType.Builder.<FranjinhaEntity>of(FranjinhaEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.ridingOffset(-0.6f).sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<PewdiepieEntity>> PEWDIEPIE = register("pewdiepie",
			EntityType.Builder.<PewdiepieEntity>of(PewdiepieEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.ridingOffset(-0.6f).sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<TurretEntity>> TURRET = register("turret",
			EntityType.Builder.<TurretEntity>of(TurretEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<TurrettamedEntity>> TURRETTAMED = register("turrettamed",
			EntityType.Builder.<TurrettamedEntity>of(TurrettamedEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<PosteveEntity>> POSTEVE = register("posteve",
			EntityType.Builder.<PosteveEntity>of(PosteveEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).fireImmune().ridingOffset(-0.6f).sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<PobossEntity>> POBOSS = register("poboss",
			EntityType.Builder.<PobossEntity>of(PobossEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).fireImmune().ridingOffset(-0.6f).sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<FadaDoDenteEntity>> FADA_DO_DENTE = register("fada_do_dente",
			EntityType.Builder.<FadaDoDenteEntity>of(FadaDoDenteEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.ridingOffset(-0.6f).sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<MechaLobatoEntity>> MECHA_LOBATO = register("mecha_lobato",
			EntityType.Builder.<MechaLobatoEntity>of(MechaLobatoEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.ridingOffset(-0.6f).sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<LiquidodragonEntity>> LIQUIDODRAGON = register("liquidodragon",
			EntityType.Builder.<LiquidodragonEntity>of(LiquidodragonEntity::new, MobCategory.AMBIENT).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).fireImmune()

					.sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<LiquidoprojEntity>> LIQUIDOPROJ = register("liquidoproj",
			EntityType.Builder.<LiquidoprojEntity>of(LiquidoprojEntity::new, MobCategory.MISC).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).sized(0.5f, 0.5f));
	public static final DeferredHolder<EntityType<?>, EntityType<SuperliquidodragonEntity>> SUPERLIQUIDODRAGON = register("superliquidodragon",
			EntityType.Builder.<SuperliquidodragonEntity>of(SuperliquidodragonEntity::new, MobCategory.AMBIENT).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).fireImmune()

					.sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<SuperliquidoprojEntity>> SUPERLIQUIDOPROJ = register("superliquidoproj",
			EntityType.Builder.<SuperliquidoprojEntity>of(SuperliquidoprojEntity::new, MobCategory.MISC).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).sized(0.5f, 0.5f));
	public static final DeferredHolder<EntityType<?>, EntityType<LiquidoslimeEntity>> LIQUIDOSLIME = register("liquidoslime",
			EntityType.Builder.<LiquidoslimeEntity>of(LiquidoslimeEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<SuperliquidoslimeEntity>> SUPERLIQUIDOSLIME = register("superliquidoslime",
			EntityType.Builder.<SuperliquidoslimeEntity>of(SuperliquidoslimeEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<PatinhasmecanizadoEntity>> PATINHASMECANIZADO = register("patinhasmecanizado",
			EntityType.Builder.<PatinhasmecanizadoEntity>of(PatinhasmecanizadoEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.ridingOffset(-0.6f).sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<PotatoprojEntity>> POTATOPROJ = register("potatoproj",
			EntityType.Builder.<PotatoprojEntity>of(PotatoprojEntity::new, MobCategory.MISC).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).sized(0.5f, 0.5f));
	public static final DeferredHolder<EntityType<?>, EntityType<SeuLobatosMecanizadorEntity>> SEU_LOBATOS_MECANIZADOR = register("seu_lobatos_mecanizador",
			EntityType.Builder.<SeuLobatosMecanizadorEntity>of(SeuLobatosMecanizadorEntity::new, MobCategory.AMBIENT).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).fireImmune().ridingOffset(-0.6f).sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<FranjinharobotizadoEntity>> FRANJINHAROBOTIZADO = register("franjinharobotizado",
			EntityType.Builder.<FranjinharobotizadoEntity>of(FranjinharobotizadoEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).fireImmune().ridingOffset(-0.6f).sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<MechaLobatoDestroyModeEntity>> MECHA_LOBATO_DESTROY_MODE = register("mecha_lobato_destroy_mode",
			EntityType.Builder.<MechaLobatoDestroyModeEntity>of(MechaLobatoDestroyModeEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.ridingOffset(-0.6f).sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<FrangusEntity>> FRANGUS = register("frangus",
			EntityType.Builder.<FrangusEntity>of(FrangusEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.ridingOffset(-0.6f).sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<WaterprojEntity>> WATERPROJ = register("waterproj",
			EntityType.Builder.<WaterprojEntity>of(WaterprojEntity::new, MobCategory.MISC).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).sized(0.5f, 0.5f));
	public static final DeferredHolder<EntityType<?>, EntityType<FrangusrobotizadoEntity>> FRANGUSROBOTIZADO = register("frangusrobotizado",
			EntityType.Builder.<FrangusrobotizadoEntity>of(FrangusrobotizadoEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).fireImmune().ridingOffset(-0.6f).sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<MechaTioPatinhasEntity>> MECHA_TIO_PATINHAS = register("mecha_tio_patinhas",
			EntityType.Builder.<MechaTioPatinhasEntity>of(MechaTioPatinhasEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).fireImmune().ridingOffset(-0.6f).sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<MechatiopatinhasawakenedEntity>> MECHATIOPATINHASAWAKENED = register("mechatiopatinhasawakened", EntityType.Builder
			.<MechatiopatinhasawakenedEntity>of(MechatiopatinhasawakenedEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).fireImmune().ridingOffset(-0.6f).sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<ProjetillobatalEntity>> PROJETILLOBATAL = register("projetillobatal",
			EntityType.Builder.<ProjetillobatalEntity>of(ProjetillobatalEntity::new, MobCategory.MISC).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).sized(0.5f, 0.5f));
	public static final DeferredHolder<EntityType<?>, EntityType<TioPatinhasCapitalismoTotalizadoEntity>> TIO_PATINHAS_CAPITALISMO_TOTALIZADO = register("tio_patinhas_capitalismo_totalizado",
			EntityType.Builder.<TioPatinhasCapitalismoTotalizadoEntity>of(TioPatinhasCapitalismoTotalizadoEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).fireImmune()
					.ridingOffset(-0.6f).sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<TratorEntity>> TRATOR = register("trator",
			EntityType.Builder.<TratorEntity>of(TratorEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).fireImmune()

					.sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<GalinhametralhadoraEntity>> GALINHAMETRALHADORA = register("galinhametralhadora",
			EntityType.Builder.<GalinhametralhadoraEntity>of(GalinhametralhadoraEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.sized(0.4f, 0.7f));
	public static final DeferredHolder<EntityType<?>, EntityType<GalinhametralhadoraEntityProjectile>> GALINHAMETRALHADORA_PROJECTILE = register("projectile_galinhametralhadora",
			EntityType.Builder.<GalinhametralhadoraEntityProjectile>of(GalinhametralhadoraEntityProjectile::new, MobCategory.MISC).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).sized(0.5f, 0.5f));
	public static final DeferredHolder<EntityType<?>, EntityType<VacatiradoraEntity>> VACATIRADORA = register("vacatiradora",
			EntityType.Builder.<VacatiradoraEntity>of(VacatiradoraEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.sized(0.9f, 1.4f));
	public static final DeferredHolder<EntityType<?>, EntityType<MilkprojEntity>> MILKPROJ = register("milkproj",
			EntityType.Builder.<MilkprojEntity>of(MilkprojEntity::new, MobCategory.MISC).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).sized(0.5f, 0.5f));
	public static final DeferredHolder<EntityType<?>, EntityType<HerobrineEntity>> HEROBRINE = register("herobrine",
			EntityType.Builder.<HerobrineEntity>of(HerobrineEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.ridingOffset(-0.6f).sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<SeuLobatosFinalFormEntity>> SEU_LOBATOS_FINAL_FORM = register("seu_lobatos_final_form",
			EntityType.Builder.<SeuLobatosFinalFormEntity>of(SeuLobatosFinalFormEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(1500).setUpdateInterval(3).fireImmune().ridingOffset(-0.6f).sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<ApocalipitocloneEntity>> APOCALIPITOCLONE = register("apocalipitoclone",
			EntityType.Builder.<ApocalipitocloneEntity>of(ApocalipitocloneEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(600).setUpdateInterval(3).fireImmune().ridingOffset(-0.6f).sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<CameraBBBEntity>> CAMERA_BBB = register("camera_bbb",
			EntityType.Builder.<CameraBBBEntity>of(CameraBBBEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.ridingOffset(-0.6f).sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<ObamaEntity>> OBAMA = register("obama",
			EntityType.Builder.<ObamaEntity>of(ObamaEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.ridingOffset(-0.6f).sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<SkibifiZillaSuperCarregadoEntity>> SKIBIFI_ZILLA_SUPER_CARREGADO = register("skibifi_zilla_super_carregado",
			EntityType.Builder.<SkibifiZillaSuperCarregadoEntity>of(SkibifiZillaSuperCarregadoEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(150).setUpdateInterval(3).fireImmune()

					.sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<Lazer2Entity>> LAZER_2 = register("lazer_2",
			EntityType.Builder.<Lazer2Entity>of(Lazer2Entity::new, MobCategory.MISC).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).sized(0.5f, 0.5f));
	public static final DeferredHolder<EntityType<?>, EntityType<SkibidiZillaThermoEntity>> SKIBIDI_ZILLA_THERMO = register("skibidi_zilla_thermo",
			EntityType.Builder.<SkibidiZillaThermoEntity>of(SkibidiZillaThermoEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(200).setUpdateInterval(3).fireImmune()

					.sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<Lazer3Entity>> LAZER_3 = register("lazer_3",
			EntityType.Builder.<Lazer3Entity>of(Lazer3Entity::new, MobCategory.MISC).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).sized(0.5f, 0.5f));
	public static final DeferredHolder<EntityType<?>, EntityType<MahoragaEntity>> MAHORAGA = register("mahoraga",
			EntityType.Builder.<MahoragaEntity>of(MahoragaEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).fireImmune()

					.sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<TankEntity>> TANK = register("tank",
			EntityType.Builder.<TankEntity>of(TankEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).fireImmune()

					.sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<TntprojEntity>> TNTPROJ = register("tntproj",
			EntityType.Builder.<TntprojEntity>of(TntprojEntity::new, MobCategory.MISC).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).sized(0.5f, 0.5f));
	public static final DeferredHolder<EntityType<?>, EntityType<MoradordaestoniaEntity>> MORADORDAESTONIA = register("moradordaestonia",
			EntityType.Builder.<MoradordaestoniaEntity>of(MoradordaestoniaEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.ridingOffset(-0.6f).sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<EstonianknightEntity>> ESTONIANKNIGHT = register("estonianknight",
			EntityType.Builder.<EstonianknightEntity>of(EstonianknightEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.ridingOffset(-0.6f).sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<EstonianknightheavyEntity>> ESTONIANKNIGHTHEAVY = register("estonianknightheavy",
			EntityType.Builder.<EstonianknightheavyEntity>of(EstonianknightheavyEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.ridingOffset(-0.6f).sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<EstoniankingEntity>> ESTONIANKING = register("estonianking",
			EntityType.Builder.<EstoniankingEntity>of(EstoniankingEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.ridingOffset(-0.6f).sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<OGcreeperEntity>> O_GCREEPER = register("o_gcreeper",
			EntityType.Builder.<OGcreeperEntity>of(OGcreeperEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.sized(0.6f, 1.7f));
	public static final DeferredHolder<EntityType<?>, EntityType<MetalpipeprojEntity>> METALPIPEPROJ = register("metalpipeproj",
			EntityType.Builder.<MetalpipeprojEntity>of(MetalpipeprojEntity::new, MobCategory.MISC).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).sized(0.5f, 0.5f));
	public static final DeferredHolder<EntityType<?>, EntityType<DynamiteprojEntity>> DYNAMITEPROJ = register("dynamiteproj",
			EntityType.Builder.<DynamiteprojEntity>of(DynamiteprojEntity::new, MobCategory.MISC).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).sized(0.5f, 0.5f));
	public static final DeferredHolder<EntityType<?>, EntityType<SkibidusUltimatusEntity>> SKIBIDUS_ULTIMATUS = register("skibidus_ultimatus",
			EntityType.Builder.<SkibidusUltimatusEntity>of(SkibidusUltimatusEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(1000).setUpdateInterval(3).fireImmune()

					.sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<AxoloteippublicoEntity>> AXOLOTEIPPUBLICO = register("axoloteippublico",
			EntityType.Builder.<AxoloteippublicoEntity>of(AxoloteippublicoEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<WhiteendermanEntity>> WHITEENDERMAN = register("whiteenderman",
			EntityType.Builder.<WhiteendermanEntity>of(WhiteendermanEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<CreepertrabalhadorEntity>> CREEPERTRABALHADOR = register("creepertrabalhador",
			EntityType.Builder.<CreepertrabalhadorEntity>of(CreepertrabalhadorEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<BobEntity>> BOB = register("bob", EntityType.Builder.<BobEntity>of(BobEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

			.sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<MegafoneEntity>> MEGAFONE = register("megafone",
			EntityType.Builder.<MegafoneEntity>of(MegafoneEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<SomEntity>> SOM = register("som",
			EntityType.Builder.<SomEntity>of(SomEntity::new, MobCategory.MISC).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).sized(0.5f, 0.5f));
	public static final DeferredHolder<EntityType<?>, EntityType<NuclearmushroomEntity>> NUCLEARMUSHROOM = register("nuclearmushroom",
			EntityType.Builder.<NuclearmushroomEntity>of(NuclearmushroomEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).fireImmune()

					.sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<SkibiratossauroEntity>> SKIBIRATOSSAURO = register("skibiratossauro",
			EntityType.Builder.<SkibiratossauroEntity>of(SkibiratossauroEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<SkibidicyclopEntity>> SKIBIDICYCLOP = register("skibidicyclop",
			EntityType.Builder.<SkibidicyclopEntity>of(SkibidicyclopEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).fireImmune()

					.sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<Birchman18Entity>> BIRCHMAN_18 = register("birchman_18",
			EntityType.Builder.<Birchman18Entity>of(Birchman18Entity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.ridingOffset(-0.6f).sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<VsauceEntity>> VSAUCE = register("vsauce",
			EntityType.Builder.<VsauceEntity>of(VsauceEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.ridingOffset(-0.6f).sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<BabyskibiratossaurosEntity>> BABYSKIBIRATOSSAUROS = register("babyskibiratossauros",
			EntityType.Builder.<BabyskibiratossaurosEntity>of(BabyskibiratossaurosEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.sized(0.5f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<SkibiratozillaEntity>> SKIBIRATOZILLA = register("skibiratozilla",
			EntityType.Builder.<SkibiratozillaEntity>of(SkibiratozillaEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(120).setUpdateInterval(3).fireImmune()

					.sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<BabyskibiratozillaEntity>> BABYSKIBIRATOZILLA = register("babyskibiratozilla",
			EntityType.Builder.<BabyskibiratozillaEntity>of(BabyskibiratozillaEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(120).setUpdateInterval(3).fireImmune()

					.sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<TioPatinhasPobreEntity>> TIO_PATINHAS_POBRE = register("tio_patinhas_pobre",
			EntityType.Builder.<TioPatinhasPobreEntity>of(TioPatinhasPobreEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).fireImmune().ridingOffset(-0.6f).sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<MonstrodashopeeEntity>> MONSTRODASHOPEE = register("monstrodashopee",
			EntityType.Builder.<MonstrodashopeeEntity>of(MonstrodashopeeEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<MonstrodashopeevariationEntity>> MONSTRODASHOPEEVARIATION = register("monstrodashopeevariation",
			EntityType.Builder.<MonstrodashopeevariationEntity>of(MonstrodashopeevariationEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<KinderovoprojEntity>> KINDEROVOPROJ = register("kinderovoproj",
			EntityType.Builder.<KinderovoprojEntity>of(KinderovoprojEntity::new, MobCategory.MISC).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).sized(0.5f, 0.5f));
	public static final DeferredHolder<EntityType<?>, EntityType<ApocalipitocloneplayersummonedEntity>> APOCALIPITOCLONEPLAYERSUMMONED = register("apocalipitocloneplayersummoned",
			EntityType.Builder.<ApocalipitocloneplayersummonedEntity>of(ApocalipitocloneplayersummonedEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(600).setUpdateInterval(3).fireImmune().ridingOffset(-0.6f)
					.sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<ShopeebossEntity>> SHOPEEBOSS = register("shopeeboss",
			EntityType.Builder.<ShopeebossEntity>of(ShopeebossEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).fireImmune()

					.sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<ShopeeprojEntity>> SHOPEEPROJ = register("shopeeproj",
			EntityType.Builder.<ShopeeprojEntity>of(ShopeeprojEntity::new, MobCategory.MISC).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).sized(0.5f, 0.5f));
	public static final DeferredHolder<EntityType<?>, EntityType<ScarylarryEntity>> SCARYLARRY = register("scarylarry",
			EntityType.Builder.<ScarylarryEntity>of(ScarylarryEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.ridingOffset(-0.6f).sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<MissileEntity>> MISSILE = register("missile",
			EntityType.Builder.<MissileEntity>of(MissileEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(150).setUpdateInterval(3).fireImmune()

					.sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<Mechavillagermk1Entity>> MECHAVILLAGERMK_1 = register("mechavillagermk_1",
			EntityType.Builder.<Mechavillagermk1Entity>of(Mechavillagermk1Entity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<MechavillagerprojEntity>> MECHAVILLAGERPROJ = register("mechavillagerproj",
			EntityType.Builder.<MechavillagerprojEntity>of(MechavillagerprojEntity::new, MobCategory.MISC).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).sized(0.5f, 0.5f));
	public static final DeferredHolder<EntityType<?>, EntityType<VillageroprojEntity>> VILLAGEROPROJ = register("villageroproj",
			EntityType.Builder.<VillageroprojEntity>of(VillageroprojEntity::new, MobCategory.MISC).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).sized(0.5f, 0.5f));
	public static final DeferredHolder<EntityType<?>, EntityType<KhaosejuerraEntity>> KHAOSEJUERRA = register("khaosejuerra",
			EntityType.Builder.<KhaosejuerraEntity>of(KhaosejuerraEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).fireImmune().ridingOffset(-0.6f).sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<CrabilhoEntity>> CRABILHO = register("crabilho",
			EntityType.Builder.<CrabilhoEntity>of(CrabilhoEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(128).setUpdateInterval(3).fireImmune()

					.sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<CrabEntity>> CRAB = register("crab",
			EntityType.Builder.<CrabEntity>of(CrabEntity::new, MobCategory.CREATURE).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<SeusebastiaoEntity>> SEUSEBASTIAO = register("seusebastiao",
			EntityType.Builder.<SeusebastiaoEntity>of(SeusebastiaoEntity::new, MobCategory.CREATURE).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.ridingOffset(-0.6f).sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<TPprojEntity>> T_PPROJ = register("t_pproj",
			EntityType.Builder.<TPprojEntity>of(TPprojEntity::new, MobCategory.MISC).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).sized(0.5f, 0.5f));
	public static final DeferredHolder<EntityType<?>, EntityType<ChifrusEntity>> CHIFRUS = register("chifrus",
			EntityType.Builder.<ChifrusEntity>of(ChifrusEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<TristezaEntity>> TRISTEZA = register("tristeza",
			EntityType.Builder.<TristezaEntity>of(TristezaEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<SenseiEntity>> SENSEI = register("sensei",
			EntityType.Builder.<SenseiEntity>of(SenseiEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.ridingOffset(-0.6f).sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<EstuantesenseiEntity>> ESTUANTESENSEI = register("estuantesensei",
			EntityType.Builder.<EstuantesenseiEntity>of(EstuantesenseiEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.ridingOffset(-0.6f).sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<WorstSquidwardEntity>> WORST_SQUIDWARD = register("worst_squidward",
			EntityType.Builder.<WorstSquidwardEntity>of(WorstSquidwardEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.ridingOffset(-0.6f).sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<GiggleEntity>> GIGGLE = register("giggle",
			EntityType.Builder.<GiggleEntity>of(GiggleEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<ScreechEntity>> SCREECH = register("screech",
			EntityType.Builder.<ScreechEntity>of(ScreechEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<SeekEntity>> SEEK = register("seek",
			EntityType.Builder.<SeekEntity>of(SeekEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.ridingOffset(-0.6f).sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<GrumbleEntity>> GRUMBLE = register("grumble",
			EntityType.Builder.<GrumbleEntity>of(GrumbleEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<FigureEntity>> FIGURE = register("figure",
			EntityType.Builder.<FigureEntity>of(FigureEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<RafaelEntity>> RAFAEL = register("rafael",
			EntityType.Builder.<RafaelEntity>of(RafaelEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<BicicletarafaelEntity>> BICICLETARAFAEL = register("bicicletarafael",
			EntityType.Builder.<BicicletarafaelEntity>of(BicicletarafaelEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).fireImmune()

					.sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<BicicletarafaelrapidaEntity>> BICICLETARAFAELRAPIDA = register("bicicletarafaelrapida",
			EntityType.Builder.<BicicletarafaelrapidaEntity>of(BicicletarafaelrapidaEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).fireImmune()

					.sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<ProblemsEntity>> PROBLEMS = register("problems",
			EntityType.Builder.<ProblemsEntity>of(ProblemsEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.ridingOffset(-0.6f).sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<SwappearprojEntity>> SWAPPEARPROJ = register("swappearproj",
			EntityType.Builder.<SwappearprojEntity>of(SwappearprojEntity::new, MobCategory.MISC).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).sized(0.5f, 0.5f));
	public static final DeferredHolder<EntityType<?>, EntityType<CaracltEntity>> CARACLT = register("caraclt",
			EntityType.Builder.<CaracltEntity>of(CaracltEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.ridingOffset(-0.6f).sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<JoaozinhoEntity>> JOAOZINHO = register("joaozinho",
			EntityType.Builder.<JoaozinhoEntity>of(JoaozinhoEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.ridingOffset(-0.6f).sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<JoaoEntity>> JOAO = register("joao",
			EntityType.Builder.<JoaoEntity>of(JoaoEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.ridingOffset(-0.6f).sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<Killstreakproj1Entity>> KILLSTREAKPROJ_1 = register("killstreakproj_1",
			EntityType.Builder.<Killstreakproj1Entity>of(Killstreakproj1Entity::new, MobCategory.MISC).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).sized(0.5f, 0.5f));
	public static final DeferredHolder<EntityType<?>, EntityType<Killstreakproj2Entity>> KILLSTREAKPROJ_2 = register("killstreakproj_2",
			EntityType.Builder.<Killstreakproj2Entity>of(Killstreakproj2Entity::new, MobCategory.MISC).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).sized(0.5f, 0.5f));
	public static final DeferredHolder<EntityType<?>, EntityType<SansEntity>> SANS = register("sans",
			EntityType.Builder.<SansEntity>of(SansEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<BoneprojEntity>> BONEPROJ = register("boneproj",
			EntityType.Builder.<BoneprojEntity>of(BoneprojEntity::new, MobCategory.MISC).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).sized(0.5f, 0.5f));
	public static final DeferredHolder<EntityType<?>, EntityType<Sansphase2Entity>> SANSPHASE_2 = register("sansphase_2",
			EntityType.Builder.<Sansphase2Entity>of(Sansphase2Entity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<CharaEntity>> CHARA = register("chara",
			EntityType.Builder.<CharaEntity>of(CharaEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.ridingOffset(-0.6f).sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<FriskEntity>> FRISK = register("frisk",
			EntityType.Builder.<FriskEntity>of(FriskEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.ridingOffset(-0.6f).sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<Killstreakproj21Entity>> KILLSTREAKPROJ_21 = register("killstreakproj_21",
			EntityType.Builder.<Killstreakproj21Entity>of(Killstreakproj21Entity::new, MobCategory.MISC).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).sized(0.5f, 0.5f));
	public static final DeferredHolder<EntityType<?>, EntityType<FloweyEntity>> FLOWEY = register("flowey",
			EntityType.Builder.<FloweyEntity>of(FloweyEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<CloverEntity>> CLOVER = register("clover",
			EntityType.Builder.<CloverEntity>of(CloverEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.ridingOffset(-0.6f).sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<UndertalegunbulletprojEntity>> UNDERTALEGUNBULLETPROJ = register("undertalegunbulletproj",
			EntityType.Builder.<UndertalegunbulletprojEntity>of(UndertalegunbulletprojEntity::new, MobCategory.MISC).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).sized(0.5f, 0.5f));
	public static final DeferredHolder<EntityType<?>, EntityType<ShotgunbulletprojEntity>> SHOTGUNBULLETPROJ = register("shotgunbulletproj",
			EntityType.Builder.<ShotgunbulletprojEntity>of(ShotgunbulletprojEntity::new, MobCategory.MISC).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).sized(0.5f, 0.5f));
	public static final DeferredHolder<EntityType<?>, EntityType<CebolinhaEntity>> CEBOLINHA = register("cebolinha",
			EntityType.Builder.<CebolinhaEntity>of(CebolinhaEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.ridingOffset(-0.6f).sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<PillagergunnerEntity>> PILLAGERGUNNER = register("pillagergunner",
			EntityType.Builder.<PillagergunnerEntity>of(PillagergunnerEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<CopEntity>> COP = register("cop", EntityType.Builder.<CopEntity>of(CopEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

			.ridingOffset(-0.6f).sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<TaserprojEntity>> TASERPROJ = register("taserproj",
			EntityType.Builder.<TaserprojEntity>of(TaserprojEntity::new, MobCategory.MISC).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).sized(0.5f, 0.5f));
	public static final DeferredHolder<EntityType<?>, EntityType<InfectedsteveEntity>> INFECTEDSTEVE = register("infectedsteve",
			EntityType.Builder.<InfectedsteveEntity>of(InfectedsteveEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<EquistossomoevoluidobacteriaEntity>> EQUISTOSSOMOEVOLUIDOBACTERIA = register("equistossomoevoluidobacteria",
			EntityType.Builder.<EquistossomoevoluidobacteriaEntity>of(EquistossomoevoluidobacteriaEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<RushEntity>> RUSH = register("rush",
			EntityType.Builder.<RushEntity>of(RushEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).fireImmune()

					.sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<SearchlightsEntity>> SEARCHLIGHTS = register("searchlights",
			EntityType.Builder.<SearchlightsEntity>of(SearchlightsEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<CuriosgeorgeEntity>> CURIOSGEORGE = register("curiosgeorge",
			EntityType.Builder.<CuriosgeorgeEntity>of(CuriosgeorgeEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.ridingOffset(-0.6f).sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<PorcusEntity>> PORCUS = register("porcus",
			EntityType.Builder.<PorcusEntity>of(PorcusEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(1000).setUpdateInterval(3).fireImmune()

					.sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<BaseballballprojEntity>> BASEBALLBALLPROJ = register("baseballballproj",
			EntityType.Builder.<BaseballballprojEntity>of(BaseballballprojEntity::new, MobCategory.MISC).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).sized(0.5f, 0.5f));
	public static final DeferredHolder<EntityType<?>, EntityType<StrongestmimosaEntity>> STRONGESTMIMOSA = register("strongestmimosa",
			EntityType.Builder.<StrongestmimosaEntity>of(StrongestmimosaEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<ZeusEntity>> ZEUS = register("zeus",
			EntityType.Builder.<ZeusEntity>of(ZeusEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).fireImmune().ridingOffset(-0.6f).sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<YujiitadoriEntity>> YUJIITADORI = register("yujiitadori",
			EntityType.Builder.<YujiitadoriEntity>of(YujiitadoriEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.ridingOffset(-0.6f).sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<GokuEntity>> GOKU = register("goku",
			EntityType.Builder.<GokuEntity>of(GokuEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.ridingOffset(-0.6f).sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<GargantuanLeviathanBabyEntity>> GARGANTUAN_LEVIATHAN_BABY = register("gargantuan_leviathan_baby",
			EntityType.Builder.<GargantuanLeviathanBabyEntity>of(GargantuanLeviathanBabyEntity::new, MobCategory.WATER_CREATURE).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<TamedBabyGargantuanLeviathanEntity>> TAMED_BABY_GARGANTUAN_LEVIATHAN = register("tamed_baby_gargantuan_leviathan",
			EntityType.Builder.<TamedBabyGargantuanLeviathanEntity>of(TamedBabyGargantuanLeviathanEntity::new, MobCategory.WATER_CREATURE).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<ClebinhopreawakeningEntity>> CLEBINHOPREAWAKENING = register("clebinhopreawakening",
			EntityType.Builder.<ClebinhopreawakeningEntity>of(ClebinhopreawakeningEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.ridingOffset(-0.6f).sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<GargantuanLeviathanJuvenileEntity>> GARGANTUAN_LEVIATHAN_JUVENILE = register("gargantuan_leviathan_juvenile",
			EntityType.Builder.<GargantuanLeviathanJuvenileEntity>of(GargantuanLeviathanJuvenileEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<TamedGargantuanJuvenileEntity>> TAMED_GARGANTUAN_JUVENILE = register("tamed_gargantuan_juvenile",
			EntityType.Builder.<TamedGargantuanJuvenileEntity>of(TamedGargantuanJuvenileEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<ClebinhoEntity>> CLEBINHO = register("clebinho",
			EntityType.Builder.<ClebinhoEntity>of(ClebinhoEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).fireImmune().ridingOffset(-0.6f).sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<SearchlightsBabyEntity>> SEARCHLIGHTS_BABY = register("searchlights_baby",
			EntityType.Builder.<SearchlightsBabyEntity>of(SearchlightsBabyEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<KhaosejuerraawakEntity>> KHAOSEJUERRAAWAK = register("khaosejuerraawak",
			EntityType.Builder.<KhaosejuerraawakEntity>of(KhaosejuerraawakEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).fireImmune().ridingOffset(-0.6f).sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<WprojEntity>> WPROJ = register("wproj",
			EntityType.Builder.<WprojEntity>of(WprojEntity::new, MobCategory.MISC).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).sized(0.5f, 0.5f));
	public static final DeferredHolder<EntityType<?>, EntityType<CaraquegastaasteclasEntity>> CARAQUEGASTAASTECLAS = register("caraquegastaasteclas",
			EntityType.Builder.<CaraquegastaasteclasEntity>of(CaraquegastaasteclasEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).fireImmune()

					.sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<DprojEntity>> DPROJ = register("dproj",
			EntityType.Builder.<DprojEntity>of(DprojEntity::new, MobCategory.MISC).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).sized(0.5f, 0.5f));
	public static final DeferredHolder<EntityType<?>, EntityType<EleiraparaseuipaguaEntity>> ELEIRAPARASEUIPAGUA = register("eleiraparaseuipagua",
			EntityType.Builder.<EleiraparaseuipaguaEntity>of(EleiraparaseuipaguaEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<GokuUIEntity>> GOKU_UI = register("goku_ui",
			EntityType.Builder.<GokuUIEntity>of(GokuUIEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).fireImmune().ridingOffset(-0.6f).sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<Mant776Entity>> MANT_776 = register("mant_776",
			EntityType.Builder.<Mant776Entity>of(Mant776Entity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).fireImmune().ridingOffset(-0.6f).sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<SeuLobatosGodFormEntity>> SEU_LOBATOS_GOD_FORM = register("seu_lobatos_god_form",
			EntityType.Builder.<SeuLobatosGodFormEntity>of(SeuLobatosGodFormEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.ridingOffset(-0.6f).sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<SkibidizillaEvoluidoEntity>> SKIBIDIZILLA_EVOLUIDO = register("skibidizilla_evoluido",
			EntityType.Builder.<SkibidizillaEvoluidoEntity>of(SkibidizillaEvoluidoEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).fireImmune()

					.sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<Lazer4Entity>> LAZER_4 = register("lazer_4",
			EntityType.Builder.<Lazer4Entity>of(Lazer4Entity::new, MobCategory.MISC).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).sized(0.5f, 0.5f));
	public static final DeferredHolder<EntityType<?>, EntityType<AdultGargantuanLeviathanEntity>> ADULT_GARGANTUAN_LEVIATHAN = register("adult_gargantuan_leviathan",
			EntityType.Builder.<AdultGargantuanLeviathanEntity>of(AdultGargantuanLeviathanEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).fireImmune()

					.sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<MechaMimosaEntity>> MECHA_MIMOSA = register("mecha_mimosa",
			EntityType.Builder.<MechaMimosaEntity>of(MechaMimosaEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).fireImmune()

					.sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<SkibiratossaurosOGEntityEntity>> SKIBIRATOSSAUROS_OG_ENTITY = register("skibiratossauros_og_entity",
			EntityType.Builder.<SkibiratossaurosOGEntityEntity>of(SkibiratossaurosOGEntityEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<MechaMimosaHackedEntity>> MECHA_MIMOSA_HACKED = register("mecha_mimosa_hacked",
			EntityType.Builder.<MechaMimosaHackedEntity>of(MechaMimosaHackedEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).fireImmune()

					.sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<LazerredEntity>> LAZERRED = register("lazerred",
			EntityType.Builder.<LazerredEntity>of(LazerredEntity::new, MobCategory.MISC).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).sized(0.5f, 0.5f));
	public static final DeferredHolder<EntityType<?>, EntityType<ToxicBGPlayerEntity>> TOXIC_BG_PLAYER = register("toxic_bg_player",
			EntityType.Builder.<ToxicBGPlayerEntity>of(ToxicBGPlayerEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.ridingOffset(-0.6f).sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<SkibiratozillaEvoluidoEntity>> SKIBIRATOZILLA_EVOLUIDO = register("skibiratozilla_evoluido",
			EntityType.Builder.<SkibiratozillaEvoluidoEntity>of(SkibiratozillaEvoluidoEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(120).setUpdateInterval(3).fireImmune()

					.sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<GokuMUIEntity>> GOKU_MUI = register("goku_mui",
			EntityType.Builder.<GokuMUIEntity>of(GokuMUIEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).fireImmune().ridingOffset(-0.6f).sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<AdultGargantuanLeviathanTamedEntity>> ADULT_GARGANTUAN_LEVIATHAN_TAMED = register("adult_gargantuan_leviathan_tamed",
			EntityType.Builder.<AdultGargantuanLeviathanTamedEntity>of(AdultGargantuanLeviathanTamedEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).fireImmune()

					.sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<PedroEntity>> PEDRO = register("pedro",
			EntityType.Builder.<PedroEntity>of(PedroEntity::new, MobCategory.CREATURE).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.ridingOffset(-0.6f).sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<MultiMimosaEntity>> MULTI_MIMOSA = register("multi_mimosa",
			EntityType.Builder.<MultiMimosaEntity>of(MultiMimosaEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<ExeEntity>> EXE = register("exe", EntityType.Builder.<ExeEntity>of(ExeEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

			.ridingOffset(-0.6f).sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<PedroexeEntity>> PEDROEXE = register("pedroexe",
			EntityType.Builder.<PedroexeEntity>of(PedroexeEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).fireImmune().ridingOffset(-0.6f).sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<GojoEntity>> GOJO = register("gojo",
			EntityType.Builder.<GojoEntity>of(GojoEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.ridingOffset(-0.6f).sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<SukunaEntity>> SUKUNA = register("sukuna",
			EntityType.Builder.<SukunaEntity>of(SukunaEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.ridingOffset(-0.6f).sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<TojiFushiguroEntity>> TOJI_FUSHIGURO = register("toji_fushiguro",
			EntityType.Builder.<TojiFushiguroEntity>of(TojiFushiguroEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.ridingOffset(-0.6f).sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<GojoHonoredEntity>> GOJO_HONORED = register("gojo_honored",
			EntityType.Builder.<GojoHonoredEntity>of(GojoHonoredEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.ridingOffset(-0.6f).sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<TamedCreeperEntity>> TAMED_CREEPER = register("tamed_creeper",
			EntityType.Builder.<TamedCreeperEntity>of(TamedCreeperEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.sized(0.6f, 1.7f));
	public static final DeferredHolder<EntityType<?>, EntityType<TamedCreeperSaddledEntity>> TAMED_CREEPER_SADDLED = register("tamed_creeper_saddled",
			EntityType.Builder.<TamedCreeperSaddledEntity>of(TamedCreeperSaddledEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.sized(0.6f, 1.7f));
	public static final DeferredHolder<EntityType<?>, EntityType<DrownedKingEntity>> DROWNED_KING = register("drowned_king",
			EntityType.Builder.<DrownedKingEntity>of(DrownedKingEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.ridingOffset(-0.6f).sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<InvincibleEntity>> INVINCIBLE = register("invincible",
			EntityType.Builder.<InvincibleEntity>of(InvincibleEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.ridingOffset(-0.6f).sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<InfectedVillagerEntity>> INFECTED_VILLAGER = register("infected_villager",
			EntityType.Builder.<InfectedVillagerEntity>of(InfectedVillagerEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<MegafireballEntity>> MEGAFIREBALL = register("megafireball",
			EntityType.Builder.<MegafireballEntity>of(MegafireballEntity::new, MobCategory.MISC).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).sized(0.5f, 0.5f));
	public static final DeferredHolder<EntityType<?>, EntityType<MegaghastEntity>> MEGAGHAST = register("megaghast",
			EntityType.Builder.<MegaghastEntity>of(MegaghastEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).fireImmune()

					.sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<AmigoEntity>> AMIGO = register("amigo",
			EntityType.Builder.<AmigoEntity>of(AmigoEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.ridingOffset(-0.6f).sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<TimeguardianEntity>> TIMEGUARDIAN = register("timeguardian",
			EntityType.Builder.<TimeguardianEntity>of(TimeguardianEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).fireImmune().ridingOffset(-0.6f).sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<SeuLobatosSubspaceFormEntity>> SEU_LOBATOS_SUBSPACE_FORM = register("seu_lobatos_subspace_form",
			EntityType.Builder.<SeuLobatosSubspaceFormEntity>of(SeuLobatosSubspaceFormEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(200).setUpdateInterval(3)

					.ridingOffset(-0.6f).sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<SubspaceProjectileLobatalEntity>> SUBSPACE_PROJECTILE_LOBATAL = register("subspace_projectile_lobatal",
			EntityType.Builder.<SubspaceProjectileLobatalEntity>of(SubspaceProjectileLobatalEntity::new, MobCategory.MISC).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).sized(0.5f, 0.5f));
	public static final DeferredHolder<EntityType<?>, EntityType<BlackHoleEntityEntity>> BLACK_HOLE_ENTITY = register("black_hole_entity",
			EntityType.Builder.<BlackHoleEntityEntity>of(BlackHoleEntityEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).fireImmune().ridingOffset(-0.6f).sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<GhastCargaEntity>> GHAST_CARGA = register("ghast_carga",
			EntityType.Builder.<GhastCargaEntity>of(GhastCargaEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).fireImmune()

					.sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<PapoilaEntity>> PAPOILA = register("papoila",
			EntityType.Builder.<PapoilaEntity>of(PapoilaEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<HomelanderEntity>> HOMELANDER = register("homelander",
			EntityType.Builder.<HomelanderEntity>of(HomelanderEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.ridingOffset(-0.6f).sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<CoolkiddEntity>> COOLKIDD = register("coolkidd",
			EntityType.Builder.<CoolkiddEntity>of(CoolkiddEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).fireImmune().ridingOffset(-0.6f).sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<AlienEntity>> ALIEN = register("alien",
			EntityType.Builder.<AlienEntity>of(AlienEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.ridingOffset(-0.6f).sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<SkibidisoldierPatinhasEntity>> SKIBIDISOLDIER_PATINHAS = register("skibidisoldier_patinhas",
			EntityType.Builder.<SkibidisoldierPatinhasEntity>of(SkibidisoldierPatinhasEntity::new, MobCategory.AMBIENT).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<SkibidusPatinhasEntity>> SKIBIDUS_PATINHAS = register("skibidus_patinhas",
			EntityType.Builder.<SkibidusPatinhasEntity>of(SkibidusPatinhasEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<PortaUgandaEntityEntity>> PORTA_UGANDA_ENTITY = register("porta_uganda_entity",
			EntityType.Builder.<PortaUgandaEntityEntity>of(PortaUgandaEntityEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).fireImmune().ridingOffset(-0.6f).sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<PortaUgandaPortalGunProjEntity>> PORTA_UGANDA_PORTAL_GUN_PROJ = register("porta_uganda_portal_gun_proj",
			EntityType.Builder.<PortaUgandaPortalGunProjEntity>of(PortaUgandaPortalGunProjEntity::new, MobCategory.MISC).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).sized(0.5f, 0.5f));
	public static final DeferredHolder<EntityType<?>, EntityType<V1Entity>> V_1 = register("v_1", EntityType.Builder.<V1Entity>of(V1Entity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

			.ridingOffset(-0.6f).sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<EarthmoverEntity>> EARTHMOVER = register("earthmover",
			EntityType.Builder.<EarthmoverEntity>of(EarthmoverEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(500).setUpdateInterval(3).fireImmune()

					.sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<ToupeiraEntity>> TOUPEIRA = register("toupeira",
			EntityType.Builder.<ToupeiraEntity>of(ToupeiraEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).fireImmune()

					.sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<NigersaurusEntity>> NIGERSAURUS = register("nigersaurus",
			EntityType.Builder.<NigersaurusEntity>of(NigersaurusEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<DiasEntity>> DIAS = register("dias",
			EntityType.Builder.<DiasEntity>of(DiasEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.ridingOffset(-0.6f).sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<CoinMarksmanEntityEntity>> COIN_MARKSMAN_ENTITY = register("coin_marksman_entity",
			EntityType.Builder.<CoinMarksmanEntityEntity>of(CoinMarksmanEntityEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).fireImmune().ridingOffset(-0.6f).sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<DebugentityEntity>> DEBUGENTITY = register("debugentity",
			EntityType.Builder.<DebugentityEntity>of(DebugentityEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.ridingOffset(-0.6f).sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<SoildisplacerEntity>> SOILDISPLACER = register("soildisplacer",
			EntityType.Builder.<SoildisplacerEntity>of(SoildisplacerEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).fireImmune()

					.sized(1f, 1f));
	public static final DeferredHolder<EntityType<?>, EntityType<TungTungSahurEntity>> TUNG_TUNG_SAHUR = register("tung_tung_sahur",
			EntityType.Builder.<TungTungSahurEntity>of(TungTungSahurEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<PiercerRevolverProjEntity>> PIERCER_REVOLVER_PROJ = register("piercer_revolver_proj",
			EntityType.Builder.<PiercerRevolverProjEntity>of(PiercerRevolverProjEntity::new, MobCategory.MISC).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).sized(0.5f, 0.5f));
	public static final DeferredHolder<EntityType<?>, EntityType<CashProjEntity>> CASH_PROJ = register("cash_proj",
			EntityType.Builder.<CashProjEntity>of(CashProjEntity::new, MobCategory.MISC).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).sized(0.5f, 0.5f));
	public static final DeferredHolder<EntityType<?>, EntityType<Benicio10Entity>> BENICIO_10 = register("benicio_10",
			EntityType.Builder.<Benicio10Entity>of(Benicio10Entity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.ridingOffset(-0.6f).sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<AlienXVideosEntity>> ALIEN_X_VIDEOS = register("alien_x_videos",
			EntityType.Builder.<AlienXVideosEntity>of(AlienXVideosEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).fireImmune().ridingOffset(-0.6f).sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<MendigoEntity>> MENDIGO = register("mendigo",
			EntityType.Builder.<MendigoEntity>of(MendigoEntity::new, MobCategory.CREATURE).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.ridingOffset(-0.6f).sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<BenBostaEntity>> BEN_BOSTA = register("ben_bosta",
			EntityType.Builder.<BenBostaEntity>of(BenBostaEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.ridingOffset(-0.6f).sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<UltraAlienXVideosEntity>> ULTRA_ALIEN_X_VIDEOS = register("ultra_alien_x_videos",
			EntityType.Builder.<UltraAlienXVideosEntity>of(UltraAlienXVideosEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).fireImmune().ridingOffset(-0.6f).sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<SealingPrisonEntityEntity>> SEALING_PRISON_ENTITY = register("sealing_prison_entity",
			EntityType.Builder.<SealingPrisonEntityEntity>of(SealingPrisonEntityEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).fireImmune()

					.sized(1.3f, 1.3f));
	public static final DeferredHolder<EntityType<?>, EntityType<WallyWestEntity>> WALLY_WEST = register("wally_west",
			EntityType.Builder.<WallyWestEntity>of(WallyWestEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).fireImmune().ridingOffset(-0.6f).sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<DarkFountainMainEntity>> DARK_FOUNTAIN_MAIN = register("dark_fountain_main",
			EntityType.Builder.<DarkFountainMainEntity>of(DarkFountainMainEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).fireImmune().ridingOffset(-0.6f).sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<NuggyGunProjEntity>> NUGGY_GUN_PROJ = register("nuggy_gun_proj",
			EntityType.Builder.<NuggyGunProjEntity>of(NuggyGunProjEntity::new, MobCategory.MISC).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).sized(0.5f, 0.5f));
	public static final DeferredHolder<EntityType<?>, EntityType<BewilderbeastEntity>> BEWILDERBEAST = register("bewilderbeast",
			EntityType.Builder.<BewilderbeastEntity>of(BewilderbeastEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).fireImmune()

					.sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<BabyBewilderbeastEntity>> BABY_BEWILDERBEAST = register("baby_bewilderbeast",
			EntityType.Builder.<BabyBewilderbeastEntity>of(BabyBewilderbeastEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).fireImmune()

					.sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<LarvaEntity>> LARVA = register("larva",
			EntityType.Builder.<LarvaEntity>of(LarvaEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<NigerdragonEntity>> NIGERDRAGON = register("nigerdragon",
			EntityType.Builder.<NigerdragonEntity>of(NigerdragonEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).fireImmune()

					.sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<JoseTotoyEntity>> JOSE_TOTOY = register("jose_totoy",
			EntityType.Builder.<JoseTotoyEntity>of(JoseTotoyEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<FranjinhaFinalEntity>> FRANJINHA_FINAL = register("franjinha_final",
			EntityType.Builder.<FranjinhaFinalEntity>of(FranjinhaFinalEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(120).setUpdateInterval(3).fireImmune().ridingOffset(-0.6f).sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<EnaldoEntity>> ENALDO = register("enaldo",
			EntityType.Builder.<EnaldoEntity>of(EnaldoEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.ridingOffset(-0.6f).sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<FranjinhaAttackerRobotEntity>> FRANJINHA_ATTACKER_ROBOT = register("franjinha_attacker_robot", EntityType.Builder
			.<FranjinhaAttackerRobotEntity>of(FranjinhaAttackerRobotEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(120).setUpdateInterval(3).fireImmune().ridingOffset(-0.6f).sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<BlackHoleProjEntity>> BLACK_HOLE_PROJ = register("black_hole_proj",
			EntityType.Builder.<BlackHoleProjEntity>of(BlackHoleProjEntity::new, MobCategory.MISC).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).sized(0.5f, 0.5f));
	public static final DeferredHolder<EntityType<?>, EntityType<SirenheadEntity>> SIRENHEAD = register("sirenhead",
			EntityType.Builder.<SirenheadEntity>of(SirenheadEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<TrueLobatalShotgunProjectileEntity>> TRUE_LOBATAL_SHOTGUN_PROJECTILE = register("true_lobatal_shotgun_projectile",
			EntityType.Builder.<TrueLobatalShotgunProjectileEntity>of(TrueLobatalShotgunProjectileEntity::new, MobCategory.MISC).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).sized(0.5f, 0.5f));

	// Start of user code block custom entities
	// End of user code block custom entities
	private static <T extends Entity> DeferredHolder<EntityType<?>, EntityType<T>> register(String registryname, EntityType.Builder<T> entityTypeBuilder) {
		return REGISTRY.register(registryname, () -> (EntityType<T>) entityTypeBuilder.build(ResourceKey.create(Registries.ENTITY_TYPE, ResourceLocation.fromNamespaceAndPath(SeuLobatosMod.MODID, registryname))));
	}

	@SubscribeEvent(priority = EventPriority.HIGHEST)
	public static void registerCapabilities(RegisterCapabilitiesEvent event) {
		event.registerEntity(Capabilities.ItemHandler.ENTITY, MEGAFONE.get(), (living, context) -> living.getCombinedInventory());
		event.registerEntity(Capabilities.ItemHandler.ENTITY, GHAST_CARGA.get(), (living, context) -> living.getCombinedInventory());
	}

	@SubscribeEvent
	public static void init(RegisterSpawnPlacementsEvent event) {
		SkibidusEntity.init(event);
		TioPatinhasEntity.init(event);
		PatinhasEntity.init(event);
		SeuLobatosEntity.init(event);
		SkibidusbravoEntity.init(event);
		SkibidiZillaEntity.init(event);
		OlharSugadorEntity.init(event);
		TigreEntity.init(event);
		TigrinhoEntity.init(event);
		SkibidiFlashEntity.init(event);
		Camman18Entity.init(event);
		AthosEntity.init(event);
		SeulobatosawakenEntity.init(event);
		SeuLobatosTrueFormEntity.init(event);
		TioPatinhasAwakenedEntity.init(event);
		SkibidiMetralhadorEntity.init(event);
		WitheeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeerEntity.init(event);
		SkibidisoldierEntity.init(event);
		SkibidiSoldierSniperEntity.init(event);
		SkibidiSoldierShotgunEntity.init(event);
		NPCwithAREntity.init(event);
		NPCwithSniperEntity.init(event);
		NPCwithShotgunEntity.init(event);
		SeuLobatosComShotgunEntity.init(event);
		AmogusEntity.init(event);
		SeuLobatosComArmaduraEntity.init(event);
		SkibiratossarosSupremoEntity.init(event);
		SquidwardEntity.init(event);
		MRBEASTEntity.init(event);
		ShrekEntity.init(event);
		CaseOhEntity.init(event);
		SkibidiCatEntity.init(event);
		FranjinhaEntity.init(event);
		PewdiepieEntity.init(event);
		TurretEntity.init(event);
		TurrettamedEntity.init(event);
		PosteveEntity.init(event);
		PobossEntity.init(event);
		FadaDoDenteEntity.init(event);
		MechaLobatoEntity.init(event);
		LiquidodragonEntity.init(event);
		SuperliquidodragonEntity.init(event);
		LiquidoslimeEntity.init(event);
		SuperliquidoslimeEntity.init(event);
		PatinhasmecanizadoEntity.init(event);
		SeuLobatosMecanizadorEntity.init(event);
		FranjinharobotizadoEntity.init(event);
		MechaLobatoDestroyModeEntity.init(event);
		FrangusEntity.init(event);
		FrangusrobotizadoEntity.init(event);
		MechaTioPatinhasEntity.init(event);
		MechatiopatinhasawakenedEntity.init(event);
		TioPatinhasCapitalismoTotalizadoEntity.init(event);
		TratorEntity.init(event);
		GalinhametralhadoraEntity.init(event);
		VacatiradoraEntity.init(event);
		HerobrineEntity.init(event);
		SeuLobatosFinalFormEntity.init(event);
		ApocalipitocloneEntity.init(event);
		CameraBBBEntity.init(event);
		ObamaEntity.init(event);
		SkibifiZillaSuperCarregadoEntity.init(event);
		SkibidiZillaThermoEntity.init(event);
		MahoragaEntity.init(event);
		TankEntity.init(event);
		MoradordaestoniaEntity.init(event);
		EstonianknightEntity.init(event);
		EstonianknightheavyEntity.init(event);
		EstoniankingEntity.init(event);
		OGcreeperEntity.init(event);
		SkibidusUltimatusEntity.init(event);
		AxoloteippublicoEntity.init(event);
		WhiteendermanEntity.init(event);
		CreepertrabalhadorEntity.init(event);
		BobEntity.init(event);
		MegafoneEntity.init(event);
		NuclearmushroomEntity.init(event);
		SkibiratossauroEntity.init(event);
		SkibidicyclopEntity.init(event);
		Birchman18Entity.init(event);
		VsauceEntity.init(event);
		BabyskibiratossaurosEntity.init(event);
		SkibiratozillaEntity.init(event);
		BabyskibiratozillaEntity.init(event);
		TioPatinhasPobreEntity.init(event);
		MonstrodashopeeEntity.init(event);
		MonstrodashopeevariationEntity.init(event);
		ApocalipitocloneplayersummonedEntity.init(event);
		ShopeebossEntity.init(event);
		ScarylarryEntity.init(event);
		MissileEntity.init(event);
		Mechavillagermk1Entity.init(event);
		KhaosejuerraEntity.init(event);
		CrabilhoEntity.init(event);
		CrabEntity.init(event);
		SeusebastiaoEntity.init(event);
		ChifrusEntity.init(event);
		TristezaEntity.init(event);
		SenseiEntity.init(event);
		EstuantesenseiEntity.init(event);
		WorstSquidwardEntity.init(event);
		GiggleEntity.init(event);
		ScreechEntity.init(event);
		SeekEntity.init(event);
		GrumbleEntity.init(event);
		FigureEntity.init(event);
		RafaelEntity.init(event);
		BicicletarafaelEntity.init(event);
		BicicletarafaelrapidaEntity.init(event);
		ProblemsEntity.init(event);
		CaracltEntity.init(event);
		JoaozinhoEntity.init(event);
		JoaoEntity.init(event);
		SansEntity.init(event);
		Sansphase2Entity.init(event);
		CharaEntity.init(event);
		FriskEntity.init(event);
		FloweyEntity.init(event);
		CloverEntity.init(event);
		CebolinhaEntity.init(event);
		PillagergunnerEntity.init(event);
		CopEntity.init(event);
		InfectedsteveEntity.init(event);
		EquistossomoevoluidobacteriaEntity.init(event);
		RushEntity.init(event);
		SearchlightsEntity.init(event);
		CuriosgeorgeEntity.init(event);
		PorcusEntity.init(event);
		StrongestmimosaEntity.init(event);
		ZeusEntity.init(event);
		YujiitadoriEntity.init(event);
		GokuEntity.init(event);
		GargantuanLeviathanBabyEntity.init(event);
		TamedBabyGargantuanLeviathanEntity.init(event);
		ClebinhopreawakeningEntity.init(event);
		GargantuanLeviathanJuvenileEntity.init(event);
		TamedGargantuanJuvenileEntity.init(event);
		ClebinhoEntity.init(event);
		SearchlightsBabyEntity.init(event);
		KhaosejuerraawakEntity.init(event);
		CaraquegastaasteclasEntity.init(event);
		EleiraparaseuipaguaEntity.init(event);
		GokuUIEntity.init(event);
		Mant776Entity.init(event);
		SeuLobatosGodFormEntity.init(event);
		SkibidizillaEvoluidoEntity.init(event);
		AdultGargantuanLeviathanEntity.init(event);
		MechaMimosaEntity.init(event);
		SkibiratossaurosOGEntityEntity.init(event);
		MechaMimosaHackedEntity.init(event);
		ToxicBGPlayerEntity.init(event);
		SkibiratozillaEvoluidoEntity.init(event);
		GokuMUIEntity.init(event);
		AdultGargantuanLeviathanTamedEntity.init(event);
		PedroEntity.init(event);
		MultiMimosaEntity.init(event);
		ExeEntity.init(event);
		PedroexeEntity.init(event);
		GojoEntity.init(event);
		SukunaEntity.init(event);
		TojiFushiguroEntity.init(event);
		GojoHonoredEntity.init(event);
		TamedCreeperEntity.init(event);
		TamedCreeperSaddledEntity.init(event);
		DrownedKingEntity.init(event);
		InvincibleEntity.init(event);
		InfectedVillagerEntity.init(event);
		MegaghastEntity.init(event);
		AmigoEntity.init(event);
		TimeguardianEntity.init(event);
		SeuLobatosSubspaceFormEntity.init(event);
		BlackHoleEntityEntity.init(event);
		GhastCargaEntity.init(event);
		PapoilaEntity.init(event);
		HomelanderEntity.init(event);
		CoolkiddEntity.init(event);
		AlienEntity.init(event);
		SkibidisoldierPatinhasEntity.init(event);
		SkibidusPatinhasEntity.init(event);
		PortaUgandaEntityEntity.init(event);
		V1Entity.init(event);
		EarthmoverEntity.init(event);
		ToupeiraEntity.init(event);
		NigersaurusEntity.init(event);
		DiasEntity.init(event);
		CoinMarksmanEntityEntity.init(event);
		DebugentityEntity.init(event);
		SoildisplacerEntity.init(event);
		TungTungSahurEntity.init(event);
		Benicio10Entity.init(event);
		AlienXVideosEntity.init(event);
		MendigoEntity.init(event);
		BenBostaEntity.init(event);
		UltraAlienXVideosEntity.init(event);
		SealingPrisonEntityEntity.init(event);
		WallyWestEntity.init(event);
		DarkFountainMainEntity.init(event);
		BewilderbeastEntity.init(event);
		BabyBewilderbeastEntity.init(event);
		LarvaEntity.init(event);
		NigerdragonEntity.init(event);
		JoseTotoyEntity.init(event);
		FranjinhaFinalEntity.init(event);
		EnaldoEntity.init(event);
		FranjinhaAttackerRobotEntity.init(event);
		SirenheadEntity.init(event);
	}

	@SubscribeEvent
	public static void registerAttributes(EntityAttributeCreationEvent event) {
		event.put(SKIBIDUS.get(), SkibidusEntity.createAttributes().build());
		event.put(TIO_PATINHAS.get(), TioPatinhasEntity.createAttributes().build());
		event.put(PATINHAS.get(), PatinhasEntity.createAttributes().build());
		event.put(SEU_LOBATOS.get(), SeuLobatosEntity.createAttributes().build());
		event.put(SKIBIDUSBRAVO.get(), SkibidusbravoEntity.createAttributes().build());
		event.put(SKIBIDI_ZILLA.get(), SkibidiZillaEntity.createAttributes().build());
		event.put(OLHAR_SUGADOR.get(), OlharSugadorEntity.createAttributes().build());
		event.put(TIGRE.get(), TigreEntity.createAttributes().build());
		event.put(TIGRINHO.get(), TigrinhoEntity.createAttributes().build());
		event.put(SKIBIDI_FLASH.get(), SkibidiFlashEntity.createAttributes().build());
		event.put(CAMMAN_18.get(), Camman18Entity.createAttributes().build());
		event.put(ATHOS.get(), AthosEntity.createAttributes().build());
		event.put(SEULOBATOSAWAKEN.get(), SeulobatosawakenEntity.createAttributes().build());
		event.put(SEU_LOBATOS_TRUE_FORM.get(), SeuLobatosTrueFormEntity.createAttributes().build());
		event.put(TIO_PATINHAS_AWAKENED.get(), TioPatinhasAwakenedEntity.createAttributes().build());
		event.put(SKIBIDI_METRALHADOR.get(), SkibidiMetralhadorEntity.createAttributes().build());
		event.put(WITHEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEER.get(),
				WitheeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeerEntity.createAttributes().build());
		event.put(SKIBIDISOLDIER.get(), SkibidisoldierEntity.createAttributes().build());
		event.put(SKIBIDI_SOLDIER_SNIPER.get(), SkibidiSoldierSniperEntity.createAttributes().build());
		event.put(SKIBIDI_SOLDIER_SHOTGUN.get(), SkibidiSoldierShotgunEntity.createAttributes().build());
		event.put(NP_CWITH_AR.get(), NPCwithAREntity.createAttributes().build());
		event.put(NP_CWITH_SNIPER.get(), NPCwithSniperEntity.createAttributes().build());
		event.put(NP_CWITH_SHOTGUN.get(), NPCwithShotgunEntity.createAttributes().build());
		event.put(SEU_LOBATOS_COM_SHOTGUN.get(), SeuLobatosComShotgunEntity.createAttributes().build());
		event.put(AMOGUS.get(), AmogusEntity.createAttributes().build());
		event.put(SEU_LOBATOS_COM_ARMADURA.get(), SeuLobatosComArmaduraEntity.createAttributes().build());
		event.put(SKIBIRATOSSAROS_SUPREMO.get(), SkibiratossarosSupremoEntity.createAttributes().build());
		event.put(SQUIDWARD.get(), SquidwardEntity.createAttributes().build());
		event.put(MRBEAST.get(), MRBEASTEntity.createAttributes().build());
		event.put(SHREK.get(), ShrekEntity.createAttributes().build());
		event.put(CASE_OH.get(), CaseOhEntity.createAttributes().build());
		event.put(SKIBIDI_CAT.get(), SkibidiCatEntity.createAttributes().build());
		event.put(FRANJINHA.get(), FranjinhaEntity.createAttributes().build());
		event.put(PEWDIEPIE.get(), PewdiepieEntity.createAttributes().build());
		event.put(TURRET.get(), TurretEntity.createAttributes().build());
		event.put(TURRETTAMED.get(), TurrettamedEntity.createAttributes().build());
		event.put(POSTEVE.get(), PosteveEntity.createAttributes().build());
		event.put(POBOSS.get(), PobossEntity.createAttributes().build());
		event.put(FADA_DO_DENTE.get(), FadaDoDenteEntity.createAttributes().build());
		event.put(MECHA_LOBATO.get(), MechaLobatoEntity.createAttributes().build());
		event.put(LIQUIDODRAGON.get(), LiquidodragonEntity.createAttributes().build());
		event.put(SUPERLIQUIDODRAGON.get(), SuperliquidodragonEntity.createAttributes().build());
		event.put(LIQUIDOSLIME.get(), LiquidoslimeEntity.createAttributes().build());
		event.put(SUPERLIQUIDOSLIME.get(), SuperliquidoslimeEntity.createAttributes().build());
		event.put(PATINHASMECANIZADO.get(), PatinhasmecanizadoEntity.createAttributes().build());
		event.put(SEU_LOBATOS_MECANIZADOR.get(), SeuLobatosMecanizadorEntity.createAttributes().build());
		event.put(FRANJINHAROBOTIZADO.get(), FranjinharobotizadoEntity.createAttributes().build());
		event.put(MECHA_LOBATO_DESTROY_MODE.get(), MechaLobatoDestroyModeEntity.createAttributes().build());
		event.put(FRANGUS.get(), FrangusEntity.createAttributes().build());
		event.put(FRANGUSROBOTIZADO.get(), FrangusrobotizadoEntity.createAttributes().build());
		event.put(MECHA_TIO_PATINHAS.get(), MechaTioPatinhasEntity.createAttributes().build());
		event.put(MECHATIOPATINHASAWAKENED.get(), MechatiopatinhasawakenedEntity.createAttributes().build());
		event.put(TIO_PATINHAS_CAPITALISMO_TOTALIZADO.get(), TioPatinhasCapitalismoTotalizadoEntity.createAttributes().build());
		event.put(TRATOR.get(), TratorEntity.createAttributes().build());
		event.put(GALINHAMETRALHADORA.get(), GalinhametralhadoraEntity.createAttributes().build());
		event.put(VACATIRADORA.get(), VacatiradoraEntity.createAttributes().build());
		event.put(HEROBRINE.get(), HerobrineEntity.createAttributes().build());
		event.put(SEU_LOBATOS_FINAL_FORM.get(), SeuLobatosFinalFormEntity.createAttributes().build());
		event.put(APOCALIPITOCLONE.get(), ApocalipitocloneEntity.createAttributes().build());
		event.put(CAMERA_BBB.get(), CameraBBBEntity.createAttributes().build());
		event.put(OBAMA.get(), ObamaEntity.createAttributes().build());
		event.put(SKIBIFI_ZILLA_SUPER_CARREGADO.get(), SkibifiZillaSuperCarregadoEntity.createAttributes().build());
		event.put(SKIBIDI_ZILLA_THERMO.get(), SkibidiZillaThermoEntity.createAttributes().build());
		event.put(MAHORAGA.get(), MahoragaEntity.createAttributes().build());
		event.put(TANK.get(), TankEntity.createAttributes().build());
		event.put(MORADORDAESTONIA.get(), MoradordaestoniaEntity.createAttributes().build());
		event.put(ESTONIANKNIGHT.get(), EstonianknightEntity.createAttributes().build());
		event.put(ESTONIANKNIGHTHEAVY.get(), EstonianknightheavyEntity.createAttributes().build());
		event.put(ESTONIANKING.get(), EstoniankingEntity.createAttributes().build());
		event.put(O_GCREEPER.get(), OGcreeperEntity.createAttributes().build());
		event.put(SKIBIDUS_ULTIMATUS.get(), SkibidusUltimatusEntity.createAttributes().build());
		event.put(AXOLOTEIPPUBLICO.get(), AxoloteippublicoEntity.createAttributes().build());
		event.put(WHITEENDERMAN.get(), WhiteendermanEntity.createAttributes().build());
		event.put(CREEPERTRABALHADOR.get(), CreepertrabalhadorEntity.createAttributes().build());
		event.put(BOB.get(), BobEntity.createAttributes().build());
		event.put(MEGAFONE.get(), MegafoneEntity.createAttributes().build());
		event.put(NUCLEARMUSHROOM.get(), NuclearmushroomEntity.createAttributes().build());
		event.put(SKIBIRATOSSAURO.get(), SkibiratossauroEntity.createAttributes().build());
		event.put(SKIBIDICYCLOP.get(), SkibidicyclopEntity.createAttributes().build());
		event.put(BIRCHMAN_18.get(), Birchman18Entity.createAttributes().build());
		event.put(VSAUCE.get(), VsauceEntity.createAttributes().build());
		event.put(BABYSKIBIRATOSSAUROS.get(), BabyskibiratossaurosEntity.createAttributes().build());
		event.put(SKIBIRATOZILLA.get(), SkibiratozillaEntity.createAttributes().build());
		event.put(BABYSKIBIRATOZILLA.get(), BabyskibiratozillaEntity.createAttributes().build());
		event.put(TIO_PATINHAS_POBRE.get(), TioPatinhasPobreEntity.createAttributes().build());
		event.put(MONSTRODASHOPEE.get(), MonstrodashopeeEntity.createAttributes().build());
		event.put(MONSTRODASHOPEEVARIATION.get(), MonstrodashopeevariationEntity.createAttributes().build());
		event.put(APOCALIPITOCLONEPLAYERSUMMONED.get(), ApocalipitocloneplayersummonedEntity.createAttributes().build());
		event.put(SHOPEEBOSS.get(), ShopeebossEntity.createAttributes().build());
		event.put(SCARYLARRY.get(), ScarylarryEntity.createAttributes().build());
		event.put(MISSILE.get(), MissileEntity.createAttributes().build());
		event.put(MECHAVILLAGERMK_1.get(), Mechavillagermk1Entity.createAttributes().build());
		event.put(KHAOSEJUERRA.get(), KhaosejuerraEntity.createAttributes().build());
		event.put(CRABILHO.get(), CrabilhoEntity.createAttributes().build());
		event.put(CRAB.get(), CrabEntity.createAttributes().build());
		event.put(SEUSEBASTIAO.get(), SeusebastiaoEntity.createAttributes().build());
		event.put(CHIFRUS.get(), ChifrusEntity.createAttributes().build());
		event.put(TRISTEZA.get(), TristezaEntity.createAttributes().build());
		event.put(SENSEI.get(), SenseiEntity.createAttributes().build());
		event.put(ESTUANTESENSEI.get(), EstuantesenseiEntity.createAttributes().build());
		event.put(WORST_SQUIDWARD.get(), WorstSquidwardEntity.createAttributes().build());
		event.put(GIGGLE.get(), GiggleEntity.createAttributes().build());
		event.put(SCREECH.get(), ScreechEntity.createAttributes().build());
		event.put(SEEK.get(), SeekEntity.createAttributes().build());
		event.put(GRUMBLE.get(), GrumbleEntity.createAttributes().build());
		event.put(FIGURE.get(), FigureEntity.createAttributes().build());
		event.put(RAFAEL.get(), RafaelEntity.createAttributes().build());
		event.put(BICICLETARAFAEL.get(), BicicletarafaelEntity.createAttributes().build());
		event.put(BICICLETARAFAELRAPIDA.get(), BicicletarafaelrapidaEntity.createAttributes().build());
		event.put(PROBLEMS.get(), ProblemsEntity.createAttributes().build());
		event.put(CARACLT.get(), CaracltEntity.createAttributes().build());
		event.put(JOAOZINHO.get(), JoaozinhoEntity.createAttributes().build());
		event.put(JOAO.get(), JoaoEntity.createAttributes().build());
		event.put(SANS.get(), SansEntity.createAttributes().build());
		event.put(SANSPHASE_2.get(), Sansphase2Entity.createAttributes().build());
		event.put(CHARA.get(), CharaEntity.createAttributes().build());
		event.put(FRISK.get(), FriskEntity.createAttributes().build());
		event.put(FLOWEY.get(), FloweyEntity.createAttributes().build());
		event.put(CLOVER.get(), CloverEntity.createAttributes().build());
		event.put(CEBOLINHA.get(), CebolinhaEntity.createAttributes().build());
		event.put(PILLAGERGUNNER.get(), PillagergunnerEntity.createAttributes().build());
		event.put(COP.get(), CopEntity.createAttributes().build());
		event.put(INFECTEDSTEVE.get(), InfectedsteveEntity.createAttributes().build());
		event.put(EQUISTOSSOMOEVOLUIDOBACTERIA.get(), EquistossomoevoluidobacteriaEntity.createAttributes().build());
		event.put(RUSH.get(), RushEntity.createAttributes().build());
		event.put(SEARCHLIGHTS.get(), SearchlightsEntity.createAttributes().build());
		event.put(CURIOSGEORGE.get(), CuriosgeorgeEntity.createAttributes().build());
		event.put(PORCUS.get(), PorcusEntity.createAttributes().build());
		event.put(STRONGESTMIMOSA.get(), StrongestmimosaEntity.createAttributes().build());
		event.put(ZEUS.get(), ZeusEntity.createAttributes().build());
		event.put(YUJIITADORI.get(), YujiitadoriEntity.createAttributes().build());
		event.put(GOKU.get(), GokuEntity.createAttributes().build());
		event.put(GARGANTUAN_LEVIATHAN_BABY.get(), GargantuanLeviathanBabyEntity.createAttributes().build());
		event.put(TAMED_BABY_GARGANTUAN_LEVIATHAN.get(), TamedBabyGargantuanLeviathanEntity.createAttributes().build());
		event.put(CLEBINHOPREAWAKENING.get(), ClebinhopreawakeningEntity.createAttributes().build());
		event.put(GARGANTUAN_LEVIATHAN_JUVENILE.get(), GargantuanLeviathanJuvenileEntity.createAttributes().build());
		event.put(TAMED_GARGANTUAN_JUVENILE.get(), TamedGargantuanJuvenileEntity.createAttributes().build());
		event.put(CLEBINHO.get(), ClebinhoEntity.createAttributes().build());
		event.put(SEARCHLIGHTS_BABY.get(), SearchlightsBabyEntity.createAttributes().build());
		event.put(KHAOSEJUERRAAWAK.get(), KhaosejuerraawakEntity.createAttributes().build());
		event.put(CARAQUEGASTAASTECLAS.get(), CaraquegastaasteclasEntity.createAttributes().build());
		event.put(ELEIRAPARASEUIPAGUA.get(), EleiraparaseuipaguaEntity.createAttributes().build());
		event.put(GOKU_UI.get(), GokuUIEntity.createAttributes().build());
		event.put(MANT_776.get(), Mant776Entity.createAttributes().build());
		event.put(SEU_LOBATOS_GOD_FORM.get(), SeuLobatosGodFormEntity.createAttributes().build());
		event.put(SKIBIDIZILLA_EVOLUIDO.get(), SkibidizillaEvoluidoEntity.createAttributes().build());
		event.put(ADULT_GARGANTUAN_LEVIATHAN.get(), AdultGargantuanLeviathanEntity.createAttributes().build());
		event.put(MECHA_MIMOSA.get(), MechaMimosaEntity.createAttributes().build());
		event.put(SKIBIRATOSSAUROS_OG_ENTITY.get(), SkibiratossaurosOGEntityEntity.createAttributes().build());
		event.put(MECHA_MIMOSA_HACKED.get(), MechaMimosaHackedEntity.createAttributes().build());
		event.put(TOXIC_BG_PLAYER.get(), ToxicBGPlayerEntity.createAttributes().build());
		event.put(SKIBIRATOZILLA_EVOLUIDO.get(), SkibiratozillaEvoluidoEntity.createAttributes().build());
		event.put(GOKU_MUI.get(), GokuMUIEntity.createAttributes().build());
		event.put(ADULT_GARGANTUAN_LEVIATHAN_TAMED.get(), AdultGargantuanLeviathanTamedEntity.createAttributes().build());
		event.put(PEDRO.get(), PedroEntity.createAttributes().build());
		event.put(MULTI_MIMOSA.get(), MultiMimosaEntity.createAttributes().build());
		event.put(EXE.get(), ExeEntity.createAttributes().build());
		event.put(PEDROEXE.get(), PedroexeEntity.createAttributes().build());
		event.put(GOJO.get(), GojoEntity.createAttributes().build());
		event.put(SUKUNA.get(), SukunaEntity.createAttributes().build());
		event.put(TOJI_FUSHIGURO.get(), TojiFushiguroEntity.createAttributes().build());
		event.put(GOJO_HONORED.get(), GojoHonoredEntity.createAttributes().build());
		event.put(TAMED_CREEPER.get(), TamedCreeperEntity.createAttributes().build());
		event.put(TAMED_CREEPER_SADDLED.get(), TamedCreeperSaddledEntity.createAttributes().build());
		event.put(DROWNED_KING.get(), DrownedKingEntity.createAttributes().build());
		event.put(INVINCIBLE.get(), InvincibleEntity.createAttributes().build());
		event.put(INFECTED_VILLAGER.get(), InfectedVillagerEntity.createAttributes().build());
		event.put(MEGAGHAST.get(), MegaghastEntity.createAttributes().build());
		event.put(AMIGO.get(), AmigoEntity.createAttributes().build());
		event.put(TIMEGUARDIAN.get(), TimeguardianEntity.createAttributes().build());
		event.put(SEU_LOBATOS_SUBSPACE_FORM.get(), SeuLobatosSubspaceFormEntity.createAttributes().build());
		event.put(BLACK_HOLE_ENTITY.get(), BlackHoleEntityEntity.createAttributes().build());
		event.put(GHAST_CARGA.get(), GhastCargaEntity.createAttributes().build());
		event.put(PAPOILA.get(), PapoilaEntity.createAttributes().build());
		event.put(HOMELANDER.get(), HomelanderEntity.createAttributes().build());
		event.put(COOLKIDD.get(), CoolkiddEntity.createAttributes().build());
		event.put(ALIEN.get(), AlienEntity.createAttributes().build());
		event.put(SKIBIDISOLDIER_PATINHAS.get(), SkibidisoldierPatinhasEntity.createAttributes().build());
		event.put(SKIBIDUS_PATINHAS.get(), SkibidusPatinhasEntity.createAttributes().build());
		event.put(PORTA_UGANDA_ENTITY.get(), PortaUgandaEntityEntity.createAttributes().build());
		event.put(V_1.get(), V1Entity.createAttributes().build());
		event.put(EARTHMOVER.get(), EarthmoverEntity.createAttributes().build());
		event.put(TOUPEIRA.get(), ToupeiraEntity.createAttributes().build());
		event.put(NIGERSAURUS.get(), NigersaurusEntity.createAttributes().build());
		event.put(DIAS.get(), DiasEntity.createAttributes().build());
		event.put(COIN_MARKSMAN_ENTITY.get(), CoinMarksmanEntityEntity.createAttributes().build());
		event.put(DEBUGENTITY.get(), DebugentityEntity.createAttributes().build());
		event.put(SOILDISPLACER.get(), SoildisplacerEntity.createAttributes().build());
		event.put(TUNG_TUNG_SAHUR.get(), TungTungSahurEntity.createAttributes().build());
		event.put(BENICIO_10.get(), Benicio10Entity.createAttributes().build());
		event.put(ALIEN_X_VIDEOS.get(), AlienXVideosEntity.createAttributes().build());
		event.put(MENDIGO.get(), MendigoEntity.createAttributes().build());
		event.put(BEN_BOSTA.get(), BenBostaEntity.createAttributes().build());
		event.put(ULTRA_ALIEN_X_VIDEOS.get(), UltraAlienXVideosEntity.createAttributes().build());
		event.put(SEALING_PRISON_ENTITY.get(), SealingPrisonEntityEntity.createAttributes().build());
		event.put(WALLY_WEST.get(), WallyWestEntity.createAttributes().build());
		event.put(DARK_FOUNTAIN_MAIN.get(), DarkFountainMainEntity.createAttributes().build());
		event.put(BEWILDERBEAST.get(), BewilderbeastEntity.createAttributes().build());
		event.put(BABY_BEWILDERBEAST.get(), BabyBewilderbeastEntity.createAttributes().build());
		event.put(LARVA.get(), LarvaEntity.createAttributes().build());
		event.put(NIGERDRAGON.get(), NigerdragonEntity.createAttributes().build());
		event.put(JOSE_TOTOY.get(), JoseTotoyEntity.createAttributes().build());
		event.put(FRANJINHA_FINAL.get(), FranjinhaFinalEntity.createAttributes().build());
		event.put(ENALDO.get(), EnaldoEntity.createAttributes().build());
		event.put(FRANJINHA_ATTACKER_ROBOT.get(), FranjinhaAttackerRobotEntity.createAttributes().build());
		event.put(SIRENHEAD.get(), SirenheadEntity.createAttributes().build());
	}
}