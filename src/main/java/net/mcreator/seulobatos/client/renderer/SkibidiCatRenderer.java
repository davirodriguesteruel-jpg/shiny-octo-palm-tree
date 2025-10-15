package net.mcreator.seulobatos.client.renderer;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

import net.mcreator.seulobatos.entity.SkibidiCatEntity;
import net.mcreator.seulobatos.client.model.Modelskibidi_cat;

public class SkibidiCatRenderer extends MobRenderer<SkibidiCatEntity, LivingEntityRenderState, Modelskibidi_cat> {
	private SkibidiCatEntity entity = null;

	public SkibidiCatRenderer(EntityRendererProvider.Context context) {
		super(context, new Modelskibidi_cat(context.bakeLayer(Modelskibidi_cat.LAYER_LOCATION)), 0.5f);
	}

	@Override
	public LivingEntityRenderState createRenderState() {
		return new LivingEntityRenderState();
	}

	@Override
	public void extractRenderState(SkibidiCatEntity entity, LivingEntityRenderState state, float partialTicks) {
		super.extractRenderState(entity, state, partialTicks);
		this.entity = entity;
	}

	@Override
	public ResourceLocation getTextureLocation(LivingEntityRenderState state) {
		return ResourceLocation.parse("seu_lobatos:textures/entities/skibidi_cat.png");
	}
}