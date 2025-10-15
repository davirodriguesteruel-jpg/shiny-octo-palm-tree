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

import net.mcreator.seulobatos.world.inventory.ShopeeMenu;
import net.mcreator.seulobatos.network.ShopeeButtonMessage;
import net.mcreator.seulobatos.init.SeuLobatosModScreens;

import com.mojang.blaze3d.systems.RenderSystem;

public class ShopeeScreen extends AbstractContainerScreen<ShopeeMenu> implements SeuLobatosModScreens.ScreenAccessor {
	private final Level world;
	private final int x, y, z;
	private final Player entity;
	private boolean menuStateUpdateActive = false;
	Button button_caseph_mace_ccd;
	Button button_caseoh_mace_cartao;
	Button button_elccdcomprarcomdinheiro;
	Button button_elccccomprarcomdinheiro;
	Button button_dpccdcomprarcomdinheiro;
	Button button_dpccccomprarcomdinheiro;
	Button button_acobblecomprarcomdin;
	Button button_acobblecomprarcomcar;
	Button button_epdfcomprarcomdin;
	Button button_efcomprarcomcart;
	ImageButton imagebutton_espada_lobatal;
	ImageButton imagebutton_100k;
	ImageButton imagebutton_cash1;
	ImageButton imagebutton_cobblestone;
	ImageButton imagebutton_1000dollarcash;
	ImageButton imagebutton_espada_cibernetica_do_franjinha;

