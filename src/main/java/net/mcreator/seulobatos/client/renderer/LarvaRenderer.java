package net.mcreator.seulobatos.client.renderer;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

import net.mcreator.seulobatos.entity.LarvaEntity;
import net.mcreator.seulobatos.client.model.Modelcentopeia;

public class LarvaRenderer extends MobRenderer<LarvaEntity, LivingEntityRenderState, Modelcentopeia> {
	private LarvaEntity entity = null;

	public LarvaRenderer(EntityRendererProvider.Context context) {
		super(context, new Modelcentopeia(context.bakeLayer(Modelcentopeia.LAYER_LOCATION)), 0.5f);
	}

	@Override
	public LivingEntityRenderState createRenderState() {
		return new LivingEntityRenderState();
	}

	@Override
	public void extractRenderState(LarvaEntity entity, LivingEntityRenderState state, float partialTicks) {
		super.extractRenderState(entity, state, partialTicks);
		this.entity = entity;
	}

	@Override
	public ResourceLocation getTextureLocation(LivingEntityRenderState state) {
		return ResourceLocation.parse("seu_lobatos:textures/entities/larva.png");
	}
}