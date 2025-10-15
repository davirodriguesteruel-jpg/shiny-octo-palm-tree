package net.mcreator.seulobatos.entity;

import net.neoforged.neoforge.fluids.FluidType;
import net.neoforged.neoforge.event.entity.RegisterSpawnPlacementsEvent;
import net.neoforged.neoforge.common.NeoForgeMod;

import net.minecraft.world.level.pathfinder.PathType;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.Level;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.ai.navigation.WaterBoundPathNavigation;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.RandomSwimmingGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.control.MoveControl;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionHand;
import net.minecraft.util.Mth;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.network.chat.Component;
import net.minecraft.core.registries.BuiltInRegistries;

import net.mcreator.seulobatos.procedures.TamedBabyGargantuanLeviathanRightClickedOnEntityProcedure;

public class TamedBabyGargantuanLeviathanEntity extends Monster {
	public TamedBabyGargantuanLeviathanEntity(EntityType<TamedBabyGargantuanLeviathanEntity> type, Level world) {
		super(type, world);
		xpReward = 0;
		setNoAi(false);
		setCustomName(Component.literal("Gargantuan Leviathan Baby"));
		setCustomNameVisible(true);
		setPersistenceRequired();
		this.setPathfindingMalus(PathType.WATER, 0);
		this.moveControl = new MoveControl(this) {
			@Override
			public void tick() {
				if (TamedBabyGargantuanLeviathanEntity.this.isInWater())
					TamedBabyGargantuanLeviathanEntity.this.setDeltaMovement(TamedBabyGargantuanLeviathanEntity.this.getDeltaMovement().add(0, 0.005, 0));
				if (this.operation == MoveControl.Operation.MOVE_TO && !TamedBabyGargantuanLeviathanEntity.this.getNavigation().isDone()) {
					double dx = this.wantedX - TamedBabyGargantuanLeviathanEntity.this.getX();
					double dy = this.wantedY - TamedBabyGargantuanLeviathanEntity.this.getY();
					double dz = this.wantedZ - TamedBabyGargantuanLeviathanEntity.this.getZ();
					float f = (float) (Mth.atan2(dz, dx) * (double) (180 / Math.PI)) - 90;
					float f1 = (float) (this.speedModifier * TamedBabyGargantuanLeviathanEntity.this.getAttribute(Attributes.MOVEMENT_SPEED).getValue());
					TamedBabyGargantuanLeviathanEntity.this.setYRot(this.rotlerp(TamedBabyGargantuanLeviathanEntity.this.getYRot(), f, 10));
					TamedBabyGargantuanLeviathanEntity.this.yBodyRot = TamedBabyGargantuanLeviathanEntity.this.getYRot();
					TamedBabyGargantuanLeviathanEntity.this.yHeadRot = TamedBabyGargantuanLeviathanEntity.this.getYRot();
					if (TamedBabyGargantuanLeviathanEntity.this.isInWater()) {
						TamedBabyGargantuanLeviathanEntity.this.setSpeed((float) TamedBabyGargantuanLeviathanEntity.this.getAttribute(Attributes.MOVEMENT_SPEED).getValue());
						float f2 = -(float) (Mth.atan2(dy, (float) Math.sqrt(dx * dx + dz * dz)) * (180 / Math.PI));
						f2 = Mth.clamp(Mth.wrapDegrees(f2), -85, 85);
						TamedBabyGargantuanLeviathanEntity.this.setXRot(this.rotlerp(TamedBabyGargantuanLeviathanEntity.this.getXRot(), f2, 5));
						float f3 = Mth.cos(TamedBabyGargantuanLeviathanEntity.this.getXRot() * (float) (Math.PI / 180.0));
						TamedBabyGargantuanLeviathanEntity.this.setZza(f3 * f1);
						TamedBabyGargantuanLeviathanEntity.this.setYya((float) (f1 * dy));
					} else {
						TamedBabyGargantuanLeviathanEntity.this.setSpeed(f1 * 0.05F);
					}
				} else {
					TamedBabyGargantuanLeviathanEntity.this.setSpeed(0);
					TamedBabyGargantuanLeviathanEntity.this.setYya(0);
					TamedBabyGargantuanLeviathanEntity.this.setZza(0);
				}
			}
		};
	}

	@Override
	protected PathNavigation createNavigation(Level world) {
		return new WaterBoundPathNavigation(this, world);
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
		this.targetSelector.addGoal(2, new HurtByTargetGoal(this));
		this.goalSelector.addGoal(3, new RandomSwimmingGoal(this, 20, 40));
		this.targetSelector.addGoal(4, new NearestAttackableTargetGoal(this, SearchlightsBabyEntity.class, false, false));
		this.targetSelector.addGoal(5, new NearestAttackableTargetGoal(this, SearchlightsEntity.class, false, false));
	}

	@Override
	public boolean removeWhenFarAway(double distanceToClosestPlayer) {
		return false;
	}

	@Override
	public SoundEvent getAmbientSound() {
		return BuiltInRegistries.SOUND_EVENT.getValue(ResourceLocation.parse("seu_lobatos:baby_garg_roar"));
	}

	@Override
	public SoundEvent getHurtSound(DamageSource ds) {
		return BuiltInRegistries.SOUND_EVENT.getValue(ResourceLocation.parse("entity.tropical_fish.hurt"));
	}

	@Override
	public SoundEvent getDeathSound() {
		return BuiltInRegistries.SOUND_EVENT.getValue(ResourceLocation.parse("seu_lobatos:baby_garg_roar"));
	}

	@Override
	public boolean hurtServer(ServerLevel level, DamageSource damagesource, float amount) {
		if (damagesource.is(DamageTypes.DROWN))
			return false;
		return super.hurtServer(level, damagesource, amount);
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

		TamedBabyGargantuanLeviathanRightClickedOnEntityProcedure.execute(world, x, y, z, entity, sourceentity);
		return retval;
	}

	@Override
	public boolean checkSpawnObstruction(LevelReader world) {
		return world.isUnobstructed(this);
	}

	@Override
	public boolean canDrownInFluidType(FluidType type) {
		double x = this.getX();
		double y = this.getY();
		double z = this.getZ();
		Level world = this.level();
		Entity entity = this;
		return false;
	}

	@Override
	public boolean isPushedByFluid() {
		double x = this.getX();
		double y = this.getY();
		double z = this.getZ();
		Level world = this.level();
		Entity entity = this;
		return false;
	}

	public static void init(RegisterSpawnPlacementsEvent event) {
	}

	public static AttributeSupplier.Builder createAttributes() {
		AttributeSupplier.Builder builder = Mob.createMobAttributes();
		builder = builder.add(Attributes.MOVEMENT_SPEED, 4);
		builder = builder.add(Attributes.MAX_HEALTH, 500);
		builder = builder.add(Attributes.ARMOR, 0);
		builder = builder.add(Attributes.ATTACK_DAMAGE, 50);
		builder = builder.add(Attributes.FOLLOW_RANGE, 16);
		builder = builder.add(Attributes.STEP_HEIGHT, 0.6);
		builder = builder.add(Attributes.KNOCKBACK_RESISTANCE, 1);
		builder = builder.add(Attributes.ATTACK_KNOCKBACK, 3);
		builder = builder.add(NeoForgeMod.SWIM_SPEED, 4);
		return builder;
	}
}