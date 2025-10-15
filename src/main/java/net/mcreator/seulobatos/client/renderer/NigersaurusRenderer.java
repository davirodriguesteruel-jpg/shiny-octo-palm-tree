package net.mcreator.seulobatos.client.renderer;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

import net.mcreator.seulobatos.entity.NigersaurusEntity;
import net.mcreator.seulobatos.client.model.Modelnigersaurus;

import com.mojang.blaze3d.vertex.PoseStack;

public class NigersaurusRenderer extends MobRenderer<NigersaurusEntity, LivingEntityRenderState, Modelnigersaurus> {
	private NigersaurusEntity entity = null;

	public NigersaurusRenderer(EntityRendererProvider.Context context) {
		super(context, new Modelnigersaurus(context.bakeLayer(Modelnigersaurus.LAYER_LOCATION)), 0.5f);
	}

	@Override
	public LivingEntityRenderState createRenderState() {
		return new LivingEntityRenderState();
	}

	@Override
	public void extractRenderState(NigersaurusEntity entity, LivingEntityRenderState state, float partialTicks) {
		super.extractRenderState(entity, state, partialTicks);
		this.entity = entity;
	}

	@Override
	public ResourceLocation getTextureLocation(LivingEntityRenderState state) {
		return ResourceLocation.parse("seu_lobatos:textures/entities/pure_black.png");
	}

	@Override
	protected void scale(LivingEntityRenderState state, PoseStack poseStack) {
		poseStack.scale(1.5f, 1.5f, 1.5f);
	}
}