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

import net.mcreator.seulobatos.world.inventory.CoisascaseirasGUIMenu;
import net.mcreator.seulobatos.network.CoisascaseirasGUIButtonMessage;
import net.mcreator.seulobatos.init.SeuLobatosModScreens;

import com.mojang.blaze3d.systems.RenderSystem;

public class CoisascaseirasGUIScreen extends AbstractContainerScreen<CoisascaseirasGUIMenu> implements SeuLobatosModScreens.ScreenAccessor {
	private final Level world;
	private final int x, y, z;
	private final Player entity;
	private boolean menuStateUpdateActive = false;
	Button button_bomba_nuclear;

	public CoisascaseirasGUIScreen(CoisascaseirasGUIMenu container, Inventory inventory, Component text) {
		super(container, inventory, text);
		this.world = container.world;
		this.x = container.x;
		this.y = container.y;
		this.z = container.z;
		this.entity = container.entity;
		this.imageWidth = 422;
		this.imageHeight = 240;
	}

	@Override
	public void updateMenuState(int elementType, String name, Object elementState) {
		menuStateUpdateActive = true;
		menuStateUpdateActive = false;
	}

	private static final ResourceLocation texture = ResourceLocation.parse("seu_lobatos:textures/screens/coisascaseiras_gui.png");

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
		guiGraphics.drawString(this.font, Component.translatable("gui.seu_lobatos.coisascaseiras_gui.label_manual_do_mundo"), 189, 4, -12829636, false);
	}

	@Override
	public void init() {
		super.init();
		button_bomba_nuclear = Button.builder(Component.translatable("gui.seu_lobatos.coisascaseiras_gui.button_bomba_nuclear"), e -> {
			int x = CoisascaseirasGUIScreen.this.x;
			int y = CoisascaseirasGUIScreen.this.y;
			if (true) {
				PacketDistributor.sendToServer(new CoisascaseirasGUIButtonMessage(0, x, y, z));
				CoisascaseirasGUIButtonMessage.handleButtonAction(entity, 0, x, y, z);
			}
		}).bounds(this.leftPos + 9, this.topPos + 36, 93, 20).build();
		this.addRenderableWidget(button_bomba_nuclear);
	}
}