package net.mcreator.seulobatos.procedures;

import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.network.chat.Component;
import net.minecraft.core.BlockPos;

import net.mcreator.seulobatos.SeuLobatosMod;

public class C4BlockAddedProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z) {
		if (!world.isClientSide() && world.getServer() != null)
			world.getServer().getPlayerList().broadcastSystemMessage(Component.literal("10"), false);
		SeuLobatosMod.queueServerWork(20, () -> {
			if (!world.isClientSide() && world.getServer() != null)
				world.getServer().getPlayerList().broadcastSystemMessage(Component.literal("9"), false);
			SeuLobatosMod.queueServerWork(20, () -> {
				if (!world.isClientSide() && world.getServer() != null)
					world.getServer().getPlayerList().broadcastSystemMessage(Component.literal("8"), false);
				SeuLobatosMod.queueServerWork(20, () -> {
					if (!world.isClientSide() && world.getServer() != null)
						world.getServer().getPlayerList().broadcastSystemMessage(Component.literal("7"), false);
					SeuLobatosMod.queueServerWork(20, () -> {
						if (!world.isClientSide() && world.getServer() != null)
							world.getServer().getPlayerList().broadcastSystemMessage(Component.literal("6"), false);
						SeuLobatosMod.queueServerWork(20, () -> {
							if (!world.isClientSide() && world.getServer() != null)
								world.getServer().getPlayerList().broadcastSystemMessage(Component.literal("5"), false);
							SeuLobatosMod.queueServerWork(20, () -> {
								if (!world.isClientSide() && world.getServer() != null)
									world.getServer().getPlayerList().broadcastSystemMessage(Component.literal("4"), false);
								SeuLobatosMod.queueServerWork(20, () -> {
									if (!world.isClientSide() && world.getServer() != null)
										world.getServer().getPlayerList().broadcastSystemMessage(Component.literal("3"), false);
									SeuLobatosMod.queueServerWork(20, () -> {
										if (!world.isClientSide() && world.getServer() != null)
											world.getServer().getPlayerList().broadcastSystemMessage(Component.literal("2"), false);
										SeuLobatosMod.queueServerWork(20, () -> {
											if (!world.isClientSide() && world.getServer() != null)
												world.getServer().getPlayerList().broadcastSystemMessage(Component.literal("1"), false);
											SeuLobatosMod.queueServerWork(20, () -> {
												world.setBlock(BlockPos.containing(x, y, z), Blocks.AIR.defaultBlockState(), 3);
												if (world instanceof Level _level && !_level.isClientSide())
													_level.explode(null, x, y, z, 5, Level.ExplosionInteraction.TNT);
											});
										});
									});
								});
							});
						});
					});
				});
			});
		});
	}
}