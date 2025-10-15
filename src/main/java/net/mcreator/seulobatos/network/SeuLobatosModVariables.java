package net.mcreator.seulobatos.network;

import net.neoforged.neoforge.registries.NeoForgeRegistries;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.network.handling.IPayloadContext;
import net.neoforged.neoforge.network.PacketDistributor;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.neoforge.common.util.INBTSerializable;
import net.neoforged.neoforge.attachment.AttachmentType;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;

import net.minecraft.world.level.saveddata.SavedData;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.world.entity.Entity;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.network.protocol.PacketFlow;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.chat.Component;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.core.HolderLookup;

import net.mcreator.seulobatos.SeuLobatosMod;

import java.util.function.Supplier;

@EventBusSubscriber(bus = EventBusSubscriber.Bus.MOD)
public class SeuLobatosModVariables {
	public static final DeferredRegister<AttachmentType<?>> ATTACHMENT_TYPES = DeferredRegister.create(NeoForgeRegistries.Keys.ATTACHMENT_TYPES, SeuLobatosMod.MODID);
	public static final Supplier<AttachmentType<PlayerVariables>> PLAYER_VARIABLES = ATTACHMENT_TYPES.register("player_variables", () -> AttachmentType.serializable(() -> new PlayerVariables()).build());
	public static boolean Did_seu_lobatos_delete_your_world = false;

	@SubscribeEvent
	public static void init(FMLCommonSetupEvent event) {
		SeuLobatosMod.addNetworkMessage(SavedDataSyncMessage.TYPE, SavedDataSyncMessage.STREAM_CODEC, SavedDataSyncMessage::handleData);
		SeuLobatosMod.addNetworkMessage(PlayerVariablesSyncMessage.TYPE, PlayerVariablesSyncMessage.STREAM_CODEC, PlayerVariablesSyncMessage::handleData);
	}

	@EventBusSubscriber
	public static class EventBusVariableHandlers {
		@SubscribeEvent
		public static void onPlayerLoggedInSyncPlayerVariables(PlayerEvent.PlayerLoggedInEvent event) {
			if (event.getEntity() instanceof ServerPlayer player)
				player.getData(PLAYER_VARIABLES).syncPlayerVariables(event.getEntity());
		}

		@SubscribeEvent
		public static void onPlayerRespawnedSyncPlayerVariables(PlayerEvent.PlayerRespawnEvent event) {
			if (event.getEntity() instanceof ServerPlayer player)
				player.getData(PLAYER_VARIABLES).syncPlayerVariables(event.getEntity());
		}

		@SubscribeEvent
		public static void onPlayerChangedDimensionSyncPlayerVariables(PlayerEvent.PlayerChangedDimensionEvent event) {
			if (event.getEntity() instanceof ServerPlayer player)
				player.getData(PLAYER_VARIABLES).syncPlayerVariables(event.getEntity());
		}

		@SubscribeEvent
		public static void clonePlayer(PlayerEvent.Clone event) {
			PlayerVariables original = event.getOriginal().getData(PLAYER_VARIABLES);
			PlayerVariables clone = new PlayerVariables();
			clone.Is_worth_of_true_espada_lobatal = original.Is_worth_of_true_espada_lobatal;
			clone.crabilholipse = original.crabilholipse;
			clone.digno = original.digno;
			clone.end_comm_x = original.end_comm_x;
			clone.end_comm_y = original.end_comm_y;
			clone.end_comm_z = original.end_comm_z;
			clone.LVundertal = original.LVundertal;
			clone.EXPundertale = original.EXPundertale;
			clone.Bullets_in_revolver = original.Bullets_in_revolver;
			clone.Binding_vow_turtle_master = original.Binding_vow_turtle_master;
			clone.Ultra_Instinct_Mastery = original.Ultra_Instinct_Mastery;
			clone.PlayerHitSeuLobatosWithPrison = original.PlayerHitSeuLobatosWithPrison;
			clone.TimesSTFSummoned = original.TimesSTFSummoned;
			clone.PiedadeLobatal = original.PiedadeLobatal;
			clone.SkibidiTrixAlienXVideosDesbloqueado = original.SkibidiTrixAlienXVideosDesbloqueado;
			if (!event.isWasDeath()) {
				clone.coisadabombaparecendo = original.coisadabombaparecendo;
				clone.boo = original.boo;
				clone.killstreaksword = original.killstreaksword;
				clone.cop_thing = original.cop_thing;
				clone.cursed_energy_item = original.cursed_energy_item;
				clone.baseball_cooldown = original.baseball_cooldown;
				clone.ROTDCatches = original.ROTDCatches;
			}
			event.getEntity().setData(PLAYER_VARIABLES, clone);
		}

