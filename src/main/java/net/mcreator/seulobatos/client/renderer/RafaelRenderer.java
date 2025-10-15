package net.mcreator.seulobatos.client.renderer;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

import net.mcreator.seulobatos.entity.RafaelEntity;
import net.mcreator.seulobatos.client.model.Modelrafael;

public class RafaelRenderer extends MobRenderer<RafaelEntity, LivingEntityRenderState, Modelrafael> {
	private RafaelEntity entity = null;

	public RafaelRenderer(EntityRendererProvider.Context context) {
		super(context, new Modelrafael(context.bakeLayer(Modelrafael.LAYER_LOCATION)), 0.5f);
	}

	@Override
	public LivingEntityRenderState createRenderState() {
		return new LivingEntityRenderState();
	}

	@Override
	public void extractRenderState(RafaelEntity entity, LivingEntityRenderState state, float partialTicks) {
		super.extractRenderState(entity, state, partialTicks);
		this.entity = entity;
	}

	@Override
	public ResourceLocation getTextureLocation(LivingEntityRenderState state) {
		return ResourceLocation.parse("seu_lobatos:textures/entities/rafael.png");
	}
}