package net.mcreator.seulobatos.client.gui;

import net.minecraft.world.level.Level;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.network.chat.Component;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.GuiGraphics;

import net.mcreator.seulobatos.world.inventory.MapedinoguiMenu;
import net.mcreator.seulobatos.init.SeuLobatosModScreens;

import com.mojang.blaze3d.systems.RenderSystem;

public class MapedinoguiScreen extends AbstractContainerScreen<MapedinoguiMenu> implements SeuLobatosModScreens.ScreenAccessor {
	private final Level world;
	private final int x, y, z;
	private final Player entity;
	private boolean menuStateUpdateActive = false;
	Button button_nao;
	Button button_p;

	public MapedinoguiScreen(MapedinoguiMenu container, Inventory inventory, Component text) {
		super(container, inventory, text);
		this.world = container.world;
		this.x = container.x;
		this.y = container.y;
		this.z = container.z;
		this.entity = container.entity;
		this.imageWidth = 178;
		this.imageHeight = 166;
	}

	@Override
	public void updateMenuState(int elementType, String name, Object elementState) {
		menuStateUpdateActive = true;
		menuStateUpdateActive = false;
	}

	private static final ResourceLocation texture = ResourceLocation.parse("seu_lobatos:textures/screens/mapedinogui.png");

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
		guiGraphics.blit(RenderType::guiTextured, ResourceLocation.parse("seu_lobatos:textures/screens/papeloaoao.png"), this.leftPos + -199, this.topPos + -7, 0, 0, 200, 178, 200, 178);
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
		guiGraphics.drawString(this.font, Component.translatable("gui.seu_lobatos.mapedinogui.label_ola_meu_nome_e_mapedino_e_eu_so"), 549, 344, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.seu_lobatos.mapedinogui.label_ola_meu_nome_e_mapedino"), -124, 23, -1, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.seu_lobatos.mapedinogui.label_eu_guardo"), -93, 38, -1, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.seu_lobatos.mapedinogui.label_coisas_toxicas"), -104, 63, -1, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.seu_lobatos.mapedinogui.label_eu_sou_util"), -97, 86, -1, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.seu_lobatos.mapedinogui.label_ou"), -64, 123, -1, false);
	}

	@Override
	public void init() {
		super.init();
		button_nao = Button.builder(Component.translatable("gui.seu_lobatos.mapedinogui.button_nao"), e -> {
		}).bounds(this.leftPos + -108, this.topPos + 118, 40, 20).build();
		this.addRenderableWidget(button_nao);
		button_p = Button.builder(Component.translatable("gui.seu_lobatos.mapedinogui.button_p"), e -> {
		}).bounds(this.leftPos + -50, this.topPos + 118, 30, 20).build();
		this.addRenderableWidget(button_p);
	}
}