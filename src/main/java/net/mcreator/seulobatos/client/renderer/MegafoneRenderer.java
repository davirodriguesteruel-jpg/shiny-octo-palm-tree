package net.mcreator.seulobatos.client.renderer;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

import net.mcreator.seulobatos.entity.MegafoneEntity;
import net.mcreator.seulobatos.client.model.Modelmegafone;

import com.mojang.blaze3d.vertex.PoseStack;

public class MegafoneRenderer extends MobRenderer<MegafoneEntity, LivingEntityRenderState, Modelmegafone> {
	private MegafoneEntity entity = null;

	public MegafoneRenderer(EntityRendererProvider.Context context) {
		super(context, new Modelmegafone(context.bakeLayer(Modelmegafone.LAYER_LOCATION)), 0.5f);
	}

	@Override
	public LivingEntityRenderState createRenderState() {
		return new LivingEntityRenderState();
	}

	@Override
	public void extractRenderState(MegafoneEntity entity, LivingEntityRenderState state, float partialTicks) {
		super.extractRenderState(entity, state, partialTicks);
		this.entity = entity;
	}

	@Override
	public ResourceLocation getTextureLocation(LivingEntityRenderState state) {
		return ResourceLocation.parse("seu_lobatos:textures/entities/megafone.png");
	}

	@Override
	protected void scale(LivingEntityRenderState state, PoseStack poseStack) {
		poseStack.scale(1.5f, 1.5f, 1.5f);
		poseStack.scale(entity.getAgeScale(), entity.getAgeScale(), entity.getAgeScale());
	}
}