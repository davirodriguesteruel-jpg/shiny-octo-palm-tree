package net.mcreator.seulobatos.client.renderer;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

import net.mcreator.seulobatos.entity.TristezaEntity;
import net.mcreator.seulobatos.client.model.Modeltristeza;

public class TristezaRenderer extends MobRenderer<TristezaEntity, LivingEntityRenderState, Modeltristeza> {
	private TristezaEntity entity = null;

	public TristezaRenderer(EntityRendererProvider.Context context) {
		super(context, new Modeltristeza(context.bakeLayer(Modeltristeza.LAYER_LOCATION)), 0.5f);
	}

	@Override
	public LivingEntityRenderState createRenderState() {
		return new LivingEntityRenderState();
	}

	@Override
	public void extractRenderState(TristezaEntity entity, LivingEntityRenderState state, float partialTicks) {
		super.extractRenderState(entity, state, partialTicks);
		this.entity = entity;
	}

	@Override
	public ResourceLocation getTextureLocation(LivingEntityRenderState state) {
		return ResourceLocation.parse("seu_lobatos:textures/entities/depressao.png");
	}
}