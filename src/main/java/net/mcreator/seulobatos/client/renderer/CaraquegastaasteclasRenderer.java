package net.mcreator.seulobatos.client.renderer;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

import net.mcreator.seulobatos.entity.CaraquegastaasteclasEntity;
import net.mcreator.seulobatos.client.model.Modelgaster;

public class CaraquegastaasteclasRenderer extends MobRenderer<CaraquegastaasteclasEntity, LivingEntityRenderState, Modelgaster> {
	private CaraquegastaasteclasEntity entity = null;

	public CaraquegastaasteclasRenderer(EntityRendererProvider.Context context) {
		super(context, new Modelgaster(context.bakeLayer(Modelgaster.LAYER_LOCATION)), 0.5f);
	}

	@Override
	public LivingEntityRenderState createRenderState() {
		return new LivingEntityRenderState();
	}

	@Override
	public void extractRenderState(CaraquegastaasteclasEntity entity, LivingEntityRenderState state, float partialTicks) {
		super.extractRenderState(entity, state, partialTicks);
		this.entity = entity;
	}

	@Override
	public ResourceLocation getTextureLocation(LivingEntityRenderState state) {
		return ResourceLocation.parse("seu_lobatos:textures/entities/gaster.png");
	}
}