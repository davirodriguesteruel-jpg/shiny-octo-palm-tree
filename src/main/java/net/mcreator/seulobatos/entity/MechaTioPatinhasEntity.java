package net.mcreator.seulobatos.entity;

import net.neoforged.neoforge.event.entity.RegisterSpawnPlacementsEvent;
import net.neoforged.neoforge.common.NeoForgeMod;

import net.minecraft.world.phys.Vec3;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.Level;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.projectile.ThrownPotion;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.SpawnPlacementTypes;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.AreaEffectCloud;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.Difficulty;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.registries.BuiltInRegistries;

import net.mcreator.seulobatos.procedures.MechaTioPatinhasRightClickedOnEntityProcedure;
import net.mcreator.seulobatos.procedures.MechaTioPatinhasEntityDiesProcedure;
import net.mcreator.seulobatos.init.SeuLobatosModItems;
import net.mcreator.seulobatos.init.SeuLobatosModEntities;

public class MechaTioPatinhasEntity extends Monster {
	public MechaTioPatinhasEntity(EntityType<MechaTioPatinhasEntity> type, Level world) {
		super(type, world);
		xpReward = 10000;
		setNoAi(false);
		this.setItemSlot(EquipmentSlot.MAINHAND, new ItemStack(SeuLobatosModItems.ESPADACAPITALISTAFRANGUS.get()));
	}

	@Override
	protected void registerGoals() {
		super.registerGoals();
		this.goalSelector.addGoal(1, new MeleeAttackGoal(this, 1.2, false) {
			@Override
			protected boolean canPerformAttack(LivingEntity entity) {
				return this.isTimeToAttack() && this.mob.distanceToSqr(entity) < (this.mob.getBbWidth() * this.mob.getBbWidth() + entity.getBbWidth()) && this.mob.getSensing().hasLineOfSight(entity);
			}
		});
		this.targetSelector.addGoal(2, new NearestAttackableTargetGoal(this, SeuLobatosTrueFormEntity.class, false, false));
		this.targetSelector.addGoal(3, new NearestAttackableTargetGoal(this, SeulobatosawakenEntity.class, false, false));
		this.targetSelector.addGoal(4, new NearestAttackableTargetGoal(this, SeuLobatosEntity.class, false, false));
		this.targetSelector.addGoal(5, new NearestAttackableTargetGoal(this, FranjinharobotizadoEntity.class, false, false));
		this.targetSelector.addGoal(6, new NearestAttackableTargetGoal(this, FranjinhaEntity.class, false, false));
		this.targetSelector.addGoal(7, new NearestAttackableTargetGoal(this, MechaLobatoDestroyModeEntity.class, false, false));
		this.targetSelector.addGoal(8, new NearestAttackableTargetGoal(this, MechaLobatoEntity.class, false, false));
		this.targetSelector.addGoal(9, new NearestAttackableTargetGoal(this, SkibidiZillaEntity.class, false, false));
		this.targetSelector.addGoal(10, new NearestAttackableTargetGoal(this, SkibiratossauroEntity.class, false, false));
		this.targetSelector.addGoal(11, new NearestAttackableTargetGoal(this, SkibidiSoldierSniperEntity.class, false, false));
		this.targetSelector.addGoal(12, new NearestAttackableTargetGoal(this, SkibidiSoldierShotgunEntity.class, false, false));
		this.targetSelector.addGoal(13, new NearestAttackableTargetGoal(this, SkibidisoldierEntity.class, false, false));
		this.targetSelector.addGoal(14, new NearestAttackableTargetGoal(this, PatinhasmecanizadoEntity.class, false, false));
		this.targetSelector.addGoal(15, new NearestAttackableTargetGoal(this, SkibidiMetralhadorEntity.class, false, false));
		this.targetSelector.addGoal(16, new NearestAttackableTargetGoal(this, SkibidusbravoEntity.class, false, false));
		this.targetSelector.addGoal(17, new NearestAttackableTargetGoal(this, SkibidusEntity.class, false, false));
		this.targetSelector.addGoal(18, new NearestAttackableTargetGoal(this, Player.class, false, false));
		this.targetSelector.addGoal(19, new NearestAttackableTargetGoal(this, SkibidiMetralhadorEntity.class, false, false));
		this.targetSelector.addGoal(20, new NearestAttackableTargetGoal(this, ObamaEntity.class, false, false));
		this.goalSelector.addGoal(21, new RandomStrollGoal(this, 1));
		this.goalSelector.addGoal(22, new FloatGoal(this));
		this.goalSelector.addGoal(23, new RandomLookAroundGoal(this));
	}

