package net.mcreator.seulobatos.network;

import net.neoforged.neoforge.network.handling.IPayloadContext;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;

import net.minecraft.world.level.Level;
import net.minecraft.world.entity.player.Player;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.network.protocol.PacketFlow;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.chat.Component;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.core.BlockPos;

import net.mcreator.seulobatos.procedures.ELSCCDProcedure;
import net.mcreator.seulobatos.procedures.ELSCCCProcedure;
import net.mcreator.seulobatos.procedures.EDFSCCDProcedure;
import net.mcreator.seulobatos.procedures.EDFSCCCProcedure;
import net.mcreator.seulobatos.procedures.DPSCCDProcedure;
import net.mcreator.seulobatos.procedures.DPSCCCProcedure;
import net.mcreator.seulobatos.procedures.CMSCCDProcedure;
import net.mcreator.seulobatos.procedures.CMSCCCCProcedure;
import net.mcreator.seulobatos.procedures.ACSCCDProcedure;
import net.mcreator.seulobatos.procedures.ACSCCCProcedure;
import net.mcreator.seulobatos.SeuLobatosMod;

@EventBusSubscriber(bus = EventBusSubscriber.Bus.MOD)
public record ShopeeButtonMessage(int buttonID, int x, int y, int z) implements CustomPacketPayload {

	public static final Type<ShopeeButtonMessage> TYPE = new Type<>(ResourceLocation.fromNamespaceAndPath(SeuLobatosMod.MODID, "shopee_buttons"));
	public static final StreamCodec<RegistryFriendlyByteBuf, ShopeeButtonMessage> STREAM_CODEC = StreamCodec.of((RegistryFriendlyByteBuf buffer, ShopeeButtonMessage message) -> {
		buffer.writeInt(message.buttonID);
		buffer.writeInt(message.x);
		buffer.writeInt(message.y);
		buffer.writeInt(message.z);
	}, (RegistryFriendlyByteBuf buffer) -> new ShopeeButtonMessage(buffer.readInt(), buffer.readInt(), buffer.readInt(), buffer.readInt()));
	@Override
	public Type<ShopeeButtonMessage> type() {
		return TYPE;
	}

	public static void handleData(final ShopeeButtonMessage message, final IPayloadContext context) {
		if (context.flow() == PacketFlow.SERVERBOUND) {
			context.enqueueWork(() -> handleButtonAction(context.player(), message.buttonID, message.x, message.y, message.z)).exceptionally(e -> {
				context.connection().disconnect(Component.literal(e.getMessage()));
				return null;
			});
		}
	}

	public static void handleButtonAction(Player entity, int buttonID, int x, int y, int z) {
		Level world = entity.level();
		// security measure to prevent arbitrary chunk generation
		if (!world.hasChunkAt(new BlockPos(x, y, z)))
			return;
		if (buttonID == 0) {

			CMSCCDProcedure.execute(world, x, y, z, entity);
		}
		if (buttonID == 1) {

			CMSCCCCProcedure.execute(world, x, y, z, entity);
		}
		if (buttonID == 2) {

			ELSCCDProcedure.execute(world, x, y, z, entity);
		}
		if (buttonID == 3) {

			ELSCCCProcedure.execute(world, x, y, z, entity);
		}
		if (buttonID == 4) {

			DPSCCDProcedure.execute(world, x, y, z, entity);
		}
		if (buttonID == 5) {

			DPSCCCProcedure.execute(world, x, y, z, entity);
		}
		if (buttonID == 6) {

			ACSCCDProcedure.execute(world, x, y, z, entity);
		}
		if (buttonID == 7) {

			ACSCCCProcedure.execute(world, x, y, z, entity);
		}
		if (buttonID == 8) {

			EDFSCCDProcedure.execute(world, x, y, z, entity);
		}
		if (buttonID == 9) {

			EDFSCCCProcedure.execute(world, x, y, z, entity);
		}
	}

	@SubscribeEvent
	public static void registerMessage(FMLCommonSetupEvent event) {
		SeuLobatosMod.addNetworkMessage(ShopeeButtonMessage.TYPE, ShopeeButtonMessage.STREAM_CODEC, ShopeeButtonMessage::handleData);
	}
}