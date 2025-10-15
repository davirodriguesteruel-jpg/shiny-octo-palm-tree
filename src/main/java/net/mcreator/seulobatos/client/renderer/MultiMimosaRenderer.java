package net.mcreator.seulobatos.client.renderer;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

import net.mcreator.seulobatos.entity.MultiMimosaEntity;
import net.mcreator.seulobatos.client.model.Modelmulti_mimosa;

import com.mojang.blaze3d.vertex.PoseStack;

public class MultiMimosaRenderer extends MobRenderer<MultiMimosaEntity, LivingEntityRenderState, Modelmulti_mimosa> {
	private MultiMimosaEntity entity = null;

	public MultiMimosaRenderer(EntityRendererProvider.Context context) {
		super(context, new Modelmulti_mimosa(context.bakeLayer(Modelmulti_mimosa.LAYER_LOCATION)), 0.5f);
	}

	@Override
	public LivingEntityRenderState createRenderState() {
		return new LivingEntityRenderState();
	}

	@Override
	public void extractRenderState(MultiMimosaEntity entity, LivingEntityRenderState state, float partialTicks) {
		super.extractRenderState(entity, state, partialTicks);
		this.entity = entity;
	}

	@Override
	public ResourceLocation getTextureLocation(LivingEntityRenderState state) {
		return ResourceLocation.parse("seu_lobatos:textures/entities/cow.png");
	}

	@Override
	protected void scale(LivingEntityRenderState state, PoseStack poseStack) {
		poseStack.scale(entity.getAgeScale(), entity.getAgeScale(), entity.getAgeScale());
	}
}