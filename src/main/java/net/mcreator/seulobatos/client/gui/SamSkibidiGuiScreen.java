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
import net.minecraft.client.gui.GuiGraphics;

import net.mcreator.seulobatos.world.inventory.SamSkibidiGuiMenu;
import net.mcreator.seulobatos.network.SamSkibidiGuiButtonMessage;
import net.mcreator.seulobatos.init.SeuLobatosModScreens;

import com.mojang.blaze3d.systems.RenderSystem;

public class SamSkibidiGuiScreen extends AbstractContainerScreen<SamSkibidiGuiMenu> implements SeuLobatosModScreens.ScreenAccessor {
	private final Level world;
	private final int x, y, z;
	private final Player entity;
	private boolean menuStateUpdateActive = false;
	ImageButton imagebutton_logo_shopee_app;
	ImageButton imagebutton_whatsapp_app_logo;
	ImageButton imagebutton_lobatos_airlines;
	ImageButton imagebutton_bolso_do_tio_patinhas;
	ImageButton imagebutton_brawl_starts;

	public SamSkibidiGuiScreen(SamSkibidiGuiMenu container, Inventory inventory, Component text) {
		super(container, inventory, text);
		this.world = container.world;
		this.x = container.x;
		this.y = container.y;
		this.z = container.z;
		this.entity = container.entity;
		this.imageWidth = 226;
		this.imageHeight = 230;
	}

	@Override
	public void updateMenuState(int elementType, String name, Object elementState) {
		menuStateUpdateActive = true;
		menuStateUpdateActive = false;
	}

	private static final ResourceLocation texture = ResourceLocation.parse("seu_lobatos:textures/screens/sam_skibidi_gui.png");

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
		guiGraphics.blit(RenderType::guiTextured, ResourceLocation.parse("seu_lobatos:textures/screens/skibidi_toilet_wallpaper.png"), this.leftPos + 0, this.topPos + -1, 0, 0, 226, 230, 226, 230);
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
		guiGraphics.drawString(this.font, Component.translatable("gui.seu_lobatos.sam_skibidi_gui.label_samskibidi"), 85, 1, -1, false);
	}

	@Override
	public void init() {
		super.init();
		imagebutton_logo_shopee_app = new ImageButton(this.leftPos + 206, this.topPos + 16, 16, 16,
				new WidgetSprites(ResourceLocation.parse("seu_lobatos:textures/screens/logo_shopee_app.png"), ResourceLocation.parse("seu_lobatos:textures/screens/logo_shopee_app.png")), e -> {
					int x = SamSkibidiGuiScreen.this.x;
					int y = SamSkibidiGuiScreen.this.y;
					if (true) {
						PacketDistributor.sendToServer(new SamSkibidiGuiButtonMessage(0, x, y, z));
						SamSkibidiGuiButtonMessage.handleButtonAction(entity, 0, x, y, z);
					}
				}) {
			@Override
			public void renderWidget(GuiGraphics guiGraphics, int x, int y, float partialTicks) {
				guiGraphics.blit(RenderType::guiTextured, sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_logo_shopee_app);
		imagebutton_whatsapp_app_logo = new ImageButton(this.leftPos + 183, this.topPos + 16, 16, 16,
				new WidgetSprites(ResourceLocation.parse("seu_lobatos:textures/screens/whatsapp_app_logo.png"), ResourceLocation.parse("seu_lobatos:textures/screens/whatsapp_app_logo.png")), e -> {
					int x = SamSkibidiGuiScreen.this.x;
					int y = SamSkibidiGuiScreen.this.y;
					if (true) {
						PacketDistributor.sendToServer(new SamSkibidiGuiButtonMessage(1, x, y, z));
						SamSkibidiGuiButtonMessage.handleButtonAction(entity, 1, x, y, z);
					}
				}) {
			@Override
			public void renderWidget(GuiGraphics guiGraphics, int x, int y, float partialTicks) {
				guiGraphics.blit(RenderType::guiTextured, sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_whatsapp_app_logo);
		imagebutton_lobatos_airlines = new ImageButton(this.leftPos + 162, this.topPos + 16, 16, 16,
				new WidgetSprites(ResourceLocation.parse("seu_lobatos:textures/screens/lobatos_airlines.png"), ResourceLocation.parse("seu_lobatos:textures/screens/lobatos_airlines.png")), e -> {
					int x = SamSkibidiGuiScreen.this.x;
					int y = SamSkibidiGuiScreen.this.y;
					if (true) {
						PacketDistributor.sendToServer(new SamSkibidiGuiButtonMessage(2, x, y, z));
						SamSkibidiGuiButtonMessage.handleButtonAction(entity, 2, x, y, z);
					}
				}) {
			@Override
			public void renderWidget(GuiGraphics guiGraphics, int x, int y, float partialTicks) {
				guiGraphics.blit(RenderType::guiTextured, sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_lobatos_airlines);
		imagebutton_bolso_do_tio_patinhas = new ImageButton(this.leftPos + 141, this.topPos + 17, 16, 16,
				new WidgetSprites(ResourceLocation.parse("seu_lobatos:textures/screens/bolso_do_tio_patinhas.png"), ResourceLocation.parse("seu_lobatos:textures/screens/bolso_do_tio_patinhas.png")), e -> {
					int x = SamSkibidiGuiScreen.this.x;
					int y = SamSkibidiGuiScreen.this.y;
					if (true) {
						PacketDistributor.sendToServer(new SamSkibidiGuiButtonMessage(3, x, y, z));
						SamSkibidiGuiButtonMessage.handleButtonAction(entity, 3, x, y, z);
					}
				}) {
			@Override
			public void renderWidget(GuiGraphics guiGraphics, int x, int y, float partialTicks) {
				guiGraphics.blit(RenderType::guiTextured, sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_bolso_do_tio_patinhas);
		imagebutton_brawl_starts = new ImageButton(this.leftPos + 124, this.topPos + 16, 16, 16,
				new WidgetSprites(ResourceLocation.parse("seu_lobatos:textures/screens/brawl_starts.png"), ResourceLocation.parse("seu_lobatos:textures/screens/brawl_starts.png")), e -> {
					int x = SamSkibidiGuiScreen.this.x;
					int y = SamSkibidiGuiScreen.this.y;
					if (true) {
						PacketDistributor.sendToServer(new SamSkibidiGuiButtonMessage(4, x, y, z));
						SamSkibidiGuiButtonMessage.handleButtonAction(entity, 4, x, y, z);
					}
				}) {
			@Override
			public void renderWidget(GuiGraphics guiGraphics, int x, int y, float partialTicks) {
				guiGraphics.blit(RenderType::guiTextured, sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_brawl_starts);
	}
}