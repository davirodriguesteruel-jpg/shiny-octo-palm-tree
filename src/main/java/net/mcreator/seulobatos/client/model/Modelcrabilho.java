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
public class Modelcrabilho extends EntityModel<LivingEntityRenderState> {
	// This layer location should be baked with EntityRendererProvider.Context in
	// the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath("seu_lobatos", "modelcrabilho"), "main");
	public final ModelPart bb_main;

	public Modelcrabilho(ModelPart root) {
		super(root);
		this.bb_main = root.getChild("bb_main");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();
		PartDefinition bb_main = partdefinition.addOrReplaceChild("bb_main",
				CubeListBuilder.create().texOffs(73, 73).addBox(-12.0F, -15.0F, -2.0F, 3.0F, 15.0F, 3.0F, new CubeDeformation(0.0F)).texOffs(13, 72).addBox(-12.0F, -15.0F, -9.0F, 3.0F, 15.0F, 3.0F, new CubeDeformation(0.0F)).texOffs(64, 58)
						.addBox(-12.0F, -15.0F, 4.0F, 3.0F, 15.0F, 3.0F, new CubeDeformation(0.0F)).texOffs(0, 0).addBox(-7.0F, -32.0F, -11.0F, 21.0F, 11.0F, 21.0F, new CubeDeformation(0.0F)).texOffs(36, 54)
						.addBox(16.0F, -15.0F, -9.0F, 3.0F, 15.0F, 3.0F, new CubeDeformation(0.0F)).texOffs(24, 54).addBox(16.0F, -15.0F, -2.0F, 3.0F, 15.0F, 3.0F, new CubeDeformation(0.0F)).texOffs(0, 0)
						.addBox(16.0F, -15.0F, 4.0F, 3.0F, 15.0F, 3.0F, new CubeDeformation(0.0F)).texOffs(0, 50).addBox(2.0F, -28.0F, -24.0F, 8.0F, 7.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(17, 1)
						.addBox(-1.0F, -37.0F, -11.0F, 1.0F, 7.0F, 0.0F, new CubeDeformation(0.0F)).texOffs(12, 12).addBox(-1.5F, -38.0F, -13.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(12, 8)
						.addBox(7.5F, -38.0F, -13.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(13, 1).addBox(8.0F, -37.0F, -11.0F, 1.0F, 7.0F, 0.0F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, 24.0F, 0.0F));
		PartDefinition cube_r1 = bb_main.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(0, 32).addBox(-3.0F, -2.0F, -13.0F, 5.0F, 4.0F, 14.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(15.0F, -27.0F, -3.0F, 0.0F, -0.7854F, -0.9163F));
		PartDefinition cube_r2 = bb_main.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(48, 32).addBox(1.0F, -7.0F, -5.0F, 7.0F, 7.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(23.0F, -31.0F, -9.0F, 0.0F, 0.9599F, -0.6109F));
		PartDefinition cube_r3 = bb_main.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(24, 36).addBox(-3.0F, -2.0F, -13.0F, 5.0F, 4.0F, 14.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.0F, -21.0F, -11.0F, 0.0F, -0.7854F, -0.3054F));
		PartDefinition cube_r4 = bb_main.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(48, 54).addBox(-3.0F, -10.0F, -2.5F, 4.0F, 10.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(0, 61)
				.addBox(-3.0F, -10.0F, 4.5F, 4.0F, 10.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(62, 44).addBox(-3.0F, -10.0F, 10.5F, 4.0F, 10.0F, 4.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(19.0F, -14.0F, -7.0F, 0.0F, 0.0F, -0.48F));
		PartDefinition cube_r5 = bb_main.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(63, 0).addBox(-3.0F, -10.0F, -2.5F, 4.0F, 10.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(44, 68)
				.addBox(-3.0F, -10.0F, -15.5F, 4.0F, 10.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(25, 72).addBox(-3.0F, -10.0F, -8.5F, 4.0F, 10.0F, 4.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-10.0F, -14.0F, 6.0F, 0.0F, 0.0F, 0.48F));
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