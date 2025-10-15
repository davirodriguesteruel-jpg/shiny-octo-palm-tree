package net.mcreator.seulobatos.client.renderer;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

import net.mcreator.seulobatos.entity.BicicletarafaelrapidaEntity;
import net.mcreator.seulobatos.client.model.Modelbicicleta_rafael;

public class BicicletarafaelrapidaRenderer extends MobRenderer<BicicletarafaelrapidaEntity, LivingEntityRenderState, Modelbicicleta_rafael> {
	private BicicletarafaelrapidaEntity entity = null;

	public BicicletarafaelrapidaRenderer(EntityRendererProvider.Context context) {
		super(context, new Modelbicicleta_rafael(context.bakeLayer(Modelbicicleta_rafael.LAYER_LOCATION)), 0.5f);
	}

	@Override
	public LivingEntityRenderState createRenderState() {
		return new LivingEntityRenderState();
	}

	@Override
	public void extractRenderState(BicicletarafaelrapidaEntity entity, LivingEntityRenderState state, float partialTicks) {
		super.extractRenderState(entity, state, partialTicks);
		this.entity = entity;
	}

	@Override
	public ResourceLocation getTextureLocation(LivingEntityRenderState state) {
		return ResourceLocation.parse("seu_lobatos:textures/entities/rafael.png");
	}
}