	public ShopeeScreen(ShopeeMenu container, Inventory inventory, Component text) {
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

	private static final ResourceLocation texture = ResourceLocation.parse("seu_lobatos:textures/screens/shopee.png");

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
		guiGraphics.blit(RenderType::guiTextured, ResourceLocation.parse("seu_lobatos:textures/screens/shopee_logo.png"), this.leftPos + 8, this.topPos + 6, 0, 0, 32, 32, 32, 32);
		guiGraphics.blit(RenderType::guiTextured, ResourceLocation.parse("seu_lobatos:textures/screens/case_oh_mace.png"), this.leftPos + 17, this.topPos + 49, 0, 0, 16, 16, 16, 16);
		guiGraphics.blit(RenderType::guiTextured, ResourceLocation.parse("seu_lobatos:textures/screens/100dollars.png"), this.leftPos + 4, this.topPos + 77, 0, 0, 16, 16, 16, 16);
		guiGraphics.blit(RenderType::guiTextured, ResourceLocation.parse("seu_lobatos:textures/screens/diamond_pickaxe.png"), this.leftPos + 172, this.topPos + 54, 0, 0, 16, 16, 16, 16);
		guiGraphics.blit(RenderType::guiTextured, ResourceLocation.parse("seu_lobatos:textures/screens/1000dollarcash.png"), this.leftPos + 175, this.topPos + 179, 0, 0, 16, 16, 16, 16);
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
		guiGraphics.drawString(this.font, Component.translatable("gui.seu_lobatos.shopee.label_shopee"), 46, 7, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.seu_lobatos.shopee.label_caseoh_mace"), 3, 69, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.seu_lobatos.shopee.label_espada_lobatal"), 4, 152, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.seu_lobatos.shopee.label_diamond_pickaxe"), 138, 71, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.seu_lobatos.shopee.label_a_cobblestone"), 177, 168, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.seu_lobatos.shopee.label_espada_do_franjinha"), 308, 91, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.seu_lobatos.shopee.label_obs_voce_temque_usar_o_item_que"), 223, 6, -39322, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.seu_lobatos.shopee.label_exemplo_nn_da_pra_comprar_diamo"), 198, 16, -39322, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.seu_lobatos.shopee.label_com_100"), 376, 26, -39322, false);
	}

	@Override
	public void init() {
		super.init();
		button_caseph_mace_ccd = Button.builder(Component.translatable("gui.seu_lobatos.shopee.button_caseph_mace_ccd"), e -> {
			int x = ShopeeScreen.this.x;
			int y = ShopeeScreen.this.y;
			if (true) {
				PacketDistributor.sendToServer(new ShopeeButtonMessage(0, x, y, z));
				ShopeeButtonMessage.handleButtonAction(entity, 0, x, y, z);
			}
		}).bounds(this.leftPos + 23, this.topPos + 80, 103, 20).build();
		this.addRenderableWidget(button_caseph_mace_ccd);
		button_caseoh_mace_cartao = Button.builder(Component.translatable("gui.seu_lobatos.shopee.button_caseoh_mace_cartao"), e -> {
			int x = ShopeeScreen.this.x;
			int y = ShopeeScreen.this.y;
			if (true) {
				PacketDistributor.sendToServer(new ShopeeButtonMessage(1, x, y, z));
				ShopeeButtonMessage.handleButtonAction(entity, 1, x, y, z);
			}
		}).bounds(this.leftPos + 2, this.topPos + 100, 119, 20).build();
		this.addRenderableWidget(button_caseoh_mace_cartao);
		button_elccdcomprarcomdinheiro = Button.builder(Component.translatable("gui.seu_lobatos.shopee.button_elccdcomprarcomdinheiro"), e -> {
			int x = ShopeeScreen.this.x;
			int y = ShopeeScreen.this.y;
			if (true) {
				PacketDistributor.sendToServer(new ShopeeButtonMessage(2, x, y, z));
				ShopeeButtonMessage.handleButtonAction(entity, 2, x, y, z);
			}
		}).bounds(this.leftPos + 23, this.topPos + 164, 145, 20).build();
		this.addRenderableWidget(button_elccdcomprarcomdinheiro);
		button_elccccomprarcomdinheiro = Button.builder(Component.translatable("gui.seu_lobatos.shopee.button_elccccomprarcomdinheiro"), e -> {
			int x = ShopeeScreen.this.x;
			int y = ShopeeScreen.this.y;
			if (true) {
				PacketDistributor.sendToServer(new ShopeeButtonMessage(3, x, y, z));
				ShopeeButtonMessage.handleButtonAction(entity, 3, x, y, z);
			}
		}).bounds(this.leftPos + 3, this.topPos + 184, 145, 20).build();
		this.addRenderableWidget(button_elccccomprarcomdinheiro);
		button_dpccdcomprarcomdinheiro = Button.builder(Component.translatable("gui.seu_lobatos.shopee.button_dpccdcomprarcomdinheiro"), e -> {
			int x = ShopeeScreen.this.x;
			int y = ShopeeScreen.this.y;
			if (true) {
				PacketDistributor.sendToServer(new ShopeeButtonMessage(4, x, y, z));
				ShopeeButtonMessage.handleButtonAction(entity, 4, x, y, z);
			}
		}).bounds(this.leftPos + 155, this.topPos + 85, 145, 20).build();
		this.addRenderableWidget(button_dpccdcomprarcomdinheiro);
		button_dpccccomprarcomdinheiro = Button.builder(Component.translatable("gui.seu_lobatos.shopee.button_dpccccomprarcomdinheiro"), e -> {
			int x = ShopeeScreen.this.x;
			int y = ShopeeScreen.this.y;
			if (true) {
				PacketDistributor.sendToServer(new ShopeeButtonMessage(5, x, y, z));
				ShopeeButtonMessage.handleButtonAction(entity, 5, x, y, z);
			}
		}).bounds(this.leftPos + 153, this.topPos + 106, 145, 20).build();
		this.addRenderableWidget(button_dpccccomprarcomdinheiro);
		button_acobblecomprarcomdin = Button.builder(Component.translatable("gui.seu_lobatos.shopee.button_acobblecomprarcomdin"), e -> {
			int x = ShopeeScreen.this.x;
			int y = ShopeeScreen.this.y;
			if (true) {
				PacketDistributor.sendToServer(new ShopeeButtonMessage(6, x, y, z));
				ShopeeButtonMessage.handleButtonAction(entity, 6, x, y, z);
			}
		}).bounds(this.leftPos + 196, this.topPos + 178, 130, 20).build();
		this.addRenderableWidget(button_acobblecomprarcomdin);
		button_acobblecomprarcomcar = Button.builder(Component.translatable("gui.seu_lobatos.shopee.button_acobblecomprarcomcar"), e -> {
			int x = ShopeeScreen.this.x;
			int y = ShopeeScreen.this.y;
			if (true) {
				PacketDistributor.sendToServer(new ShopeeButtonMessage(7, x, y, z));
				ShopeeButtonMessage.handleButtonAction(entity, 7, x, y, z);
			}
		}).bounds(this.leftPos + 165, this.topPos + 197, 130, 20).build();
		this.addRenderableWidget(button_acobblecomprarcomcar);
		button_epdfcomprarcomdin = Button.builder(Component.translatable("gui.seu_lobatos.shopee.button_epdfcomprarcomdin"), e -> {
			int x = ShopeeScreen.this.x;
			int y = ShopeeScreen.this.y;
			if (true) {
				PacketDistributor.sendToServer(new ShopeeButtonMessage(8, x, y, z));
				ShopeeButtonMessage.handleButtonAction(entity, 8, x, y, z);
			}
		}).bounds(this.leftPos + 305, this.topPos + 111, 114, 20).build();
		this.addRenderableWidget(button_epdfcomprarcomdin);
		button_efcomprarcomcart = Button.builder(Component.translatable("gui.seu_lobatos.shopee.button_efcomprarcomcart"), e -> {
			int x = ShopeeScreen.this.x;
			int y = ShopeeScreen.this.y;
			if (true) {
				PacketDistributor.sendToServer(new ShopeeButtonMessage(9, x, y, z));
				ShopeeButtonMessage.handleButtonAction(entity, 9, x, y, z);
			}
		}).bounds(this.leftPos + 305, this.topPos + 132, 109, 20).build();
		this.addRenderableWidget(button_efcomprarcomcart);
		imagebutton_espada_lobatal = new ImageButton(this.leftPos + 16, this.topPos + 132, 16, 16,
				new WidgetSprites(ResourceLocation.parse("seu_lobatos:textures/screens/espada_lobatal.png"), ResourceLocation.parse("seu_lobatos:textures/screens/espada_lobatal.png")), e -> {
				}) {
			@Override
			public void renderWidget(GuiGraphics guiGraphics, int x, int y, float partialTicks) {
				guiGraphics.blit(RenderType::guiTextured, sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_espada_lobatal);
		imagebutton_100k = new ImageButton(this.leftPos + 5, this.topPos + 165, 16, 16, new WidgetSprites(ResourceLocation.parse("seu_lobatos:textures/screens/100k.png"), ResourceLocation.parse("seu_lobatos:textures/screens/100k.png")), e -> {
		}) {
			@Override
			public void renderWidget(GuiGraphics guiGraphics, int x, int y, float partialTicks) {
				guiGraphics.blit(RenderType::guiTextured, sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_100k);
		imagebutton_cash1 = new ImageButton(this.leftPos + 134, this.topPos + 85, 16, 16, new WidgetSprites(ResourceLocation.parse("seu_lobatos:textures/screens/cash.png"), ResourceLocation.parse("seu_lobatos:textures/screens/cash.png")), e -> {
		}) {
			@Override
			public void renderWidget(GuiGraphics guiGraphics, int x, int y, float partialTicks) {
				guiGraphics.blit(RenderType::guiTextured, sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_cash1);
		imagebutton_cobblestone = new ImageButton(this.leftPos + 201, this.topPos + 148, 20, 20,
				new WidgetSprites(ResourceLocation.parse("seu_lobatos:textures/screens/cobblestone.png"), ResourceLocation.parse("seu_lobatos:textures/screens/cobblestone.png")), e -> {
				}) {
			@Override
			public void renderWidget(GuiGraphics guiGraphics, int x, int y, float partialTicks) {
				guiGraphics.blit(RenderType::guiTextured, sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_cobblestone);
		imagebutton_1000dollarcash = new ImageButton(this.leftPos + 308, this.topPos + 99, 16, 16,
				new WidgetSprites(ResourceLocation.parse("seu_lobatos:textures/screens/1000dollarcash.png"), ResourceLocation.parse("seu_lobatos:textures/screens/1000dollarcash.png")), e -> {
				}) {
			@Override
			public void renderWidget(GuiGraphics guiGraphics, int x, int y, float partialTicks) {
				guiGraphics.blit(RenderType::guiTextured, sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_1000dollarcash);
		imagebutton_espada_cibernetica_do_franjinha = new ImageButton(this.leftPos + 338, this.topPos + 73, 16, 16,
				new WidgetSprites(ResourceLocation.parse("seu_lobatos:textures/screens/espada_cibernetica_do_franjinha_modo_normal.png"), ResourceLocation.parse("seu_lobatos:textures/screens/espada_cibernetica_do_franjinha_modo_normal.png")), e -> {
				}) {
			@Override
			public void renderWidget(GuiGraphics guiGraphics, int x, int y, float partialTicks) {
				guiGraphics.blit(RenderType::guiTextured, sprites.get(isActive(), isHoveredOrFocused()), getX(), getY(), 0, 0, width, height, width, height);
			}
		};
		this.addRenderableWidget(imagebutton_espada_cibernetica_do_franjinha);
	}
}