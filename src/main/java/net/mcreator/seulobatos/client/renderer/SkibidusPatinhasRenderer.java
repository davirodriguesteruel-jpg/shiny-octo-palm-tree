package net.mcreator.seulobatos.client.renderer;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

import net.mcreator.seulobatos.entity.SkibidusPatinhasEntity;
import net.mcreator.seulobatos.client.model.Modelskibidus;

public class SkibidusPatinhasRenderer extends MobRenderer<SkibidusPatinhasEntity, LivingEntityRenderState, Modelskibidus> {
	private SkibidusPatinhasEntity entity = null;

	public SkibidusPatinhasRenderer(EntityRendererProvider.Context context) {
		super(context, new Modelskibidus(context.bakeLayer(Modelskibidus.LAYER_LOCATION)), 0.5f);
	}

	@Override
	public LivingEntityRenderState createRenderState() {
		return new LivingEntityRenderState();
	}

	@Override
	public void extractRenderState(SkibidusPatinhasEntity entity, LivingEntityRenderState state, float partialTicks) {
		super.extractRenderState(entity, state, partialTicks);
		this.entity = entity;
	}

	@Override
	public ResourceLocation getTextureLocation(LivingEntityRenderState state) {
		return ResourceLocation.parse("seu_lobatos:textures/entities/skibiduspatinhas.png");
	}
}