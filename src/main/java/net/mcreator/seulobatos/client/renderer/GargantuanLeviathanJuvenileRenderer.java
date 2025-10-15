package net.mcreator.seulobatos.client.renderer;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

import net.mcreator.seulobatos.entity.GargantuanLeviathanJuvenileEntity;
import net.mcreator.seulobatos.client.model.ModelGargantuanLeviathanJuvenile;

import com.mojang.blaze3d.vertex.PoseStack;

public class GargantuanLeviathanJuvenileRenderer extends MobRenderer<GargantuanLeviathanJuvenileEntity, LivingEntityRenderState, ModelGargantuanLeviathanJuvenile> {
	private GargantuanLeviathanJuvenileEntity entity = null;

	public GargantuanLeviathanJuvenileRenderer(EntityRendererProvider.Context context) {
		super(context, new ModelGargantuanLeviathanJuvenile(context.bakeLayer(ModelGargantuanLeviathanJuvenile.LAYER_LOCATION)), 0.5f);
	}

	@Override
	public LivingEntityRenderState createRenderState() {
		return new LivingEntityRenderState();
	}

	@Override
	public void extractRenderState(GargantuanLeviathanJuvenileEntity entity, LivingEntityRenderState state, float partialTicks) {
		super.extractRenderState(entity, state, partialTicks);
		this.entity = entity;
	}

	@Override
	public ResourceLocation getTextureLocation(LivingEntityRenderState state) {
		return ResourceLocation.parse("seu_lobatos:textures/entities/juvenilegargv2.png");
	}

	@Override
	protected void scale(LivingEntityRenderState state, PoseStack poseStack) {
		poseStack.scale(7f, 7f, 7f);
	}
}