	@Override
	public Vec3 getPassengerRidingPosition(Entity entity) {
		return super.getPassengerRidingPosition(entity).add(0, -0.35F, 0);
	}

	@Override
	public SoundEvent getAmbientSound() {
		return BuiltInRegistries.SOUND_EVENT.getValue(ResourceLocation.parse("entity.chicken.ambient"));
	}

	@Override
	public SoundEvent getHurtSound(DamageSource ds) {
		return BuiltInRegistries.SOUND_EVENT.getValue(ResourceLocation.parse("block.anvil.place"));
	}

	@Override
	public SoundEvent getDeathSound() {
		return BuiltInRegistries.SOUND_EVENT.getValue(ResourceLocation.parse("entity.generic.death"));
	}

	@Override
	public boolean hurtServer(ServerLevel level, DamageSource damagesource, float amount) {
		if (damagesource.is(DamageTypes.IN_FIRE))
			return false;
		if (damagesource.getDirectEntity() instanceof ThrownPotion || damagesource.getDirectEntity() instanceof AreaEffectCloud || damagesource.typeHolder().is(NeoForgeMod.POISON_DAMAGE))
			return false;
		if (damagesource.is(DamageTypes.DRAGON_BREATH))
			return false;
		return super.hurtServer(level, damagesource, amount);
	}

	@Override
	public boolean fireImmune() {
		return true;
	}

	@Override
	public void die(DamageSource source) {
		super.die(source);
		MechaTioPatinhasEntityDiesProcedure.execute(this.level(), this.getX(), this.getY(), this.getZ());
	}

	@Override
	public InteractionResult mobInteract(Player sourceentity, InteractionHand hand) {
		ItemStack itemstack = sourceentity.getItemInHand(hand);
		InteractionResult retval = InteractionResult.SUCCESS;
		super.mobInteract(sourceentity, hand);
		double x = this.getX();
		double y = this.getY();
		double z = this.getZ();
		Entity entity = this;
		Level world = this.level();

		MechaTioPatinhasRightClickedOnEntityProcedure.execute(world, x, y, z, sourceentity);
		return retval;
	}

	public static void init(RegisterSpawnPlacementsEvent event) {
		event.register(SeuLobatosModEntities.MECHA_TIO_PATINHAS.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
				(entityType, world, reason, pos, random) -> (world.getDifficulty() != Difficulty.PEACEFUL && Monster.isDarkEnoughToSpawn(world, pos, random) && Mob.checkMobSpawnRules(entityType, world, reason, pos, random)),
				RegisterSpawnPlacementsEvent.Operation.REPLACE);
	}

	public static AttributeSupplier.Builder createAttributes() {
		AttributeSupplier.Builder builder = Mob.createMobAttributes();
		builder = builder.add(Attributes.MOVEMENT_SPEED, 0.3);
		builder = builder.add(Attributes.MAX_HEALTH, 900);
		builder = builder.add(Attributes.ARMOR, 0);
		builder = builder.add(Attributes.ATTACK_DAMAGE, 100);
		builder = builder.add(Attributes.FOLLOW_RANGE, 16);
		builder = builder.add(Attributes.STEP_HEIGHT, 0.6);
		builder = builder.add(Attributes.KNOCKBACK_RESISTANCE, 0.5);
		builder = builder.add(Attributes.ATTACK_KNOCKBACK, 1.5);
		return builder;
	}
}