package net.mcreator.seulobatos.client.renderer;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

import net.mcreator.seulobatos.entity.SkibiratossaurosOGEntityEntity;
import net.mcreator.seulobatos.client.model.ModelSkibiratossaurosOG;

import com.mojang.blaze3d.vertex.PoseStack;

public class SkibiratossaurosOGEntityRenderer extends MobRenderer<SkibiratossaurosOGEntityEntity, LivingEntityRenderState, ModelSkibiratossaurosOG> {
	private SkibiratossaurosOGEntityEntity entity = null;

	public SkibiratossaurosOGEntityRenderer(EntityRendererProvider.Context context) {
		super(context, new ModelSkibiratossaurosOG(context.bakeLayer(ModelSkibiratossaurosOG.LAYER_LOCATION)), 0.5f);
	}

	@Override
	public LivingEntityRenderState createRenderState() {
		return new LivingEntityRenderState();
	}

	@Override
	public void extractRenderState(SkibiratossaurosOGEntityEntity entity, LivingEntityRenderState state, float partialTicks) {
		super.extractRenderState(entity, state, partialTicks);
		this.entity = entity;
	}

	@Override
	public ResourceLocation getTextureLocation(LivingEntityRenderState state) {
		return ResourceLocation.parse("seu_lobatos:textures/entities/skibiratossauros_og.png");
	}

	@Override
	protected void scale(LivingEntityRenderState state, PoseStack poseStack) {
		poseStack.scale(entity.getAgeScale(), entity.getAgeScale(), entity.getAgeScale());
	}
}