		@SubscribeEvent
		public static void onPlayerLoggedIn(PlayerEvent.PlayerLoggedInEvent event) {
			if (event.getEntity() instanceof ServerPlayer player) {
				SavedData mapdata = MapVariables.get(event.getEntity().level());
				SavedData worlddata = WorldVariables.get(event.getEntity().level());
				if (mapdata != null)
					PacketDistributor.sendToPlayer(player, new SavedDataSyncMessage(0, mapdata));
				if (worlddata != null)
					PacketDistributor.sendToPlayer(player, new SavedDataSyncMessage(1, worlddata));
			}
		}

		@SubscribeEvent
		public static void onPlayerChangedDimension(PlayerEvent.PlayerChangedDimensionEvent event) {
			if (event.getEntity() instanceof ServerPlayer player) {
				SavedData worlddata = WorldVariables.get(event.getEntity().level());
				if (worlddata != null)
					PacketDistributor.sendToPlayer(player, new SavedDataSyncMessage(1, worlddata));
			}
		}
	}

	public static class WorldVariables extends SavedData {
		public static final String DATA_NAME = "seu_lobatos_worldvars";
		public boolean bossbar_lobatal_show_up = false;
		public double grumbles_spawned = 0;
		public boolean Time_Stopped = false;
		public double Dark_fountains = 0;

		public static WorldVariables load(CompoundTag tag, HolderLookup.Provider lookupProvider) {
			WorldVariables data = new WorldVariables();
			data.read(tag, lookupProvider);
			return data;
		}

		public void read(CompoundTag nbt, HolderLookup.Provider lookupProvider) {
			bossbar_lobatal_show_up = nbt.getBoolean("bossbar_lobatal_show_up");
			grumbles_spawned = nbt.getDouble("grumbles_spawned");
			Time_Stopped = nbt.getBoolean("Time_Stopped");
			Dark_fountains = nbt.getDouble("Dark_fountains");
		}

		@Override
		public CompoundTag save(CompoundTag nbt, HolderLookup.Provider lookupProvider) {
			nbt.putBoolean("bossbar_lobatal_show_up", bossbar_lobatal_show_up);
			nbt.putDouble("grumbles_spawned", grumbles_spawned);
			nbt.putBoolean("Time_Stopped", Time_Stopped);
			nbt.putDouble("Dark_fountains", Dark_fountains);
			return nbt;
		}

		public void syncData(LevelAccessor world) {
			this.setDirty();
			if (world instanceof ServerLevel level)
				PacketDistributor.sendToPlayersInDimension(level, new SavedDataSyncMessage(1, this));
		}

		static WorldVariables clientSide = new WorldVariables();

		public static WorldVariables get(LevelAccessor world) {
			if (world instanceof ServerLevel level) {
				return level.getDataStorage().computeIfAbsent(new SavedData.Factory<>(WorldVariables::new, WorldVariables::load), DATA_NAME);
			} else {
				return clientSide;
			}
		}
	}

