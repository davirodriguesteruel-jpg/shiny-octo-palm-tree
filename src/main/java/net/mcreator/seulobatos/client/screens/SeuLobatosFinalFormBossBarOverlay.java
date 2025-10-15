package net.mcreator.seulobatos.client.screens;

import org.checkerframework.checker.units.qual.h;

import net.neoforged.neoforge.client.event.RenderGuiEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.api.distmarker.Dist;

import net.minecraft.world.level.Level;
import net.minecraft.world.entity.player.Player;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.network.chat.Component;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.CoreShaders;
import net.minecraft.client.Minecraft;

import net.mcreator.seulobatos.procedures.SeuLobatosFinalFormBossBarDisplayOverlayIngameProcedure;
import net.mcreator.seulobatos.procedures.SLFFEHHDProcedure;
import net.mcreator.seulobatos.procedures.SLFFBBPProcedure;
import net.mcreator.seulobatos.procedures.ExtraHPSLFFDisplayConditionProcedure;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.platform.GlStateManager;

@EventBusSubscriber({Dist.CLIENT})
public class SeuLobatosFinalFormBossBarOverlay {
	@SubscribeEvent(priority = EventPriority.NORMAL)
	public static void eventHandler(RenderGuiEvent.Pre event) {
		int w = event.getGuiGraphics().guiWidth();
		int h = event.getGuiGraphics().guiHeight();
		Level world = null;
		double x = 0;
		double y = 0;
		double z = 0;
		Player entity = Minecraft.getInstance().player;
		if (entity != null) {
			world = entity.level();
			x = entity.getX();
			y = entity.getY();
			z = entity.getZ();
		}
		RenderSystem.disableDepthTest();
		RenderSystem.depthMask(false);
		RenderSystem.enableBlend();
		RenderSystem.setShader(CoreShaders.POSITION_TEX);
		RenderSystem.blendFuncSeparate(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA, GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ZERO);
		RenderSystem.setShaderColor(1, 1, 1, 1);
		if (SeuLobatosFinalFormBossBarDisplayOverlayIngameProcedure.execute(world, x, y, z)) {
			event.getGuiGraphics().blit(RenderType::guiTextured, ResourceLocation.parse("seu_lobatos:textures/screens/sl_boss_bar.png"), w / 2 + -128, h / 2 + -118, 0, 0, 256, 64, 256, 64);

			event.getGuiGraphics().drawString(Minecraft.getInstance().font,

					SLFFBBPProcedure.execute(world, x, y, z), w / 2 + -121, h / 2 + -67, -65536, false);
			event.getGuiGraphics().drawString(Minecraft.getInstance().font, Component.translatable("gui.seu_lobatos.seu_lobatos_final_form_boss_bar.label_ss4sslseu_lobatos_true_form"), w / 2 + -55, h / 2 + -51, -1, false);
			if (ExtraHPSLFFDisplayConditionProcedure.execute(world))
				event.getGuiGraphics().drawString(Minecraft.getInstance().font,

						SLFFEHHDProcedure.execute(world), w / 2 + -160, h / 2 + -42, -1, false);
		}
		RenderSystem.depthMask(true);
		RenderSystem.defaultBlendFunc();
		RenderSystem.enableDepthTest();
		RenderSystem.disableBlend();
		RenderSystem.setShaderColor(1, 1, 1, 1);
	}
}