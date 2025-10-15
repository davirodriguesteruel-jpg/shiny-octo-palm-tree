package net.mcreator.seulobatos.client.renderer;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

import net.mcreator.seulobatos.entity.SkibidiMetralhadorEntity;
import net.mcreator.seulobatos.client.model.Modelmetraskibidi;

public class SkibidiMetralhadorRenderer extends MobRenderer<SkibidiMetralhadorEntity, LivingEntityRenderState, Modelmetraskibidi> {
	private SkibidiMetralhadorEntity entity = null;

	public SkibidiMetralhadorRenderer(EntityRendererProvider.Context context) {
		super(context, new Modelmetraskibidi(context.bakeLayer(Modelmetraskibidi.LAYER_LOCATION)), 0.5f);
	}

	@Override
	public LivingEntityRenderState createRenderState() {
		return new LivingEntityRenderState();
	}

	@Override
	public void extractRenderState(SkibidiMetralhadorEntity entity, LivingEntityRenderState state, float partialTicks) {
		super.extractRenderState(entity, state, partialTicks);
		this.entity = entity;
	}

	@Override
	public ResourceLocation getTextureLocation(LivingEntityRenderState state) {
		return ResourceLocation.parse("seu_lobatos:textures/entities/skibidiminigun.png");
	}
}