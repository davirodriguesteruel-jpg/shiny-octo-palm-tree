package net.mcreator.seulobatos.client.renderer;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

import net.mcreator.seulobatos.entity.ToupeiraEntity;
import net.mcreator.seulobatos.client.model.Modeltopeira;

public class ToupeiraRenderer extends MobRenderer<ToupeiraEntity, LivingEntityRenderState, Modeltopeira> {
	private ToupeiraEntity entity = null;

	public ToupeiraRenderer(EntityRendererProvider.Context context) {
		super(context, new Modeltopeira(context.bakeLayer(Modeltopeira.LAYER_LOCATION)), 0.5f);
	}

	@Override
	public LivingEntityRenderState createRenderState() {
		return new LivingEntityRenderState();
	}

	@Override
	public void extractRenderState(ToupeiraEntity entity, LivingEntityRenderState state, float partialTicks) {
		super.extractRenderState(entity, state, partialTicks);
		this.entity = entity;
	}

	@Override
	public ResourceLocation getTextureLocation(LivingEntityRenderState state) {
		return ResourceLocation.parse("seu_lobatos:textures/entities/topera.png");
	}
}