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
public class ModelSkibiratossauros_evolved_v2 extends EntityModel<LivingEntityRenderState> {
	// This layer location should be baked with EntityRendererProvider.Context in
	// the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath("seu_lobatos", "model_skibiratossauros_evolved_v_2"), "main");
	public final ModelPart bb_main;

	public ModelSkibiratossauros_evolved_v2(ModelPart root) {
		super(root);
		this.bb_main = root.getChild("bb_main");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();
		PartDefinition bb_main = partdefinition.addOrReplaceChild("bb_main",
				CubeListBuilder.create().texOffs(92, 24).addBox(-6.0F, -43.0F, 9.0F, 14.0F, 13.0F, 3.0F, new CubeDeformation(0.0F)).texOffs(54, 0).addBox(-4.0F, -28.0F, 12.0F, 9.0F, 10.0F, 14.0F, new CubeDeformation(0.0F)).texOffs(0, 64)
						.addBox(-3.0F, -27.0F, 26.0F, 7.0F, 8.0F, 14.0F, new CubeDeformation(0.0F)).texOffs(78, 62).addBox(-2.0F, -26.0F, 40.0F, 5.0F, 6.0F, 14.0F, new CubeDeformation(0.0F)).texOffs(72, 82)
						.addBox(-1.0F, -25.0F, 54.0F, 3.0F, 4.0F, 14.0F, new CubeDeformation(0.0F)).texOffs(0, 0).addBox(-6.0F, -30.0F, -14.0F, 14.0F, 13.0F, 26.0F, new CubeDeformation(0.0F)).texOffs(92, 40)
						.addBox(-9.0F, -1.0F, 0.0F, 6.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)).texOffs(16, 16).addBox(-9.0F, -1.0F, -2.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(16, 13)
						.addBox(-6.0F, -1.0F, -2.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(0, 16).addBox(-4.0F, -1.0F, -2.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(86, 0)
						.addBox(5.0F, -1.0F, 0.0F, 6.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)).texOffs(0, 13).addBox(5.0F, -1.0F, -2.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(0, 3)
						.addBox(10.0F, -1.0F, -2.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(0, 0).addBox(7.0F, -1.0F, -2.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(0, 86)
						.addBox(-6.0F, -29.0F, -20.0F, 14.0F, 11.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(0, 39).addBox(-6.0F, -34.0F, -35.0F, 14.0F, 13.0F, 12.0F, new CubeDeformation(0.0F)).texOffs(52, 39)
						.addBox(-6.0F, -34.0F, -47.0F, 14.0F, 8.0F, 12.0F, new CubeDeformation(0.0F)).texOffs(40, 59).addBox(-6.0F, -26.0F, -47.0F, 14.0F, 5.0F, 12.0F, new CubeDeformation(0.0F)).texOffs(19, 3)
						.addBox(-7.0F, -11.0F, -15.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(17, 3).addBox(-9.0F, -11.0F, -15.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(21, 15)
						.addBox(11.0F, -11.0F, -15.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(21, 12).addBox(9.0F, -11.0F, -15.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(0, 39)
						.addBox(-1.0F, -37.0F, -28.0F, 2.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(16, 0).addBox(-1.0F, -39.0F, -26.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(16, 0)
						.addBox(-1.0F, -33.0F, 16.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(0, 39).addBox(-1.0F, -31.0F, 14.0F, 2.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(16, 0)
						.addBox(-1.0F, -31.0F, 28.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(0, 39).addBox(-1.0F, -29.0F, 26.0F, 2.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(16, 0)
						.addBox(-1.0F, -31.0F, 39.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(0, 39).addBox(-1.0F, -29.0F, 37.0F, 2.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(16, 0)
						.addBox(-1.0F, -29.0F, 52.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(0, 39).addBox(-1.0F, -27.0F, 50.0F, 2.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(16, 0)
						.addBox(0.0F, -29.0F, 64.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(0, 39).addBox(0.0F, -27.0F, 62.0F, 1.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(21, 15)
						.addBox(-7.0F, -11.0F, -15.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(21, 12).addBox(-9.0F, -11.0F, -15.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, 24.0F, 0.0F));
		PartDefinition cube_r1 = bb_main.addOrReplaceChild("cube_r1",
				CubeListBuilder.create().texOffs(0, 39).addBox(-1.0F, -3.0F, -1.0F, 1.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(0, 39).addBox(-19.0F, -3.0F, -1.0F, 1.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(11.0F, -15.0F, -11.0F, -1.9635F, 0.0F, 0.0F));
		PartDefinition cube_r2 = bb_main.addOrReplaceChild("cube_r2",
				CubeListBuilder.create().texOffs(16, 0).addBox(-1.0F, -2.0F, 1.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(16, 0).addBox(-19.0F, -2.0F, 1.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(11.0F, -16.0F, -8.0F, -1.9199F, 0.0F, 0.0F));
		PartDefinition cube_r3 = bb_main.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(16, 0).addBox(-1.0F, -2.0F, 1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, -32.0F, -19.0F, -0.3491F, 0.0F, 0.0F));
		PartDefinition cube_r4 = bb_main.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(0, 39).addBox(-1.0F, -3.0F, -1.0F, 2.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, -29.0F, -20.0F, -0.3491F, 0.0F, 0.0F));
		PartDefinition cube_r5 = bb_main.addOrReplaceChild("cube_r5",
				CubeListBuilder.create().texOffs(54, 0).addBox(-1.0F, -2.0F, -1.0F, 3.0F, 6.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(0, 64).addBox(-19.0F, -2.0F, -1.0F, 3.0F, 6.0F, 4.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(10.0F, -14.0F, -13.0F, -0.3054F, 0.0F, 0.0F));
		PartDefinition cube_r6 = bb_main.addOrReplaceChild("cube_r6",
				CubeListBuilder.create().texOffs(100, 9).addBox(-3.0F, -2.0F, -1.0F, 4.0F, 6.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(75, 100).addBox(-21.0F, -2.0F, -1.0F, 4.0F, 6.0F, 4.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(11.0F, -18.0F, -13.0F, 0.2618F, 0.0F, 0.0F));
		PartDefinition cube_r7 = bb_main.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(42, 76).addBox(-6.0F, -12.0F, 4.0F, 14.0F, 11.0F, 8.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, -21.0F, -32.0F, -0.3054F, 0.0F, 0.0F));
		PartDefinition cube_r8 = bb_main.addOrReplaceChild("cube_r8",
				CubeListBuilder.create().texOffs(40, 39).addBox(-3.0F, -7.0F, -3.0F, 4.0F, 7.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(59, 96).addBox(-17.0F, -7.0F, -3.0F, 4.0F, 7.0F, 4.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(9.0F, 0.0F, 7.0F, -0.3491F, 0.0F, 0.0F));
		PartDefinition cube_r9 = bb_main.addOrReplaceChild("cube_r9",
				CubeListBuilder.create().texOffs(0, 0).addBox(-4.0F, -7.0F, -3.0F, 5.0F, 7.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(0, 13).addBox(-18.0F, -7.0F, -3.0F, 5.0F, 7.0F, 6.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(9.0F, -6.0F, 9.0F, 0.48F, 0.0F, 0.0F));
		PartDefinition cube_r10 = bb_main.addOrReplaceChild("cube_r10",
				CubeListBuilder.create().texOffs(31, 95).addBox(-1.0F, -11.0F, -4.0F, 5.0F, 11.0F, 9.0F, new CubeDeformation(0.0F)).texOffs(97, 91).addBox(-15.0F, -11.0F, -4.0F, 5.0F, 11.0F, 9.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(6.0F, -12.0F, 5.0F, -0.3491F, 0.0F, 0.0F));
		return LayerDefinition.create(meshdefinition, 128, 128);
	}

	public void setupAnim(LivingEntityRenderState state) {
		float limbSwing = state.walkAnimationPos;
		float limbSwingAmount = state.walkAnimationSpeed;
		float ageInTicks = state.ageInTicks;
		float netHeadYaw = state.yRot;
		float headPitch = state.xRot;

	}

}