package net.mcreator.seulobatos.client.renderer;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

import net.mcreator.seulobatos.entity.MegaghastEntity;
import net.mcreator.seulobatos.client.model.Modelmega_ghast;

import com.mojang.blaze3d.vertex.PoseStack;

public class MegaghastRenderer extends MobRenderer<MegaghastEntity, LivingEntityRenderState, Modelmega_ghast> {
	private MegaghastEntity entity = null;

	public MegaghastRenderer(EntityRendererProvider.Context context) {
		super(context, new Modelmega_ghast(context.bakeLayer(Modelmega_ghast.LAYER_LOCATION)), 0.5f);
	}

	@Override
	public LivingEntityRenderState createRenderState() {
		return new LivingEntityRenderState();
	}

	@Override
	public void extractRenderState(MegaghastEntity entity, LivingEntityRenderState state, float partialTicks) {
		super.extractRenderState(entity, state, partialTicks);
		this.entity = entity;
	}

	@Override
	public ResourceLocation getTextureLocation(LivingEntityRenderState state) {
		return ResourceLocation.parse("seu_lobatos:textures/entities/mega_ghast.png");
	}

	@Override
	protected void scale(LivingEntityRenderState state, PoseStack poseStack) {
		poseStack.scale(3.5f, 3.5f, 3.5f);
	}
}