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
public class Modelnigersaurus extends EntityModel<LivingEntityRenderState> {
	// This layer location should be baked with EntityRendererProvider.Context in
	// the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath("seu_lobatos", "modelnigersaurus"), "main");
	public final ModelPart bb_main;

	public Modelnigersaurus(ModelPart root) {
		super(root);
		this.bb_main = root.getChild("bb_main");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();
		PartDefinition bb_main = partdefinition.addOrReplaceChild("bb_main",
				CubeListBuilder.create().texOffs(0, 0).addBox(-12.0F, -31.0F, -14.0F, 22.0F, 17.0F, 28.0F, new CubeDeformation(0.0F)).texOffs(100, 0).addBox(-12.0F, -14.0F, 7.0F, 7.0F, 14.0F, 7.0F, new CubeDeformation(0.0F)).texOffs(100, 21)
						.addBox(-12.0F, -14.0F, -14.0F, 7.0F, 14.0F, 7.0F, new CubeDeformation(0.0F)).texOffs(92, 115).addBox(3.0F, -14.0F, -14.0F, 7.0F, 14.0F, 7.0F, new CubeDeformation(0.0F)).texOffs(42, 117)
						.addBox(3.0F, -14.0F, 7.0F, 7.0F, 14.0F, 7.0F, new CubeDeformation(0.0F)).texOffs(0, 45).addBox(-6.5F, -55.0F, -54.0F, 11.0F, 12.0F, 15.0F, new CubeDeformation(0.0F)).texOffs(98, 65)
						.addBox(-6.5F, -51.0F, -63.0F, 11.0F, 8.0F, 9.0F, new CubeDeformation(0.0F)).texOffs(0, 72).addBox(-4.0F, -10.5F, 52.5F, 6.0F, 7.0F, 17.0F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, 24.0F, 0.0F));
		PartDefinition cube_r1 = bb_main.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(46, 93).addBox(2.0F, -17.5F, -2.5F, 6.0F, 7.0F, 17.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-6.0F, 6.0F, 38.0F, -0.0873F, 0.0F, 0.0F));
		PartDefinition cube_r2 = bb_main.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(52, 69).addBox(2.0F, -17.5F, -2.5F, 6.0F, 7.0F, 17.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-6.0F, -4.0F, 19.0F, -0.6109F, 0.0F, 0.0F));
		PartDefinition cube_r3 = bb_main.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(52, 45).addBox(2.0F, -17.5F, -2.0F, 6.0F, 7.0F, 17.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-6.0F, -14.0F, 5.0F, -0.6109F, 0.0F, 0.0F));
		PartDefinition cube_r4 = bb_main.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(98, 45).addBox(2.0F, -17.0F, 2.0F, 6.0F, 7.0F, 13.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-6.0F, -41.0F, -55.0F, -0.7854F, 0.0F, 0.0F));
		PartDefinition cube_r5 = bb_main.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(0, 96).addBox(2.0F, -17.5F, 0.0F, 6.0F, 7.0F, 15.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-6.0F, -29.0F, -44.0F, -0.6109F, 0.0F, 0.0F));
		PartDefinition cube_r6 = bb_main.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(92, 93).addBox(2.0F, -17.0F, 0.0F, 6.0F, 7.0F, 15.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-6.0F, -20.0F, -29.0F, -0.3491F, 0.0F, 0.0F));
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