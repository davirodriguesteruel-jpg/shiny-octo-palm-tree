package net.mcreator.seulobatos.client.renderer;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

import net.mcreator.seulobatos.entity.FloweyEntity;
import net.mcreator.seulobatos.client.model.Modelflowey;

public class FloweyRenderer extends MobRenderer<FloweyEntity, LivingEntityRenderState, Modelflowey> {
	private FloweyEntity entity = null;

	public FloweyRenderer(EntityRendererProvider.Context context) {
		super(context, new Modelflowey(context.bakeLayer(Modelflowey.LAYER_LOCATION)), 0.5f);
	}

	@Override
	public LivingEntityRenderState createRenderState() {
		return new LivingEntityRenderState();
	}

	@Override
	public void extractRenderState(FloweyEntity entity, LivingEntityRenderState state, float partialTicks) {
		super.extractRenderState(entity, state, partialTicks);
		this.entity = entity;
	}

	@Override
	public ResourceLocation getTextureLocation(LivingEntityRenderState state) {
		return ResourceLocation.parse("seu_lobatos:textures/entities/flowey.png");
	}
}