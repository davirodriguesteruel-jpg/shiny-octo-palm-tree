package net.mcreator.seulobatos.client.renderer;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

import net.mcreator.seulobatos.entity.Mechavillagermk1Entity;
import net.mcreator.seulobatos.client.model.Modelmecha_villager;

import com.mojang.blaze3d.vertex.PoseStack;

public class Mechavillagermk1Renderer extends MobRenderer<Mechavillagermk1Entity, LivingEntityRenderState, Modelmecha_villager> {
	private Mechavillagermk1Entity entity = null;

	public Mechavillagermk1Renderer(EntityRendererProvider.Context context) {
		super(context, new Modelmecha_villager(context.bakeLayer(Modelmecha_villager.LAYER_LOCATION)), 0.5f);
	}

	@Override
	public LivingEntityRenderState createRenderState() {
		return new LivingEntityRenderState();
	}

	@Override
	public void extractRenderState(Mechavillagermk1Entity entity, LivingEntityRenderState state, float partialTicks) {
		super.extractRenderState(entity, state, partialTicks);
		this.entity = entity;
	}

	@Override
	public ResourceLocation getTextureLocation(LivingEntityRenderState state) {
		return ResourceLocation.parse("seu_lobatos:textures/entities/mecha_villager.png");
	}

	@Override
	protected void scale(LivingEntityRenderState state, PoseStack poseStack) {
		poseStack.scale(1.5f, 1.5f, 1.5f);
	}
}