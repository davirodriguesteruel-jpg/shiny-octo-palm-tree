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
import net.minecraft.client.model.Model;
import net.minecraft.client.model.EntityModel;

// Made with Blockbench 4.12.2
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports
public class ModelSearchlightV2 extends EntityModel<LivingEntityRenderState> {
	// This layer location should be baked with EntityRendererProvider.Context in
	// the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath("seu_lobatos", "model_searchlight_v_2"), "main");
	public final ModelPart Model;

	public ModelSearchlightV2(ModelPart root) {
		super(root);
		this.Model = root.getChild("Model");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();
		PartDefinition Model = partdefinition.addOrReplaceChild("Model",
				CubeListBuilder.create().texOffs(0, 0).addBox(20.0F, -40.0F, -28.0F, 67.0F, 20.0F, 47.0F, new CubeDeformation(0.0F)).texOffs(0, 67).addBox(23.0F, -45.0F, -25.0F, 61.0F, 20.0F, 40.0F, new CubeDeformation(0.0F)).texOffs(0, 127)
						.addBox(-47.0F, -38.0F, -5.0F, 67.0F, 14.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(136, 165).addBox(-58.0F, -38.0F, -5.0F, 11.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(160, 165)
						.addBox(-30.0F, -38.0F, 12.0F, 11.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(136, 127).addBox(-19.0F, -38.0F, 12.0F, 39.0F, 14.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(0, 142)
						.addBox(-19.0F, -38.0F, -22.0F, 39.0F, 14.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(136, 169).addBox(-30.0F, -38.0F, -22.0F, 11.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(6, 162)
						.addBox(75.0F, -20.0F, -28.0F, 12.0F, 6.0F, 12.0F, new CubeDeformation(0.0F)).texOffs(120, 165).addBox(61.0F, -20.0F, 14.0F, 2.0F, 26.0F, 0.0F, new CubeDeformation(0.0F)).texOffs(60, 157)
						.addBox(54.0F, 6.0F, 14.0F, 9.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)).texOffs(78, 157).addBox(54.0F, 4.0F, 14.0F, 1.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)).texOffs(78, 159)
						.addBox(58.0F, 4.0F, -24.0F, 1.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)).texOffs(60, 159).addBox(58.0F, 6.0F, -24.0F, 9.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)).texOffs(124, 165)
						.addBox(65.0F, -20.0F, -24.0F, 2.0F, 26.0F, 0.0F, new CubeDeformation(0.0F)).texOffs(78, 161).addBox(36.0F, 4.0F, -24.0F, 1.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)).texOffs(60, 161)
						.addBox(36.0F, 6.0F, -24.0F, 9.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)).texOffs(128, 165).addBox(43.0F, -20.0F, -24.0F, 2.0F, 26.0F, 0.0F, new CubeDeformation(0.0F)).texOffs(78, 163)
						.addBox(34.0F, 4.0F, 15.0F, 1.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)).texOffs(60, 163).addBox(34.0F, 6.0F, 15.0F, 9.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)).texOffs(132, 165)
						.addBox(41.0F, -20.0F, 15.0F, 2.0F, 26.0F, 0.0F, new CubeDeformation(0.0F)).texOffs(6, 162).addBox(75.0F, -20.0F, 6.0F, 12.0F, 6.0F, 12.0F, new CubeDeformation(0.0F)).texOffs(6, 162)
						.addBox(20.0F, -20.0F, -28.0F, 12.0F, 6.0F, 12.0F, new CubeDeformation(0.0F)).texOffs(6, 162).addBox(20.0F, -20.0F, 6.0F, 12.0F, 6.0F, 12.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(7.0F, 44.0F, 50.0F, 0.0F, 1.5708F, 0.0F));
		return LayerDefinition.create(meshdefinition, 256, 256);
	}

	public void setupAnim(LivingEntityRenderState state) {
		float limbSwing = state.walkAnimationPos;
		float limbSwingAmount = state.walkAnimationSpeed;
		float ageInTicks = state.ageInTicks;
		float netHeadYaw = state.yRot;
		float headPitch = state.xRot;

	}
}