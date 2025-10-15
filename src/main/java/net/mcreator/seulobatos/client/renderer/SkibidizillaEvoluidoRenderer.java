package net.mcreator.seulobatos.client.renderer;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

import net.mcreator.seulobatos.entity.SkibidizillaEvoluidoEntity;
import net.mcreator.seulobatos.client.model.ModelSkibidizillaEvoluido;

import com.mojang.blaze3d.vertex.PoseStack;

public class SkibidizillaEvoluidoRenderer extends MobRenderer<SkibidizillaEvoluidoEntity, LivingEntityRenderState, ModelSkibidizillaEvoluido> {
	private SkibidizillaEvoluidoEntity entity = null;

	public SkibidizillaEvoluidoRenderer(EntityRendererProvider.Context context) {
		super(context, new ModelSkibidizillaEvoluido(context.bakeLayer(ModelSkibidizillaEvoluido.LAYER_LOCATION)), 0.5f);
	}

	@Override
	public LivingEntityRenderState createRenderState() {
		return new LivingEntityRenderState();
	}

	@Override
	public void extractRenderState(SkibidizillaEvoluidoEntity entity, LivingEntityRenderState state, float partialTicks) {
		super.extractRenderState(entity, state, partialTicks);
		this.entity = entity;
	}

	@Override
	public ResourceLocation getTextureLocation(LivingEntityRenderState state) {
		return ResourceLocation.parse("seu_lobatos:textures/entities/skibidizillaevoluido2.png");
	}

	@Override
	protected void scale(LivingEntityRenderState state, PoseStack poseStack) {
		poseStack.scale(4.5f, 4.5f, 4.5f);
	}
}