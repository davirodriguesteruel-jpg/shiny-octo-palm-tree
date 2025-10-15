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
public class ModelGargantuarBaby extends EntityModel<LivingEntityRenderState> {
	// This layer location should be baked with EntityRendererProvider.Context in
	// the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath("seu_lobatos", "model_gargantuar_baby"), "main");
	public final ModelPart Model;

	public ModelGargantuarBaby(ModelPart root) {
		super(root);
		this.Model = root.getChild("Model");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();
		PartDefinition Model = partdefinition.addOrReplaceChild("Model",
				CubeListBuilder.create().texOffs(98, 104).addBox(-80.0F, -6.0F, 12.0F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(0, 0).addBox(-62.0F, -10.0F, 7.0F, 93.0F, 10.0F, 7.0F, new CubeDeformation(0.0F)).texOffs(92, 32)
						.addBox(-80.0F, -10.0F, 7.0F, 18.0F, 4.0F, 7.0F, new CubeDeformation(0.0F)).texOffs(132, 146).addBox(-80.0F, -3.0F, 7.0F, 18.0F, 3.0F, 7.0F, new CubeDeformation(0.0F)).texOffs(66, 79)
						.addBox(-65.0F, -6.0F, 7.0F, 2.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)).texOffs(70, 79).addBox(-68.0F, -6.0F, 7.0F, 2.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)).texOffs(74, 79)
						.addBox(-71.0F, -6.0F, 7.0F, 2.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)).texOffs(66, 104).addBox(-74.0F, -6.0F, 7.0F, 2.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)).texOffs(70, 104)
						.addBox(-77.0F, -6.0F, 7.0F, 2.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)).texOffs(74, 104).addBox(-80.0F, -6.0F, 7.0F, 2.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)).texOffs(66, 81)
						.addBox(-80.0F, -4.0F, 7.0F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)).texOffs(78, 104).addBox(-68.0F, -6.0F, 14.0F, 2.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)).texOffs(82, 104)
						.addBox(-71.0F, -6.0F, 14.0F, 2.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)).texOffs(86, 104).addBox(-74.0F, -6.0F, 14.0F, 2.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)).texOffs(90, 104)
						.addBox(-77.0F, -6.0F, 14.0F, 2.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)).texOffs(68, 81).addBox(-80.0F, -4.0F, 14.0F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)).texOffs(94, 104)
						.addBox(-80.0F, -6.0F, 14.0F, 2.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)).texOffs(100, 104).addBox(-80.0F, -6.0F, 8.0F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(102, 104)
						.addBox(-80.0F, -6.0F, 10.0F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(0, 17).addBox(30.0F, -9.0F, 7.0F, 54.0F, 8.0F, 7.0F, new CubeDeformation(0.0F)).texOffs(0, 32)
						.addBox(84.0F, -8.0F, 8.0F, 41.0F, 6.0F, 5.0F, new CubeDeformation(0.0F)).texOffs(78, 104).addBox(-65.0F, -6.0F, 14.0F, 2.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)).texOffs(119, 223)
						.addBox(-79.0F, -10.5F, 8.0F, 15.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)).texOffs(200, 203).addBox(-75.0F, -13.0F, 13.0F, 5.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)).texOffs(200, 203)
						.addBox(-75.0F, -13.0F, 8.0F, 5.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(10.0F, 24.0F, 61.0F, 0.0F, -1.5708F, 0.0F));
		PartDefinition cube_r1 = Model.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(69, 85).addBox(5.0F, -8.0F, 0.0F, 26.0F, 5.0F, 4.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 3.1416F, 0.0F, -3.098F));
		PartDefinition cube_r2 = Model.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(3, 70).addBox(-24.0F, -10.0F, 0.0F, 32.0F, 5.0F, 4.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-52.0F, 2.0F, 7.0F, -3.0395F, -0.3414F, 3.091F));
		PartDefinition cube_r3 = Model.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(3, 70).addBox(-24.0F, -10.0F, 0.0F, 32.0F, 5.0F, 4.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-51.0F, -13.0F, 14.0F, 0.0708F, 0.3489F, 3.0998F));
		PartDefinition cube_r4 = Model.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(69, 85).addBox(5.0F, -8.0F, 0.0F, 26.0F, 5.0F, 4.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(1.0F, -13.0F, 21.0F, 0.0F, 0.0F, 3.098F));
		PartDefinition cube_r5 = Model.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(69, 85).addBox(5.0F, -8.0F, 0.0F, 26.0F, 5.0F, 4.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-2.0F, 8.0F, 12.0F, 1.5708F, 0.0436F, 3.1416F));
		PartDefinition cube_r6 = Model.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(3, 70).addBox(-24.0F, -10.0F, 0.0F, 32.0F, 5.0F, 4.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-53.0F, 1.0F, 16.0F, 1.6159F, -0.1386F, -2.8015F));
		PartDefinition cube_r7 = Model.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(69, 85).addBox(5.0F, -8.0F, 0.0F, 26.0F, 5.0F, 4.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-4.0F, 8.0F, 23.0F, 1.5708F, 0.0436F, 3.1416F));
		PartDefinition cube_r8 = Model.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(3, 70).addBox(-24.0F, -10.0F, 0.0F, 32.0F, 5.0F, 4.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-56.0F, 0.0F, 19.0F, 1.6578F, 0.2132F, -2.7773F));
		PartDefinition cube_r9 = Model.addOrReplaceChild("cube_r9", CubeListBuilder.create().texOffs(3, 70).addBox(-24.0F, -10.0F, 0.0F, 32.0F, 5.0F, 4.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-38.0F, -15.0F, 14.0F, 1.5258F, 0.123F, -0.3518F));
		PartDefinition cube_r10 = Model.addOrReplaceChild("cube_r10", CubeListBuilder.create().texOffs(69, 85).addBox(5.0F, -8.0F, 0.0F, 26.0F, 5.0F, 4.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-38.0F, -17.0F, 12.0F, 1.5708F, 0.1309F, 0.0F));
		PartDefinition cube_r11 = Model.addOrReplaceChild("cube_r11",
				CubeListBuilder.create().texOffs(185, 174).addBox(25.0F, -9.0F, 4.0F, 2.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)).texOffs(185, 174).addBox(25.0F, -9.0F, 0.0F, 2.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-89.5F, -20.0F, 9.0F, 0.0F, 0.0F, 1.4835F));
		PartDefinition cube_r12 = Model.addOrReplaceChild("cube_r12",
				CubeListBuilder.create().texOffs(177, 184).addBox(25.0F, -9.0F, 4.0F, 5.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)).texOffs(177, 184).addBox(25.0F, -9.0F, 0.0F, 5.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-90.0F, -25.0F, 9.0F, 0.0F, 0.0F, 1.4835F));
		PartDefinition cube_r13 = Model.addOrReplaceChild("cube_r13",
				CubeListBuilder.create().texOffs(177, 184).addBox(25.0F, -9.0F, 4.0F, 5.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)).texOffs(177, 184).addBox(25.0F, -9.0F, 9.0F, 5.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-91.0F, 14.0F, 4.0F, 0.0F, 0.0F, -0.7418F));
		PartDefinition cube_r14 = Model.addOrReplaceChild("cube_r14", CubeListBuilder.create().texOffs(78, 62).addBox(-50.0F, -17.0F, 4.0F, 41.0F, 7.0F, 0.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(134.0F, -2.0F, 30.0F, 1.5708F, 0.0F, 0.0F));
		PartDefinition cube_r15 = Model.addOrReplaceChild("cube_r15", CubeListBuilder.create().texOffs(78, 55).addBox(-50.0F, -9.0F, 4.0F, 41.0F, 7.0F, 0.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(134.0F, -2.0F, 10.0F, 1.5708F, 0.0F, 0.0F));
		PartDefinition cube_r16 = Model.addOrReplaceChild("cube_r16", CubeListBuilder.create().texOffs(3, 70).addBox(-24.0F, -10.0F, 0.0F, 32.0F, 5.0F, 4.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-38.0F, -15.0F, 22.0F, 1.6158F, -0.123F, -0.3518F));
		PartDefinition cube_r17 = Model.addOrReplaceChild("cube_r17", CubeListBuilder.create().texOffs(69, 85).addBox(5.0F, -8.0F, 0.0F, 26.0F, 5.0F, 4.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-38.0F, -17.0F, 20.0F, 1.5708F, -0.1309F, 0.0F));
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