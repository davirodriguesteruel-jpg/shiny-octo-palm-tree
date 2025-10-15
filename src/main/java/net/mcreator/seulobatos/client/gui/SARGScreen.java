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

import net.mcreator.seulobatos.world.inventory.SARGMenu;
import net.mcreator.seulobatos.network.SARGButtonMessage;
import net.mcreator.seulobatos.init.SeuLobatosModScreens;

import com.mojang.blaze3d.systems.RenderSystem;

public class SARGScreen extends AbstractContainerScreen<SARGMenu> implements SeuLobatosModScreens.ScreenAccessor {
	private final Level world;
	private final int x, y, z;
	private final Player entity;
	private boolean menuStateUpdateActive = false;
	Button button_seu_lobatos_true_form_summoner;
	Button button_seu_lobatos_summoner;
	Button button_kinder_bazuka;
	Button button_totem_da_shoppe;

	public SARGScreen(SARGMenu container, Inventory inventory, Component text) {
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

	private static final ResourceLocation texture = ResourceLocation.parse("seu_lobatos:textures/screens/sarg.png");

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
		button_seu_lobatos_true_form_summoner = Button.builder(Component.translatable("gui.seu_lobatos.sarg.button_seu_lobatos_true_form_summoner"), e -> {
			int x = SARGScreen.this.x;
			int y = SARGScreen.this.y;
			if (true) {
				PacketDistributor.sendToServer(new SARGButtonMessage(0, x, y, z));
				SARGButtonMessage.handleButtonAction(entity, 0, x, y, z);
			}
		}).bounds(this.leftPos + 6, this.topPos + 8, 181, 20).build();
		this.addRenderableWidget(button_seu_lobatos_true_form_summoner);
		button_seu_lobatos_summoner = Button.builder(Component.translatable("gui.seu_lobatos.sarg.button_seu_lobatos_summoner"), e -> {
			int x = SARGScreen.this.x;
			int y = SARGScreen.this.y;
			if (true) {
				PacketDistributor.sendToServer(new SARGButtonMessage(1, x, y, z));
				SARGButtonMessage.handleButtonAction(entity, 1, x, y, z);
			}
		}).bounds(this.leftPos + 7, this.topPos + 36, 129, 20).build();
		this.addRenderableWidget(button_seu_lobatos_summoner);
		button_kinder_bazuka = Button.builder(Component.translatable("gui.seu_lobatos.sarg.button_kinder_bazuka"), e -> {
			int x = SARGScreen.this.x;
			int y = SARGScreen.this.y;
			if (true) {
				PacketDistributor.sendToServer(new SARGButtonMessage(2, x, y, z));
				SARGButtonMessage.handleButtonAction(entity, 2, x, y, z);
			}
		}).bounds(this.leftPos + 7, this.topPos + 60, 93, 20).build();
		this.addRenderableWidget(button_kinder_bazuka);
		button_totem_da_shoppe = Button.builder(Component.translatable("gui.seu_lobatos.sarg.button_totem_da_shoppe"), e -> {
			int x = SARGScreen.this.x;
			int y = SARGScreen.this.y;
			if (true) {
				PacketDistributor.sendToServer(new SARGButtonMessage(3, x, y, z));
				SARGButtonMessage.handleButtonAction(entity, 3, x, y, z);
			}
		}).bounds(this.leftPos + 7, this.topPos + 82, 103, 20).build();
		this.addRenderableWidget(button_totem_da_shoppe);
	}
}