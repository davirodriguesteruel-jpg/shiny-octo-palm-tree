package net.mcreator.seulobatos.client.renderer;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

import net.mcreator.seulobatos.entity.CaseOhEntity;
import net.mcreator.seulobatos.client.model.Modelcaseoh;

import com.mojang.blaze3d.vertex.PoseStack;

public class CaseOhRenderer extends MobRenderer<CaseOhEntity, LivingEntityRenderState, Modelcaseoh> {
	private CaseOhEntity entity = null;

	public CaseOhRenderer(EntityRendererProvider.Context context) {
		super(context, new Modelcaseoh(context.bakeLayer(Modelcaseoh.LAYER_LOCATION)), 3f);
	}

	@Override
	public LivingEntityRenderState createRenderState() {
		return new LivingEntityRenderState();
	}

	@Override
	public void extractRenderState(CaseOhEntity entity, LivingEntityRenderState state, float partialTicks) {
		super.extractRenderState(entity, state, partialTicks);
		this.entity = entity;
	}

	@Override
	public ResourceLocation getTextureLocation(LivingEntityRenderState state) {
		return ResourceLocation.parse("seu_lobatos:textures/entities/caseoh.png");
	}

	@Override
	protected void scale(LivingEntityRenderState state, PoseStack poseStack) {
		poseStack.scale(1.5f, 1.5f, 1.5f);
	}
}