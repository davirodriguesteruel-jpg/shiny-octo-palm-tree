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

// Made with Blockbench 4.11.1
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports
public class Modelsearchlight extends EntityModel<LivingEntityRenderState> {
	// This layer location should be baked with EntityRendererProvider.Context in
	// the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath("seu_lobatos", "modelsearchlight"), "main");
	public final ModelPart bb_main;

	public Modelsearchlight(ModelPart root) {
		super(root);
		this.bb_main = root.getChild("bb_main");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();
		PartDefinition bb_main = partdefinition.addOrReplaceChild("bb_main",
				CubeListBuilder.create().texOffs(0, 0).addBox(-13.0F, -30.0F, -32.0F, 25.0F, 10.0F, 52.0F, new CubeDeformation(0.0F)).texOffs(132, 62).addBox(12.0F, -30.0F, -30.0F, 4.0F, 10.0F, 48.0F, new CubeDeformation(0.0F)).texOffs(0, 134)
						.addBox(-16.0F, -30.0F, -30.0F, 3.0F, 10.0F, 46.0F, new CubeDeformation(0.0F)).texOffs(0, 62).addBox(-2.0F, -30.0F, 20.0F, 4.0F, 10.0F, 62.0F, new CubeDeformation(0.0F)).texOffs(132, 120)
						.addBox(-2.0F, -30.0F, 82.0F, 4.0F, 3.0F, 48.0F, new CubeDeformation(0.0F)).texOffs(98, 144).addBox(-13.0F, -20.0F, 7.0F, 7.0F, 3.0F, 7.0F, new CubeDeformation(0.0F)).texOffs(126, 134)
						.addBox(-12.0F, -20.0F, -12.0F, 1.0F, 17.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(98, 164).addBox(-12.0F, -5.0F, -17.0F, 1.0F, 2.0F, 5.0F, new CubeDeformation(0.0F)).texOffs(154, 57)
						.addBox(-12.0F, -7.0F, -18.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(110, 164).addBox(-12.0F, -5.0F, -2.0F, 1.0F, 2.0F, 5.0F, new CubeDeformation(0.0F)).texOffs(158, 57)
						.addBox(-12.0F, -7.0F, 3.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(126, 152).addBox(-12.0F, -20.0F, -3.0F, 1.0F, 17.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(180, 171)
						.addBox(-12.0F, -20.0F, 15.0F, 1.0F, 17.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(182, 47).addBox(-12.0F, -5.0F, 10.0F, 1.0F, 2.0F, 5.0F, new CubeDeformation(0.0F)).texOffs(162, 57)
						.addBox(-12.0F, -7.0F, 9.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(184, 171).addBox(9.0F, -20.0F, 15.0F, 1.0F, 17.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(182, 54)
						.addBox(9.0F, -5.0F, 10.0F, 1.0F, 2.0F, 5.0F, new CubeDeformation(0.0F)).texOffs(122, 164).addBox(9.0F, -7.0F, 9.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(188, 171)
						.addBox(9.0F, -20.0F, -3.0F, 1.0F, 17.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(184, 189).addBox(9.0F, -5.0F, -2.0F, 1.0F, 2.0F, 5.0F, new CubeDeformation(0.0F)).texOffs(166, 57)
						.addBox(9.0F, -7.0F, 3.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(180, 189).addBox(9.0F, -20.0F, -12.0F, 1.0F, 17.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(0, 190)
						.addBox(9.0F, -5.0F, -17.0F, 1.0F, 2.0F, 5.0F, new CubeDeformation(0.0F)).texOffs(122, 167).addBox(9.0F, -7.0F, -18.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(98, 144)
						.addBox(-13.0F, -20.0F, -26.0F, 7.0F, 3.0F, 7.0F, new CubeDeformation(0.0F)).texOffs(98, 144).addBox(6.0F, -20.0F, -26.0F, 7.0F, 3.0F, 7.0F, new CubeDeformation(0.0F)).texOffs(98, 144)
						.addBox(6.0F, -20.0F, 7.0F, 7.0F, 3.0F, 7.0F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, 24.0F, 0.0F));
		PartDefinition cube_r1 = bb_main.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(98, 171).addBox(12.0F, -10.0F, -20.0F, 4.0F, 10.0F, 37.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(11.0F, -20.0F, 42.0F, 0.0F, 0.5672F, 0.0F));
		PartDefinition cube_r2 = bb_main.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(98, 171).addBox(12.0F, -10.0F, -20.0F, 4.0F, 10.0F, 37.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-36.0F, -20.0F, 25.0F, 0.0F, -0.5672F, 0.0F));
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