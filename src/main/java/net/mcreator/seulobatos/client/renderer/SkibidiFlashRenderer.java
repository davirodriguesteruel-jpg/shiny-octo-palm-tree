package net.mcreator.seulobatos.client.renderer;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

import net.mcreator.seulobatos.entity.SkibidiFlashEntity;
import net.mcreator.seulobatos.client.model.ModelSkibidiFlash;

public class SkibidiFlashRenderer extends MobRenderer<SkibidiFlashEntity, LivingEntityRenderState, ModelSkibidiFlash> {
	private SkibidiFlashEntity entity = null;

	public SkibidiFlashRenderer(EntityRendererProvider.Context context) {
		super(context, new ModelSkibidiFlash(context.bakeLayer(ModelSkibidiFlash.LAYER_LOCATION)), 0.5f);
	}

	@Override
	public LivingEntityRenderState createRenderState() {
		return new LivingEntityRenderState();
	}

	@Override
	public void extractRenderState(SkibidiFlashEntity entity, LivingEntityRenderState state, float partialTicks) {
		super.extractRenderState(entity, state, partialTicks);
		this.entity = entity;
	}

	@Override
	public ResourceLocation getTextureLocation(LivingEntityRenderState state) {
		return ResourceLocation.parse("seu_lobatos:textures/entities/skibidos_flash.png");
	}
}