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

import net.mcreator.seulobatos.procedures.WhatsappopenedProcedure;
import net.mcreator.seulobatos.procedures.ShopeeappopenedProcedure;
import net.mcreator.seulobatos.procedures.ProcuraempregoappopenedProcedure;
import net.mcreator.seulobatos.procedures.LobatosairlinesappopenedProcedure;
import net.mcreator.seulobatos.procedures.BrawlstarsbuttonclickedProcedure;
import net.mcreator.seulobatos.SeuLobatosMod;

@EventBusSubscriber(bus = EventBusSubscriber.Bus.MOD)
public record SamSkibidiGuiButtonMessage(int buttonID, int x, int y, int z) implements CustomPacketPayload {

	public static final Type<SamSkibidiGuiButtonMessage> TYPE = new Type<>(ResourceLocation.fromNamespaceAndPath(SeuLobatosMod.MODID, "sam_skibidi_gui_buttons"));
	public static final StreamCodec<RegistryFriendlyByteBuf, SamSkibidiGuiButtonMessage> STREAM_CODEC = StreamCodec.of((RegistryFriendlyByteBuf buffer, SamSkibidiGuiButtonMessage message) -> {
		buffer.writeInt(message.buttonID);
		buffer.writeInt(message.x);
		buffer.writeInt(message.y);
		buffer.writeInt(message.z);
	}, (RegistryFriendlyByteBuf buffer) -> new SamSkibidiGuiButtonMessage(buffer.readInt(), buffer.readInt(), buffer.readInt(), buffer.readInt()));
	@Override
	public Type<SamSkibidiGuiButtonMessage> type() {
		return TYPE;
	}

	public static void handleData(final SamSkibidiGuiButtonMessage message, final IPayloadContext context) {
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

			ShopeeappopenedProcedure.execute(world, x, y, z, entity);
		}
		if (buttonID == 1) {

			WhatsappopenedProcedure.execute(world, x, y, z, entity);
		}
		if (buttonID == 2) {

			LobatosairlinesappopenedProcedure.execute(world, x, y, z, entity);
		}
		if (buttonID == 3) {

			ProcuraempregoappopenedProcedure.execute(world, x, y, z, entity);
		}
		if (buttonID == 4) {

			BrawlstarsbuttonclickedProcedure.execute(entity);
		}
	}

	@SubscribeEvent
	public static void registerMessage(FMLCommonSetupEvent event) {
		SeuLobatosMod.addNetworkMessage(SamSkibidiGuiButtonMessage.TYPE, SamSkibidiGuiButtonMessage.STREAM_CODEC, SamSkibidiGuiButtonMessage::handleData);
	}
}