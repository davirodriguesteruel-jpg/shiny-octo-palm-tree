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
public class Modelnuclear_mushroom extends EntityModel<LivingEntityRenderState> {
	// This layer location should be baked with EntityRendererProvider.Context in
	// the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath("seu_lobatos", "modelnuclear_mushroom"), "main");
	public final ModelPart bb_main;

	public Modelnuclear_mushroom(ModelPart root) {
		super(root);
		this.bb_main = root.getChild("bb_main");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();
		PartDefinition bb_main = partdefinition.addOrReplaceChild("bb_main",
				CubeListBuilder.create().texOffs(128, 124).addBox(-8.0F, -16.0F, -8.0F, 16.0F, 16.0F, 16.0F, new CubeDeformation(0.0F)).texOffs(0, 0).addBox(-19.0F, -66.0F, -24.0F, 41.0F, 16.0F, 46.0F, new CubeDeformation(0.0F)).texOffs(0, 62)
						.addBox(-15.0F, -82.0F, -20.0F, 32.0F, 16.0F, 39.0F, new CubeDeformation(0.0F)).texOffs(107, 82).addBox(-12.0F, -89.0F, -18.0F, 27.0F, 7.0F, 35.0F, new CubeDeformation(0.0F)).texOffs(128, 0)
						.addBox(-24.0F, -11.0F, 8.0F, 48.0F, 11.0F, 16.0F, new CubeDeformation(0.0F)).texOffs(0, 124).addBox(-24.0F, -11.0F, -24.0F, 48.0F, 11.0F, 16.0F, new CubeDeformation(0.0F)).texOffs(64, 151)
						.addBox(8.0F, -11.0F, -8.0F, 16.0F, 11.0F, 16.0F, new CubeDeformation(0.0F)).texOffs(0, 151).addBox(-24.0F, -11.0F, -8.0F, 16.0F, 11.0F, 16.0F, new CubeDeformation(0.0F)).texOffs(163, 196)
						.addBox(-9.0F, -51.0F, -12.0F, 20.0F, 11.0F, 23.0F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, 24.0F, 0.0F));
		PartDefinition cube_r1 = bb_main.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(128, 27).addBox(-11.0F, -17.0F, -7.0F, 18.0F, 7.0F, 0.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(20.0F, -72.0F, -13.0F, 0.0F, 0.7854F, 0.0F));
		PartDefinition cube_r2 = bb_main.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(128, 27).addBox(-11.0F, -17.0F, -7.0F, 18.0F, 7.0F, 0.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(10.0F, -72.0F, 21.0F, 0.0F, -0.7854F, 0.0F));
		PartDefinition cube_r3 = bb_main.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(128, 27).addBox(-11.0F, -17.0F, -7.0F, 18.0F, 7.0F, 0.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-7.0F, -72.0F, -23.0F, 0.0F, 2.2166F, 0.0F));
		PartDefinition cube_r4 = bb_main.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(128, 27).addBox(-11.0F, -17.0F, -7.0F, 18.0F, 7.0F, 0.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-17.0F, -72.0F, 12.0F, 0.0F, -2.2166F, 0.0F));
		PartDefinition cube_r5 = bb_main.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(128, 27).addBox(-11.0F, -20.0F, -7.0F, 18.0F, 10.0F, 0.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(32.0F, 9.0F, -22.0F, 0.0F, 0.7854F, 0.0F));
		PartDefinition cube_r6 = bb_main.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(128, 27).addBox(-11.0F, -20.0F, -7.0F, 18.0F, 10.0F, 0.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(20.0F, 9.0F, 30.0F, 0.0F, -0.7854F, 0.0F));
		PartDefinition cube_r7 = bb_main.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(128, 27).addBox(-11.0F, -20.0F, -7.0F, 18.0F, 10.0F, 0.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-20.0F, 9.0F, -30.0F, 0.0F, 2.2166F, 0.0F));
		PartDefinition cube_r8 = bb_main.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(128, 27).addBox(-11.0F, -20.0F, -7.0F, 18.0F, 10.0F, 0.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-30.0F, 9.0F, 20.0F, 0.0F, -2.2166F, 0.0F));
		PartDefinition cube_r9 = bb_main.addOrReplaceChild("cube_r9", CubeListBuilder.create().texOffs(128, 27).addBox(-11.0F, -23.0F, -7.0F, 18.0F, 15.0F, 0.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-14.0F, -42.0F, -29.0F, 0.0F, 2.2253F, 0.0F));
		PartDefinition cube_r10 = bb_main.addOrReplaceChild("cube_r10", CubeListBuilder.create().texOffs(128, 27).addBox(-11.0F, -23.0F, -7.0F, 18.0F, 15.0F, 0.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(18.0F, -43.0F, 28.0F, 0.0F, -0.7854F, 0.0F));
		PartDefinition cube_r11 = bb_main.addOrReplaceChild("cube_r11", CubeListBuilder.create().texOffs(128, 27).addBox(-11.0F, -23.0F, -7.0F, 18.0F, 15.0F, 0.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-26.0F, -43.0F, 19.0F, 0.0F, -2.2166F, 0.0F));
		PartDefinition cube_r12 = bb_main.addOrReplaceChild("cube_r12", CubeListBuilder.create().texOffs(128, 27).addBox(-11.0F, -23.0F, -7.0F, 18.0F, 15.0F, 0.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-21.0F, -59.0F, 15.0F, 0.0F, -2.2166F, 0.0F));
		PartDefinition cube_r13 = bb_main.addOrReplaceChild("cube_r13", CubeListBuilder.create().texOffs(128, 27).addBox(-11.0F, -23.0F, -7.0F, 18.0F, 15.0F, 0.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(12.0F, -59.0F, 25.0F, 0.0F, -0.7854F, 0.0F));
		PartDefinition cube_r14 = bb_main.addOrReplaceChild("cube_r14", CubeListBuilder.create().texOffs(128, 27).addBox(-11.0F, -23.0F, -7.0F, 18.0F, 15.0F, 0.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-10.0F, -59.0F, -25.0F, 0.0F, 2.2253F, 0.0F));
		PartDefinition cube_r15 = bb_main.addOrReplaceChild("cube_r15", CubeListBuilder.create().texOffs(128, 27).addBox(-11.0F, -23.0F, -7.0F, 18.0F, 15.0F, 0.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(23.0F, -59.0F, -16.0F, 0.0F, 0.7854F, 0.0F));
		PartDefinition cube_r16 = bb_main.addOrReplaceChild("cube_r16", CubeListBuilder.create().texOffs(128, 27).addBox(-11.0F, -24.0F, -7.0F, 18.0F, 16.0F, 0.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(29.0F, -42.0F, -20.0F, 0.0F, 0.7854F, 0.0F));
		PartDefinition cube_r17 = bb_main.addOrReplaceChild("cube_r17", CubeListBuilder.create().texOffs(128, 156).addBox(-3.0F, -24.0F, -7.0F, 10.0F, 24.0F, 0.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(4.0F, -16.0F, 7.0F, 0.0F, 0.7854F, 0.0F));
		PartDefinition cube_r18 = bb_main.addOrReplaceChild("cube_r18", CubeListBuilder.create().texOffs(148, 156).addBox(2.0F, -24.0F, -7.0F, 10.0F, 24.0F, 0.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-9.0F, -16.0F, 0.0F, 0.0F, -0.7854F, 0.0F));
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