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

import net.mcreator.seulobatos.world.inventory.InterdimensionaltravelGUIMenu;
import net.mcreator.seulobatos.network.InterdimensionaltravelGUIButtonMessage;
import net.mcreator.seulobatos.init.SeuLobatosModScreens;

import com.mojang.blaze3d.systems.RenderSystem;

public class InterdimensionaltravelGUIScreen extends AbstractContainerScreen<InterdimensionaltravelGUIMenu> implements SeuLobatosModScreens.ScreenAccessor {
	private final Level world;
	private final int x, y, z;
	private final Player entity;
	private boolean menuStateUpdateActive = false;
	Button button_nether;
	Button button_end;
	Button button_celeiro;
	Button button_skibidi_dimension;
	Button button_patinhas_dimension;
	Button button_lua;
	Button button_tigrinho;
	Button button_forgotten;
	Button button_backrooms;
	Button button_overworld;
	Button button_po;
	Button button_shrek;
	Button button_dente;
	Button button_fourth_dimension;

	public InterdimensionaltravelGUIScreen(InterdimensionaltravelGUIMenu container, Inventory inventory, Component text) {
		super(container, inventory, text);
		this.world = container.world;
		this.x = container.x;
		this.y = container.y;
		this.z = container.z;
		this.entity = container.entity;
		this.imageWidth = 307;
		this.imageHeight = 166;
	}

	@Override
	public void updateMenuState(int elementType, String name, Object elementState) {
		menuStateUpdateActive = true;
		menuStateUpdateActive = false;
	}

