// Made with Blockbench 4.12.6
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports

public class ModelSirenHead<T extends Entity> extends EntityModel<T> {
	// This layer location should be baked with EntityRendererProvider.Context in
	// the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(
			new ResourceLocation("modid", "sirenhead"), "main");
	private final ModelPart RightArm;
	private final ModelPart LeftArm;
	private final ModelPart LeftLeg;
	private final ModelPart RightLeg;
	private final ModelPart Torso;
	private final ModelPart Sirens;

	public ModelSirenHead(ModelPart root) {
		this.RightArm = root.getChild("RightArm");
		this.LeftArm = root.getChild("LeftArm");
		this.LeftLeg = root.getChild("LeftLeg");
		this.RightLeg = root.getChild("RightLeg");
		this.Torso = root.getChild("Torso");
		this.Sirens = root.getChild("Sirens");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition RightArm = partdefinition.addOrReplaceChild("RightArm", CubeListBuilder.create(),
				PartPose.offset(0.0F, 24.0F, 0.0F));

		PartDefinition RightArm1_r1 = RightArm.addOrReplaceChild("RightArm1_r1",
				CubeListBuilder.create().texOffs(48, 37).addBox(-11.0F, -33.0F, -1.0F, 4.0F, 33.0F, 4.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-2.0F, -45.0F, -1.0F, 0.0F, 0.0F, 0.0873F));

		PartDefinition RightArm2_r1 = RightArm.addOrReplaceChild("RightArm2_r1",
				CubeListBuilder.create().texOffs(64, 0).addBox(-11.4F, -33.1F, -1.0F, 4.0F, 33.0F, 4.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-4.5F, -12.0F, -1.0F, 0.0F, 0.0F, 0.0873F));

		PartDefinition LeftArm = partdefinition.addOrReplaceChild("LeftArm", CubeListBuilder.create(),
				PartPose.offset(0.0F, 24.0F, 0.0F));

		PartDefinition LeftArm2_r1 = LeftArm.addOrReplaceChild("LeftArm2_r1",
				CubeListBuilder.create().texOffs(48, 0).addBox(-11.0F, -33.0F, -1.0F, 4.0F, 33.0F, 4.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(18.5F, -13.0F, -1.0F, 0.0F, 0.0F, -0.0436F));

		PartDefinition LeftArm1_r1 = LeftArm.addOrReplaceChild("LeftArm1_r1",
				CubeListBuilder.create().texOffs(32, 31).addBox(-11.0F, -33.0F, -1.0F, 4.0F, 33.0F, 4.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(17.0F, -46.0F, -1.0F, 0.0F, 0.0F, -0.0436F));

		PartDefinition LeftLeg = partdefinition.addOrReplaceChild("LeftLeg",
				CubeListBuilder.create().texOffs(64, 61)
						.addBox(1.0F, -20.0F, -2.0F, 4.0F, 20.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(16, 31)
						.addBox(1.0F, -53.0F, -2.0F, 4.0F, 33.0F, 4.0F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, 24.0F, 0.0F));

		PartDefinition RightLeg = partdefinition.addOrReplaceChild("RightLeg",
				CubeListBuilder.create().texOffs(0, 31)
						.addBox(-8.0F, -53.0F, -2.0F, 4.0F, 33.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(64, 37)
						.addBox(-8.0F, -20.0F, -2.0F, 4.0F, 20.0F, 4.0F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, 24.0F, 0.0F));

		PartDefinition Torso = partdefinition.addOrReplaceChild("Torso",
				CubeListBuilder.create().texOffs(0, 18)
						.addBox(-8.0F, -58.0F, -4.0F, 13.0F, 5.0F, 8.0F, new CubeDeformation(0.0F)).texOffs(0, 68)
						.addBox(-6.0F, -68.0F, -2.0F, 9.0F, 10.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(0, 0)
						.addBox(-8.0F, -78.0F, -4.0F, 13.0F, 10.0F, 8.0F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, 24.0F, 0.0F));

		PartDefinition Sirens = partdefinition.addOrReplaceChild("Sirens",
				CubeListBuilder.create().texOffs(80, 43)
						.addBox(1.0F, -87.0F, -2.0F, 3.0F, 5.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(80, 17)
						.addBox(4.0F, -88.0F, -3.0F, 3.0F, 7.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(26, 68)
						.addBox(7.0F, -89.0F, -4.0F, 3.0F, 9.0F, 8.0F, new CubeDeformation(0.0F)).texOffs(80, 52)
						.addBox(-6.0F, -93.0F, -2.0F, 3.0F, 5.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(80, 30)
						.addBox(-9.0F, -94.0F, -3.0F, 3.0F, 7.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(80, 0)
						.addBox(-12.0F, -95.0F, -4.0F, 3.0F, 9.0F, 8.0F, new CubeDeformation(0.0F)).texOffs(48, 74)
						.addBox(-3.0F, -94.0F, -2.0F, 4.0F, 16.0F, 4.0F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, 24.0F, 0.0F));

		return LayerDefinition.create(meshdefinition, 128, 128);
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay,
			float red, float green, float blue, float alpha) {
		RightArm.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		LeftArm.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		LeftLeg.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		RightLeg.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		Torso.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		Sirens.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}

	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw,
			float headPitch) {
	}
}