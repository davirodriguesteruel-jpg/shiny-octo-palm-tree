package net.mcreator.seulobatos.client.renderer;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

import net.mcreator.seulobatos.entity.MissileEntity;
import net.mcreator.seulobatos.client.model.Modelmissile;

public class MissileRenderer extends MobRenderer<MissileEntity, LivingEntityRenderState, Modelmissile> {
	private MissileEntity entity = null;

	public MissileRenderer(EntityRendererProvider.Context context) {
		super(context, new Modelmissile(context.bakeLayer(Modelmissile.LAYER_LOCATION)), 0.5f);
	}

	@Override
	public LivingEntityRenderState createRenderState() {
		return new LivingEntityRenderState();
	}

	@Override
	public void extractRenderState(MissileEntity entity, LivingEntityRenderState state, float partialTicks) {
		super.extractRenderState(entity, state, partialTicks);
		this.entity = entity;
	}

	@Override
	public ResourceLocation getTextureLocation(LivingEntityRenderState state) {
		return ResourceLocation.parse("seu_lobatos:textures/entities/missile.png");
	}
}