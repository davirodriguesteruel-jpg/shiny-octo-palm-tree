package net.mcreator.seulobatos.client.renderer;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

import net.mcreator.seulobatos.entity.GrumbleEntity;
import net.mcreator.seulobatos.client.model.Modelgrumble_v2;

import com.mojang.blaze3d.vertex.PoseStack;

public class GrumbleRenderer extends MobRenderer<GrumbleEntity, LivingEntityRenderState, Modelgrumble_v2> {
	private GrumbleEntity entity = null;

	public GrumbleRenderer(EntityRendererProvider.Context context) {
		super(context, new Modelgrumble_v2(context.bakeLayer(Modelgrumble_v2.LAYER_LOCATION)), 0.5f);
	}

	@Override
	public LivingEntityRenderState createRenderState() {
		return new LivingEntityRenderState();
	}

	@Override
	public void extractRenderState(GrumbleEntity entity, LivingEntityRenderState state, float partialTicks) {
		super.extractRenderState(entity, state, partialTicks);
		this.entity = entity;
	}

	@Override
	public ResourceLocation getTextureLocation(LivingEntityRenderState state) {
		return ResourceLocation.parse("seu_lobatos:textures/entities/grumble_fix.png");
	}

	@Override
	protected void scale(LivingEntityRenderState state, PoseStack poseStack) {
		poseStack.scale(1.3f, 1.3f, 1.3f);
	}
}