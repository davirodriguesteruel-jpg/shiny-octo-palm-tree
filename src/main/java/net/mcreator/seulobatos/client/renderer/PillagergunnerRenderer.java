package net.mcreator.seulobatos.client.renderer;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

import net.mcreator.seulobatos.entity.PillagergunnerEntity;
import net.mcreator.seulobatos.client.model.Modelpillager_gunner;

public class PillagergunnerRenderer extends MobRenderer<PillagergunnerEntity, LivingEntityRenderState, Modelpillager_gunner> {
	private PillagergunnerEntity entity = null;

	public PillagergunnerRenderer(EntityRendererProvider.Context context) {
		super(context, new Modelpillager_gunner(context.bakeLayer(Modelpillager_gunner.LAYER_LOCATION)), 0.5f);
	}

	@Override
	public LivingEntityRenderState createRenderState() {
		return new LivingEntityRenderState();
	}

	@Override
	public void extractRenderState(PillagergunnerEntity entity, LivingEntityRenderState state, float partialTicks) {
		super.extractRenderState(entity, state, partialTicks);
		this.entity = entity;
	}

	@Override
	public ResourceLocation getTextureLocation(LivingEntityRenderState state) {
		return ResourceLocation.parse("seu_lobatos:textures/entities/pillager_gunner.png");
	}
}