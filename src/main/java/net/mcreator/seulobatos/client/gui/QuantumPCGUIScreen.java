package net.mcreator.seulobatos.client.gui;

import net.minecraft.world.level.Level;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.network.chat.Component;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.GuiGraphics;

import net.mcreator.seulobatos.world.inventory.QuantumPCGUIMenu;
import net.mcreator.seulobatos.init.SeuLobatosModScreens;

import com.mojang.blaze3d.systems.RenderSystem;

public class QuantumPCGUIScreen extends AbstractContainerScreen<QuantumPCGUIMenu> implements SeuLobatosModScreens.ScreenAccessor {
	private final Level world;
	private final int x, y, z;
	private final Player entity;
	private boolean menuStateUpdateActive = false;

	public QuantumPCGUIScreen(QuantumPCGUIMenu container, Inventory inventory, Component text) {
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

	private static final ResourceLocation texture = ResourceLocation.parse("seu_lobatos:textures/screens/quantum_pcgui.png");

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
		guiGraphics.drawString(this.font, Component.translatable("gui.seu_lobatos.quantum_pcgui.label_192143734914"), 18, 17, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.seu_lobatos.quantum_pcgui.label_192184203234111"), 18, 30, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.seu_lobatos.quantum_pcgui.label_19246180152"), 19, 43, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.seu_lobatos.quantum_pcgui.label_19212716215012"), 19, 57, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.seu_lobatos.quantum_pcgui.label_1921641069053"), 19, 71, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.seu_lobatos.quantum_pcgui.label_e_mais_122468897123653_ips"), 12, 99, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.seu_lobatos.quantum_pcgui.label_empty"), 21, 80, -12829636, false);
	}

	@Override
	public void init() {
		super.init();
	}
}