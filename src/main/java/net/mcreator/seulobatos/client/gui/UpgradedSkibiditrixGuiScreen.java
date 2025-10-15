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

import net.mcreator.seulobatos.world.inventory.UpgradedSkibiditrixGuiMenu;
import net.mcreator.seulobatos.network.UpgradedSkibiditrixGuiButtonMessage;
import net.mcreator.seulobatos.init.SeuLobatosModScreens;

import com.mojang.blaze3d.systems.RenderSystem;

public class UpgradedSkibiditrixGuiScreen extends AbstractContainerScreen<UpgradedSkibiditrixGuiMenu> implements SeuLobatosModScreens.ScreenAccessor {
	private final Level world;
	private final int x, y, z;
	private final Player entity;
	private boolean menuStateUpdateActive = false;
	Button button_skibidi_armor;
	Button button_patinhas_armor;
	Button button_poder_lobatal;
	Button button_alien_x_videos;
	Button button_ultra_alien_x_videos;

	public UpgradedSkibiditrixGuiScreen(UpgradedSkibiditrixGuiMenu container, Inventory inventory, Component text) {
		super(container, inventory, text);
		this.world = container.world;
		this.x = container.x;
		this.y = container.y;
		this.z = container.z;
		this.entity = container.entity;
		this.imageWidth = 320;
		this.imageHeight = 195;
	}

	@Override
	public void updateMenuState(int elementType, String name, Object elementState) {
		menuStateUpdateActive = true;
		menuStateUpdateActive = false;
	}

	private static final ResourceLocation texture = ResourceLocation.parse("seu_lobatos:textures/screens/upgraded_skibiditrix_gui.png");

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
	}

	@Override
	public void init() {
		super.init();
		button_skibidi_armor = Button.builder(Component.translatable("gui.seu_lobatos.upgraded_skibiditrix_gui.button_skibidi_armor"), e -> {
			int x = UpgradedSkibiditrixGuiScreen.this.x;
			int y = UpgradedSkibiditrixGuiScreen.this.y;
			if (true) {
				PacketDistributor.sendToServer(new UpgradedSkibiditrixGuiButtonMessage(0, x, y, z));
				UpgradedSkibiditrixGuiButtonMessage.handleButtonAction(entity, 0, x, y, z);
			}
		}).bounds(this.leftPos + 11, this.topPos + 8, 93, 20).build();
		this.addRenderableWidget(button_skibidi_armor);
		button_patinhas_armor = Button.builder(Component.translatable("gui.seu_lobatos.upgraded_skibiditrix_gui.button_patinhas_armor"), e -> {
			int x = UpgradedSkibiditrixGuiScreen.this.x;
			int y = UpgradedSkibiditrixGuiScreen.this.y;
			if (true) {
				PacketDistributor.sendToServer(new UpgradedSkibiditrixGuiButtonMessage(1, x, y, z));
				UpgradedSkibiditrixGuiButtonMessage.handleButtonAction(entity, 1, x, y, z);
			}
		}).bounds(this.leftPos + 109, this.topPos + 8, 98, 20).build();
		this.addRenderableWidget(button_patinhas_armor);
		button_poder_lobatal = Button.builder(Component.translatable("gui.seu_lobatos.upgraded_skibiditrix_gui.button_poder_lobatal"), e -> {
			int x = UpgradedSkibiditrixGuiScreen.this.x;
			int y = UpgradedSkibiditrixGuiScreen.this.y;
			if (true) {
				PacketDistributor.sendToServer(new UpgradedSkibiditrixGuiButtonMessage(2, x, y, z));
				UpgradedSkibiditrixGuiButtonMessage.handleButtonAction(entity, 2, x, y, z);
			}
		}).bounds(this.leftPos + 215, this.topPos + 8, 93, 20).build();
		this.addRenderableWidget(button_poder_lobatal);
		button_alien_x_videos = Button.builder(Component.translatable("gui.seu_lobatos.upgraded_skibiditrix_gui.button_alien_x_videos"), e -> {
			int x = UpgradedSkibiditrixGuiScreen.this.x;
			int y = UpgradedSkibiditrixGuiScreen.this.y;
			if (true) {
				PacketDistributor.sendToServer(new UpgradedSkibiditrixGuiButtonMessage(3, x, y, z));
				UpgradedSkibiditrixGuiButtonMessage.handleButtonAction(entity, 3, x, y, z);
			}
		}).bounds(this.leftPos + 11, this.topPos + 36, 108, 20).build();
		this.addRenderableWidget(button_alien_x_videos);
		button_ultra_alien_x_videos = Button.builder(Component.translatable("gui.seu_lobatos.upgraded_skibiditrix_gui.button_ultra_alien_x_videos"), e -> {
			int x = UpgradedSkibiditrixGuiScreen.this.x;
			int y = UpgradedSkibiditrixGuiScreen.this.y;
			if (true) {
				PacketDistributor.sendToServer(new UpgradedSkibiditrixGuiButtonMessage(4, x, y, z));
				UpgradedSkibiditrixGuiButtonMessage.handleButtonAction(entity, 4, x, y, z);
			}
		}).bounds(this.leftPos + 125, this.topPos + 36, 139, 20).build();
		this.addRenderableWidget(button_ultra_alien_x_videos);
	}
}