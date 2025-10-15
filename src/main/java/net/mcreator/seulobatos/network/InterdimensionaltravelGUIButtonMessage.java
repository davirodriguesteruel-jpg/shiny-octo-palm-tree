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

import net.mcreator.seulobatos.procedures.QuantumswordtrigrinhoProcedure;
import net.mcreator.seulobatos.procedures.QuantumswordskibididimensionProcedure;
import net.mcreator.seulobatos.procedures.QuantumswordshrekProcedure;
import net.mcreator.seulobatos.procedures.QuantumswordpoProcedure;
import net.mcreator.seulobatos.procedures.QuantumswordpatinhaProcedure;
import net.mcreator.seulobatos.procedures.QuantumswordoverworldProcedure;
import net.mcreator.seulobatos.procedures.QuantumswordnetherProcedure;
import net.mcreator.seulobatos.procedures.QuantumswordmoonProcedure;
import net.mcreator.seulobatos.procedures.QuantumswordfourthdimensionProcedure;
import net.mcreator.seulobatos.procedures.QuantumswordforgottenProcedure;
import net.mcreator.seulobatos.procedures.QuantumswordendProcedure;
import net.mcreator.seulobatos.procedures.QuantumsworddentalProcedure;
import net.mcreator.seulobatos.procedures.QuantumswordceleiroProcedure;
import net.mcreator.seulobatos.procedures.QuantumswordbackroomsProcedure;
import net.mcreator.seulobatos.SeuLobatosMod;

@EventBusSubscriber(bus = EventBusSubscriber.Bus.MOD)
public record InterdimensionaltravelGUIButtonMessage(int buttonID, int x, int y, int z) implements CustomPacketPayload {

	public static final Type<InterdimensionaltravelGUIButtonMessage> TYPE = new Type<>(ResourceLocation.fromNamespaceAndPath(SeuLobatosMod.MODID, "interdimensionaltravel_gui_buttons"));
	public static final StreamCodec<RegistryFriendlyByteBuf, InterdimensionaltravelGUIButtonMessage> STREAM_CODEC = StreamCodec.of((RegistryFriendlyByteBuf buffer, InterdimensionaltravelGUIButtonMessage message) -> {
		buffer.writeInt(message.buttonID);
		buffer.writeInt(message.x);
		buffer.writeInt(message.y);
		buffer.writeInt(message.z);
	}, (RegistryFriendlyByteBuf buffer) -> new InterdimensionaltravelGUIButtonMessage(buffer.readInt(), buffer.readInt(), buffer.readInt(), buffer.readInt()));
	@Override
	public Type<InterdimensionaltravelGUIButtonMessage> type() {
		return TYPE;
	}

	public static void handleData(final InterdimensionaltravelGUIButtonMessage message, final IPayloadContext context) {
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

			QuantumswordnetherProcedure.execute(entity);
		}
		if (buttonID == 1) {

			QuantumswordendProcedure.execute(entity);
		}
		if (buttonID == 2) {

			QuantumswordceleiroProcedure.execute(entity);
		}
		if (buttonID == 3) {

			QuantumswordskibididimensionProcedure.execute(entity);
		}
		if (buttonID == 4) {

			QuantumswordpatinhaProcedure.execute(entity);
		}
		if (buttonID == 5) {

			QuantumswordmoonProcedure.execute(entity);
		}
		if (buttonID == 6) {

			QuantumswordtrigrinhoProcedure.execute(entity);
		}
		if (buttonID == 7) {

			QuantumswordforgottenProcedure.execute(entity);
		}
		if (buttonID == 8) {

			QuantumswordbackroomsProcedure.execute(entity);
		}
		if (buttonID == 9) {

			QuantumswordoverworldProcedure.execute(entity);
		}
		if (buttonID == 10) {

			QuantumswordpoProcedure.execute(entity);
		}
		if (buttonID == 11) {

			QuantumswordshrekProcedure.execute(entity);
		}
		if (buttonID == 12) {

			QuantumsworddentalProcedure.execute(entity);
		}
		if (buttonID == 13) {

			QuantumswordfourthdimensionProcedure.execute(entity);
		}
	}

	@SubscribeEvent
	public static void registerMessage(FMLCommonSetupEvent event) {
		SeuLobatosMod.addNetworkMessage(InterdimensionaltravelGUIButtonMessage.TYPE, InterdimensionaltravelGUIButtonMessage.STREAM_CODEC, InterdimensionaltravelGUIButtonMessage::handleData);
	}
}