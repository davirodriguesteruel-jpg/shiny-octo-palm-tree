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

// Made with Blockbench 4.10.4
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports
public class Modelcrab extends EntityModel<LivingEntityRenderState> {
	// This layer location should be baked with EntityRendererProvider.Context in
	// the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath("seu_lobatos", "modelcrab"), "main");
	public final ModelPart bb_main;

	public Modelcrab(ModelPart root) {
		super(root);
		this.bb_main = root.getChild("bb_main");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();
		PartDefinition bb_main = partdefinition.addOrReplaceChild("bb_main",
				CubeListBuilder.create().texOffs(0, 0).addBox(-5.0F, -14.0F, -5.0F, 12.0F, 7.0F, 9.0F, new CubeDeformation(0.0F)).texOffs(12, 26).addBox(-7.4F, -7.0F, -1.0F, 0.0F, 7.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(4, 0)
						.addBox(-7.4F, -7.0F, -5.0F, 0.0F, 7.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(0, 0).addBox(-7.4F, -7.0F, 2.0F, 0.0F, 7.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(8, 26)
						.addBox(8.3F, -8.0F, -5.0F, 0.0F, 8.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(4, 26).addBox(8.3F, -8.0F, -2.0F, 0.0F, 8.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(0, 26)
						.addBox(8.3F, -8.0F, 1.0F, 0.0F, 8.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(2, 16).addBox(3.0F, -17.0F, 4.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)).texOffs(0, 16)
						.addBox(-3.0F, -17.0F, 4.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, 24.0F, 0.0F));
		PartDefinition cube_r1 = bb_main.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(0, 16).addBox(-1.0F, -3.0F, -2.0F, 5.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-11.0F, -19.0F, 0.0F, 0.0F, 0.0F, 0.7854F));
		PartDefinition cube_r2 = bb_main.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(0, 24).addBox(-1.0F, -2.0F, -1.0F, 6.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-8.0F, -16.0F, 0.0F, 0.0F, 0.0F, 0.7854F));
		PartDefinition cube_r3 = bb_main.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(18, 16).addBox(-1.0F, -3.0F, -2.0F, 5.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(11.0F, -17.0F, 0.0F, 0.0F, 0.0F, -0.7854F));
		PartDefinition cube_r4 = bb_main.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(16, 24).addBox(-1.0F, -2.0F, -1.0F, 6.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(7.0F, -13.0F, 0.0F, 0.0F, 0.0F, -0.7854F));
		PartDefinition cube_r5 = bb_main.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(16, 26).addBox(1.0F, -9.0F, -1.0F, 0.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(20, 26)
				.addBox(1.0F, -9.0F, -4.0F, 0.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(24, 26).addBox(1.0F, -9.0F, -7.0F, 0.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(9.0F, -3.0F, 2.0F, 0.0F, 0.0F, -0.4363F));
		PartDefinition cube_r6 = bb_main.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(28, 26).addBox(1.0F, -9.0F, -1.0F, 0.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(16, 31)
				.addBox(1.0F, -9.0F, -8.0F, 0.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(20, 31).addBox(1.0F, -9.0F, -4.0F, 0.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.0F, -3.0F, 3.0F, 0.0F, 0.0F, 0.4363F));
		return LayerDefinition.create(meshdefinition, 64, 64);
	}

	public void setupAnim(LivingEntityRenderState state) {
		float limbSwing = state.walkAnimationPos;
		float limbSwingAmount = state.walkAnimationSpeed;
		float ageInTicks = state.ageInTicks;
		float netHeadYaw = state.yRot;
		float headPitch = state.xRot;

	}

}