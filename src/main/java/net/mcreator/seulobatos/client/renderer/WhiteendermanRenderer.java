package net.mcreator.seulobatos.client.renderer;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

import net.mcreator.seulobatos.entity.WhiteendermanEntity;
import net.mcreator.seulobatos.client.model.Modelalbino_enderman;

public class WhiteendermanRenderer extends MobRenderer<WhiteendermanEntity, LivingEntityRenderState, Modelalbino_enderman> {
	private WhiteendermanEntity entity = null;

	public WhiteendermanRenderer(EntityRendererProvider.Context context) {
		super(context, new Modelalbino_enderman(context.bakeLayer(Modelalbino_enderman.LAYER_LOCATION)), 0.5f);
	}

	@Override
	public LivingEntityRenderState createRenderState() {
		return new LivingEntityRenderState();
	}

	@Override
	public void extractRenderState(WhiteendermanEntity entity, LivingEntityRenderState state, float partialTicks) {
		super.extractRenderState(entity, state, partialTicks);
		this.entity = entity;
	}

	@Override
	public ResourceLocation getTextureLocation(LivingEntityRenderState state) {
		return ResourceLocation.parse("seu_lobatos:textures/entities/albino_enderman.png");
	}
}