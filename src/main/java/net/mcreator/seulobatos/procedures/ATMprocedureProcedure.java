package net.mcreator.seulobatos.procedures;

import org.checkerframework.checker.units.qual.s;

import net.neoforged.neoforge.items.ItemHandlerHelper;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;
import net.minecraft.sounds.SoundSource;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.BlockPos;

import net.mcreator.seulobatos.init.SeuLobatosModMenus;
import net.mcreator.seulobatos.init.SeuLobatosModItems;

public class ATMprocedureProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		if (hasEntityInInventory(entity, new ItemStack(SeuLobatosModItems.BOLSO_DO_TIO_PATINHAS.get())) || hasEntityInInventory(entity, new ItemStack(SeuLobatosModItems.CARTAODOTIOPATINHAS.get()))) {
			if (new Object() {
				double convert(String s) {
					try {
						return Double.parseDouble(s.trim());
					} catch (Exception e) {
					}
					return 0;
				}
			}.convert((entity instanceof Player _entity2 && _entity2.containerMenu instanceof SeuLobatosModMenus.MenuAccessor _menu2) ? _menu2.getMenuState(0, "AmountOneDollar", "") : "") >= 1) {
				if (entity instanceof Player _player) {
					ItemStack _setstack = new ItemStack(SeuLobatosModItems.ONEDOLLAR.get()).copy();
					_setstack.setCount((int) new Object() {
						double convert(String s) {
							try {
								return Double.parseDouble(s.trim());
							} catch (Exception e) {
							}
							return 0;
						}
					}.convert((entity instanceof Player _entity3 && _entity3.containerMenu instanceof SeuLobatosModMenus.MenuAccessor _menu3) ? _menu3.getMenuState(0, "AmountOneDollar", "") : ""));
					ItemHandlerHelper.giveItemToPlayer(_player, _setstack);
				}
			}
			if (new Object() {
				double convert(String s) {
					try {
						return Double.parseDouble(s.trim());
					} catch (Exception e) {
					}
					return 0;
				}
			}.convert((entity instanceof Player _entity5 && _entity5.containerMenu instanceof SeuLobatosModMenus.MenuAccessor _menu5) ? _menu5.getMenuState(0, "AmountHundredDollar", "") : "") >= 1) {
				if (entity instanceof Player _player) {
					ItemStack _setstack = new ItemStack(SeuLobatosModItems.ONEHUNDREDOLLARS.get()).copy();
					_setstack.setCount((int) new Object() {
						double convert(String s) {
							try {
								return Double.parseDouble(s.trim());
							} catch (Exception e) {
							}
							return 0;
						}
					}.convert((entity instanceof Player _entity6 && _entity6.containerMenu instanceof SeuLobatosModMenus.MenuAccessor _menu6) ? _menu6.getMenuState(0, "AmountHundredDollar", "") : ""));
					ItemHandlerHelper.giveItemToPlayer(_player, _setstack);
				}
			}
			if (new Object() {
				double convert(String s) {
					try {
						return Double.parseDouble(s.trim());
					} catch (Exception e) {
					}
					return 0;
				}
			}.convert((entity instanceof Player _entity8 && _entity8.containerMenu instanceof SeuLobatosModMenus.MenuAccessor _menu8) ? _menu8.getMenuState(0, "Thousand", "") : "") >= 1) {
				if (entity instanceof Player _player) {
					ItemStack _setstack = new ItemStack(SeuLobatosModItems.ONE_THOUSAND_DOLLARS.get()).copy();
					_setstack.setCount((int) new Object() {
						double convert(String s) {
							try {
								return Double.parseDouble(s.trim());
							} catch (Exception e) {
							}
							return 0;
						}
					}.convert((entity instanceof Player _entity9 && _entity9.containerMenu instanceof SeuLobatosModMenus.MenuAccessor _menu9) ? _menu9.getMenuState(0, "Thousand", "") : ""));
					ItemHandlerHelper.giveItemToPlayer(_player, _setstack);
				}
			}
			if (new Object() {
				double convert(String s) {
					try {
						return Double.parseDouble(s.trim());
					} catch (Exception e) {
					}
					return 0;
				}
			}.convert((entity instanceof Player _entity11 && _entity11.containerMenu instanceof SeuLobatosModMenus.MenuAccessor _menu11) ? _menu11.getMenuState(0, "HundrThousand", "") : "") >= 1) {
				if (entity instanceof Player _player) {
					ItemStack _setstack = new ItemStack(SeuLobatosModItems.ONEHUNDREDTHOUSANDOLLARS.get()).copy();
					_setstack.setCount((int) new Object() {
						double convert(String s) {
							try {
								return Double.parseDouble(s.trim());
							} catch (Exception e) {
							}
							return 0;
						}
					}.convert((entity instanceof Player _entity12 && _entity12.containerMenu instanceof SeuLobatosModMenus.MenuAccessor _menu12) ? _menu12.getMenuState(0, "HundrThousand", "") : ""));
					ItemHandlerHelper.giveItemToPlayer(_player, _setstack);
				}
			}
			if (new Object() {
				double convert(String s) {
					try {
						return Double.parseDouble(s.trim());
					} catch (Exception e) {
					}
					return 0;
				}
			}.convert((entity instanceof Player _entity14 && _entity14.containerMenu instanceof SeuLobatosModMenus.MenuAccessor _menu14) ? _menu14.getMenuState(0, "Million", "") : "") >= 1) {
				if (entity instanceof Player _player) {
					ItemStack _setstack = new ItemStack(SeuLobatosModItems.MILIONDOLLARS.get()).copy();
					_setstack.setCount((int) new Object() {
						double convert(String s) {
							try {
								return Double.parseDouble(s.trim());
							} catch (Exception e) {
							}
							return 0;
						}
					}.convert((entity instanceof Player _entity15 && _entity15.containerMenu instanceof SeuLobatosModMenus.MenuAccessor _menu15) ? _menu15.getMenuState(0, "Million", "") : ""));
					ItemHandlerHelper.giveItemToPlayer(_player, _setstack);
				}
			}
			if (new Object() {
				double convert(String s) {
					try {
						return Double.parseDouble(s.trim());
					} catch (Exception e) {
					}
					return 0;
				}
			}.convert((entity instanceof Player _entity17 && _entity17.containerMenu instanceof SeuLobatosModMenus.MenuAccessor _menu17) ? _menu17.getMenuState(0, "HundrMill", "") : "") >= 1) {
				if (entity instanceof Player _player) {
					ItemStack _setstack = new ItemStack(SeuLobatosModItems.ONE_HUNDRED_MILLION_DOLLARS.get()).copy();
					_setstack.setCount((int) new Object() {
						double convert(String s) {
							try {
								return Double.parseDouble(s.trim());
							} catch (Exception e) {
							}
							return 0;
						}
					}.convert((entity instanceof Player _entity18 && _entity18.containerMenu instanceof SeuLobatosModMenus.MenuAccessor _menu18) ? _menu18.getMenuState(0, "HundrMill", "") : ""));
					ItemHandlerHelper.giveItemToPlayer(_player, _setstack);
				}
			}
			if (new Object() {
				double convert(String s) {
					try {
						return Double.parseDouble(s.trim());
					} catch (Exception e) {
					}
					return 0;
				}
			}.convert((entity instanceof Player _entity20 && _entity20.containerMenu instanceof SeuLobatosModMenus.MenuAccessor _menu20) ? _menu20.getMenuState(0, "bill", "") : "") >= 1) {
				if (entity instanceof Player _player) {
					ItemStack _setstack = new ItemStack(SeuLobatosModItems.BILLION_DOLLARS.get()).copy();
					_setstack.setCount((int) new Object() {
						double convert(String s) {
							try {
								return Double.parseDouble(s.trim());
							} catch (Exception e) {
							}
							return 0;
						}
					}.convert((entity instanceof Player _entity21 && _entity21.containerMenu instanceof SeuLobatosModMenus.MenuAccessor _menu21) ? _menu21.getMenuState(0, "bill", "") : ""));
					ItemHandlerHelper.giveItemToPlayer(_player, _setstack);
				}
			}
			if (new Object() {
				double convert(String s) {
					try {
						return Double.parseDouble(s.trim());
					} catch (Exception e) {
					}
					return 0;
				}
			}.convert((entity instanceof Player _entity23 && _entity23.containerMenu instanceof SeuLobatosModMenus.MenuAccessor _menu23) ? _menu23.getMenuState(0, "HundrBill", "") : "") >= 1) {
				if (entity instanceof Player _player) {
					ItemStack _setstack = new ItemStack(SeuLobatosModItems.ONEHUNDREDBILLIONDOLLARS.get()).copy();
					_setstack.setCount((int) new Object() {
						double convert(String s) {
							try {
								return Double.parseDouble(s.trim());
							} catch (Exception e) {
							}
							return 0;
						}
					}.convert((entity instanceof Player _entity24 && _entity24.containerMenu instanceof SeuLobatosModMenus.MenuAccessor _menu24) ? _menu24.getMenuState(0, "HundrBill", "") : ""));
					ItemHandlerHelper.giveItemToPlayer(_player, _setstack);
				}
			}
			if (new Object() {
				double convert(String s) {
					try {
						return Double.parseDouble(s.trim());
					} catch (Exception e) {
					}
					return 0;
				}
			}.convert((entity instanceof Player _entity26 && _entity26.containerMenu instanceof SeuLobatosModMenus.MenuAccessor _menu26) ? _menu26.getMenuState(0, "Trill", "") : "") >= 1) {
				if (entity instanceof Player _player) {
					ItemStack _setstack = new ItemStack(SeuLobatosModItems.TRILIONDOLLARS.get()).copy();
					_setstack.setCount((int) new Object() {
						double convert(String s) {
							try {
								return Double.parseDouble(s.trim());
							} catch (Exception e) {
							}
							return 0;
						}
					}.convert((entity instanceof Player _entity27 && _entity27.containerMenu instanceof SeuLobatosModMenus.MenuAccessor _menu27) ? _menu27.getMenuState(0, "Trill", "") : ""));
					ItemHandlerHelper.giveItemToPlayer(_player, _setstack);
				}
			}
			if (new Object() {
				double convert(String s) {
					try {
						return Double.parseDouble(s.trim());
					} catch (Exception e) {
					}
					return 0;
				}
			}.convert((entity instanceof Player _entity29 && _entity29.containerMenu instanceof SeuLobatosModMenus.MenuAccessor _menu29) ? _menu29.getMenuState(0, "HundrdTrill", "") : "") >= 1) {
				if (entity instanceof Player _player) {
					ItemStack _setstack = new ItemStack(SeuLobatosModItems.HUNDRED_TRILLION_DOLLARS.get()).copy();
					_setstack.setCount((int) new Object() {
						double convert(String s) {
							try {
								return Double.parseDouble(s.trim());
							} catch (Exception e) {
							}
							return 0;
						}
					}.convert((entity instanceof Player _entity30 && _entity30.containerMenu instanceof SeuLobatosModMenus.MenuAccessor _menu30) ? _menu30.getMenuState(0, "HundrdTrill", "") : ""));
					ItemHandlerHelper.giveItemToPlayer(_player, _setstack);
				}
			}
			if (world instanceof Level _level) {
				if (!_level.isClientSide()) {
					_level.playSound(null, BlockPos.containing(x, y, z), BuiltInRegistries.SOUND_EVENT.getValue(ResourceLocation.parse("seu_lobatos:cash")), SoundSource.NEUTRAL, 1, 1);
				} else {
					_level.playLocalSound(x, y, z, BuiltInRegistries.SOUND_EVENT.getValue(ResourceLocation.parse("seu_lobatos:cash")), SoundSource.NEUTRAL, 1, 1, false);
				}
			}
		} else {
			if (world instanceof Level _level) {
				if (!_level.isClientSide()) {
					_level.playSound(null, BlockPos.containing(x, y, z), BuiltInRegistries.SOUND_EVENT.getValue(ResourceLocation.parse("seu_lobatos:som_do_tigrinho_sendo_malefico")), SoundSource.NEUTRAL, 1, 1);
				} else {
					_level.playLocalSound(x, y, z, BuiltInRegistries.SOUND_EVENT.getValue(ResourceLocation.parse("seu_lobatos:som_do_tigrinho_sendo_malefico")), SoundSource.NEUTRAL, 1, 1, false);
				}
			}
		}
	}

	private static boolean hasEntityInInventory(Entity entity, ItemStack itemstack) {
		if (entity instanceof Player player)
			return player.getInventory().contains(stack -> !stack.isEmpty() && ItemStack.isSameItem(stack, itemstack));
		return false;
	}
}