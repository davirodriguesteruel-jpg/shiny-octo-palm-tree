package net.mcreator.seulobatos.client.gui;

import net.neoforged.neoforge.network.PacketDistributor;

import net.minecraft.world.level.Level;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.network.chat.Component;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.GuiGraphics;

import net.mcreator.seulobatos.world.inventory.LigacaodoskibratossaurossamskibidiMenu;
import net.mcreator.seulobatos.network.LigacaodoskibratossaurossamskibidiButtonMessage;
import net.mcreator.seulobatos.init.SeuLobatosModScreens;

import com.mojang.blaze3d.systems.RenderSystem;

public class LigacaodoskibratossaurossamskibidiScreen extends AbstractContainerScreen<LigacaodoskibratossaurossamskibidiMenu> implements SeuLobatosModScreens.ScreenAccessor {
	private final Level world;
	private final int x, y, z;
	private final Player entity;
	private boolean menuStateUpdateActive = false;
	Button button_atender;
	Button button_recusar;

	public LigacaodoskibratossaurossamskibidiScreen(LigacaodoskibratossaurossamskibidiMenu container, Inventory inventory, Component text) {
		super(container, inventory, text);
		this.world = container.world;
		this.x = container.x;
		this.y = container.y;
		this.z = container.z;
		this.entity = container.entity;
		this.imageWidth = 176;
		this.imageHeight = 166;
	}

	@Override
	public void updateMenuState(int elementType, String name, Object elementState) {
		menuStateUpdateActive = true;
		menuStateUpdateActive = false;
	}

	private static final ResourceLocation texture = ResourceLocation.parse("seu_lobatos:textures/screens/ligacaodoskibratossaurossamskibidi.png");

	@Override
	public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTicks) {
		super.render(guiGraphics, mouseX, mouseY, partialTicks);
		this.renderTooltip(guiGraphics, mouseX, mouseY);
	}

	@Override
	protected void renderBg(GuiGraphics guiGraphics, float partialTicks, int mouseX, int mouseY) {
		RenderSystem.setShaderColor(1, 1, 1, 1);
		RenderSystem.enableBlend();
		RenderSystem.defaultBlendFunc();
		guiGraphics.blit(RenderType::guiTextured, texture, this.leftPos, this.topPos, 0, 0, this.imageWidth, this.imageHeight, this.imageWidth, this.imageHeight);
		guiGraphics.blit(RenderType::guiTextured, ResourceLocation.parse("seu_lobatos:textures/screens/captura_de_tela_2024-06-03_163927.png"), this.leftPos + 1, this.topPos + -2, 0, 0, 175, 168, 175, 168);
		guiGraphics.blit(RenderType::guiTextured, ResourceLocation.parse("seu_lobatos:textures/screens/captura_de_tela_2024-06-03_16420.png"), this.leftPos + 73, this.topPos + 24, 0, 0, 32, 32, 32, 32);
		RenderSystem.disableBlend();
	}

	@Override
	public boolean keyPressed(int key, int b, int c) {
		if (key == 256) {
			this.minecraft.player.closeContainer();
			return true;
		}
		return super.keyPressed(key, b, c);
	}

	@Override
	protected void renderLabels(GuiGraphics guiGraphics, int mouseX, int mouseY) {
		guiGraphics.drawString(this.font, Component.translatable("gui.seu_lobatos.ligacaodoskibratossaurossamskibidi.label_whatsapp"), 65, 1, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.seu_lobatos.ligacaodoskibratossaurossamskibidi.label_skibiratossauros_esta_ligando"), 17, 66, -12829636, false);
	}

	@Override
	public void init() {
		super.init();
		button_atender = Button.builder(Component.translatable("gui.seu_lobatos.ligacaodoskibratossaurossamskibidi.button_atender"), e -> {
			int x = LigacaodoskibratossaurossamskibidiScreen.this.x;
			int y = LigacaodoskibratossaurossamskibidiScreen.this.y;
			if (true) {
				PacketDistributor.sendToServer(new LigacaodoskibratossaurossamskibidiButtonMessage(0, x, y, z));
				LigacaodoskibratossaurossamskibidiButtonMessage.handleButtonAction(entity, 0, x, y, z);
			}
		}).bounds(this.leftPos + 60, this.topPos + 85, 61, 20).build();
		this.addRenderableWidget(button_atender);
		button_recusar = Button.builder(Component.translatable("gui.seu_lobatos.ligacaodoskibratossaurossamskibidi.button_recusar"), e -> {
			int x = LigacaodoskibratossaurossamskibidiScreen.this.x;
			int y = LigacaodoskibratossaurossamskibidiScreen.this.y;
			if (true) {
				PacketDistributor.sendToServer(new LigacaodoskibratossaurossamskibidiButtonMessage(1, x, y, z));
				LigacaodoskibratossaurossamskibidiButtonMessage.handleButtonAction(entity, 1, x, y, z);
			}
		}).bounds(this.leftPos + 60, this.topPos + 109, 61, 20).build();
		this.addRenderableWidget(button_recusar);
	}
}