	private static final ResourceLocation texture = ResourceLocation.parse("seu_lobatos:textures/screens/interdimensionaltravel_gui.png");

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
	}

	@Override
	public void init() {
		super.init();
		button_nether = Button.builder(Component.translatable("gui.seu_lobatos.interdimensionaltravel_gui.button_nether"), e -> {
			int x = InterdimensionaltravelGUIScreen.this.x;
			int y = InterdimensionaltravelGUIScreen.this.y;
			if (true) {
				PacketDistributor.sendToServer(new InterdimensionaltravelGUIButtonMessage(0, x, y, z));
				InterdimensionaltravelGUIButtonMessage.handleButtonAction(entity, 0, x, y, z);
			}
		}).bounds(this.leftPos + 6, this.topPos + 5, 56, 20).build();
		this.addRenderableWidget(button_nether);
		button_end = Button.builder(Component.translatable("gui.seu_lobatos.interdimensionaltravel_gui.button_end"), e -> {
			int x = InterdimensionaltravelGUIScreen.this.x;
			int y = InterdimensionaltravelGUIScreen.this.y;
			if (true) {
				PacketDistributor.sendToServer(new InterdimensionaltravelGUIButtonMessage(1, x, y, z));
				InterdimensionaltravelGUIButtonMessage.handleButtonAction(entity, 1, x, y, z);
			}
		}).bounds(this.leftPos + 229, this.topPos + 9, 40, 20).build();
		this.addRenderableWidget(button_end);
		button_celeiro = Button.builder(Component.translatable("gui.seu_lobatos.interdimensionaltravel_gui.button_celeiro"), e -> {
			int x = InterdimensionaltravelGUIScreen.this.x;
			int y = InterdimensionaltravelGUIScreen.this.y;
			if (true) {
				PacketDistributor.sendToServer(new InterdimensionaltravelGUIButtonMessage(2, x, y, z));
				InterdimensionaltravelGUIButtonMessage.handleButtonAction(entity, 2, x, y, z);
			}
		}).bounds(this.leftPos + 72, this.topPos + 30, 61, 20).build();
		this.addRenderableWidget(button_celeiro);
		button_skibidi_dimension = Button.builder(Component.translatable("gui.seu_lobatos.interdimensionaltravel_gui.button_skibidi_dimension"), e -> {
			int x = InterdimensionaltravelGUIScreen.this.x;
			int y = InterdimensionaltravelGUIScreen.this.y;
			if (true) {
				PacketDistributor.sendToServer(new InterdimensionaltravelGUIButtonMessage(3, x, y, z));
				InterdimensionaltravelGUIButtonMessage.handleButtonAction(entity, 3, x, y, z);
			}
		}).bounds(this.leftPos + 4, this.topPos + 53, 114, 20).build();
		this.addRenderableWidget(button_skibidi_dimension);
		button_patinhas_dimension = Button.builder(Component.translatable("gui.seu_lobatos.interdimensionaltravel_gui.button_patinhas_dimension"), e -> {
			int x = InterdimensionaltravelGUIScreen.this.x;
			int y = InterdimensionaltravelGUIScreen.this.y;
			if (true) {
				PacketDistributor.sendToServer(new InterdimensionaltravelGUIButtonMessage(4, x, y, z));
				InterdimensionaltravelGUIButtonMessage.handleButtonAction(entity, 4, x, y, z);
			}
		}).bounds(this.leftPos + 121, this.topPos + 54, 119, 20).build();
		this.addRenderableWidget(button_patinhas_dimension);
		button_lua = Button.builder(Component.translatable("gui.seu_lobatos.interdimensionaltravel_gui.button_lua"), e -> {
			int x = InterdimensionaltravelGUIScreen.this.x;
			int y = InterdimensionaltravelGUIScreen.this.y;
			if (true) {
				PacketDistributor.sendToServer(new InterdimensionaltravelGUIButtonMessage(5, x, y, z));
				InterdimensionaltravelGUIButtonMessage.handleButtonAction(entity, 5, x, y, z);
			}
		}).bounds(this.leftPos + 211, this.topPos + 32, 40, 20).build();
		this.addRenderableWidget(button_lua);
		button_tigrinho = Button.builder(Component.translatable("gui.seu_lobatos.interdimensionaltravel_gui.button_tigrinho"), e -> {
			int x = InterdimensionaltravelGUIScreen.this.x;
			int y = InterdimensionaltravelGUIScreen.this.y;
			if (true) {
				PacketDistributor.sendToServer(new InterdimensionaltravelGUIButtonMessage(6, x, y, z));
				InterdimensionaltravelGUIButtonMessage.handleButtonAction(entity, 6, x, y, z);
			}
		}).bounds(this.leftPos + 4, this.topPos + 31, 67, 20).build();
		this.addRenderableWidget(button_tigrinho);
		button_forgotten = Button.builder(Component.translatable("gui.seu_lobatos.interdimensionaltravel_gui.button_forgotten"), e -> {
			int x = InterdimensionaltravelGUIScreen.this.x;
			int y = InterdimensionaltravelGUIScreen.this.y;
			if (true) {
				PacketDistributor.sendToServer(new InterdimensionaltravelGUIButtonMessage(7, x, y, z));
				InterdimensionaltravelGUIButtonMessage.handleButtonAction(entity, 7, x, y, z);
			}
		}).bounds(this.leftPos + 138, this.topPos + 31, 72, 20).build();
		this.addRenderableWidget(button_forgotten);
		button_backrooms = Button.builder(Component.translatable("gui.seu_lobatos.interdimensionaltravel_gui.button_backrooms"), e -> {
			int x = InterdimensionaltravelGUIScreen.this.x;
			int y = InterdimensionaltravelGUIScreen.this.y;
			if (true) {
				PacketDistributor.sendToServer(new InterdimensionaltravelGUIButtonMessage(8, x, y, z));
				InterdimensionaltravelGUIButtonMessage.handleButtonAction(entity, 8, x, y, z);
			}
		}).bounds(this.leftPos + 3, this.topPos + 79, 72, 20).build();
		this.addRenderableWidget(button_backrooms);
		button_overworld = Button.builder(Component.translatable("gui.seu_lobatos.interdimensionaltravel_gui.button_overworld"), e -> {
			int x = InterdimensionaltravelGUIScreen.this.x;
			int y = InterdimensionaltravelGUIScreen.this.y;
			if (true) {
				PacketDistributor.sendToServer(new InterdimensionaltravelGUIButtonMessage(9, x, y, z));
				InterdimensionaltravelGUIButtonMessage.handleButtonAction(entity, 9, x, y, z);
			}
		}).bounds(this.leftPos + 81, this.topPos + 79, 72, 20).build();
		this.addRenderableWidget(button_overworld);
		button_po = Button.builder(Component.translatable("gui.seu_lobatos.interdimensionaltravel_gui.button_po"), e -> {
			int x = InterdimensionaltravelGUIScreen.this.x;
			int y = InterdimensionaltravelGUIScreen.this.y;
			if (true) {
				PacketDistributor.sendToServer(new InterdimensionaltravelGUIButtonMessage(10, x, y, z));
				InterdimensionaltravelGUIButtonMessage.handleButtonAction(entity, 10, x, y, z);
			}
		}).bounds(this.leftPos + 246, this.topPos + 54, 35, 20).build();
		this.addRenderableWidget(button_po);
		button_shrek = Button.builder(Component.translatable("gui.seu_lobatos.interdimensionaltravel_gui.button_shrek"), e -> {
			int x = InterdimensionaltravelGUIScreen.this.x;
			int y = InterdimensionaltravelGUIScreen.this.y;
			if (true) {
				PacketDistributor.sendToServer(new InterdimensionaltravelGUIButtonMessage(11, x, y, z));
				InterdimensionaltravelGUIButtonMessage.handleButtonAction(entity, 11, x, y, z);
			}
		}).bounds(this.leftPos + 253, this.topPos + 32, 51, 20).build();
		this.addRenderableWidget(button_shrek);
		button_dente = Button.builder(Component.translatable("gui.seu_lobatos.interdimensionaltravel_gui.button_dente"), e -> {
			int x = InterdimensionaltravelGUIScreen.this.x;
			int y = InterdimensionaltravelGUIScreen.this.y;
			if (true) {
				PacketDistributor.sendToServer(new InterdimensionaltravelGUIButtonMessage(12, x, y, z));
				InterdimensionaltravelGUIButtonMessage.handleButtonAction(entity, 12, x, y, z);
			}
		}).bounds(this.leftPos + 64, this.topPos + 7, 51, 20).build();
		this.addRenderableWidget(button_dente);
		button_fourth_dimension = Button.builder(Component.translatable("gui.seu_lobatos.interdimensionaltravel_gui.button_fourth_dimension"), e -> {
			int x = InterdimensionaltravelGUIScreen.this.x;
			int y = InterdimensionaltravelGUIScreen.this.y;
			if (true) {
				PacketDistributor.sendToServer(new InterdimensionaltravelGUIButtonMessage(13, x, y, z));
				InterdimensionaltravelGUIButtonMessage.handleButtonAction(entity, 13, x, y, z);
			}
		}).bounds(this.leftPos + 118, this.topPos + 7, 108, 20).build();
		this.addRenderableWidget(button_fourth_dimension);
	}
}