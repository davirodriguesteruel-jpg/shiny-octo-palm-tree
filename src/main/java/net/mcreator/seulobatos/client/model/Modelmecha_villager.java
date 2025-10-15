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
public class Modelmecha_villager extends EntityModel<LivingEntityRenderState> {
	// This layer location should be baked with EntityRendererProvider.Context in
	// the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath("seu_lobatos", "modelmecha_villager"), "main");
	public final ModelPart head;
	public final ModelPart nose;
	public final ModelPart bb_main;

	public Modelmecha_villager(ModelPart root) {
		super(root);
		this.head = root.getChild("head");
		this.nose = root.getChild("nose");
		this.bb_main = root.getChild("bb_main");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();
		PartDefinition head = partdefinition.addOrReplaceChild("head", CubeListBuilder.create().texOffs(137, 53).addBox(-4.0F, -30.0F, -4.0F, 8.0F, 10.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));
		PartDefinition nose = partdefinition.addOrReplaceChild("nose", CubeListBuilder.create().texOffs(58, 45).addBox(-1.0F, -21.0F, -6.0F, 2.0F, 4.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -2.0F, 0.0F));
		PartDefinition bb_main = partdefinition.addOrReplaceChild("bb_main",
				CubeListBuilder.create().texOffs(0, 129).addBox(-5.0F, -44.0F, -6.0F, 10.0F, 9.0F, 13.0F, new CubeDeformation(0.0F)).texOffs(0, 0).addBox(-13.0F, -35.0F, -18.0F, 27.0F, 2.0F, 37.0F, new CubeDeformation(0.0F)).texOffs(108, 108)
						.addBox(-13.0F, -61.0F, -18.0F, 27.0F, 26.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(0, 39).addBox(-13.0F, -73.0F, 17.0F, 27.0F, 38.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(32, 158)
						.addBox(-13.0F, -63.0F, -16.0F, 2.0F, 2.0F, 9.0F, new CubeDeformation(0.0F)).texOffs(91, 28).addBox(-13.0F, -65.0F, -14.0F, 2.0F, 2.0F, 7.0F, new CubeDeformation(0.0F)).texOffs(22, 7)
						.addBox(-13.0F, -67.0F, -12.0F, 2.0F, 2.0F, 5.0F, new CubeDeformation(0.0F)).texOffs(58, 39).addBox(-13.0F, -69.0F, -11.0F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(26, 19)
						.addBox(-13.0F, -71.0F, -10.0F, 2.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)).texOffs(22, 14).addBox(12.0F, -71.0F, -10.0F, 2.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)).texOffs(22, 0)
						.addBox(12.0F, -67.0F, -12.0F, 2.0F, 2.0F, 5.0F, new CubeDeformation(0.0F)).texOffs(18, 30).addBox(12.0F, -69.0F, -11.0F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(0, 28)
						.addBox(12.0F, -65.0F, -14.0F, 2.0F, 2.0F, 7.0F, new CubeDeformation(0.0F)).texOffs(13, 19).addBox(12.0F, -63.0F, -16.0F, 2.0F, 2.0F, 9.0F, new CubeDeformation(0.0F)).texOffs(110, 54)
						.addBox(14.0F, -58.0F, -3.0F, 5.0F, 15.0F, 17.0F, new CubeDeformation(0.0F)).texOffs(129, 139).addBox(14.0F, -58.0F, -20.0F, 4.0F, 3.0F, 17.0F, new CubeDeformation(0.0F)).texOffs(62, 139)
						.addBox(14.0F, -46.0F, -20.0F, 4.0F, 3.0F, 17.0F, new CubeDeformation(0.0F)).texOffs(104, 136).addBox(-18.0F, -58.0F, -20.0F, 4.0F, 3.0F, 17.0F, new CubeDeformation(0.0F)).texOffs(35, 110)
						.addBox(-18.0F, -58.0F, -3.0F, 5.0F, 15.0F, 17.0F, new CubeDeformation(0.0F)).texOffs(79, 119).addBox(-18.0F, -46.0F, -20.0F, 4.0F, 3.0F, 17.0F, new CubeDeformation(0.0F)).texOffs(87, 139)
						.addBox(-11.0F, -2.0F, -5.0F, 4.0F, 2.0F, 9.0F, new CubeDeformation(0.0F)).texOffs(0, 118).addBox(10.0F, -2.0F, -5.0F, 4.0F, 2.0F, 9.0F, new CubeDeformation(0.0F)).texOffs(58, 39)
						.addBox(-7.0F, -65.0F, 19.0F, 16.0F, 16.0F, 16.0F, new CubeDeformation(0.0F)).texOffs(128, 28).addBox(-8.0F, -91.0F, 7.0F, 16.0F, 17.0F, 8.0F, new CubeDeformation(0.0F)).texOffs(98, 156)
						.addBox(3.0F, -90.0F, 1.0F, 5.0F, 5.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(154, 136).addBox(-8.0F, -90.0F, 1.0F, 5.0F, 5.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(154, 71)
						.addBox(3.0F, -81.0F, 1.0F, 5.0F, 5.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(106, 39).addBox(-8.0F, -81.0F, 1.0F, 5.0F, 5.0F, 6.0F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, 24.0F, 0.0F));
		PartDefinition cube_r1 = bb_main.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(79, 110).addBox(-1.0F, -21.0F, -3.0F, 4.0F, 21.0F, 4.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(11.0F, -1.0F, 1.0F, -0.6981F, 0.0F, 0.0F));
		PartDefinition cube_r2 = bb_main.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(46, 142).addBox(-1.0F, -21.0F, -3.0F, 4.0F, 21.0F, 4.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(11.0F, -20.0F, 14.0F, 0.6981F, 0.0F, 0.0F));
		PartDefinition cube_r3 = bb_main.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(0, 151).addBox(-1.0F, -21.0F, -3.0F, 4.0F, 21.0F, 4.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-10.0F, -1.0F, 2.0F, -0.6981F, 0.0F, 0.0F));
		PartDefinition cube_r4 = bb_main.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(16, 151).addBox(-1.0F, -21.0F, -3.0F, 4.0F, 21.0F, 4.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-10.0F, -20.0F, 15.0F, 0.6981F, 0.0F, 0.0F));
		PartDefinition cube_r5 = bb_main.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(58, 71).addBox(-10.0F, -37.0F, -1.0F, 24.0F, 37.0F, 2.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(13.0F, -35.0F, 3.0F, 0.0F, -1.5708F, 0.0F));
		PartDefinition cube_r6 = bb_main.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(0, 0).addBox(-10.0F, -26.0F, -1.0F, 9.0F, 26.0F, 2.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(13.0F, -35.0F, -6.0F, 0.0F, -1.5708F, 0.0F));
		PartDefinition cube_r7 = bb_main.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(149, 0).addBox(-10.0F, -26.0F, -1.0F, 9.0F, 26.0F, 2.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-12.0F, -35.0F, -6.0F, 0.0F, -1.5708F, 0.0F));
		PartDefinition cube_r8 = bb_main.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(0, 79).addBox(-10.0F, -37.0F, -1.0F, 24.0F, 37.0F, 2.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-12.0F, -35.0F, 3.0F, 0.0F, -1.5708F, 0.0F));
		PartDefinition cube_r9 = bb_main.addOrReplaceChild("cube_r9", CubeListBuilder.create().texOffs(91, 0).addBox(-13.0F, -26.0F, -1.0F, 27.0F, 26.0F, 2.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, -73.0F, -7.0F, -1.5708F, 0.0F, 0.0F));
		PartDefinition cube_r10 = bb_main.addOrReplaceChild("cube_r10", CubeListBuilder.create().texOffs(110, 86).addBox(-13.0F, -16.0F, -1.0F, 27.0F, 16.0F, 2.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, -61.0F, -17.0F, -0.6981F, 0.0F, 0.0F));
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