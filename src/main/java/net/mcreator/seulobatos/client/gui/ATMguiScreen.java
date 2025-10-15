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

import net.mcreator.seulobatos.world.inventory.ATMguiMenu;
import net.mcreator.seulobatos.network.ATMguiButtonMessage;
import net.mcreator.seulobatos.init.SeuLobatosModScreens;

import com.mojang.blaze3d.systems.RenderSystem;

public class ATMguiScreen extends AbstractContainerScreen<ATMguiMenu> implements SeuLobatosModScreens.ScreenAccessor {
	private final Level world;
	private final int x, y, z;
	private final Player entity;
	private boolean menuStateUpdateActive = false;
	EditBox AmountOneDollar;
	EditBox AmountHundredDollar;
	EditBox Thousand;
	EditBox HundrThousand;
	EditBox Million;
	EditBox HundrMill;
	EditBox bill;
	EditBox HundrBill;
	EditBox Trill;
	EditBox HundrdTrill;
	Button button_withdrawl_all;

	public ATMguiScreen(ATMguiMenu container, Inventory inventory, Component text) {
		super(container, inventory, text);
		this.world = container.world;
		this.x = container.x;
		this.y = container.y;
		this.z = container.z;
		this.entity = container.entity;
		this.imageWidth = 387;
		this.imageHeight = 199;
	}

	@Override
	public void updateMenuState(int elementType, String name, Object elementState) {
		menuStateUpdateActive = true;
		if (elementType == 0 && elementState instanceof String stringState) {
			if (name.equals("AmountOneDollar"))
				AmountOneDollar.setValue(stringState);
			else if (name.equals("AmountHundredDollar"))
				AmountHundredDollar.setValue(stringState);
			else if (name.equals("Thousand"))
				Thousand.setValue(stringState);
			else if (name.equals("HundrThousand"))
				HundrThousand.setValue(stringState);
			else if (name.equals("Million"))
				Million.setValue(stringState);
			else if (name.equals("HundrMill"))
				HundrMill.setValue(stringState);
			else if (name.equals("bill"))
				bill.setValue(stringState);
			else if (name.equals("HundrBill"))
				HundrBill.setValue(stringState);
			else if (name.equals("Trill"))
				Trill.setValue(stringState);
			else if (name.equals("HundrdTrill"))
				HundrdTrill.setValue(stringState);
		}
		menuStateUpdateActive = false;
	}

	private static final ResourceLocation texture = ResourceLocation.parse("seu_lobatos:textures/screens/at_mgui.png");

