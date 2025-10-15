package net.mcreator.seulobatos.client.gui;

import net.neoforged.neoforge.network.PacketDistributor;

import net.minecraft.world.level.Level;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.network.chat.Component;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.Minecraft;

import net.mcreator.seulobatos.world.inventory.InterBallisticMissileGuiMenu;
import net.mcreator.seulobatos.network.InterBallisticMissileGuiButtonMessage;
import net.mcreator.seulobatos.init.SeuLobatosModScreens;

import com.mojang.blaze3d.systems.RenderSystem;

public class InterBallisticMissileGuiScreen extends AbstractContainerScreen<InterBallisticMissileGuiMenu> implements SeuLobatosModScreens.ScreenAccessor {
	private final Level world;
	private final int x, y, z;
	private final Player entity;
	private boolean menuStateUpdateActive = false;
	EditBox X;
	EditBox Y;
	EditBox Z;
	Button button_launch;

	public InterBallisticMissileGuiScreen(InterBallisticMissileGuiMenu container, Inventory inventory, Component text) {
		super(container, inventory, text);
		this.world = container.world;
		this.x = container.x;
		this.y = container.y;
		this.z = container.z;
		this.entity = container.entity;
		this.imageWidth = 242;
		this.imageHeight = 166;
	}

	@Override
	public void updateMenuState(int elementType, String name, Object elementState) {
		menuStateUpdateActive = true;
		if (elementType == 0 && elementState instanceof String stringState) {
			if (name.equals("X"))
				X.setValue(stringState);
			else if (name.equals("Y"))
				Y.setValue(stringState);
			else if (name.equals("Z"))
				Z.setValue(stringState);
		}
		menuStateUpdateActive = false;
	}

	private static final ResourceLocation texture = ResourceLocation.parse("seu_lobatos:textures/screens/inter_ballistic_missile_gui.png");

	@Override
	public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTicks) {
		super.render(guiGraphics, mouseX, mouseY, partialTicks);
		X.render(guiGraphics, mouseX, mouseY, partialTicks);
		Y.render(guiGraphics, mouseX, mouseY, partialTicks);
		Z.render(guiGraphics, mouseX, mouseY, partialTicks);
		this.renderTooltip(guiGraphics, mouseX, mouseY);
	}

	@Override
	protected void renderBg(GuiGraphics guiGraphics, float partialTicks, int mouseX, int mouseY) {
		RenderSystem.setShaderColor(1, 1, 1, 1);
		RenderSystem.enableBlend();
		RenderSystem.defaultBlendFunc();
		guiGraphics.blit(RenderType::guiTextured, texture, this.leftPos, this.topPos, 0, 0, this.imageWidth, this.imageHeight, this.imageWidth, this.imageHeight);
		guiGraphics.blit(RenderType::guiTextured, ResourceLocation.parse("seu_lobatos:textures/screens/waste_drum.png"), this.leftPos + 5, this.topPos + 4, 0, 0, 16, 16, 16, 16);
		guiGraphics.blit(RenderType::guiTextured, ResourceLocation.parse("seu_lobatos:textures/screens/waste_drum.png"), this.leftPos + 222, this.topPos + 4, 0, 0, 16, 16, 16, 16);
		guiGraphics.blit(RenderType::guiTextured, ResourceLocation.parse("seu_lobatos:textures/screens/waste_drum.png"), this.leftPos + 5, this.topPos + 143, 0, 0, 16, 16, 16, 16);
		guiGraphics.blit(RenderType::guiTextured, ResourceLocation.parse("seu_lobatos:textures/screens/waste_drum.png"), this.leftPos + 220, this.topPos + 146, 0, 0, 16, 16, 16, 16);
		RenderSystem.disableBlend();
	}

	@Override
	public boolean keyPressed(int key, int b, int c) {
		if (key == 256) {
			this.minecraft.player.closeContainer();
			return true;
		}
		if (X.isFocused())
			return X.keyPressed(key, b, c);
		if (Y.isFocused())
			return Y.keyPressed(key, b, c);
		if (Z.isFocused())
			return Z.keyPressed(key, b, c);
		return super.keyPressed(key, b, c);
	}

	@Override
	public void resize(Minecraft minecraft, int width, int height) {
		String XValue = X.getValue();
		String YValue = Y.getValue();
		String ZValue = Z.getValue();
		super.resize(minecraft, width, height);
		X.setValue(XValue);
		Y.setValue(YValue);
		Z.setValue(ZValue);
	}

	@Override
	protected void renderLabels(GuiGraphics guiGraphics, int mouseX, int mouseY) {
		guiGraphics.drawString(this.font, Component.translatable("gui.seu_lobatos.inter_ballistic_missile_gui.label_x"), 48, 42, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.seu_lobatos.inter_ballistic_missile_gui.label_y"), 47, 69, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.seu_lobatos.inter_ballistic_missile_gui.label_z"), 48, 97, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.seu_lobatos.inter_ballistic_missile_gui.label_input_targed_coordinates"), 54, 16, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.seu_lobatos.inter_ballistic_missile_gui.label_10"), 190, 70, -6710887, false);
	}

	@Override
	public void init() {
		super.init();
		X = new EditBox(this.font, this.leftPos + 64, this.topPos + 39, 118, 18, Component.translatable("gui.seu_lobatos.inter_ballistic_missile_gui.X"));
		X.setMaxLength(8192);
		X.setResponder(content -> {
			if (!menuStateUpdateActive)
				menu.sendMenuStateUpdate(entity, 0, "X", content, false);
		});
		X.setHint(Component.translatable("gui.seu_lobatos.inter_ballistic_missile_gui.X"));
		this.addWidget(this.X);
		Y = new EditBox(this.font, this.leftPos + 63, this.topPos + 65, 118, 18, Component.translatable("gui.seu_lobatos.inter_ballistic_missile_gui.Y"));
		Y.setMaxLength(8192);
		Y.setResponder(content -> {
			if (!menuStateUpdateActive)
				menu.sendMenuStateUpdate(entity, 0, "Y", content, false);
		});
		Y.setHint(Component.translatable("gui.seu_lobatos.inter_ballistic_missile_gui.Y"));
		this.addWidget(this.Y);
		Z = new EditBox(this.font, this.leftPos + 63, this.topPos + 93, 118, 18, Component.translatable("gui.seu_lobatos.inter_ballistic_missile_gui.Z"));
		Z.setMaxLength(8192);
		Z.setResponder(content -> {
			if (!menuStateUpdateActive)
				menu.sendMenuStateUpdate(entity, 0, "Z", content, false);
		});
		Z.setHint(Component.translatable("gui.seu_lobatos.inter_ballistic_missile_gui.Z"));
		this.addWidget(this.Z);
		button_launch = Button.builder(Component.translatable("gui.seu_lobatos.inter_ballistic_missile_gui.button_launch"), e -> {
			int x = InterBallisticMissileGuiScreen.this.x;
			int y = InterBallisticMissileGuiScreen.this.y;
			if (true) {
				PacketDistributor.sendToServer(new InterBallisticMissileGuiButtonMessage(0, x, y, z));
				InterBallisticMissileGuiButtonMessage.handleButtonAction(entity, 0, x, y, z);
			}
		}).bounds(this.leftPos + 90, this.topPos + 128, 56, 20).build();
		this.addRenderableWidget(button_launch);
	}
}