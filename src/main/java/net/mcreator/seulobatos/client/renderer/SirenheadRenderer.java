package net.mcreator.seulobatos.client.renderer;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

import net.mcreator.seulobatos.entity.SirenheadEntity;
import net.mcreator.seulobatos.client.model.ModelSirenHead;

public class SirenheadRenderer extends MobRenderer<SirenheadEntity, LivingEntityRenderState, ModelSirenHead> {
	private SirenheadEntity entity = null;

	public SirenheadRenderer(EntityRendererProvider.Context context) {
		super(context, new ModelSirenHead(context.bakeLayer(ModelSirenHead.LAYER_LOCATION)), 0.5f);
	}

	@Override
	public LivingEntityRenderState createRenderState() {
		return new LivingEntityRenderState();
	}

	@Override
	public void extractRenderState(SirenheadEntity entity, LivingEntityRenderState state, float partialTicks) {
		super.extractRenderState(entity, state, partialTicks);
		this.entity = entity;
	}

	@Override
	public ResourceLocation getTextureLocation(LivingEntityRenderState state) {
		return ResourceLocation.parse("seu_lobatos:textures/entities/siren_head_spruce.png");
	}
}