package net.mcreator.seulobatos.client.renderer;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

import net.mcreator.seulobatos.entity.BewilderbeastEntity;
import net.mcreator.seulobatos.client.model.ModelBewilderbeast;

import com.mojang.blaze3d.vertex.PoseStack;

public class BewilderbeastRenderer extends MobRenderer<BewilderbeastEntity, LivingEntityRenderState, ModelBewilderbeast> {
	private BewilderbeastEntity entity = null;

	public BewilderbeastRenderer(EntityRendererProvider.Context context) {
		super(context, new ModelBewilderbeast(context.bakeLayer(ModelBewilderbeast.LAYER_LOCATION)), 0.5f);
	}

	@Override
	public LivingEntityRenderState createRenderState() {
		return new LivingEntityRenderState();
	}

	@Override
	public void extractRenderState(BewilderbeastEntity entity, LivingEntityRenderState state, float partialTicks) {
		super.extractRenderState(entity, state, partialTicks);
		this.entity = entity;
	}

	@Override
	public ResourceLocation getTextureLocation(LivingEntityRenderState state) {
		return ResourceLocation.parse("seu_lobatos:textures/entities/bewilder.png");
	}

	@Override
	protected void scale(LivingEntityRenderState state, PoseStack poseStack) {
		poseStack.scale(7.5f, 7.5f, 7.5f);
	}
}