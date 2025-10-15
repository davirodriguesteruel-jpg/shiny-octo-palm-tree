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

import net.mcreator.seulobatos.world.inventory.DebugGUIMenu;
import net.mcreator.seulobatos.network.DebugGUIButtonMessage;
import net.mcreator.seulobatos.init.SeuLobatosModScreens;

import com.mojang.blaze3d.systems.RenderSystem;

public class DebugGUIScreen extends AbstractContainerScreen<DebugGUIMenu> implements SeuLobatosModScreens.ScreenAccessor {
	private final Level world;
	private final int x, y, z;
	private final Player entity;
	private boolean menuStateUpdateActive = false;
	Button button_showhide_bossbar;
	Button button_showhide_bossbar1;

	public DebugGUIScreen(DebugGUIMenu container, Inventory inventory, Component text) {
		super(container, inventory, text);
		this.world = container.world;
		this.x = container.x;
		this.y = container.y;
		this.z = container.z;
		this.entity = container.entity;
		this.imageWidth = 340;
		this.imageHeight = 236;
	}

	@Override
	public void updateMenuState(int elementType, String name, Object elementState) {
		menuStateUpdateActive = true;
		menuStateUpdateActive = false;
	}

	private static final ResourceLocation texture = ResourceLocation.parse("seu_lobatos:textures/screens/debug_gui.png");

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
		guiGraphics.drawString(this.font, Component.translatable("gui.seu_lobatos.debug_gui.label_test_seu_lobatos_final_form_debu"), 88, 7, -12829636, false);
	}

	@Override
	public void init() {
		super.init();
		button_showhide_bossbar = Button.builder(Component.translatable("gui.seu_lobatos.debug_gui.button_showhide_bossbar"), e -> {
			int x = DebugGUIScreen.this.x;
			int y = DebugGUIScreen.this.y;
			if (true) {
				PacketDistributor.sendToServer(new DebugGUIButtonMessage(0, x, y, z));
				DebugGUIButtonMessage.handleButtonAction(entity, 0, x, y, z);
			}
		}).bounds(this.leftPos + 15, this.topPos + 24, 114, 20).build();
		this.addRenderableWidget(button_showhide_bossbar);
		button_showhide_bossbar1 = Button.builder(Component.translatable("gui.seu_lobatos.debug_gui.button_showhide_bossbar1"), e -> {
			int x = DebugGUIScreen.this.x;
			int y = DebugGUIScreen.this.y;
			if (true) {
				PacketDistributor.sendToServer(new DebugGUIButtonMessage(1, x, y, z));
				DebugGUIButtonMessage.handleButtonAction(entity, 1, x, y, z);
			}
		}).bounds(this.leftPos + 135, this.topPos + 24, 114, 20).build();
		this.addRenderableWidget(button_showhide_bossbar1);
	}
}