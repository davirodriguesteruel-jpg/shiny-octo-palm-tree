package net.mcreator.seulobatos.client.renderer;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

import net.mcreator.seulobatos.entity.GhastCargaEntity;
import net.mcreator.seulobatos.client.model.ModelGhastCarga;

import com.mojang.blaze3d.vertex.PoseStack;

public class GhastCargaRenderer extends MobRenderer<GhastCargaEntity, LivingEntityRenderState, ModelGhastCarga> {
	private GhastCargaEntity entity = null;

	public GhastCargaRenderer(EntityRendererProvider.Context context) {
		super(context, new ModelGhastCarga(context.bakeLayer(ModelGhastCarga.LAYER_LOCATION)), 0.5f);
	}

	@Override
	public LivingEntityRenderState createRenderState() {
		return new LivingEntityRenderState();
	}

	@Override
	public void extractRenderState(GhastCargaEntity entity, LivingEntityRenderState state, float partialTicks) {
		super.extractRenderState(entity, state, partialTicks);
		this.entity = entity;
	}

	@Override
	public ResourceLocation getTextureLocation(LivingEntityRenderState state) {
		return ResourceLocation.parse("seu_lobatos:textures/entities/cargaghast.png");
	}

	@Override
	protected void scale(LivingEntityRenderState state, PoseStack poseStack) {
		poseStack.scale(4.5f, 4.5f, 4.5f);
	}
}