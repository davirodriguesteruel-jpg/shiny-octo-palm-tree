package net.mcreator.seulobatos.client.renderer;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

import net.mcreator.seulobatos.entity.FigureEntity;
import net.mcreator.seulobatos.client.model.Modelfigure;

public class FigureRenderer extends MobRenderer<FigureEntity, LivingEntityRenderState, Modelfigure> {
	private FigureEntity entity = null;

	public FigureRenderer(EntityRendererProvider.Context context) {
		super(context, new Modelfigure(context.bakeLayer(Modelfigure.LAYER_LOCATION)), 0.5f);
	}

	@Override
	public LivingEntityRenderState createRenderState() {
		return new LivingEntityRenderState();
	}

	@Override
	public void extractRenderState(FigureEntity entity, LivingEntityRenderState state, float partialTicks) {
		super.extractRenderState(entity, state, partialTicks);
		this.entity = entity;
	}

	@Override
	public ResourceLocation getTextureLocation(LivingEntityRenderState state) {
		return ResourceLocation.parse("seu_lobatos:textures/entities/figure.png");
	}
}