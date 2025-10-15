package net.mcreator.seulobatos.client.renderer;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

import net.mcreator.seulobatos.entity.EquistossomoevoluidobacteriaEntity;
import net.mcreator.seulobatos.client.model.Modelequistossomo_bacteria_evoluida;

public class EquistossomoevoluidobacteriaRenderer extends MobRenderer<EquistossomoevoluidobacteriaEntity, LivingEntityRenderState, Modelequistossomo_bacteria_evoluida> {
	private EquistossomoevoluidobacteriaEntity entity = null;

	public EquistossomoevoluidobacteriaRenderer(EntityRendererProvider.Context context) {
		super(context, new Modelequistossomo_bacteria_evoluida(context.bakeLayer(Modelequistossomo_bacteria_evoluida.LAYER_LOCATION)), 0.5f);
	}

	@Override
	public LivingEntityRenderState createRenderState() {
		return new LivingEntityRenderState();
	}

	@Override
	public void extractRenderState(EquistossomoevoluidobacteriaEntity entity, LivingEntityRenderState state, float partialTicks) {
		super.extractRenderState(entity, state, partialTicks);
		this.entity = entity;
	}

	@Override
	public ResourceLocation getTextureLocation(LivingEntityRenderState state) {
		return ResourceLocation.parse("seu_lobatos:textures/entities/equistossomo_entiti.png");
	}
}