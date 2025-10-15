package net.mcreator.seulobatos.client.renderer;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

import net.mcreator.seulobatos.entity.InfectedVillagerEntity;
import net.mcreator.seulobatos.client.model.Modelinfectedvillager;

public class InfectedVillagerRenderer extends MobRenderer<InfectedVillagerEntity, LivingEntityRenderState, Modelinfectedvillager> {
	private InfectedVillagerEntity entity = null;

	public InfectedVillagerRenderer(EntityRendererProvider.Context context) {
		super(context, new Modelinfectedvillager(context.bakeLayer(Modelinfectedvillager.LAYER_LOCATION)), 0.5f);
	}

	@Override
	public LivingEntityRenderState createRenderState() {
		return new LivingEntityRenderState();
	}

	@Override
	public void extractRenderState(InfectedVillagerEntity entity, LivingEntityRenderState state, float partialTicks) {
		super.extractRenderState(entity, state, partialTicks);
		this.entity = entity;
	}

	@Override
	public ResourceLocation getTextureLocation(LivingEntityRenderState state) {
		return ResourceLocation.parse("seu_lobatos:textures/entities/infectedvillager.png");
	}
}