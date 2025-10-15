package net.mcreator.seulobatos.client.gui;

import net.minecraft.world.level.Level;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.network.chat.Component;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.GuiGraphics;

import net.mcreator.seulobatos.world.inventory.AProfeciaMenu;
import net.mcreator.seulobatos.init.SeuLobatosModScreens;

import com.mojang.blaze3d.systems.RenderSystem;

public class AProfeciaScreen extends AbstractContainerScreen<AProfeciaMenu> implements SeuLobatosModScreens.ScreenAccessor {
	private final Level world;
	private final int x, y, z;
	private final Player entity;
	private boolean menuStateUpdateActive = false;

	public AProfeciaScreen(AProfeciaMenu container, Inventory inventory, Component text) {
		super(container, inventory, text);
		this.world = container.world;
		this.x = container.x;
		this.y = container.y;
		this.z = container.z;
		this.entity = container.entity;
		this.imageWidth = 398;
		this.imageHeight = 194;
	}

	@Override
	public void updateMenuState(int elementType, String name, Object elementState) {
		menuStateUpdateActive = true;
		menuStateUpdateActive = false;
	}

	private static final ResourceLocation texture = ResourceLocation.parse("seu_lobatos:textures/screens/a_profecia.png");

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
		guiGraphics.drawString(this.font, Component.translatable("gui.seu_lobatos.a_profecia.label_a_profecia"), 5, 5, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.seu_lobatos.a_profecia.label_historia_comeca_com_uma_ditadura"), 3, 25, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.seu_lobatos.a_profecia.label_ate_que_um_dia_o_seu_lobatos_li"), 5, 37, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.seu_lobatos.a_profecia.label_e_prendeu_tio_patinhas_em_um_po"), -2, 49, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.seu_lobatos.a_profecia.label_ira_perecer_junto_com_tio_patinh"), 3, 62, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.seu_lobatos.a_profecia.label_as_vacas_atiraram_leite_as_gali"), 241, -114, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.seu_lobatos.a_profecia.label_as_vacas_atiraram_leite_as_gali1"), 4, 75, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.seu_lobatos.a_profecia.label_as_plantas_iram_ficar_venenosas"), 4, 87, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.seu_lobatos.a_profecia.label_seu_lobatos_estabelecera_seu_dom"), 5, 99, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.seu_lobatos.a_profecia.label_o_apocalipse_dele_ira_voltar"), 4, 113, -12829636, false);
	}

	@Override
	public void init() {
		super.init();
	}
}