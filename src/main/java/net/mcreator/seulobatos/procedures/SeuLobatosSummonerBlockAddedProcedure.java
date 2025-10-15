package net.mcreator.seulobatos.procedures;

import net.minecraft.world.phys.Vec3;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.LightningBolt;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.Entity;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.network.chat.Component;
import net.minecraft.core.BlockPos;

import net.mcreator.seulobatos.init.SeuLobatosModEntities;

public class SeuLobatosSummonerBlockAddedProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z) {
		if ((world.getBlockState(BlockPos.containing(x + 2, y, z))).getBlock() == Blocks.FARMLAND && (world.getBlockState(BlockPos.containing(x - 2, y, z))).getBlock() == Blocks.FARMLAND
				&& (world.getBlockState(BlockPos.containing(x, y, z + 2))).getBlock() == Blocks.FARMLAND && (world.getBlockState(BlockPos.containing(x, y, z - 2))).getBlock() == Blocks.FARMLAND) {
			if (world instanceof ServerLevel _level) {
				LightningBolt entityToSpawn = EntityType.LIGHTNING_BOLT.create(_level, EntitySpawnReason.TRIGGERED);
				entityToSpawn.moveTo(Vec3.atBottomCenterOf(BlockPos.containing(x, y, z)));
				entityToSpawn.setVisualOnly(true);
				_level.addFreshEntity(entityToSpawn);
			}
			if (world instanceof ServerLevel _level) {
				Entity entityToSpawn = SeuLobatosModEntities.SEU_LOBATOS.get().spawn(_level, BlockPos.containing(x, y, z), EntitySpawnReason.MOB_SUMMONED);
				if (entityToSpawn != null) {
					entityToSpawn.setDeltaMovement(0, 0, 0);
				}
			}
			if (!world.isClientSide() && world.getServer() != null)
				world.getServer().getPlayerList().broadcastSystemMessage(Component.literal("SEU LOBATOS: Ei! Eu tava na minha farzenda so!"), false);
			world.destroyBlock(BlockPos.containing(x, y, z), false);
			world.destroyBlock(BlockPos.containing(x, y, z - 2), false);
			world.destroyBlock(BlockPos.containing(x, y, z + 2), false);
			world.destroyBlock(BlockPos.containing(x + 2, y, z), false);
			world.destroyBlock(BlockPos.containing(x - 2, y, z), false);
		}
	}
}