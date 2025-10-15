package net.mcreator.seulobatos.client.renderer;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

import net.mcreator.seulobatos.entity.AdultGargantuanLeviathanTamedEntity;
import net.mcreator.seulobatos.client.model.ModelAdultGarg;

import com.mojang.blaze3d.vertex.PoseStack;

public class AdultGargantuanLeviathanTamedRenderer extends MobRenderer<AdultGargantuanLeviathanTamedEntity, LivingEntityRenderState, ModelAdultGarg> {
	private AdultGargantuanLeviathanTamedEntity entity = null;

	public AdultGargantuanLeviathanTamedRenderer(EntityRendererProvider.Context context) {
		super(context, new ModelAdultGarg(context.bakeLayer(ModelAdultGarg.LAYER_LOCATION)), 0.5f);
	}

	@Override
	public LivingEntityRenderState createRenderState() {
		return new LivingEntityRenderState();
	}

	@Override
	public void extractRenderState(AdultGargantuanLeviathanTamedEntity entity, LivingEntityRenderState state, float partialTicks) {
		super.extractRenderState(entity, state, partialTicks);
		this.entity = entity;
	}

	@Override
	public ResourceLocation getTextureLocation(LivingEntityRenderState state) {
		return ResourceLocation.parse("seu_lobatos:textures/entities/adultgarg2.png");
	}

	@Override
	protected void scale(LivingEntityRenderState state, PoseStack poseStack) {
		poseStack.scale(30f, 30f, 30f);
	}
}