	@Override
	public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTicks) {
		super.render(guiGraphics, mouseX, mouseY, partialTicks);
		AmountOneDollar.render(guiGraphics, mouseX, mouseY, partialTicks);
		AmountHundredDollar.render(guiGraphics, mouseX, mouseY, partialTicks);
		Thousand.render(guiGraphics, mouseX, mouseY, partialTicks);
		HundrThousand.render(guiGraphics, mouseX, mouseY, partialTicks);
		Million.render(guiGraphics, mouseX, mouseY, partialTicks);
		HundrMill.render(guiGraphics, mouseX, mouseY, partialTicks);
		bill.render(guiGraphics, mouseX, mouseY, partialTicks);
		HundrBill.render(guiGraphics, mouseX, mouseY, partialTicks);
		Trill.render(guiGraphics, mouseX, mouseY, partialTicks);
		HundrdTrill.render(guiGraphics, mouseX, mouseY, partialTicks);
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
		if (AmountOneDollar.isFocused())
			return AmountOneDollar.keyPressed(key, b, c);
		if (AmountHundredDollar.isFocused())
			return AmountHundredDollar.keyPressed(key, b, c);
		if (Thousand.isFocused())
			return Thousand.keyPressed(key, b, c);
		if (HundrThousand.isFocused())
			return HundrThousand.keyPressed(key, b, c);
		if (Million.isFocused())
			return Million.keyPressed(key, b, c);
		if (HundrMill.isFocused())
			return HundrMill.keyPressed(key, b, c);
		if (bill.isFocused())
			return bill.keyPressed(key, b, c);
		if (HundrBill.isFocused())
			return HundrBill.keyPressed(key, b, c);
		if (Trill.isFocused())
			return Trill.keyPressed(key, b, c);
		if (HundrdTrill.isFocused())
			return HundrdTrill.keyPressed(key, b, c);
		return super.keyPressed(key, b, c);
	}

	@Override
	public void resize(Minecraft minecraft, int width, int height) {
		String AmountOneDollarValue = AmountOneDollar.getValue();
		String AmountHundredDollarValue = AmountHundredDollar.getValue();
		String ThousandValue = Thousand.getValue();
		String HundrThousandValue = HundrThousand.getValue();
		String MillionValue = Million.getValue();
		String HundrMillValue = HundrMill.getValue();
		String billValue = bill.getValue();
		String HundrBillValue = HundrBill.getValue();
		String TrillValue = Trill.getValue();
		String HundrdTrillValue = HundrdTrill.getValue();
		super.resize(minecraft, width, height);
		AmountOneDollar.setValue(AmountOneDollarValue);
		AmountHundredDollar.setValue(AmountHundredDollarValue);
		Thousand.setValue(ThousandValue);
		HundrThousand.setValue(HundrThousandValue);
		Million.setValue(MillionValue);
		HundrMill.setValue(HundrMillValue);
		bill.setValue(billValue);
		HundrBill.setValue(HundrBillValue);
		Trill.setValue(TrillValue);
		HundrdTrill.setValue(HundrdTrillValue);
	}

	@Override
	protected void renderLabels(GuiGraphics guiGraphics, int mouseX, int mouseY) {
		guiGraphics.drawString(this.font, Component.translatable("gui.seu_lobatos.at_mgui.label_1"), 148, 163, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.seu_lobatos.at_mgui.label_100"), 141, 138, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.seu_lobatos.at_mgui.label_1k"), 142, 112, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.seu_lobatos.at_mgui.label_100k"), 142, 86, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.seu_lobatos.at_mgui.label_1m1"), 149, 62, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.seu_lobatos.at_mgui.label_100m"), 146, 39, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.seu_lobatos.at_mgui.label_1b"), 141, 15, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.seu_lobatos.at_mgui.label_100b"), 303, 16, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.seu_lobatos.at_mgui.label_1t"), 307, 39, -12829636, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.seu_lobatos.at_mgui.label_100t"), 301, 70, -12829636, false);
	}

	@Override
	public void init() {
		super.init();
		AmountOneDollar = new EditBox(this.font, this.leftPos + 19, this.topPos + 156, 118, 18, Component.translatable("gui.seu_lobatos.at_mgui.AmountOneDollar"));
		AmountOneDollar.setMaxLength(8192);
		AmountOneDollar.setResponder(content -> {
			if (!menuStateUpdateActive)
				menu.sendMenuStateUpdate(entity, 0, "AmountOneDollar", content, false);
		});
		AmountOneDollar.setHint(Component.translatable("gui.seu_lobatos.at_mgui.AmountOneDollar"));
		this.addWidget(this.AmountOneDollar);
		AmountHundredDollar = new EditBox(this.font, this.leftPos + 18, this.topPos + 132, 118, 18, Component.translatable("gui.seu_lobatos.at_mgui.AmountHundredDollar"));
		AmountHundredDollar.setMaxLength(8192);
		AmountHundredDollar.setResponder(content -> {
			if (!menuStateUpdateActive)
				menu.sendMenuStateUpdate(entity, 0, "AmountHundredDollar", content, false);
		});
		AmountHundredDollar.setHint(Component.translatable("gui.seu_lobatos.at_mgui.AmountHundredDollar"));
		this.addWidget(this.AmountHundredDollar);
		Thousand = new EditBox(this.font, this.leftPos + 18, this.topPos + 109, 118, 18, Component.translatable("gui.seu_lobatos.at_mgui.Thousand"));
		Thousand.setMaxLength(8192);
		Thousand.setResponder(content -> {
			if (!menuStateUpdateActive)
				menu.sendMenuStateUpdate(entity, 0, "Thousand", content, false);
		});
		Thousand.setHint(Component.translatable("gui.seu_lobatos.at_mgui.Thousand"));
		this.addWidget(this.Thousand);
		HundrThousand = new EditBox(this.font, this.leftPos + 18, this.topPos + 83, 118, 18, Component.translatable("gui.seu_lobatos.at_mgui.HundrThousand"));
		HundrThousand.setMaxLength(8192);
		HundrThousand.setResponder(content -> {
			if (!menuStateUpdateActive)
				menu.sendMenuStateUpdate(entity, 0, "HundrThousand", content, false);
		});
		HundrThousand.setHint(Component.translatable("gui.seu_lobatos.at_mgui.HundrThousand"));
		this.addWidget(this.HundrThousand);
		Million = new EditBox(this.font, this.leftPos + 18, this.topPos + 59, 118, 18, Component.translatable("gui.seu_lobatos.at_mgui.Million"));
		Million.setMaxLength(8192);
		Million.setResponder(content -> {
			if (!menuStateUpdateActive)
				menu.sendMenuStateUpdate(entity, 0, "Million", content, false);
		});
		Million.setHint(Component.translatable("gui.seu_lobatos.at_mgui.Million"));
		this.addWidget(this.Million);
		HundrMill = new EditBox(this.font, this.leftPos + 16, this.topPos + 37, 118, 18, Component.translatable("gui.seu_lobatos.at_mgui.HundrMill"));
		HundrMill.setMaxLength(8192);
		HundrMill.setResponder(content -> {
			if (!menuStateUpdateActive)
				menu.sendMenuStateUpdate(entity, 0, "HundrMill", content, false);
		});
		HundrMill.setHint(Component.translatable("gui.seu_lobatos.at_mgui.HundrMill"));
		this.addWidget(this.HundrMill);
		bill = new EditBox(this.font, this.leftPos + 13, this.topPos + 13, 118, 18, Component.translatable("gui.seu_lobatos.at_mgui.bill"));
		bill.setMaxLength(8192);
		bill.setResponder(content -> {
			if (!menuStateUpdateActive)
				menu.sendMenuStateUpdate(entity, 0, "bill", content, false);
		});
		bill.setHint(Component.translatable("gui.seu_lobatos.at_mgui.bill"));
		this.addWidget(this.bill);
		HundrBill = new EditBox(this.font, this.leftPos + 178, this.topPos + 10, 118, 18, Component.translatable("gui.seu_lobatos.at_mgui.HundrBill"));
		HundrBill.setMaxLength(8192);
		HundrBill.setResponder(content -> {
			if (!menuStateUpdateActive)
				menu.sendMenuStateUpdate(entity, 0, "HundrBill", content, false);
		});
		HundrBill.setHint(Component.translatable("gui.seu_lobatos.at_mgui.HundrBill"));
		this.addWidget(this.HundrBill);
		Trill = new EditBox(this.font, this.leftPos + 178, this.topPos + 37, 118, 18, Component.translatable("gui.seu_lobatos.at_mgui.Trill"));
		Trill.setMaxLength(8192);
		Trill.setResponder(content -> {
			if (!menuStateUpdateActive)
				menu.sendMenuStateUpdate(entity, 0, "Trill", content, false);
		});
		Trill.setHint(Component.translatable("gui.seu_lobatos.at_mgui.Trill"));
		this.addWidget(this.Trill);
		HundrdTrill = new EditBox(this.font, this.leftPos + 177, this.topPos + 67, 118, 18, Component.translatable("gui.seu_lobatos.at_mgui.HundrdTrill"));
		HundrdTrill.setMaxLength(8192);
		HundrdTrill.setResponder(content -> {
			if (!menuStateUpdateActive)
				menu.sendMenuStateUpdate(entity, 0, "HundrdTrill", content, false);
		});
		HundrdTrill.setHint(Component.translatable("gui.seu_lobatos.at_mgui.HundrdTrill"));
		this.addWidget(this.HundrdTrill);
		button_withdrawl_all = Button.builder(Component.translatable("gui.seu_lobatos.at_mgui.button_withdrawl_all"), e -> {
			int x = ATMguiScreen.this.x;
			int y = ATMguiScreen.this.y;
			if (true) {
				PacketDistributor.sendToServer(new ATMguiButtonMessage(0, x, y, z));
				ATMguiButtonMessage.handleButtonAction(entity, 0, x, y, z);
			}
		}).bounds(this.leftPos + 215, this.topPos + 142, 93, 20).build();
		this.addRenderableWidget(button_withdrawl_all);
	}
}