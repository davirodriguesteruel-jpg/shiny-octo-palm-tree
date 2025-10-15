package net.mcreator.seulobatos.client.renderer;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

import net.mcreator.seulobatos.entity.SkibidisoldierPatinhasEntity;
import net.mcreator.seulobatos.client.model.Modelskibidi_soldier;

public class SkibidisoldierPatinhasRenderer extends MobRenderer<SkibidisoldierPatinhasEntity, LivingEntityRenderState, Modelskibidi_soldier> {
	private SkibidisoldierPatinhasEntity entity = null;

	public SkibidisoldierPatinhasRenderer(EntityRendererProvider.Context context) {
		super(context, new Modelskibidi_soldier(context.bakeLayer(Modelskibidi_soldier.LAYER_LOCATION)), 0.5f);
	}

	@Override
	public LivingEntityRenderState createRenderState() {
		return new LivingEntityRenderState();
	}

	@Override
	public void extractRenderState(SkibidisoldierPatinhasEntity entity, LivingEntityRenderState state, float partialTicks) {
		super.extractRenderState(entity, state, partialTicks);
		this.entity = entity;
	}

	@Override
	public ResourceLocation getTextureLocation(LivingEntityRenderState state) {
		return ResourceLocation.parse("seu_lobatos:textures/entities/skibidi_soldier_patinhas.png");
	}
}