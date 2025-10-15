package net.mcreator.seulobatos.client.renderer;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

import net.mcreator.seulobatos.entity.SuperliquidodragonEntity;
import net.mcreator.seulobatos.client.model.ModelDragonbase;

public class SuperliquidodragonRenderer extends MobRenderer<SuperliquidodragonEntity, LivingEntityRenderState, ModelDragonbase> {
	private SuperliquidodragonEntity entity = null;

	public SuperliquidodragonRenderer(EntityRendererProvider.Context context) {
		super(context, new ModelDragonbase(context.bakeLayer(ModelDragonbase.LAYER_LOCATION)), 0.5f);
	}

	@Override
	public LivingEntityRenderState createRenderState() {
		return new LivingEntityRenderState();
	}

	@Override
	public void extractRenderState(SuperliquidodragonEntity entity, LivingEntityRenderState state, float partialTicks) {
		super.extractRenderState(entity, state, partialTicks);
		this.entity = entity;
	}

	@Override
	public ResourceLocation getTextureLocation(LivingEntityRenderState state) {
		return ResourceLocation.parse("seu_lobatos:textures/entities/super_liquido_dragon.png");
	}
}