	public static class MapVariables extends SavedData {
		public static final String DATA_NAME = "seu_lobatos_mapvars";
		public double Apocalipse_acontecendo = 0.0;
		public boolean crabilho_spawn = false;
		public double swap_pearl_x = 0;
		public double swap_pearl_y = 0;
		public double swap_pearl_z = 0;
		public boolean revolucao_capitalista = false;
		public double SLFFHp = 0.0;
		public double SLFFHpExtra = 9.0E15;
		public double ClebinhoHP = 0;
		public double ClebinhoHPExtra = 4.2E13;

		public static MapVariables load(CompoundTag tag, HolderLookup.Provider lookupProvider) {
			MapVariables data = new MapVariables();
			data.read(tag, lookupProvider);
			return data;
		}

		public void read(CompoundTag nbt, HolderLookup.Provider lookupProvider) {
			Apocalipse_acontecendo = nbt.getDouble("Apocalipse_acontecendo");
			crabilho_spawn = nbt.getBoolean("crabilho_spawn");
			swap_pearl_x = nbt.getDouble("swap_pearl_x");
			swap_pearl_y = nbt.getDouble("swap_pearl_y");
			swap_pearl_z = nbt.getDouble("swap_pearl_z");
			revolucao_capitalista = nbt.getBoolean("revolucao_capitalista");
			SLFFHp = nbt.getDouble("SLFFHp");
			SLFFHpExtra = nbt.getDouble("SLFFHpExtra");
			ClebinhoHP = nbt.getDouble("ClebinhoHP");
			ClebinhoHPExtra = nbt.getDouble("ClebinhoHPExtra");
		}

		@Override
		public CompoundTag save(CompoundTag nbt, HolderLookup.Provider lookupProvider) {
			nbt.putDouble("Apocalipse_acontecendo", Apocalipse_acontecendo);
			nbt.putBoolean("crabilho_spawn", crabilho_spawn);
			nbt.putDouble("swap_pearl_x", swap_pearl_x);
			nbt.putDouble("swap_pearl_y", swap_pearl_y);
			nbt.putDouble("swap_pearl_z", swap_pearl_z);
			nbt.putBoolean("revolucao_capitalista", revolucao_capitalista);
			nbt.putDouble("SLFFHp", SLFFHp);
			nbt.putDouble("SLFFHpExtra", SLFFHpExtra);
			nbt.putDouble("ClebinhoHP", ClebinhoHP);
			nbt.putDouble("ClebinhoHPExtra", ClebinhoHPExtra);
			return nbt;
		}

		public void syncData(LevelAccessor world) {
			this.setDirty();
			if (world instanceof Level && !world.isClientSide())
				PacketDistributor.sendToAllPlayers(new SavedDataSyncMessage(0, this));
		}

		static MapVariables clientSide = new MapVariables();

		public static MapVariables get(LevelAccessor world) {
			if (world instanceof ServerLevelAccessor serverLevelAcc) {
				return serverLevelAcc.getLevel().getServer().getLevel(Level.OVERWORLD).getDataStorage().computeIfAbsent(new SavedData.Factory<>(MapVariables::new, MapVariables::load), DATA_NAME);
			} else {
				return clientSide;
			}
		}
	}

	public record SavedDataSyncMessage(int dataType, SavedData data) implements CustomPacketPayload {
		public static final Type<SavedDataSyncMessage> TYPE = new Type<>(ResourceLocation.fromNamespaceAndPath(SeuLobatosMod.MODID, "saved_data_sync"));
		public static final StreamCodec<RegistryFriendlyByteBuf, SavedDataSyncMessage> STREAM_CODEC = StreamCodec.of((RegistryFriendlyByteBuf buffer, SavedDataSyncMessage message) -> {
			buffer.writeInt(message.dataType);
			if (message.data != null)
				buffer.writeNbt(message.data.save(new CompoundTag(), buffer.registryAccess()));
		}, (RegistryFriendlyByteBuf buffer) -> {
			int dataType = buffer.readInt();
			CompoundTag nbt = buffer.readNbt();
			SavedData data = null;
			if (nbt != null) {
				data = dataType == 0 ? new MapVariables() : new WorldVariables();
				if (data instanceof MapVariables mapVariables)
					mapVariables.read(nbt, buffer.registryAccess());
				else if (data instanceof WorldVariables worldVariables)
					worldVariables.read(nbt, buffer.registryAccess());
			}
			return new SavedDataSyncMessage(dataType, data);
		});

