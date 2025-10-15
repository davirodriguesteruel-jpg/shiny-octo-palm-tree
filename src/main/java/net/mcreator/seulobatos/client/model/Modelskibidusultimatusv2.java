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
public class Modelskibidusultimatusv2 extends EntityModel<LivingEntityRenderState> {
	// This layer location should be baked with EntityRendererProvider.Context in
	// the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath("seu_lobatos", "modelskibidusultimatusv_2"), "main");
	public final ModelPart neck;
	public final ModelPart toilet;
	public final ModelPart head;

	public Modelskibidusultimatusv2(ModelPart root) {
		super(root);
		this.neck = root.getChild("neck");
		this.toilet = root.getChild("toilet");
		this.head = root.getChild("head");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();
		PartDefinition neck = partdefinition.addOrReplaceChild("neck", CubeListBuilder.create().texOffs(128, 142).addBox(-2.0F, -5.0F, 1.0F, 4.0F, 10.0F, 4.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 9.0F, 3.0F, 0.0F, 3.1416F, 0.0F));
		PartDefinition toilet = partdefinition.addOrReplaceChild("toilet",
				CubeListBuilder.create().texOffs(0, 23).addBox(-5.0F, 5.0F, -4.3571F, 10.0F, 7.0F, 11.0F, new CubeDeformation(0.0F)).texOffs(83, 42).addBox(-7.0F, -4.0F, -6.3571F, 14.0F, 9.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(0, 9)
						.addBox(-7.0F, -4.0F, 6.6429F, 14.0F, 9.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(58, 6).addBox(5.0F, -4.0F, -4.3571F, 2.0F, 9.0F, 11.0F, new CubeDeformation(0.0F)).texOffs(51, 18)
						.addBox(-7.0F, -4.0F, -4.3571F, 2.0F, 9.0F, 11.0F, new CubeDeformation(0.0F)).texOffs(6, 31).addBox(-8.0F, -18.0F, -8.3571F, 16.0F, 19.0F, 3.0F, new CubeDeformation(0.0F)).texOffs(51, 54)
						.addBox(-5.0F, -3.0F, -4.3571F, 10.0F, 2.0F, 11.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 12.0F, 1.3571F, 0.0F, 3.1416F, 0.0F));
		PartDefinition head = partdefinition.addOrReplaceChild("head", CubeListBuilder.create().texOffs(155, 112).addBox(-4.0F, -4.0F, -1.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 3.0F, 0.0F, 3.1416F, 0.0F));
		return LayerDefinition.create(meshdefinition, 188, 188);
	}

	public void setupAnim(LivingEntityRenderState state) {
		float limbSwing = state.walkAnimationPos;
		float limbSwingAmount = state.walkAnimationSpeed;
		float ageInTicks = state.ageInTicks;
		float netHeadYaw = state.yRot;
		float headPitch = state.xRot;

	}
}