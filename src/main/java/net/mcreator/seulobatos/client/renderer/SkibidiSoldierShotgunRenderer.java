package net.mcreator.seulobatos.client.renderer;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

import net.mcreator.seulobatos.entity.SkibidiSoldierShotgunEntity;
import net.mcreator.seulobatos.client.model.Modelskibidi_soldier;

public class SkibidiSoldierShotgunRenderer extends MobRenderer<SkibidiSoldierShotgunEntity, LivingEntityRenderState, Modelskibidi_soldier> {
	private SkibidiSoldierShotgunEntity entity = null;

	public SkibidiSoldierShotgunRenderer(EntityRendererProvider.Context context) {
		super(context, new Modelskibidi_soldier(context.bakeLayer(Modelskibidi_soldier.LAYER_LOCATION)), 0.5f);
	}

	@Override
	public LivingEntityRenderState createRenderState() {
		return new LivingEntityRenderState();
	}

	@Override
	public void extractRenderState(SkibidiSoldierShotgunEntity entity, LivingEntityRenderState state, float partialTicks) {
		super.extractRenderState(entity, state, partialTicks);
		this.entity = entity;
	}

	@Override
	public ResourceLocation getTextureLocation(LivingEntityRenderState state) {
		return ResourceLocation.parse("seu_lobatos:textures/entities/skibidus_soldier_shotgun.png");
	}
}