		@Override
		public Type<SavedDataSyncMessage> type() {
			return TYPE;
		}

		public static void handleData(final SavedDataSyncMessage message, final IPayloadContext context) {
			if (context.flow() == PacketFlow.CLIENTBOUND && message.data != null) {
				context.enqueueWork(() -> {
					if (message.dataType == 0)
						MapVariables.clientSide.read(message.data.save(new CompoundTag(), context.player().registryAccess()), context.player().registryAccess());
					else
						WorldVariables.clientSide.read(message.data.save(new CompoundTag(), context.player().registryAccess()), context.player().registryAccess());
				}).exceptionally(e -> {
					context.connection().disconnect(Component.literal(e.getMessage()));
					return null;
				});
			}
		}
	}

	public static class PlayerVariables implements INBTSerializable<CompoundTag> {
		public double coisadabombaparecendo = 0.0;
		public boolean Is_worth_of_true_espada_lobatal = false;
		public boolean crabilholipse = false;
		public double digno = 0;
		public boolean boo = false;
		public double end_comm_x = 0;
		public double end_comm_y = 0;
		public double end_comm_z = 0;
		public double killstreaksword = 0.0;
		public double LVundertal = 1.0;
		public double EXPundertale = 0;
		public double Bullets_in_revolver = 0;
		public boolean Binding_vow_turtle_master = false;
		public double cop_thing = 0;
		public double cursed_energy_item = 0;
		public boolean baseball_cooldown = false;
		public double Ultra_Instinct_Mastery = 0;
		public double PlayerHitSeuLobatosWithPrison = 0;
		public double ROTDCatches = 0;
		public double TimesSTFSummoned = 0;
		public boolean PiedadeLobatal = false;
		public boolean SkibidiTrixAlienXVideosDesbloqueado = false;

		@Override
		public CompoundTag serializeNBT(HolderLookup.Provider lookupProvider) {
			CompoundTag nbt = new CompoundTag();
			nbt.putDouble("coisadabombaparecendo", coisadabombaparecendo);
			nbt.putBoolean("Is_worth_of_true_espada_lobatal", Is_worth_of_true_espada_lobatal);
			nbt.putBoolean("crabilholipse", crabilholipse);
			nbt.putDouble("digno", digno);
			nbt.putBoolean("boo", boo);
			nbt.putDouble("end_comm_x", end_comm_x);
			nbt.putDouble("end_comm_y", end_comm_y);
			nbt.putDouble("end_comm_z", end_comm_z);
			nbt.putDouble("killstreaksword", killstreaksword);
			nbt.putDouble("LVundertal", LVundertal);
			nbt.putDouble("EXPundertale", EXPundertale);
			nbt.putDouble("Bullets_in_revolver", Bullets_in_revolver);
			nbt.putBoolean("Binding_vow_turtle_master", Binding_vow_turtle_master);
			nbt.putDouble("cop_thing", cop_thing);
			nbt.putDouble("cursed_energy_item", cursed_energy_item);
			nbt.putBoolean("baseball_cooldown", baseball_cooldown);
			nbt.putDouble("Ultra_Instinct_Mastery", Ultra_Instinct_Mastery);
			nbt.putDouble("PlayerHitSeuLobatosWithPrison", PlayerHitSeuLobatosWithPrison);
			nbt.putDouble("ROTDCatches", ROTDCatches);
			nbt.putDouble("TimesSTFSummoned", TimesSTFSummoned);
			nbt.putBoolean("PiedadeLobatal", PiedadeLobatal);
			nbt.putBoolean("SkibidiTrixAlienXVideosDesbloqueado", SkibidiTrixAlienXVideosDesbloqueado);
			return nbt;
		}

