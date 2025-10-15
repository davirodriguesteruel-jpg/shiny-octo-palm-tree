package net.mcreator.seulobatos.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;
import net.minecraft.sounds.SoundSource;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.registries.Registries;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.BlockPos;

import net.mcreator.seulobatos.network.SeuLobatosModVariables;
import net.mcreator.seulobatos.init.SeuLobatosModItems;
import net.mcreator.seulobatos.init.SeuLobatosModEntities;
import net.mcreator.seulobatos.entity.BulletprojectileEntity;
import net.mcreator.seulobatos.SeuLobatosMod;

public class RevolverRightclickedProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity, ItemStack itemstack) {
		if (entity == null)
			return;
		if (entity.getData(SeuLobatosModVariables.PLAYER_VARIABLES).Bullets_in_revolver > 0) {
			if (world instanceof ServerLevel _level)
				_level.sendParticles(ParticleTypes.SMOKE, x, (y + 1), z, 200, 0, 0, 0, 1);
			if (world instanceof Level _level) {
				if (!_level.isClientSide()) {
					_level.playSound(null, BlockPos.containing(x, y, z), BuiltInRegistries.SOUND_EVENT.getValue(ResourceLocation.parse("seu_lobatos:revolver_fire")), SoundSource.NEUTRAL, 1, 1);
				} else {
					_level.playLocalSound(x, y, z, BuiltInRegistries.SOUND_EVENT.getValue(ResourceLocation.parse("seu_lobatos:revolver_fire")), SoundSource.NEUTRAL, 1, 1, false);
				}
			}
			{
				Entity _shootFrom = entity;
				Level projectileLevel = _shootFrom.level();
				if (!projectileLevel.isClientSide()) {
					Projectile _entityToSpawn = initArrowProjectile(new BulletprojectileEntity(SeuLobatosModEntities.BULLETPROJECTILE.get(), 0, 0, 0, projectileLevel, createArrowWeaponItemStack(projectileLevel, 1, (byte) 0)), entity, 4, true, false,
							true, AbstractArrow.Pickup.DISALLOWED);
					_entityToSpawn.setPos(_shootFrom.getX(), _shootFrom.getEyeY() - 0.1, _shootFrom.getZ());
					_entityToSpawn.shoot(_shootFrom.getLookAngle().x, _shootFrom.getLookAngle().y, _shootFrom.getLookAngle().z, 15, 0);
					projectileLevel.addFreshEntity(_entityToSpawn);
				}
			}
			{
				SeuLobatosModVariables.PlayerVariables _vars = entity.getData(SeuLobatosModVariables.PLAYER_VARIABLES);
				_vars.Bullets_in_revolver = entity.getData(SeuLobatosModVariables.PLAYER_VARIABLES).Bullets_in_revolver - 1;
				_vars.syncPlayerVariables(entity);
			}
			if (entity instanceof Player _player)
				_player.getCooldowns().addCooldown(itemstack, 10);
		} else {
			if (entity.getData(SeuLobatosModVariables.PLAYER_VARIABLES).Bullets_in_revolver < 6) {
				if (hasEntityInInventory(entity, new ItemStack(SeuLobatosModItems.BULLET.get()))) {
					if (entity instanceof Player _player) {
						ItemStack _stktoremove = new ItemStack(SeuLobatosModItems.BULLET.get());
						_player.getInventory().clearOrCountMatchingItems(p -> _stktoremove.getItem() == p.getItem(), 1, _player.inventoryMenu.getCraftSlots());
					}
					{
						SeuLobatosModVariables.PlayerVariables _vars = entity.getData(SeuLobatosModVariables.PLAYER_VARIABLES);
						_vars.Bullets_in_revolver = entity.getData(SeuLobatosModVariables.PLAYER_VARIABLES).Bullets_in_revolver + 1;
						_vars.syncPlayerVariables(entity);
					}
					SeuLobatosMod.queueServerWork(1, () -> {
						if (entity.getData(SeuLobatosModVariables.PLAYER_VARIABLES).Bullets_in_revolver < 6) {
							if (hasEntityInInventory(entity, new ItemStack(SeuLobatosModItems.BULLET.get()))) {
								if (entity instanceof Player _player) {
									ItemStack _stktoremove = new ItemStack(SeuLobatosModItems.BULLET.get());
									_player.getInventory().clearOrCountMatchingItems(p -> _stktoremove.getItem() == p.getItem(), 1, _player.inventoryMenu.getCraftSlots());
								}
								{
									SeuLobatosModVariables.PlayerVariables _vars = entity.getData(SeuLobatosModVariables.PLAYER_VARIABLES);
									_vars.Bullets_in_revolver = entity.getData(SeuLobatosModVariables.PLAYER_VARIABLES).Bullets_in_revolver + 1;
									_vars.syncPlayerVariables(entity);
								}
								SeuLobatosMod.queueServerWork(1, () -> {
									if (entity.getData(SeuLobatosModVariables.PLAYER_VARIABLES).Bullets_in_revolver < 6) {
										if (hasEntityInInventory(entity, new ItemStack(SeuLobatosModItems.BULLET.get()))) {
											if (entity instanceof Player _player) {
												ItemStack _stktoremove = new ItemStack(SeuLobatosModItems.BULLET.get());
												_player.getInventory().clearOrCountMatchingItems(p -> _stktoremove.getItem() == p.getItem(), 1, _player.inventoryMenu.getCraftSlots());
											}
											{
												SeuLobatosModVariables.PlayerVariables _vars = entity.getData(SeuLobatosModVariables.PLAYER_VARIABLES);
												_vars.Bullets_in_revolver = entity.getData(SeuLobatosModVariables.PLAYER_VARIABLES).Bullets_in_revolver + 1;
												_vars.syncPlayerVariables(entity);
											}
											SeuLobatosMod.queueServerWork(1, () -> {
												if (entity.getData(SeuLobatosModVariables.PLAYER_VARIABLES).Bullets_in_revolver < 6) {
													if (hasEntityInInventory(entity, new ItemStack(SeuLobatosModItems.BULLET.get()))) {
														if (entity instanceof Player _player) {
															ItemStack _stktoremove = new ItemStack(SeuLobatosModItems.BULLET.get());
															_player.getInventory().clearOrCountMatchingItems(p -> _stktoremove.getItem() == p.getItem(), 1, _player.inventoryMenu.getCraftSlots());
														}
														{
															SeuLobatosModVariables.PlayerVariables _vars = entity.getData(SeuLobatosModVariables.PLAYER_VARIABLES);
															_vars.Bullets_in_revolver = entity.getData(SeuLobatosModVariables.PLAYER_VARIABLES).Bullets_in_revolver + 1;
															_vars.syncPlayerVariables(entity);
														}
														SeuLobatosMod.queueServerWork(1, () -> {
															if (entity.getData(SeuLobatosModVariables.PLAYER_VARIABLES).Bullets_in_revolver < 6) {
																if (hasEntityInInventory(entity, new ItemStack(SeuLobatosModItems.BULLET.get()))) {
																	if (entity instanceof Player _player) {
																		ItemStack _stktoremove = new ItemStack(SeuLobatosModItems.BULLET.get());
																		_player.getInventory().clearOrCountMatchingItems(p -> _stktoremove.getItem() == p.getItem(), 1, _player.inventoryMenu.getCraftSlots());
																	}
																	{
																		SeuLobatosModVariables.PlayerVariables _vars = entity.getData(SeuLobatosModVariables.PLAYER_VARIABLES);
																		_vars.Bullets_in_revolver = entity.getData(SeuLobatosModVariables.PLAYER_VARIABLES).Bullets_in_revolver + 1;
																		_vars.syncPlayerVariables(entity);
																	}
																	SeuLobatosMod.queueServerWork(1, () -> {
																		if (entity.getData(SeuLobatosModVariables.PLAYER_VARIABLES).Bullets_in_revolver < 6) {
																			if (hasEntityInInventory(entity, new ItemStack(SeuLobatosModItems.BULLET.get()))) {
																				if (entity instanceof Player _player) {
																					ItemStack _stktoremove = new ItemStack(SeuLobatosModItems.BULLET.get());
																					_player.getInventory().clearOrCountMatchingItems(p -> _stktoremove.getItem() == p.getItem(), 1, _player.inventoryMenu.getCraftSlots());
																				}
																				{
																					SeuLobatosModVariables.PlayerVariables _vars = entity.getData(SeuLobatosModVariables.PLAYER_VARIABLES);
																					_vars.Bullets_in_revolver = entity.getData(SeuLobatosModVariables.PLAYER_VARIABLES).Bullets_in_revolver + 1;
																					_vars.syncPlayerVariables(entity);
																				}
																			}
																		}
																	});
																}
															}
														});
													}
												}
											});
										}
									}
								});
							}
						}
					});
				}
			}
		}
	}

	private static AbstractArrow initArrowProjectile(AbstractArrow entityToSpawn, Entity shooter, float damage, boolean silent, boolean fire, boolean particles, AbstractArrow.Pickup pickup) {
		entityToSpawn.setOwner(shooter);
		entityToSpawn.setBaseDamage(damage);
		if (silent)
			entityToSpawn.setSilent(true);
		if (fire)
			entityToSpawn.igniteForSeconds(100);
		if (particles)
			entityToSpawn.setCritArrow(true);
		entityToSpawn.pickup = pickup;
		return entityToSpawn;
	}

	private static ItemStack createArrowWeaponItemStack(Level level, int knockback, byte piercing) {
		ItemStack weapon = new ItemStack(Items.ARROW);
		if (knockback > 0)
			weapon.enchant(level.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.KNOCKBACK), knockback);
		if (piercing > 0)
			weapon.enchant(level.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.PIERCING), piercing);
		return weapon;
	}

	private static boolean hasEntityInInventory(Entity entity, ItemStack itemstack) {
		if (entity instanceof Player player)
			return player.getInventory().contains(stack -> !stack.isEmpty() && ItemStack.isSameItem(stack, itemstack));
		return false;
	}
}