package net.mcreator.seulobatos.client.renderer;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

import net.mcreator.seulobatos.entity.SkibiratossauroEntity;
import net.mcreator.seulobatos.client.model.ModelSkibiratossauros_v2;

import com.mojang.blaze3d.vertex.PoseStack;

public class SkibiratossauroRenderer extends MobRenderer<SkibiratossauroEntity, LivingEntityRenderState, ModelSkibiratossauros_v2> {
	private SkibiratossauroEntity entity = null;

	public SkibiratossauroRenderer(EntityRendererProvider.Context context) {
		super(context, new ModelSkibiratossauros_v2(context.bakeLayer(ModelSkibiratossauros_v2.LAYER_LOCATION)), 0.5f);
	}

	@Override
	public LivingEntityRenderState createRenderState() {
		return new LivingEntityRenderState();
	}

	@Override
	public void extractRenderState(SkibiratossauroEntity entity, LivingEntityRenderState state, float partialTicks) {
		super.extractRenderState(entity, state, partialTicks);
		this.entity = entity;
	}

	@Override
	public ResourceLocation getTextureLocation(LivingEntityRenderState state) {
		return ResourceLocation.parse("seu_lobatos:textures/entities/skibiratossauros_v2_texture.png");
	}

	@Override
	protected void scale(LivingEntityRenderState state, PoseStack poseStack) {
		poseStack.scale(2.5f, 2.5f, 2.5f);
		poseStack.scale(entity.getAgeScale(), entity.getAgeScale(), entity.getAgeScale());
	}
}