		@Override
		public void deserializeNBT(HolderLookup.Provider lookupProvider, CompoundTag nbt) {
			coisadabombaparecendo = nbt.getDouble("coisadabombaparecendo");
			Is_worth_of_true_espada_lobatal = nbt.getBoolean("Is_worth_of_true_espada_lobatal");
			crabilholipse = nbt.getBoolean("crabilholipse");
			digno = nbt.getDouble("digno");
			boo = nbt.getBoolean("boo");
			end_comm_x = nbt.getDouble("end_comm_x");
			end_comm_y = nbt.getDouble("end_comm_y");
			end_comm_z = nbt.getDouble("end_comm_z");
			killstreaksword = nbt.getDouble("killstreaksword");
			LVundertal = nbt.getDouble("LVundertal");
			EXPundertale = nbt.getDouble("EXPundertale");
			Bullets_in_revolver = nbt.getDouble("Bullets_in_revolver");
			Binding_vow_turtle_master = nbt.getBoolean("Binding_vow_turtle_master");
			cop_thing = nbt.getDouble("cop_thing");
			cursed_energy_item = nbt.getDouble("cursed_energy_item");
			baseball_cooldown = nbt.getBoolean("baseball_cooldown");
			Ultra_Instinct_Mastery = nbt.getDouble("Ultra_Instinct_Mastery");
			PlayerHitSeuLobatosWithPrison = nbt.getDouble("PlayerHitSeuLobatosWithPrison");
			ROTDCatches = nbt.getDouble("ROTDCatches");
			TimesSTFSummoned = nbt.getDouble("TimesSTFSummoned");
			PiedadeLobatal = nbt.getBoolean("PiedadeLobatal");
			SkibidiTrixAlienXVideosDesbloqueado = nbt.getBoolean("SkibidiTrixAlienXVideosDesbloqueado");
		}

		public void syncPlayerVariables(Entity entity) {
			if (entity instanceof ServerPlayer serverPlayer)
				PacketDistributor.sendToPlayer(serverPlayer, new PlayerVariablesSyncMessage(this));
		}
	}

	public record PlayerVariablesSyncMessage(PlayerVariables data) implements CustomPacketPayload {
		public static final Type<PlayerVariablesSyncMessage> TYPE = new Type<>(ResourceLocation.fromNamespaceAndPath(SeuLobatosMod.MODID, "player_variables_sync"));
		public static final StreamCodec<RegistryFriendlyByteBuf, PlayerVariablesSyncMessage> STREAM_CODEC = StreamCodec
				.of((RegistryFriendlyByteBuf buffer, PlayerVariablesSyncMessage message) -> buffer.writeNbt(message.data().serializeNBT(buffer.registryAccess())), (RegistryFriendlyByteBuf buffer) -> {
					PlayerVariablesSyncMessage message = new PlayerVariablesSyncMessage(new PlayerVariables());
					message.data.deserializeNBT(buffer.registryAccess(), buffer.readNbt());
					return message;
				});

		@Override
		public Type<PlayerVariablesSyncMessage> type() {
			return TYPE;
		}

		public static void handleData(final PlayerVariablesSyncMessage message, final IPayloadContext context) {
			if (context.flow() == PacketFlow.CLIENTBOUND && message.data != null) {
				context.enqueueWork(() -> context.player().getData(PLAYER_VARIABLES).deserializeNBT(context.player().registryAccess(), message.data.serializeNBT(context.player().registryAccess()))).exceptionally(e -> {
					context.connection().disconnect(Component.literal(e.getMessage()));
					return null;
				});
			}
		}
	}
}