package net.mcreator.seulobatos.client.renderer;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

import net.mcreator.seulobatos.entity.ShopeebossEntity;
import net.mcreator.seulobatos.client.model.Modelshopee_boss_Converted;

public class ShopeebossRenderer extends MobRenderer<ShopeebossEntity, LivingEntityRenderState, Modelshopee_boss_Converted> {
	private ShopeebossEntity entity = null;

	public ShopeebossRenderer(EntityRendererProvider.Context context) {
		super(context, new Modelshopee_boss_Converted(context.bakeLayer(Modelshopee_boss_Converted.LAYER_LOCATION)), 0.5f);
	}

	@Override
	public LivingEntityRenderState createRenderState() {
		return new LivingEntityRenderState();
	}

	@Override
	public void extractRenderState(ShopeebossEntity entity, LivingEntityRenderState state, float partialTicks) {
		super.extractRenderState(entity, state, partialTicks);
		this.entity = entity;
	}

	@Override
	public ResourceLocation getTextureLocation(LivingEntityRenderState state) {
		return ResourceLocation.parse("seu_lobatos:textures/entities/shopee_boss.png");
	}
}