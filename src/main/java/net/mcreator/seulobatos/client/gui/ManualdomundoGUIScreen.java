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

import net.mcreator.seulobatos.world.inventory.ManualdomundoGUIMenu;
import net.mcreator.seulobatos.network.ManualdomundoGUIButtonMessage;
import net.mcreator.seulobatos.init.SeuLobatosModScreens;

import com.mojang.blaze3d.systems.RenderSystem;

public class ManualdomundoGUIScreen extends AbstractContainerScreen<ManualdomundoGUIMenu> implements SeuLobatosModScreens.ScreenAccessor {
	private final Level world;
	private final int x, y, z;
	private final Player entity;
	private boolean menuStateUpdateActive = false;
	Button button_summoners_e_rituais;
	Button button_crafts_caseiros;

	public ManualdomundoGUIScreen(ManualdomundoGUIMenu container, Inventory inventory, Component text) {
		super(container, inventory, text);
		this.world = container.world;
		this.x = container.x;
		this.y = container.y;
		this.z = container.z;
		this.entity = container.entity;
		this.imageWidth = 423;
		this.imageHeight = 236;
	}

	@Override
	public void updateMenuState(int elementType, String name, Object elementState) {
		menuStateUpdateActive = true;
		menuStateUpdateActive = false;
	}

	private static final ResourceLocation texture = ResourceLocation.parse("seu_lobatos:textures/screens/manualdomundo_gui.png");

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
		guiGraphics.drawString(this.font, Component.translatable("gui.seu_lobatos.manualdomundo_gui.label_manual_do_mundo"), 181, 6, -12829636, false);
	}

	@Override
	public void init() {
		super.init();
		button_summoners_e_rituais = Button.builder(Component.translatable("gui.seu_lobatos.manualdomundo_gui.button_summoners_e_rituais"), e -> {
			int x = ManualdomundoGUIScreen.this.x;
			int y = ManualdomundoGUIScreen.this.y;
			if (true) {
				PacketDistributor.sendToServer(new ManualdomundoGUIButtonMessage(0, x, y, z));
				ManualdomundoGUIButtonMessage.handleButtonAction(entity, 0, x, y, z);
			}
		}).bounds(this.leftPos + 8, this.topPos + 20, 134, 20).build();
		this.addRenderableWidget(button_summoners_e_rituais);
		button_crafts_caseiros = Button.builder(Component.translatable("gui.seu_lobatos.manualdomundo_gui.button_crafts_caseiros"), e -> {
			int x = ManualdomundoGUIScreen.this.x;
			int y = ManualdomundoGUIScreen.this.y;
			if (true) {
				PacketDistributor.sendToServer(new ManualdomundoGUIButtonMessage(1, x, y, z));
				ManualdomundoGUIButtonMessage.handleButtonAction(entity, 1, x, y, z);
			}
		}).bounds(this.leftPos + 165, this.topPos + 20, 103, 20).build();
		this.addRenderableWidget(button_crafts_caseiros);
	}
}