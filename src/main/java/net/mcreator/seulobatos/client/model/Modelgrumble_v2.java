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
public class Modelgrumble_v2 extends EntityModel<LivingEntityRenderState> {
	// This layer location should be baked with EntityRendererProvider.Context in
	// the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath("seu_lobatos", "modelgrumble_v_2"), "main");
	public final ModelPart bb_main;

	public Modelgrumble_v2(ModelPart root) {
		super(root);
		this.bb_main = root.getChild("bb_main");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();
		PartDefinition bb_main = partdefinition.addOrReplaceChild("bb_main",
				CubeListBuilder.create().texOffs(0, 0).addBox(-31.0F, -55.0F, -24.0F, 60.0F, 55.0F, 48.0F, new CubeDeformation(0.0F)).texOffs(176, 117).addBox(-39.0F, -30.0F, -55.0F, 9.0F, 8.0F, 38.0F, new CubeDeformation(0.0F)).texOffs(0, 163)
						.addBox(28.0F, -30.0F, -55.0F, 9.0F, 8.0F, 38.0F, new CubeDeformation(0.0F)).texOffs(0, 103).addBox(-28.0F, -16.0F, 23.0F, 9.0F, 8.0F, 45.0F, new CubeDeformation(0.0F)).texOffs(108, 103)
						.addBox(17.0F, -16.0F, 23.0F, 9.0F, 8.0F, 44.0F, new CubeDeformation(0.0F)).texOffs(0, 17).addBox(-25.0F, -46.0F, -28.0F, 17.0F, 15.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(0, 0)
						.addBox(4.0F, -46.0F, -28.0F, 17.0F, 15.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(12, 136).addBox(-7.0F, -46.0F, -28.0F, 4.0F, 4.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(18, 127)
						.addBox(-24.0F, -54.0F, -28.0F, 7.0F, 7.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(129, 134).addBox(-14.0F, -52.0F, -28.0F, 6.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(0, 127)
						.addBox(13.0F, -54.0F, -28.0F, 7.0F, 7.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(0, 136).addBox(-1.0F, -46.0F, -28.0F, 4.0F, 4.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(131, 127)
						.addBox(5.0F, -52.0F, -28.0F, 6.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(126, 115).addBox(-29.0F, -29.0F, -25.0F, 8.0F, 10.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(126, 103)
						.addBox(-10.0F, -24.0F, -25.0F, 8.0F, 10.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(106, 115).addBox(0.0F, -24.0F, -25.0F, 8.0F, 10.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(63, 115)
						.addBox(10.0F, -24.0F, -25.0F, 8.0F, 10.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(20, 115).addBox(19.0F, -29.0F, -25.0F, 8.0F, 10.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(0, 115)
						.addBox(-20.0F, -24.0F, -25.0F, 8.0F, 10.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(106, 103).addBox(19.0F, -16.0F, -25.0F, 8.0F, 10.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(63, 103)
						.addBox(10.0F, -11.0F, -25.0F, 8.0F, 10.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(20, 103).addBox(0.0F, -11.0F, -25.0F, 8.0F, 10.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(0, 103)
						.addBox(-10.0F, -11.0F, -25.0F, 8.0F, 10.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(20, 34).addBox(-29.0F, -16.0F, -25.0F, 8.0F, 10.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(0, 34)
						.addBox(-20.0F, -11.0F, -25.0F, 8.0F, 10.0F, 2.0F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, 24.0F, 0.0F));
		PartDefinition cube_r1 = bb_main.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(63, 103).addBox(-8.0F, -2.0F, -37.0F, 9.0F, 8.0F, 25.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-4.0F, -14.0F, 96.0F, 0.0F, 0.5236F, 0.0F));
		PartDefinition cube_r2 = bb_main.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(182, 163).addBox(-8.0F, -2.0F, -37.0F, 9.0F, 8.0F, 25.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(7.0F, -14.0F, 96.0F, 0.0F, -0.5236F, 0.0F));
		PartDefinition cube_r3 = bb_main.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(70, 155).addBox(-8.0F, -2.0F, -37.0F, 9.0F, 8.0F, 38.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(1.0F, -51.0F, -16.0F, 0.0F, 0.3927F, 1.5708F));
		PartDefinition cube_r4 = bb_main.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(76, 201).addBox(-8.0F, -2.0F, -17.0F, 9.0F, 8.0F, 18.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(1.0F, -66.0F, -47.0F, 0.0F, -0.4363F, 1.5708F));
		PartDefinition cube_r5 = bb_main.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(56, 156).addBox(-8.0F, -2.0F, -16.0F, 9.0F, 8.0F, 17.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(35.0F, -28.0F, -59.0F, 0.0F, 0.829F, 0.0F));
		PartDefinition cube_r6 = bb_main.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(126, 163).addBox(-8.0F, -2.0F, -37.0F, 9.0F, 8.0F, 38.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(28.0F, -47.0F, -16.0F, 0.0757F, 0.2048F, 2.2331F));
		PartDefinition cube_r7 = bb_main.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(195, 82).addBox(-8.0F, -2.0F, -20.0F, 9.0F, 8.0F, 21.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(32.0F, -56.0F, -47.0F, 0.0912F, -0.6217F, 2.1644F));
		PartDefinition cube_r8 = bb_main.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(0, 209).addBox(-8.0F, -2.0F, -16.0F, 9.0F, 8.0F, 17.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-33.0F, -56.0F, -47.0F, -0.0662F, -0.6614F, 0.8741F));
		PartDefinition cube_r9 = bb_main.addOrReplaceChild("cube_r9", CubeListBuilder.create().texOffs(168, 0).addBox(-8.0F, -2.0F, -37.0F, 9.0F, 8.0F, 38.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-28.0F, -49.0F, -16.0F, -0.053F, 0.1664F, 0.8246F));
		PartDefinition cube_r10 = bb_main.addOrReplaceChild("cube_r10", CubeListBuilder.create().texOffs(202, 196).addBox(-8.0F, -2.0F, -17.0F, 9.0F, 8.0F, 18.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-36.0F, -28.0F, -49.0F, 0.0F, -0.829F, 0.0F));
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