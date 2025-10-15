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

import net.mcreator.seulobatos.procedures.ExtraHClebinhoDisplayConditionProcedure;
import net.mcreator.seulobatos.procedures.ClebinhoEHHDProcedure;
import net.mcreator.seulobatos.procedures.ClebinhoBossBarDisplayOverlayIngameProcedure;
import net.mcreator.seulobatos.procedures.ClebinhiFBBPProcedure;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.platform.GlStateManager;

@EventBusSubscriber({Dist.CLIENT})
public class ClebinhoBossBarOverlay {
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
		if (ClebinhoBossBarDisplayOverlayIngameProcedure.execute(world, x, y, z)) {
			event.getGuiGraphics().blit(RenderType::guiTextured, ResourceLocation.parse("seu_lobatos:textures/screens/clebinhobossbar.png"), w / 2 + -133, h / 2 + -105, 0, 0, 256, 45, 256, 45);

			event.getGuiGraphics().drawString(Minecraft.getInstance().font, Component.translatable("gui.seu_lobatos.clebinho_boss_bar.label_ss5sslclebinho"), w / 2 + -22, h / 2 + -60, -1, false);
			if (ExtraHClebinhoDisplayConditionProcedure.execute(world))
				event.getGuiGraphics().drawString(Minecraft.getInstance().font,

						ClebinhoEHHDProcedure.execute(world), w / 2 + -97, h / 2 + -50, -1, false);
			event.getGuiGraphics().drawString(Minecraft.getInstance().font,

					ClebinhiFBBPProcedure.execute(world, x, y, z), w / 2 + -129, h / 2 + -70, -6750004, false);
		}
		RenderSystem.depthMask(true);
		RenderSystem.defaultBlendFunc();
		RenderSystem.enableDepthTest();
		RenderSystem.disableBlend();
		RenderSystem.setShaderColor(1, 1, 1, 1);
	}
}