package net.mcreator.seulobatos.client.renderer;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

import net.mcreator.seulobatos.entity.BabyskibiratossaurosEntity;
import net.mcreator.seulobatos.client.model.ModelSkibiratossauros_v2;

public class BabyskibiratossaurosRenderer extends MobRenderer<BabyskibiratossaurosEntity, LivingEntityRenderState, ModelSkibiratossauros_v2> {
	private BabyskibiratossaurosEntity entity = null;

	public BabyskibiratossaurosRenderer(EntityRendererProvider.Context context) {
		super(context, new ModelSkibiratossauros_v2(context.bakeLayer(ModelSkibiratossauros_v2.LAYER_LOCATION)), 0.5f);
	}

	@Override
	public LivingEntityRenderState createRenderState() {
		return new LivingEntityRenderState();
	}

	@Override
	public void extractRenderState(BabyskibiratossaurosEntity entity, LivingEntityRenderState state, float partialTicks) {
		super.extractRenderState(entity, state, partialTicks);
		this.entity = entity;
	}

	@Override
	public ResourceLocation getTextureLocation(LivingEntityRenderState state) {
		return ResourceLocation.parse("seu_lobatos:textures/entities/skibiratossauros_v2_texture.png");
	}
}