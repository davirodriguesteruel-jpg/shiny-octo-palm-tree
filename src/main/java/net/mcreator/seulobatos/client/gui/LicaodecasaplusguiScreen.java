package net.mcreator.seulobatos.client.gui;

import net.minecraft.world.level.Level;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.network.chat.Component;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.GuiGraphics;

import net.mcreator.seulobatos.world.inventory.LicaodecasaplusguiMenu;
import net.mcreator.seulobatos.init.SeuLobatosModScreens;

import com.mojang.blaze3d.systems.RenderSystem;

public class LicaodecasaplusguiScreen extends AbstractContainerScreen<LicaodecasaplusguiMenu> implements SeuLobatosModScreens.ScreenAccessor {
	private final Level world;
	private final int x, y, z;
	private final Player entity;
	private boolean menuStateUpdateActive = false;

	public LicaodecasaplusguiScreen(LicaodecasaplusguiMenu container, Inventory inventory, Component text) {
		super(container, inventory, text);
		this.world = container.world;
		this.x = container.x;
		this.y = container.y;
		this.z = container.z;
		this.entity = container.entity;
		this.imageWidth = 417;
		this.imageHeight = 231;
	}

	@Override
	public void updateMenuState(int elementType, String name, Object elementState) {
		menuStateUpdateActive = true;
		menuStateUpdateActive = false;
	}

	private static final ResourceLocation texture = ResourceLocation.parse("seu_lobatos:textures/screens/licaodecasaplusgui.png");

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
		guiGraphics.drawString(this.font, Component.translatable("gui.seu_lobatos.licaodecasaplusgui.label_q1_assinale_a_alternativa_que"), 9, 11, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.seu_lobatos.licaodecasaplusgui.label_a_toilet"), 10, 30, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.seu_lobatos.licaodecasaplusgui.label_b_skibidi"), 10, 46, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.seu_lobatos.licaodecasaplusgui.label_c_nao_beba_quando_esta_comendo"), 10, 62, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.seu_lobatos.licaodecasaplusgui.label_d_cheguei_cedo_portanto_terei"), 10, 79, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.seu_lobatos.licaodecasaplusgui.label_e_nuclear"), 10, 96, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.seu_lobatos.licaodecasaplusgui.label_quantas_bombas_caiu_na_casa_do_e"), 11, 119, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.seu_lobatos.licaodecasaplusgui.label_a_53"), 11, 136, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.seu_lobatos.licaodecasaplusgui.label_b_42"), 11, 151, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.seu_lobatos.licaodecasaplusgui.label_c_1365920"), 11, 168, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.seu_lobatos.licaodecasaplusgui.label_d_p"), 11, 183, -12829636, false);
	}

	@Override
	public void init() {
		super.init();
	}
}