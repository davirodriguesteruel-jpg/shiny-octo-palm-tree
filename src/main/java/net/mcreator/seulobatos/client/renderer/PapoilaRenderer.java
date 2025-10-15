package net.mcreator.seulobatos.client.renderer;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

import net.mcreator.seulobatos.entity.PapoilaEntity;
import net.mcreator.seulobatos.client.model.Modelpapoila;

import com.mojang.blaze3d.vertex.PoseStack;

public class PapoilaRenderer extends MobRenderer<PapoilaEntity, LivingEntityRenderState, Modelpapoila> {
	private PapoilaEntity entity = null;

	public PapoilaRenderer(EntityRendererProvider.Context context) {
		super(context, new Modelpapoila(context.bakeLayer(Modelpapoila.LAYER_LOCATION)), 0.5f);
	}

	@Override
	public LivingEntityRenderState createRenderState() {
		return new LivingEntityRenderState();
	}

	@Override
	public void extractRenderState(PapoilaEntity entity, LivingEntityRenderState state, float partialTicks) {
		super.extractRenderState(entity, state, partialTicks);
		this.entity = entity;
	}

	@Override
	public ResourceLocation getTextureLocation(LivingEntityRenderState state) {
		return ResourceLocation.parse("seu_lobatos:textures/entities/papoila.png");
	}

	@Override
	protected void scale(LivingEntityRenderState state, PoseStack poseStack) {
		poseStack.scale(2f, 2f, 2f);
	}
}