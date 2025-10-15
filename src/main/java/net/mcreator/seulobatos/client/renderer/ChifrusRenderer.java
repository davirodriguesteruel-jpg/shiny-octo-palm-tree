package net.mcreator.seulobatos.client.renderer;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

import net.mcreator.seulobatos.entity.ChifrusEntity;
import net.mcreator.seulobatos.client.model.Modelchifrus;

public class ChifrusRenderer extends MobRenderer<ChifrusEntity, LivingEntityRenderState, Modelchifrus> {
	private ChifrusEntity entity = null;

	public ChifrusRenderer(EntityRendererProvider.Context context) {
		super(context, new Modelchifrus(context.bakeLayer(Modelchifrus.LAYER_LOCATION)), 0.5f);
	}

	@Override
	public LivingEntityRenderState createRenderState() {
		return new LivingEntityRenderState();
	}

	@Override
	public void extractRenderState(ChifrusEntity entity, LivingEntityRenderState state, float partialTicks) {
		super.extractRenderState(entity, state, partialTicks);
		this.entity = entity;
	}

	@Override
	public ResourceLocation getTextureLocation(LivingEntityRenderState state) {
		return ResourceLocation.parse("seu_lobatos:textures/entities/chifrus.png");
	}
}