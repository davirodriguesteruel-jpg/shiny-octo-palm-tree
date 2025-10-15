package net.mcreator.seulobatos.client.gui;

import net.minecraft.world.level.Level;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.network.chat.Component;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.GuiGraphics;

import net.mcreator.seulobatos.world.inventory.SkibidizillairaipsGUIMenu;
import net.mcreator.seulobatos.init.SeuLobatosModScreens;

import com.mojang.blaze3d.systems.RenderSystem;

public class SkibidizillairaipsGUIScreen extends AbstractContainerScreen<SkibidizillairaipsGUIMenu> implements SeuLobatosModScreens.ScreenAccessor {
	private final Level world;
	private final int x, y, z;
	private final Player entity;
	private boolean menuStateUpdateActive = false;

	public SkibidizillairaipsGUIScreen(SkibidizillairaipsGUIMenu container, Inventory inventory, Component text) {
		super(container, inventory, text);
		this.world = container.world;
		this.x = container.x;
		this.y = container.y;
		this.z = container.z;
		this.entity = container.entity;
		this.imageWidth = 402;
		this.imageHeight = 230;
	}

	@Override
	public void updateMenuState(int elementType, String name, Object elementState) {
		menuStateUpdateActive = true;
		menuStateUpdateActive = false;
	}

	private static final ResourceLocation texture = ResourceLocation.parse("seu_lobatos:textures/screens/skibidizillairaips_gui.png");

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
		guiGraphics.drawString(this.font, Component.translatable("gui.seu_lobatos.skibidizillairaips_gui.label_skibidizilla_e_a_ira_dos_ips"), 129, 4, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.seu_lobatos.skibidizillairaips_gui.label_capitulo_1_o_comeco_da_destruic"), 7, 21, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.seu_lobatos.skibidizillairaips_gui.label_skibiditown_era_um_lugar_pacific"), 7, 43, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.seu_lobatos.skibidizillairaips_gui.label_ate_que_um_dia_skibidizilla_apar"), 9, 54, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.seu_lobatos.skibidizillairaips_gui.label_ele_queimou_tudo"), 8, 68, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.seu_lobatos.skibidizillairaips_gui.label_os_patinhas_corriam_enquanto_tud"), 7, 80, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.seu_lobatos.skibidizillairaips_gui.label_tio_patinhas_estava_bravo"), 6, 93, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.seu_lobatos.skibidizillairaips_gui.label_capitulo_2_o_chamado_de_skibira"), 6, 117, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.seu_lobatos.skibidizillairaips_gui.label_enquanto_skibidizilla_fazia_tudo"), 7, 136, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.seu_lobatos.skibidizillairaips_gui.label_ele_encontra_seu_velho_amigo_ski"), 7, 148, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.seu_lobatos.skibidizillairaips_gui.label_eles_decidiram_ir_para_os_ips_ju"), 7, 160, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.seu_lobatos.skibidizillairaips_gui.label_capitulo_3_a_espada_do_frangus"), 5, 181, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.seu_lobatos.skibidizillairaips_gui.label_os_patinhas_buscavam_armas"), 5, 200, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.seu_lobatos.skibidizillairaips_gui.label_para_combater_os_amigos_muito_sk"), 5, 211, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.seu_lobatos.skibidizillairaips_gui.label_ele_foram_ate_frangus"), 262, 17, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.seu_lobatos.skibidizillairaips_gui.label_e_usaram_a_espada_dele_no_modo_a"), 263, 28, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.seu_lobatos.skibidizillairaips_gui.label_o_problema"), 263, 38, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.seu_lobatos.skibidizillairaips_gui.label_a_agua_evaporou"), 263, 50, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.seu_lobatos.skibidizillairaips_gui.label_no_meio_do_caos"), 263, 64, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.seu_lobatos.skibidizillairaips_gui.label_apareceu_a_tropa_572_dos_skibidi"), 263, 75, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.seu_lobatos.skibidizillairaips_gui.label_572_dos_skibidi_soldiers"), 263, 87, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.seu_lobatos.skibidizillairaips_gui.label_eles_ajudaram_os_amigos_skibirai"), 253, 99, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.seu_lobatos.skibidizillairaips_gui.label_e_tudo_virou_po"), 263, 114, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.seu_lobatos.skibidizillairaips_gui.label_fim_ddddd"), 291, 140, -12829636, false);
	}

	@Override
	public void init() {
		super.init();
	}
}