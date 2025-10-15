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

import net.mcreator.seulobatos.world.inventory.CaptchaMenu;
import net.mcreator.seulobatos.network.CaptchaButtonMessage;
import net.mcreator.seulobatos.init.SeuLobatosModScreens;

import com.mojang.blaze3d.systems.RenderSystem;

public class CaptchaScreen extends AbstractContainerScreen<CaptchaMenu> implements SeuLobatosModScreens.ScreenAccessor {
	private final Level world;
	private final int x, y, z;
	private final Player entity;
	private boolean menuStateUpdateActive = false;
	Button button_red;
	Button button_yellow;
	Button button_blue;

	public CaptchaScreen(CaptchaMenu container, Inventory inventory, Component text) {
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

	private static final ResourceLocation texture = ResourceLocation.parse("seu_lobatos:textures/screens/captcha.png");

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
		guiGraphics.blit(RenderType::guiTextured, ResourceLocation.parse("seu_lobatos:textures/screens/red.png"), this.leftPos + 75, this.topPos + 45, 0, 0, 16, 16, 16, 16);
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
		guiGraphics.drawString(this.font, Component.translatable("gui.seu_lobatos.captcha.label_what_color_is_this"), 38, 31, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.seu_lobatos.captcha.label_captcha"), 6, 6, -12829636, false);
	}

	@Override
	public void init() {
		super.init();
		button_red = Button.builder(Component.translatable("gui.seu_lobatos.captcha.button_red"), e -> {
			int x = CaptchaScreen.this.x;
			int y = CaptchaScreen.this.y;
			if (true) {
				PacketDistributor.sendToServer(new CaptchaButtonMessage(0, x, y, z));
				CaptchaButtonMessage.handleButtonAction(entity, 0, x, y, z);
			}
		}).bounds(this.leftPos + 66, this.topPos + 91, 40, 20).build();
		this.addRenderableWidget(button_red);
		button_yellow = Button.builder(Component.translatable("gui.seu_lobatos.captcha.button_yellow"), e -> {
			int x = CaptchaScreen.this.x;
			int y = CaptchaScreen.this.y;
			if (true) {
				PacketDistributor.sendToServer(new CaptchaButtonMessage(1, x, y, z));
				CaptchaButtonMessage.handleButtonAction(entity, 1, x, y, z);
			}
		}).bounds(this.leftPos + 5, this.topPos + 92, 56, 20).build();
		this.addRenderableWidget(button_yellow);
		button_blue = Button.builder(Component.translatable("gui.seu_lobatos.captcha.button_blue"), e -> {
			int x = CaptchaScreen.this.x;
			int y = CaptchaScreen.this.y;
			if (true) {
				PacketDistributor.sendToServer(new CaptchaButtonMessage(2, x, y, z));
				CaptchaButtonMessage.handleButtonAction(entity, 2, x, y, z);
			}
		}).bounds(this.leftPos + 116, this.topPos + 92, 46, 20).build();
		this.addRenderableWidget(button_blue);
	}
}