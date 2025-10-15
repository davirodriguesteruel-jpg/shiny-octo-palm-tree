package net.mcreator.seulobatos.client.model;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.EntityModel;

// Made with Blockbench 4.10.3
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports
public class ModelDragonbase extends EntityModel<LivingEntityRenderState> {
	// This layer location should be baked with EntityRendererProvider.Context in
	// the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath("seu_lobatos", "model_dragonbase"), "main");
	public final ModelPart bb_main;

	public ModelDragonbase(ModelPart root) {
		super(root);
		this.bb_main = root.getChild("bb_main");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();
		PartDefinition bb_main = partdefinition.addOrReplaceChild("bb_main",
				CubeListBuilder.create().texOffs(0, 0).addBox(-22.0F, -31.0F, -48.0F, 32.0F, 31.0F, 77.0F, new CubeDeformation(0.0F)).texOffs(0, 196).addBox(-12.0F, -21.0F, -72.0F, 11.0F, 10.0F, 25.0F, new CubeDeformation(0.0F)).texOffs(202, 92)
						.addBox(-13.0F, -13.0F, -101.0F, 12.0F, 4.0F, 16.0F, new CubeDeformation(0.0F)).texOffs(0, 48).addBox(-13.0F, -18.0F, -101.0F, 12.0F, 5.0F, 16.0F, new CubeDeformation(0.0F)).texOffs(115, 196)
						.addBox(-15.0F, -25.0F, -87.0F, 16.0F, 16.0F, 16.0F, new CubeDeformation(0.0F)).texOffs(0, 166).addBox(-11.0F, -30.0F, 29.0F, 12.0F, 10.0F, 91.0F, new CubeDeformation(0.0F)).texOffs(231, 166)
						.addBox(6.0F, 11.0F, -46.0F, 6.0F, 24.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(202, 132).addBox(5.0F, 33.0F, -57.0F, 8.0F, 4.0F, 16.0F, new CubeDeformation(0.0F)).texOffs(206, 228)
						.addBox(5.0F, -8.0F, -47.0F, 8.0F, 24.0F, 8.0F, new CubeDeformation(0.0F)).texOffs(218, 58).addBox(-25.0F, -8.0F, -47.0F, 8.0F, 24.0F, 8.0F, new CubeDeformation(0.0F)).texOffs(66, 225)
						.addBox(-24.0F, 11.0F, -46.0F, 6.0F, 24.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(202, 112).addBox(-25.0F, 33.0F, -57.0F, 8.0F, 4.0F, 16.0F, new CubeDeformation(0.0F)).texOffs(115, 166)
						.addBox(-29.0F, 52.0F, 0.0F, 18.0F, 6.0F, 24.0F, new CubeDeformation(0.0F)).texOffs(141, 0).addBox(-26.0F, 20.0F, 13.0F, 12.0F, 32.0F, 12.0F, new CubeDeformation(0.0F)).texOffs(183, 180)
						.addBox(-28.0F, -12.0F, 12.0F, 16.0F, 32.0F, 16.0F, new CubeDeformation(0.0F)).texOffs(0, 0).addBox(4.0F, -12.0F, 12.0F, 16.0F, 32.0F, 16.0F, new CubeDeformation(0.0F)).texOffs(0, 108)
						.addBox(6.0F, 20.0F, 13.0F, 12.0F, 32.0F, 12.0F, new CubeDeformation(0.0F)).texOffs(0, 166).addBox(3.0F, 52.0F, 0.0F, 18.0F, 6.0F, 24.0F, new CubeDeformation(0.0F)).texOffs(0, 108)
						.addBox(10.0F, -30.0F, -47.0F, 73.0F, 2.0F, 56.0F, new CubeDeformation(0.0F)).texOffs(0, 108).addBox(-95.0F, -30.0F, -47.0F, 73.0F, 2.0F, 56.0F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, 24.0F, 0.0F));
		return LayerDefinition.create(meshdefinition, 512, 512);
	}

	public void setupAnim(LivingEntityRenderState state) {
		float limbSwing = state.walkAnimationPos;
		float limbSwingAmount = state.walkAnimationSpeed;
		float ageInTicks = state.ageInTicks;
		float netHeadYaw = state.yRot;
		float headPitch = state.xRot;

	}

}