package net.mcreator.seulobatos.client.renderer;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

import net.mcreator.seulobatos.entity.SkibifiZillaSuperCarregadoEntity;
import net.mcreator.seulobatos.client.model.ModelSkibidizilla_v2;

import com.mojang.blaze3d.vertex.PoseStack;

public class SkibifiZillaSuperCarregadoRenderer extends MobRenderer<SkibifiZillaSuperCarregadoEntity, LivingEntityRenderState, ModelSkibidizilla_v2> {
	private SkibifiZillaSuperCarregadoEntity entity = null;

	public SkibifiZillaSuperCarregadoRenderer(EntityRendererProvider.Context context) {
		super(context, new ModelSkibidizilla_v2(context.bakeLayer(ModelSkibidizilla_v2.LAYER_LOCATION)), 0.5f);
	}

	@Override
	public LivingEntityRenderState createRenderState() {
		return new LivingEntityRenderState();
	}

	@Override
	public void extractRenderState(SkibifiZillaSuperCarregadoEntity entity, LivingEntityRenderState state, float partialTicks) {
		super.extractRenderState(entity, state, partialTicks);
		this.entity = entity;
	}

	@Override
	public ResourceLocation getTextureLocation(LivingEntityRenderState state) {
		return ResourceLocation.parse("seu_lobatos:textures/entities/skibidizilla_supercharged_texure_v2.1.png");
	}

	@Override
	protected void scale(LivingEntityRenderState state, PoseStack poseStack) {
		poseStack.scale(3.5f, 3.5f, 3.5f);
	}
}