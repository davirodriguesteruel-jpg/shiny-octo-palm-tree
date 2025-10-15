package net.mcreator.seulobatos.client.renderer;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

import net.mcreator.seulobatos.entity.BabyskibiratozillaEntity;
import net.mcreator.seulobatos.client.model.Modelskibiratozilla;

public class BabyskibiratozillaRenderer extends MobRenderer<BabyskibiratozillaEntity, LivingEntityRenderState, Modelskibiratozilla> {
	private BabyskibiratozillaEntity entity = null;

	public BabyskibiratozillaRenderer(EntityRendererProvider.Context context) {
		super(context, new Modelskibiratozilla(context.bakeLayer(Modelskibiratozilla.LAYER_LOCATION)), 0.5f);
	}

	@Override
	public LivingEntityRenderState createRenderState() {
		return new LivingEntityRenderState();
	}

	@Override
	public void extractRenderState(BabyskibiratozillaEntity entity, LivingEntityRenderState state, float partialTicks) {
		super.extractRenderState(entity, state, partialTicks);
		this.entity = entity;
	}

	@Override
	public ResourceLocation getTextureLocation(LivingEntityRenderState state) {
		return ResourceLocation.parse("seu_lobatos:textures/entities/skibiratozilla_texturev2.png");
	}
}