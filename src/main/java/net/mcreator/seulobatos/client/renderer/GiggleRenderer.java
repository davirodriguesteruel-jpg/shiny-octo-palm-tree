package net.mcreator.seulobatos.client.renderer;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

import net.mcreator.seulobatos.entity.GiggleEntity;
import net.mcreator.seulobatos.client.model.Modelgiggle;

public class GiggleRenderer extends MobRenderer<GiggleEntity, LivingEntityRenderState, Modelgiggle> {
	private GiggleEntity entity = null;

	public GiggleRenderer(EntityRendererProvider.Context context) {
		super(context, new Modelgiggle(context.bakeLayer(Modelgiggle.LAYER_LOCATION)), 0.5f);
	}

	@Override
	public LivingEntityRenderState createRenderState() {
		return new LivingEntityRenderState();
	}

	@Override
	public void extractRenderState(GiggleEntity entity, LivingEntityRenderState state, float partialTicks) {
		super.extractRenderState(entity, state, partialTicks);
		this.entity = entity;
	}

	@Override
	public ResourceLocation getTextureLocation(LivingEntityRenderState state) {
		return ResourceLocation.parse("seu_lobatos:textures/entities/giggle_texture.png");
	}
}