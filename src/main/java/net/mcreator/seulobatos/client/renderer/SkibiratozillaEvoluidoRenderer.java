package net.mcreator.seulobatos.client.renderer;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

import net.mcreator.seulobatos.entity.SkibiratozillaEvoluidoEntity;
import net.mcreator.seulobatos.client.model.ModelSkibiratozillaEvoluido;

import com.mojang.blaze3d.vertex.PoseStack;

public class SkibiratozillaEvoluidoRenderer extends MobRenderer<SkibiratozillaEvoluidoEntity, LivingEntityRenderState, ModelSkibiratozillaEvoluido> {
	private SkibiratozillaEvoluidoEntity entity = null;

	public SkibiratozillaEvoluidoRenderer(EntityRendererProvider.Context context) {
		super(context, new ModelSkibiratozillaEvoluido(context.bakeLayer(ModelSkibiratozillaEvoluido.LAYER_LOCATION)), 0.5f);
	}

	@Override
	public LivingEntityRenderState createRenderState() {
		return new LivingEntityRenderState();
	}

	@Override
	public void extractRenderState(SkibiratozillaEvoluidoEntity entity, LivingEntityRenderState state, float partialTicks) {
		super.extractRenderState(entity, state, partialTicks);
		this.entity = entity;
	}

	@Override
	public ResourceLocation getTextureLocation(LivingEntityRenderState state) {
		return ResourceLocation.parse("seu_lobatos:textures/entities/skibiratozillaevoluido.png");
	}

	@Override
	protected void scale(LivingEntityRenderState state, PoseStack poseStack) {
		poseStack.scale(5f, 5f, 5f);
	}
}