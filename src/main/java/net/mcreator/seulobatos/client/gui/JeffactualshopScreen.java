package net.mcreator.seulobatos.client.gui;

import net.neoforged.neoforge.network.PacketDistributor;

import net.minecraft.world.level.Level;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.network.chat.Component;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.components.WidgetSprites;
import net.minecraft.client.gui.components.ImageButton;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.GuiGraphics;

import net.mcreator.seulobatos.world.inventory.JeffactualshopMenu;
import net.mcreator.seulobatos.network.JeffactualshopButtonMessage;
import net.mcreator.seulobatos.init.SeuLobatosModScreens;

import com.mojang.blaze3d.systems.RenderSystem;

public class JeffactualshopScreen extends AbstractContainerScreen<JeffactualshopMenu> implements SeuLobatosModScreens.ScreenAccessor {
	private final Level world;
	private final int x, y, z;
	private final Player entity;
	private boolean menuStateUpdateActive = false;
	Button button_buy;
	Button button_buy1;
	Button button_tip2;
	ImageButton imagebutton_cash;
	ImageButton imagebutton_1000dollarcash;
	ImageButton imagebutton_100dollars;

	public JeffactualshopScreen(JeffactualshopMenu container, Inventory inventory, Component text) {
		super(container, inventory, text);
		this.world = container.world;
		this.x = container.x;
		this.y = container.y;
		this.z = container.z;
		this.entity = container.entity;
		this.imageWidth = 254;
		this.imageHeight = 208;
	}

	@Override
	public void updateMenuState(int elementType, String name, Object elementState) {
		menuStateUpdateActive = true;
		menuStateUpdateActive = false;
	}

	private static final ResourceLocation texture = ResourceLocation.parse("seu_lobatos:textures/screens/jeffactualshop.png");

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
		guiGraphics.blit(RenderType::guiTextured, ResourceLocation.parse("seu_lobatos:textures/screens/banish.png"), this.leftPos + 35, this.topPos + 24, 0, 0, 16, 16, 16, 16);
		guiGraphics.blit(RenderType::guiTextured, ResourceLocation.parse("seu_lobatos:textures/screens/vitamins.png"), this.leftPos + 178, this.topPos + 27, 0, 0, 16, 16, 16, 16);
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
		guiGraphics.drawString(this.font, Component.translatable("gui.seu_lobatos.jeffactualshop.label_banish"), 27, 43, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.seu_lobatos.jeffactualshop.label_no_refunds"), 8, 192, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.seu_lobatos.jeffactualshop.label_vitamins"), 165, 47, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.seu_lobatos.jeffactualshop.label_jeff_shop"), 102, 5, -12829636, false);
	}

	@Override
	public void init() {
		super.init();
		button_buy = Button.builder(Component.translatable("gui.seu_lobatos.jeffactualshop.button_buy"), e -> {
			int x = JeffactualshopScreen.this.x;
			int y = JeffactualshopScreen.this.y;
			if (true) {
				PacketDistributor.sendToServer(new JeffactualshopButtonMessage(0, x, y, z));
				JeffactualshopButtonMessage.handleButtonAction(entity, 0, x, y, z);
			}
		}).bounds(this.leftPos + 24, this.topPos + 67, 40, 20).build();
		this.addRenderableWidget(button_buy);
		button_buy1 = Button.builder(Component.translatable("gui.seu_lobatos.jeffactualshop.button_buy1"), e -> {
			int x = JeffactualshopScreen.this.x;
			int y = JeffactualshopScreen.this.y;
			if (true) {
				PacketDistributor.sendToServer(new JeffactualshopButtonMessage(1, x, y, z));
				JeffactualshopButtonMessage.handleButtonAction(entity, 1, x, y, z);
			}
		}).bounds(this.leftPos + 167, this.topPos + 68, 40, 20).build();
		this.addRenderableWidget(button_buy1);
		button_tip2 = Button.builder(Component.translatable("gui.seu_lobatos.jeffactualshop.button_tip2"), e -> {
			int x = JeffactualshopScreen.this.x;
			int y = JeffactualshopScreen.this.y;
			if (true) {
				PacketDistributor.sendToServer(new JeffactualshopButtonMessage(2, x, y, z));
				JeffactualshopButtonMessage.handleButtonAction(entity, 2, x, y, z);
			}
		}).bounds(this.leftPos + 193, this.topPos + 167, 46, 20).build();
		this.addRenderableWidget(button_tip2);
		imagebutton_cash = new ImageButton(this.leftPos + 207, this.topPos + 151, 16, 16, new WidgetSprites(ResourceLocation.parse("seu_lobatos:textures/screens/cash.png"), ResourceLocation.parse("seu_lobatos:textures/screens/cash.png")), e -> {
		}) {
			@Override
			public void renderWidget(GuiGraphics guiGraphics, int x, int y, float partialTicks) {
				guiGraphics.blit(RenderType::guiTextured, sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_cash);
		imagebutton_1000dollarcash = new ImageButton(this.leftPos + 35, this.topPos + 54, 16, 16,
				new WidgetSprites(ResourceLocation.parse("seu_lobatos:textures/screens/1000dollarcash.png"), ResourceLocation.parse("seu_lobatos:textures/screens/1000dollarcash.png")), e -> {
				}) {
			@Override
			public void renderWidget(GuiGraphics guiGraphics, int x, int y, float partialTicks) {
				guiGraphics.blit(RenderType::guiTextured, sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_1000dollarcash);
		imagebutton_100dollars = new ImageButton(this.leftPos + 177, this.topPos + 54, 16, 16,
				new WidgetSprites(ResourceLocation.parse("seu_lobatos:textures/screens/100dollars.png"), ResourceLocation.parse("seu_lobatos:textures/screens/100dollars.png")), e -> {
				}) {
			@Override
			public void renderWidget(GuiGraphics guiGraphics, int x, int y, float partialTicks) {
				guiGraphics.blit(RenderType::guiTextured, sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_100dollars);
	}
}