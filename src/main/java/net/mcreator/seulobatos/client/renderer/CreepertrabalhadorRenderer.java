package net.mcreator.seulobatos.client.renderer;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

import net.mcreator.seulobatos.entity.CreepertrabalhadorEntity;
import net.mcreator.seulobatos.client.model.Modelcreeper_trabalhador;

public class CreepertrabalhadorRenderer extends MobRenderer<CreepertrabalhadorEntity, LivingEntityRenderState, Modelcreeper_trabalhador> {
	private CreepertrabalhadorEntity entity = null;

	public CreepertrabalhadorRenderer(EntityRendererProvider.Context context) {
		super(context, new Modelcreeper_trabalhador(context.bakeLayer(Modelcreeper_trabalhador.LAYER_LOCATION)), 0.5f);
	}

	@Override
	public LivingEntityRenderState createRenderState() {
		return new LivingEntityRenderState();
	}

	@Override
	public void extractRenderState(CreepertrabalhadorEntity entity, LivingEntityRenderState state, float partialTicks) {
		super.extractRenderState(entity, state, partialTicks);
		this.entity = entity;
	}

	@Override
	public ResourceLocation getTextureLocation(LivingEntityRenderState state) {
		return ResourceLocation.parse("seu_lobatos:textures/entities/creeper_trabalhador.png");
	}
}