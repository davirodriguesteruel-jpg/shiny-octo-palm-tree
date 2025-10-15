package net.mcreator.seulobatos.client.renderer;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

import net.mcreator.seulobatos.entity.SoildisplacerEntity;
import net.mcreator.seulobatos.client.model.Modelblockmodel;

public class SoildisplacerRenderer extends MobRenderer<SoildisplacerEntity, LivingEntityRenderState, Modelblockmodel> {
	private SoildisplacerEntity entity = null;

	public SoildisplacerRenderer(EntityRendererProvider.Context context) {
		super(context, new Modelblockmodel(context.bakeLayer(Modelblockmodel.LAYER_LOCATION)), 0.5f);
	}

	@Override
	public LivingEntityRenderState createRenderState() {
		return new LivingEntityRenderState();
	}

	@Override
	public void extractRenderState(SoildisplacerEntity entity, LivingEntityRenderState state, float partialTicks) {
		super.extractRenderState(entity, state, partialTicks);
		this.entity = entity;
	}

	@Override
	public ResourceLocation getTextureLocation(LivingEntityRenderState state) {
		return ResourceLocation.parse("seu_lobatos:textures/entities/soildisplacer2.png");
	}
}