package net.mcreator.seulobatos.client.renderer;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

import net.mcreator.seulobatos.entity.Sansphase2Entity;
import net.mcreator.seulobatos.client.model.Modelsans_2;

public class Sansphase2Renderer extends MobRenderer<Sansphase2Entity, LivingEntityRenderState, Modelsans_2> {
	private Sansphase2Entity entity = null;

	public Sansphase2Renderer(EntityRendererProvider.Context context) {
		super(context, new Modelsans_2(context.bakeLayer(Modelsans_2.LAYER_LOCATION)), 0.5f);
	}

	@Override
	public LivingEntityRenderState createRenderState() {
		return new LivingEntityRenderState();
	}

	@Override
	public void extractRenderState(Sansphase2Entity entity, LivingEntityRenderState state, float partialTicks) {
		super.extractRenderState(entity, state, partialTicks);
		this.entity = entity;
	}

	@Override
	public ResourceLocation getTextureLocation(LivingEntityRenderState state) {
		return ResourceLocation.parse("seu_lobatos:textures/entities/sans_phase_2.png");
	}
}