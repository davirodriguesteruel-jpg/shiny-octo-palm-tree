package net.mcreator.seulobatos.procedures;

import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.world.entity.LightningBolt;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.Entity;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.network.chat.Component;
import net.minecraft.core.BlockPos;

import net.mcreator.seulobatos.init.SeuLobatosModEntities;
import net.mcreator.seulobatos.entity.SkibifiZillaSuperCarregadoEntity;
import net.mcreator.seulobatos.entity.SkibidiZillaThermoEntity;
import net.mcreator.seulobatos.entity.SkibidiZillaEntity;

import java.util.Comparator;

public class Mant776OnEntityTickUpdateProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z) {
		{
			final Vec3 _center = new Vec3(x, y, z);
			for (Entity entityiterator : world.getEntitiesOfClass(Entity.class, new AABB(_center, _center).inflate(30 / 2d), e -> true).stream().sorted(Comparator.comparingDouble(_entcnd -> _entcnd.distanceToSqr(_center))).toList()) {
				if (entityiterator instanceof SkibidiZillaEntity || entityiterator instanceof SkibifiZillaSuperCarregadoEntity || entityiterator instanceof SkibidiZillaThermoEntity) {
					if (!world.isClientSide() && world.getServer() != null)
						world.getServer().getPlayerList().broadcastSystemMessage(Component.literal("Absorvendo a radia\u00E7\u00E3o que saia de mant, skibidzilla evoluiu para uma forma superior"), false);
					if (!entityiterator.level().isClientSide())
						entityiterator.discard();
					if (world instanceof ServerLevel _level) {
						Entity entityToSpawn = SeuLobatosModEntities.SKIBIDIZILLA_EVOLUIDO.get().spawn(_level, BlockPos.containing(entityiterator.getX(), entityiterator.getY(), entityiterator.getZ()), EntitySpawnReason.MOB_SUMMONED);
						if (entityToSpawn != null) {
							entityToSpawn.setDeltaMovement(0, 0, 0);
						}
					}
					for (int index0 = 0; index0 < 5; index0++) {
						if (world instanceof ServerLevel _level) {
							LightningBolt entityToSpawn = EntityType.LIGHTNING_BOLT.create(_level, EntitySpawnReason.TRIGGERED);
							entityToSpawn.moveTo(Vec3.atBottomCenterOf(BlockPos.containing(entityiterator.getX(), entityiterator.getY(), entityiterator.getZ())));;
							_level.addFreshEntity(entityToSpawn);
						}
					}
					if (world instanceof Level _level && !_level.isClientSide())
						_level.explode(null, (entityiterator.getX()), (entityiterator.getY()), (entityiterator.getZ()), 5, Level.ExplosionInteraction.TNT);
				}
			}
		}
	}
}