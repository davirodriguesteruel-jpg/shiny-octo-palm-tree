package net.mcreator.seulobatos.client.renderer;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

import net.mcreator.seulobatos.entity.TigreEntity;
import net.mcreator.seulobatos.client.model.Modeltrigre;

public class TigreRenderer extends MobRenderer<TigreEntity, LivingEntityRenderState, Modeltrigre> {
	private TigreEntity entity = null;

	public TigreRenderer(EntityRendererProvider.Context context) {
		super(context, new Modeltrigre(context.bakeLayer(Modeltrigre.LAYER_LOCATION)), 0.5f);
	}

	@Override
	public LivingEntityRenderState createRenderState() {
		return new LivingEntityRenderState();
	}

	@Override
	public void extractRenderState(TigreEntity entity, LivingEntityRenderState state, float partialTicks) {
		super.extractRenderState(entity, state, partialTicks);
		this.entity = entity;
	}

	@Override
	public ResourceLocation getTextureLocation(LivingEntityRenderState state) {
		return ResourceLocation.parse("seu_lobatos:textures/entities/textura_do_tigre.png");
	}
}