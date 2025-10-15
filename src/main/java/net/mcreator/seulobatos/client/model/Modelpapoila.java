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
public class Modelpapoila extends EntityModel<LivingEntityRenderState> {
	// This layer location should be baked with EntityRendererProvider.Context in
	// the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath("seu_lobatos", "modelpapoila"), "main");
	public final ModelPart bb_main;

	public Modelpapoila(ModelPart root) {
		super(root);
		this.bb_main = root.getChild("bb_main");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();
		PartDefinition bb_main = partdefinition.addOrReplaceChild("bb_main", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));
		PartDefinition cube_r1 = bb_main.addOrReplaceChild("cube_r1",
				CubeListBuilder.create().texOffs(0, 106).addBox(-6.0F, -20.0F, 47.0F, 13.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)).texOffs(139, 234).addBox(-6.0F, -14.0F, 47.0F, 13.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)).texOffs(126, 147)
						.addBox(7.0F, -14.0F, 24.0F, 0.0F, 4.0F, 23.0F, new CubeDeformation(0.0F)).texOffs(0, 141).addBox(-6.0F, -14.0F, 24.0F, 0.0F, 4.0F, 23.0F, new CubeDeformation(0.0F)).texOffs(0, 114)
						.addBox(-6.0F, -10.0F, 24.0F, 13.0F, 4.0F, 23.0F, new CubeDeformation(0.0F)).texOffs(126, 120).addBox(7.0F, -20.0F, 24.0F, 0.0F, 4.0F, 23.0F, new CubeDeformation(0.0F)).texOffs(126, 93)
						.addBox(-6.0F, -20.0F, 24.0F, 0.0F, 4.0F, 23.0F, new CubeDeformation(0.0F)).texOffs(108, 39).addBox(-6.0F, -24.0F, 24.0F, 13.0F, 4.0F, 23.0F, new CubeDeformation(0.0F)).texOffs(120, 66)
						.addBox(-6.0F, -24.0F, 10.0F, 13.0F, 13.0F, 14.0F, new CubeDeformation(0.0F)).texOffs(0, 67).addBox(-8.0F, 11.0F, -14.0F, 17.0F, 23.0F, 16.0F, new CubeDeformation(0.0F)).texOffs(0, 39)
						.addBox(-12.0F, 34.0F, -19.0F, 28.0F, 2.0F, 26.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(4.0F, -36.0F, -6.0F, -3.1416F, 0.0F, 3.1416F));
		PartDefinition cube_r2 = bb_main.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(0, 0).addBox(-19.0F, -24.0F, -35.0F, 40.0F, 0.0F, 39.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(4.0F, -36.0F, -6.0F, 1.5708F, 0.0F, 3.1416F));
		PartDefinition cube_r3 = bb_main.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(72, 114).addBox(-6.0F, -27.0904F, -10.4584F, 13.0F, 23.0F, 14.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(4.0F, -36.0F, -6.0F, 2.1817F, 0.0F, 3.1416F));
		PartDefinition cube_r4 = bb_main.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(66, 67).addBox(-6.0F, -12.4077F, -7.0164F, 13.0F, 33.0F, 14.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(4.0F, -36.0F, -6.0F, 2.7925F, 0.0F, -3.1416F));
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