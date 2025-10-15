package net.mcreator.seulobatos.client.renderer;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

import net.mcreator.seulobatos.entity.LiquidodragonEntity;
import net.mcreator.seulobatos.client.model.ModelDragonbase;

public class LiquidodragonRenderer extends MobRenderer<LiquidodragonEntity, LivingEntityRenderState, ModelDragonbase> {
	private LiquidodragonEntity entity = null;

	public LiquidodragonRenderer(EntityRendererProvider.Context context) {
		super(context, new ModelDragonbase(context.bakeLayer(ModelDragonbase.LAYER_LOCATION)), 0.5f);
	}

	@Override
	public LivingEntityRenderState createRenderState() {
		return new LivingEntityRenderState();
	}

	@Override
	public void extractRenderState(LiquidodragonEntity entity, LivingEntityRenderState state, float partialTicks) {
		super.extractRenderState(entity, state, partialTicks);
		this.entity = entity;
	}

	@Override
	public ResourceLocation getTextureLocation(LivingEntityRenderState state) {
		return ResourceLocation.parse("seu_lobatos:textures/entities/liquido_dragon.png");
	}
}