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

import net.mcreator.seulobatos.world.inventory.PagarMenu;
import net.mcreator.seulobatos.network.PagarButtonMessage;
import net.mcreator.seulobatos.init.SeuLobatosModScreens;

import com.mojang.blaze3d.systems.RenderSystem;

public class PagarScreen extends AbstractContainerScreen<PagarMenu> implements SeuLobatosModScreens.ScreenAccessor {
	private final Level world;
	private final int x, y, z;
	private final Player entity;
	private boolean menuStateUpdateActive = false;
	Button button_sim;
	Button button_nao;

	public PagarScreen(PagarMenu container, Inventory inventory, Component text) {
		super(container, inventory, text);
		this.world = container.world;
		this.x = container.x;
		this.y = container.y;
		this.z = container.z;
		this.entity = container.entity;
		this.imageWidth = 248;
		this.imageHeight = 166;
	}

	@Override
	public void updateMenuState(int elementType, String name, Object elementState) {
		menuStateUpdateActive = true;
		menuStateUpdateActive = false;
	}

	private static final ResourceLocation texture = ResourceLocation.parse("seu_lobatos:textures/screens/pagar.png");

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
		guiGraphics.drawString(this.font, Component.translatable("gui.seu_lobatos.pagar.label_voce_esta_devendo_10_dolares_par"), 7, 13, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.seu_lobatos.pagar.label_voce_ira_pagar"), 85, 27, -12829636, false);
	}

	@Override
	public void init() {
		super.init();
		button_sim = Button.builder(Component.translatable("gui.seu_lobatos.pagar.button_sim"), e -> {
			int x = PagarScreen.this.x;
			int y = PagarScreen.this.y;
			if (true) {
				PacketDistributor.sendToServer(new PagarButtonMessage(0, x, y, z));
				PagarButtonMessage.handleButtonAction(entity, 0, x, y, z);
			}
		}).bounds(this.leftPos + 49, this.topPos + 96, 40, 20).build();
		this.addRenderableWidget(button_sim);
		button_nao = Button.builder(Component.translatable("gui.seu_lobatos.pagar.button_nao"), e -> {
			int x = PagarScreen.this.x;
			int y = PagarScreen.this.y;
			if (true) {
				PacketDistributor.sendToServer(new PagarButtonMessage(1, x, y, z));
				PagarButtonMessage.handleButtonAction(entity, 1, x, y, z);
			}
		}).bounds(this.leftPos + 169, this.topPos + 96, 40, 20).build();
		this.addRenderableWidget(button_nao);
	}
}