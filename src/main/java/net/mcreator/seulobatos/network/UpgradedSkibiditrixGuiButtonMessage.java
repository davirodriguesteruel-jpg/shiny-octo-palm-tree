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

import net.mcreator.seulobatos.procedures.UskibiditrixUAXVProcedure;
import net.mcreator.seulobatos.procedures.UskibiditrixSAPProcedure;
import net.mcreator.seulobatos.procedures.UskibiditrixPLPProcedure;
import net.mcreator.seulobatos.procedures.UskibiditrixPAPProcedure;
import net.mcreator.seulobatos.procedures.UskibiditrixAXVProcedure;
import net.mcreator.seulobatos.SeuLobatosMod;

@EventBusSubscriber(bus = EventBusSubscriber.Bus.MOD)
public record UpgradedSkibiditrixGuiButtonMessage(int buttonID, int x, int y, int z) implements CustomPacketPayload {

	public static final Type<UpgradedSkibiditrixGuiButtonMessage> TYPE = new Type<>(ResourceLocation.fromNamespaceAndPath(SeuLobatosMod.MODID, "upgraded_skibiditrix_gui_buttons"));
	public static final StreamCodec<RegistryFriendlyByteBuf, UpgradedSkibiditrixGuiButtonMessage> STREAM_CODEC = StreamCodec.of((RegistryFriendlyByteBuf buffer, UpgradedSkibiditrixGuiButtonMessage message) -> {
		buffer.writeInt(message.buttonID);
		buffer.writeInt(message.x);
		buffer.writeInt(message.y);
		buffer.writeInt(message.z);
	}, (RegistryFriendlyByteBuf buffer) -> new UpgradedSkibiditrixGuiButtonMessage(buffer.readInt(), buffer.readInt(), buffer.readInt(), buffer.readInt()));
	@Override
	public Type<UpgradedSkibiditrixGuiButtonMessage> type() {
		return TYPE;
	}

	public static void handleData(final UpgradedSkibiditrixGuiButtonMessage message, final IPayloadContext context) {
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

			UskibiditrixSAPProcedure.execute(world, x, y, z, entity);
		}
		if (buttonID == 1) {

			UskibiditrixPAPProcedure.execute(world, x, y, z, entity);
		}
		if (buttonID == 2) {

			UskibiditrixPLPProcedure.execute(world, x, y, z, entity);
		}
		if (buttonID == 3) {

			UskibiditrixAXVProcedure.execute(world, x, y, z, entity);
		}
		if (buttonID == 4) {

			UskibiditrixUAXVProcedure.execute(world, x, y, z, entity);
		}
	}

	@SubscribeEvent
	public static void registerMessage(FMLCommonSetupEvent event) {
		SeuLobatosMod.addNetworkMessage(UpgradedSkibiditrixGuiButtonMessage.TYPE, UpgradedSkibiditrixGuiButtonMessage.STREAM_CODEC, UpgradedSkibiditrixGuiButtonMessage::handleData);
	}
}