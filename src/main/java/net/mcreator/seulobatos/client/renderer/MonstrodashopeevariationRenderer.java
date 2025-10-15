package net.mcreator.seulobatos.client.renderer;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

import net.mcreator.seulobatos.entity.MonstrodashopeevariationEntity;
import net.mcreator.seulobatos.client.model.Modelshoppe_monster;

public class MonstrodashopeevariationRenderer extends MobRenderer<MonstrodashopeevariationEntity, LivingEntityRenderState, Modelshoppe_monster> {
	private MonstrodashopeevariationEntity entity = null;

	public MonstrodashopeevariationRenderer(EntityRendererProvider.Context context) {
		super(context, new Modelshoppe_monster(context.bakeLayer(Modelshoppe_monster.LAYER_LOCATION)), 0.5f);
	}

	@Override
	public LivingEntityRenderState createRenderState() {
		return new LivingEntityRenderState();
	}

	@Override
	public void extractRenderState(MonstrodashopeevariationEntity entity, LivingEntityRenderState state, float partialTicks) {
		super.extractRenderState(entity, state, partialTicks);
		this.entity = entity;
	}

	@Override
	public ResourceLocation getTextureLocation(LivingEntityRenderState state) {
		return ResourceLocation.parse("seu_lobatos:textures/entities/shoppe_monster_variantion.png");
	}
}