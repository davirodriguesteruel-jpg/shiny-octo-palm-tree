package net.mcreator.seulobatos.procedures;

import net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.bus.api.ICancellableEvent;
import net.neoforged.bus.api.Event;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.util.RandomSource;
import net.minecraft.util.Mth;
import net.minecraft.tags.ItemTags;
import net.minecraft.sounds.SoundSource;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.BlockPos;

import net.mcreator.seulobatos.network.SeuLobatosModVariables;
import net.mcreator.seulobatos.init.SeuLobatosModParticleTypes;
import net.mcreator.seulobatos.init.SeuLobatosModMobEffects;

import javax.annotation.Nullable;

@EventBusSubscriber
public class UIeffectDodgeProcedure {
	@SubscribeEvent
	public static void onEntityAttacked(LivingIncomingDamageEvent event) {
		if (event.getEntity() != null) {
			execute(event, event.getEntity().level(), event.getEntity().getX(), event.getEntity().getY(), event.getEntity().getZ(), event.getEntity(), event.getSource().getEntity());
		}
	}

	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity, Entity sourceentity) {
		execute(null, world, x, y, z, entity, sourceentity);
	}

	private static void execute(@Nullable Event event, LevelAccessor world, double x, double y, double z, Entity entity, Entity sourceentity) {
		if (entity == null || sourceentity == null)
			return;
		if (entity instanceof LivingEntity _livEnt0 && _livEnt0.hasEffect(SeuLobatosModMobEffects.ULTRA_INSTINCT)) {
			if (!((sourceentity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).is(ItemTags.create(ResourceLocation.parse("seu_lobatos:bypass_ui"))))) {
				if (event instanceof ICancellableEvent _cancellable) {
					_cancellable.setCanceled(true);
				}
				if (world instanceof Level _level) {
					if (!_level.isClientSide()) {
						_level.playSound(null, BlockPos.containing(x, y, z), BuiltInRegistries.SOUND_EVENT.getValue(ResourceLocation.parse("seu_lobatos:dbz_tp")), SoundSource.NEUTRAL, (float) 0.5, 1);
					} else {
						_level.playLocalSound(x, y, z, BuiltInRegistries.SOUND_EVENT.getValue(ResourceLocation.parse("seu_lobatos:dbz_tp")), SoundSource.NEUTRAL, (float) 0.5, 1, false);
					}
				}
				if (world instanceof ServerLevel _level)
					_level.sendParticles((SimpleParticleType) (SeuLobatosModParticleTypes.U_IDODGEPARTICLE.get()), x, y, z, 10, 1, 1, 1, 1);
				{
					Entity _ent = entity;
					_ent.teleportTo((x + Mth.nextDouble(RandomSource.create(), -1.5, 1.5)), y, (z + Mth.nextDouble(RandomSource.create(), -1.5, 1.5)));
					if (_ent instanceof ServerPlayer _serverPlayer)
						_serverPlayer.connection.teleport((x + Mth.nextDouble(RandomSource.create(), -1.5, 1.5)), y, (z + Mth.nextDouble(RandomSource.create(), -1.5, 1.5)), _ent.getYRot(), _ent.getXRot());
				}
				if (entity instanceof Player || entity instanceof ServerPlayer) {
					{
						SeuLobatosModVariables.PlayerVariables _vars = entity.getData(SeuLobatosModVariables.PLAYER_VARIABLES);
						_vars.Ultra_Instinct_Mastery = entity.getData(SeuLobatosModVariables.PLAYER_VARIABLES).Ultra_Instinct_Mastery + Mth.nextDouble(RandomSource.create(), 1, 2);
						_vars.syncPlayerVariables(entity);
					}
				}
			}
		}
	}
}