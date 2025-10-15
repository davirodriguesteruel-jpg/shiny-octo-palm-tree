package net.mcreator.seulobatos.procedures;

import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.network.chat.Component;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.CommandSource;

import net.mcreator.seulobatos.network.SeuLobatosModVariables;
import net.mcreator.seulobatos.init.SeuLobatosModItems;
import net.mcreator.seulobatos.SeuLobatosMod;

public class TimeStopClockTempRightclickedProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		if (entity instanceof Player _player) {
			ItemStack _stktoremove = new ItemStack(SeuLobatosModItems.TIME_STOP_CLOCK_TEMP.get());
			_player.getInventory().clearOrCountMatchingItems(p -> _stktoremove.getItem() == p.getItem(), 1, _player.inventoryMenu.getCraftSlots());
		}
		if (world instanceof ServerLevel _level)
			_level.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, new Vec3(x, y, z), Vec2.ZERO, _level, 4, "", Component.literal(""), _level.getServer(), null).withSuppressedOutput(), "tick freeze");
		SeuLobatosModVariables.WorldVariables.get(world).Time_Stopped = true;
		SeuLobatosModVariables.WorldVariables.get(world).syncData(world);
		if (entity instanceof Player _player && !_player.level().isClientSide())
			_player.displayClientMessage(Component.literal("30"), true);
		SeuLobatosMod.queueServerWork(20, () -> {
			if (entity instanceof Player _player && !_player.level().isClientSide())
				_player.displayClientMessage(Component.literal("29"), true);
			SeuLobatosMod.queueServerWork(20, () -> {
				if (entity instanceof Player _player && !_player.level().isClientSide())
					_player.displayClientMessage(Component.literal("28"), true);
				SeuLobatosMod.queueServerWork(20, () -> {
					if (entity instanceof Player _player && !_player.level().isClientSide())
						_player.displayClientMessage(Component.literal("27"), true);
					SeuLobatosMod.queueServerWork(20, () -> {
						if (entity instanceof Player _player && !_player.level().isClientSide())
							_player.displayClientMessage(Component.literal("26"), true);
						SeuLobatosMod.queueServerWork(20, () -> {
							if (entity instanceof Player _player && !_player.level().isClientSide())
								_player.displayClientMessage(Component.literal("25"), true);
							SeuLobatosMod.queueServerWork(20, () -> {
								if (entity instanceof Player _player && !_player.level().isClientSide())
									_player.displayClientMessage(Component.literal("24"), true);
								SeuLobatosMod.queueServerWork(20, () -> {
									if (entity instanceof Player _player && !_player.level().isClientSide())
										_player.displayClientMessage(Component.literal("23"), true);
									SeuLobatosMod.queueServerWork(20, () -> {
										if (entity instanceof Player _player && !_player.level().isClientSide())
											_player.displayClientMessage(Component.literal("22"), true);
										SeuLobatosMod.queueServerWork(20, () -> {
											if (entity instanceof Player _player && !_player.level().isClientSide())
												_player.displayClientMessage(Component.literal("21"), true);
											SeuLobatosMod.queueServerWork(20, () -> {
												if (entity instanceof Player _player && !_player.level().isClientSide())
													_player.displayClientMessage(Component.literal("20"), true);
												SeuLobatosMod.queueServerWork(20, () -> {
													if (entity instanceof Player _player && !_player.level().isClientSide())
														_player.displayClientMessage(Component.literal("19"), true);
													SeuLobatosMod.queueServerWork(20, () -> {
														if (entity instanceof Player _player && !_player.level().isClientSide())
															_player.displayClientMessage(Component.literal("18"), true);
														SeuLobatosMod.queueServerWork(20, () -> {
															if (entity instanceof Player _player && !_player.level().isClientSide())
																_player.displayClientMessage(Component.literal("17"), true);
															SeuLobatosMod.queueServerWork(20, () -> {
																if (entity instanceof Player _player && !_player.level().isClientSide())
																	_player.displayClientMessage(Component.literal("16"), true);
																SeuLobatosMod.queueServerWork(20, () -> {
																	if (entity instanceof Player _player && !_player.level().isClientSide())
																		_player.displayClientMessage(Component.literal("15"), true);
																	SeuLobatosMod.queueServerWork(20, () -> {
																		if (entity instanceof Player _player && !_player.level().isClientSide())
																			_player.displayClientMessage(Component.literal("14"), true);
																		SeuLobatosMod.queueServerWork(20, () -> {
																			if (entity instanceof Player _player && !_player.level().isClientSide())
																				_player.displayClientMessage(Component.literal("13"), true);
																			SeuLobatosMod.queueServerWork(20, () -> {
																				if (entity instanceof Player _player && !_player.level().isClientSide())
																					_player.displayClientMessage(Component.literal("12"), true);
																				SeuLobatosMod.queueServerWork(20, () -> {
																					if (entity instanceof Player _player && !_player.level().isClientSide())
																						_player.displayClientMessage(Component.literal("11"), true);
																					SeuLobatosMod.queueServerWork(20, () -> {
																						if (entity instanceof Player _player && !_player.level().isClientSide())
																							_player.displayClientMessage(Component.literal("10"), true);
																						SeuLobatosMod.queueServerWork(20, () -> {
																							if (entity instanceof Player _player && !_player.level().isClientSide())
																								_player.displayClientMessage(Component.literal("9"), true);
																							SeuLobatosMod.queueServerWork(20, () -> {
																								if (entity instanceof Player _player && !_player.level().isClientSide())
																									_player.displayClientMessage(Component.literal("8"), true);
																								SeuLobatosMod.queueServerWork(20, () -> {
																									if (entity instanceof Player _player && !_player.level().isClientSide())
																										_player.displayClientMessage(Component.literal("7"), true);
																									SeuLobatosMod.queueServerWork(20, () -> {
																										if (entity instanceof Player _player && !_player.level().isClientSide())
																											_player.displayClientMessage(Component.literal("6"), true);
																										SeuLobatosMod.queueServerWork(20, () -> {
																											if (entity instanceof Player _player && !_player.level().isClientSide())
																												_player.displayClientMessage(Component.literal("5"), true);
																											SeuLobatosMod.queueServerWork(20, () -> {
																												if (entity instanceof Player _player && !_player.level().isClientSide())
																													_player.displayClientMessage(Component.literal("4"), true);
																												SeuLobatosMod.queueServerWork(20, () -> {
																													if (entity instanceof Player _player && !_player.level().isClientSide())
																														_player.displayClientMessage(Component.literal("3"), true);
																													SeuLobatosMod.queueServerWork(20, () -> {
																														if (entity instanceof Player _player && !_player.level().isClientSide())
																															_player.displayClientMessage(Component.literal("2"), true);
																														SeuLobatosMod.queueServerWork(20, () -> {
																															if (entity instanceof Player _player && !_player.level().isClientSide())
																																_player.displayClientMessage(Component.literal("1"), true);
																															SeuLobatosMod.queueServerWork(20, () -> {
																																if (world instanceof ServerLevel _level)
																																	_level.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, new Vec3(x, y, z),
																																			Vec2.ZERO, _level, 4, "", Component.literal(""), _level.getServer(), null).withSuppressedOutput(),
																																			"tick unfreeze");
																																SeuLobatosModVariables.WorldVariables.get(world).Time_Stopped = false;
																																SeuLobatosModVariables.WorldVariables.get(world).syncData(world);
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