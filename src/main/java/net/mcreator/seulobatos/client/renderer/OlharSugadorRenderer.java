package net.mcreator.seulobatos.client.renderer;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

import net.mcreator.seulobatos.entity.OlharSugadorEntity;
import net.mcreator.seulobatos.client.model.Modelolhar_sugador;

import com.mojang.blaze3d.vertex.PoseStack;

public class OlharSugadorRenderer extends MobRenderer<OlharSugadorEntity, LivingEntityRenderState, Modelolhar_sugador> {
	private OlharSugadorEntity entity = null;

	public OlharSugadorRenderer(EntityRendererProvider.Context context) {
		super(context, new Modelolhar_sugador(context.bakeLayer(Modelolhar_sugador.LAYER_LOCATION)), 0.5f);
	}

	@Override
	public LivingEntityRenderState createRenderState() {
		return new LivingEntityRenderState();
	}

	@Override
	public void extractRenderState(OlharSugadorEntity entity, LivingEntityRenderState state, float partialTicks) {
		super.extractRenderState(entity, state, partialTicks);
		this.entity = entity;
	}

	@Override
	public ResourceLocation getTextureLocation(LivingEntityRenderState state) {
		return ResourceLocation.parse("seu_lobatos:textures/entities/images.png");
	}

	@Override
	protected void scale(LivingEntityRenderState state, PoseStack poseStack) {
		poseStack.scale(entity.getAgeScale(), entity.getAgeScale(), entity.getAgeScale());
	}
}