package net.mcreator.seulobatos.client.renderer;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

import net.mcreator.seulobatos.entity.LiquidoslimeEntity;
import net.mcreator.seulobatos.client.model.Modelslime_model;

public class LiquidoslimeRenderer extends MobRenderer<LiquidoslimeEntity, LivingEntityRenderState, Modelslime_model> {
	private LiquidoslimeEntity entity = null;

	public LiquidoslimeRenderer(EntityRendererProvider.Context context) {
		super(context, new Modelslime_model(context.bakeLayer(Modelslime_model.LAYER_LOCATION)), 0.5f);
	}

	@Override
	public LivingEntityRenderState createRenderState() {
		return new LivingEntityRenderState();
	}

	@Override
	public void extractRenderState(LiquidoslimeEntity entity, LivingEntityRenderState state, float partialTicks) {
		super.extractRenderState(entity, state, partialTicks);
		this.entity = entity;
	}

	@Override
	public ResourceLocation getTextureLocation(LivingEntityRenderState state) {
		return ResourceLocation.parse("seu_lobatos:textures/entities/liquido_slime_outer.png");
	}
}