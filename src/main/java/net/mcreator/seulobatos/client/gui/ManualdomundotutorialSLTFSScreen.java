package net.mcreator.seulobatos.client.gui;

import net.minecraft.world.level.Level;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.network.chat.Component;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.GuiGraphics;

import net.mcreator.seulobatos.world.inventory.ManualdomundotutorialSLTFSMenu;
import net.mcreator.seulobatos.init.SeuLobatosModScreens;

import com.mojang.blaze3d.systems.RenderSystem;

public class ManualdomundotutorialSLTFSScreen extends AbstractContainerScreen<ManualdomundotutorialSLTFSMenu> implements SeuLobatosModScreens.ScreenAccessor {
	private final Level world;
	private final int x, y, z;
	private final Player entity;
	private boolean menuStateUpdateActive = false;

	public ManualdomundotutorialSLTFSScreen(ManualdomundotutorialSLTFSMenu container, Inventory inventory, Component text) {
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

	private static final ResourceLocation texture = ResourceLocation.parse("seu_lobatos:textures/screens/manualdomundotutorial_sltfs.png");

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
		guiGraphics.blit(RenderType::guiTextured, ResourceLocation.parse("seu_lobatos:textures/screens/coisa_do_manual_upload.png"), this.leftPos + 5, this.topPos + 5, 0, 0, 211, 120, 211, 120);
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
		guiGraphics.drawString(this.font, Component.translatable("gui.seu_lobatos.manualdomundotutorial_sltfs.label_seu_lobatos_summoner"), 221, 6, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.seu_lobatos.manualdomundotutorial_sltfs.label_x1_carteira_do_tio_patinhas"), 224, 31, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.seu_lobatos.manualdomundotutorial_sltfs.label_x1_espada_do_frangus"), 224, 42, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.seu_lobatos.manualdomundotutorial_sltfs.label_x1_espada_do_franjinha"), 224, 53, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.seu_lobatos.manualdomundotutorial_sltfs.label_x1_espada_estoniana"), 224, 64, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.seu_lobatos.manualdomundotutorial_sltfs.label_x1_disco_do_sbibiratozilla"), 224, 76, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.seu_lobatos.manualdomundotutorial_sltfs.label_x1_flor_do_lorenzo"), 224, 88, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.seu_lobatos.manualdomundotutorial_sltfs.label_x1_balde_de_super_liquido"), 224, 99, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.seu_lobatos.manualdomundotutorial_sltfs.label_x1_crap_bucket"), 224, 111, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.seu_lobatos.manualdomundotutorial_sltfs.label_precisa_dos_advancements"), 225, 144, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.seu_lobatos.manualdomundotutorial_sltfs.label_apocalipse"), 225, 164, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.seu_lobatos.manualdomundotutorial_sltfs.label_ultima_esperanca"), 225, 177, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.seu_lobatos.manualdomundotutorial_sltfs.label_fim_do_apocalipse"), 225, 189, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.seu_lobatos.manualdomundotutorial_sltfs.label_consertador_subspacial"), 225, 202, -12829636, false);
	}

	@Override
	public void init() {
		super.init();
	}
}