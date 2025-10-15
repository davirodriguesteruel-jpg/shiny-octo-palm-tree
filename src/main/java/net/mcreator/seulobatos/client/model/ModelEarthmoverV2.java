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

// Made with Blockbench 4.12.4
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports
public class ModelEarthmoverV2 extends EntityModel<LivingEntityRenderState> {
	// This layer location should be baked with EntityRendererProvider.Context in
	// the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath("seu_lobatos", "model_earthmover_v_2"), "main");
	public final ModelPart bb_main;

	public ModelEarthmoverV2(ModelPart root) {
		super(root);
		this.bb_main = root.getChild("bb_main");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();
		PartDefinition bb_main = partdefinition.addOrReplaceChild("bb_main",
				CubeListBuilder.create().texOffs(10, 77).addBox(-14.0F, -5.0F, -14.0F, 2.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(0, 77).addBox(10.0F, -5.0F, -14.0F, 3.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(18, 77)
						.addBox(-13.0F, -5.0F, 13.0F, 2.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(114, 36).addBox(10.0F, -5.0F, 13.0F, 2.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(96, 61)
						.addBox(-15.0F, -22.0F, -15.0F, 4.0F, 17.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(0, 109).addBox(-16.0F, -35.0F, -16.0F, 4.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(70, 86)
						.addBox(9.0F, -22.0F, -15.0F, 5.0F, 17.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(104, 111).addBox(10.0F, -35.0F, -16.0F, 4.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(88, 100)
						.addBox(-14.0F, -22.0F, 12.0F, 4.0F, 17.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(88, 86).addBox(-15.0F, -35.0F, 11.0F, 6.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(32, 103)
						.addBox(9.0F, -22.0F, 12.0F, 4.0F, 17.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(48, 103).addBox(8.0F, -35.0F, 11.0F, 5.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(0, 0)
						.addBox(-13.0F, -38.0F, -17.0F, 24.0F, 11.0F, 33.0F, new CubeDeformation(0.0F)).texOffs(30, 44).addBox(-7.0F, -45.0F, -17.0F, 12.0F, 8.0F, 10.0F, new CubeDeformation(0.0F)).texOffs(0, 44)
						.addBox(-5.0F, -71.0F, -16.0F, 8.0F, 26.0F, 7.0F, new CubeDeformation(0.0F)).texOffs(74, 44).addBox(-6.0F, -54.0F, -17.0F, 10.0F, 8.0F, 9.0F, new CubeDeformation(0.0F)).texOffs(32, 86)
						.addBox(-6.0F, -63.0F, -17.0F, 10.0F, 8.0F, 9.0F, new CubeDeformation(0.0F)).texOffs(64, 62).addBox(3.0F, -77.0F, -18.0F, 5.0F, 13.0F, 11.0F, new CubeDeformation(0.0F)).texOffs(30, 62)
						.addBox(-5.0F, -78.0F, -17.0F, 8.0F, 14.0F, 9.0F, new CubeDeformation(0.0F)).texOffs(0, 85).addBox(-10.0F, -77.0F, -18.0F, 5.0F, 13.0F, 11.0F, new CubeDeformation(0.0F)).texOffs(104, 100)
						.addBox(-15.0F, -27.0F, 11.0F, 6.0F, 5.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(112, 44).addBox(-16.0F, -27.0F, -16.0F, 5.0F, 5.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(112, 55)
						.addBox(8.0F, -27.0F, 11.0F, 5.0F, 5.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(112, 66).addBox(9.0F, -27.0F, -16.0F, 5.0F, 5.0F, 6.0F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, 24.0F, 0.0F));
		PartDefinition cube_r1 = bb_main.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(47, 6).addBox(-1.5F, -2.0F, -1.0F, 3.0F, 23.0F, 3.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-14.0F, -49.0F, -10.0F, -1.5708F, 0.0F, 0.0F));
		PartDefinition cube_r2 = bb_main.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(49, 7).addBox(-1.0F, -2.0F, -1.0F, 2.0F, 19.0F, 2.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-8.0F, -64.0F, -13.0F, 0.0F, 0.0F, 0.3927F));
		PartDefinition cube_r3 = bb_main.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(20, 118).addBox(20.0F, -6.0F, -1.0F, 3.0F, 6.0F, 3.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-31.0F, -38.0F, 8.0F, 0.0F, 0.1658F, 0.0F));
		PartDefinition cube_r4 = bb_main.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(48, 117).addBox(20.0F, -6.0F, -1.0F, 3.0F, 6.0F, 3.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-13.0F, -38.0F, -8.0F, 0.0F, -0.0873F, 0.0F));
		PartDefinition cube_r5 = bb_main.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(70, 116).addBox(20.0F, -6.0F, -1.0F, 3.0F, 6.0F, 3.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-31.0F, -38.0F, 16.0F, 0.0F, 0.2967F, 0.0F));
		PartDefinition cube_r6 = bb_main.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(114, 27).addBox(20.0F, -6.0F, -1.0F, 3.0F, 6.0F, 3.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-25.0F, -38.0F, 18.0F, 0.0F, 0.2967F, 0.0F));
		PartDefinition cube_r7 = bb_main.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(114, 18).addBox(20.0F, -6.0F, -1.0F, 3.0F, 6.0F, 3.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-16.0F, -38.0F, 9.0F, 0.0F, -0.1745F, 0.0F));
		PartDefinition cube_r8 = bb_main.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(114, 9).addBox(20.0F, -6.0F, -1.0F, 3.0F, 6.0F, 3.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-22.0F, -38.0F, 2.0F, 0.0F, 0.0436F, 0.0F));
		PartDefinition cube_r9 = bb_main.addOrReplaceChild("cube_r9", CubeListBuilder.create().texOffs(114, 0).addBox(20.0F, -6.0F, -1.0F, 3.0F, 6.0F, 3.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-16.0F, -38.0F, 8.0F, 0.0F, 0.0873F, 0.0F));
		PartDefinition cube_r10 = bb_main.addOrReplaceChild("cube_r10", CubeListBuilder.create().texOffs(112, 86).addBox(20.0F, -6.0F, -1.0F, 3.0F, 6.0F, 3.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-28.0F, -38.0F, 6.0F, 0.0F, 0.2967F, 0.0F));
		PartDefinition cube_r11 = bb_main.addOrReplaceChild("cube_r11", CubeListBuilder.create().texOffs(70, 107).addBox(17.0F, -6.0F, -1.0F, 6.0F, 6.0F, 3.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-23.0F, -38.0F, 9.0F, 0.0F, 0.1222F, 0.0F));
		PartDefinition cube_r12 = bb_main.addOrReplaceChild("cube_r12", CubeListBuilder.create().texOffs(112, 77).addBox(20.0F, -6.0F, -1.0F, 3.0F, 6.0F, 3.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-24.0F, -38.0F, -2.0F, 0.0F, 0.1222F, 0.0F));
		PartDefinition cube_r13 = bb_main.addOrReplaceChild("cube_r13", CubeListBuilder.create().texOffs(20, 109).addBox(20.0F, -6.0F, -1.0F, 3.0F, 6.0F, 3.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-16.0F, -38.0F, -3.0F, 0.0F, -0.0873F, 0.0F));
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