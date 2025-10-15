package net.mcreator.seulobatos.client.renderer;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

import net.mcreator.seulobatos.entity.MechaMimosaHackedEntity;
import net.mcreator.seulobatos.client.model.ModelMechaMimosa;

import com.mojang.blaze3d.vertex.PoseStack;

public class MechaMimosaHackedRenderer extends MobRenderer<MechaMimosaHackedEntity, LivingEntityRenderState, ModelMechaMimosa> {
	private MechaMimosaHackedEntity entity = null;

	public MechaMimosaHackedRenderer(EntityRendererProvider.Context context) {
		super(context, new ModelMechaMimosa(context.bakeLayer(ModelMechaMimosa.LAYER_LOCATION)), 0.5f);
	}

	@Override
	public LivingEntityRenderState createRenderState() {
		return new LivingEntityRenderState();
	}

	@Override
	public void extractRenderState(MechaMimosaHackedEntity entity, LivingEntityRenderState state, float partialTicks) {
		super.extractRenderState(entity, state, partialTicks);
		this.entity = entity;
	}

	@Override
	public ResourceLocation getTextureLocation(LivingEntityRenderState state) {
		return ResourceLocation.parse("seu_lobatos:textures/entities/mecha_mimosahacked.png");
	}

	@Override
	protected void scale(LivingEntityRenderState state, PoseStack poseStack) {
		poseStack.scale(1.8f, 1.8f, 1.8f);
	}
}