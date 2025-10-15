package net.mcreator.seulobatos.client.renderer;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

import net.mcreator.seulobatos.entity.EleiraparaseuipaguaEntity;
import net.mcreator.seulobatos.client.model.Modeleleiraparaseuip;

public class EleiraparaseuipaguaRenderer extends MobRenderer<EleiraparaseuipaguaEntity, LivingEntityRenderState, Modeleleiraparaseuip> {
	private EleiraparaseuipaguaEntity entity = null;

	public EleiraparaseuipaguaRenderer(EntityRendererProvider.Context context) {
		super(context, new Modeleleiraparaseuip(context.bakeLayer(Modeleleiraparaseuip.LAYER_LOCATION)), 0.5f);
	}

	@Override
	public LivingEntityRenderState createRenderState() {
		return new LivingEntityRenderState();
	}

	@Override
	public void extractRenderState(EleiraparaseuipaguaEntity entity, LivingEntityRenderState state, float partialTicks) {
		super.extractRenderState(entity, state, partialTicks);
		this.entity = entity;
	}

	@Override
	public ResourceLocation getTextureLocation(LivingEntityRenderState state) {
		return ResourceLocation.parse("seu_lobatos:textures/entities/eleiraparaseuipv2.png");
	}
}