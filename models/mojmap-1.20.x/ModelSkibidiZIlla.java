// Made with Blockbench 4.9.4
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports

public class ModelSkibidiZIlla<T extends Entity> extends EntityModel<T> {
	// This layer location should be baked with EntityRendererProvider.Context in
	// the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(
			new ResourceLocation("modid", "skibidizilla"), "main");
	private final ModelPart head;
	private final ModelPart lower_beak;
	private final ModelPart nose;
	private final ModelPart nose2;
	private final ModelPart left_ear;
	private final ModelPart right_ear;
	private final ModelPart body;
	private final ModelPart front_left_leg;
	private final ModelPart front_right_leg;
	private final ModelPart middle_left_leg;
	private final ModelPart middle_right_leg;
	private final ModelPart back_left_leg;
	private final ModelPart back_right_leg;

	public ModelSkibidiZIlla(ModelPart root) {
		this.head = root.getChild("head");
		this.lower_beak = root.getChild("lower_beak");
		this.nose = root.getChild("nose");
		this.nose2 = root.getChild("nose2");
		this.left_ear = root.getChild("left_ear");
		this.right_ear = root.getChild("right_ear");
		this.body = root.getChild("body");
		this.front_left_leg = root.getChild("front_left_leg");
		this.front_right_leg = root.getChild("front_right_leg");
		this.middle_left_leg = root.getChild("middle_left_leg");
		this.middle_right_leg = root.getChild("middle_right_leg");
		this.back_left_leg = root.getChild("back_left_leg");
		this.back_right_leg = root.getChild("back_right_leg");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition head = partdefinition.addOrReplaceChild("head", CubeListBuilder.create(),
				PartPose.offset(0.0F, 11.5F, -19.5F));

		PartDefinition lower_beak = partdefinition.addOrReplaceChild("lower_beak", CubeListBuilder.create()
				.texOffs(1, 48).addBox(-6.5F, -69.0F, 22.0F, 13.0F, 16.0F, 18.0F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, 14.0F, -32.0F));

		PartDefinition nose = partdefinition.addOrReplaceChild("nose", CubeListBuilder.create(),
				PartPose.offset(0.0F, 7.0F, -31.0F));

		PartDefinition nose_r1 = nose.addOrReplaceChild("nose_r1",
				CubeListBuilder.create().texOffs(87, 170)
						.addBox(67.5F, 4.0F, 36.0F, 13.0F, 2.0F, 9.0F, new CubeDeformation(0.0F)).texOffs(87, 170)
						.addBox(51.5F, 4.0F, 36.0F, 13.0F, 2.0F, 9.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 17.0F, 16.0F, 0.0F, 0.0F, -1.6144F));

		PartDefinition nose2 = partdefinition.addOrReplaceChild("nose2", CubeListBuilder.create(),
				PartPose.offset(0.0F, 7.0F, -20.0F));

		PartDefinition nose_r2 = nose2.addOrReplaceChild("nose_r2",
				CubeListBuilder.create().texOffs(131, 155)
						.addBox(-53.5F, 4.0F, 42.0F, 8.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(131, 155)
						.addBox(-32.5F, 4.0F, 42.0F, 8.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(131, 155)
						.addBox(-43.5F, 4.0F, 42.0F, 8.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(131, 155)
						.addBox(-10.5F, 4.0F, 79.0F, 8.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 17.0F, 16.0F, 0.0F, 1.5708F, -1.6144F));

		PartDefinition nose_r3 = nose2.addOrReplaceChild("nose_r3",
				CubeListBuilder.create().texOffs(131, 155).addBox(65.5F, 4.0F, 12.0F, 8.0F, 2.0F, 4.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 17.0F, 16.0F, 0.0F, 0.0F, -1.6144F));

		PartDefinition left_ear = partdefinition.addOrReplaceChild("left_ear", CubeListBuilder.create(),
				PartPose.offset(6.51F, 4.0F, -24.0F));

		PartDefinition right_ear = partdefinition.addOrReplaceChild("right_ear", CubeListBuilder.create(),
				PartPose.offset(-6.51F, 4.0F, -24.0F));

		PartDefinition body = partdefinition.addOrReplaceChild("body", CubeListBuilder.create(),
				PartPose.offset(0.0F, 5.0F, 0.0F));

		PartDefinition body_r1 = body.addOrReplaceChild("body_r1",
				CubeListBuilder.create().texOffs(69, 75)
						.addBox(-12.5F, -37.0F, -93.0F, 25.0F, 3.0F, 33.0F, new CubeDeformation(0.0F)).texOffs(69, 75)
						.addBox(-12.5F, -35.0F, -63.0F, 25.0F, 29.0F, 33.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 19.0F, -15.0F, -1.5708F, 0.0F, 0.0F));

		PartDefinition front_left_leg = partdefinition.addOrReplaceChild("front_left_leg", CubeListBuilder.create(),
				PartPose.offset(7.5F, 15.0F, -15.0F));

		PartDefinition front_left_leg_r1 = front_left_leg.addOrReplaceChild("front_left_leg_r1",
				CubeListBuilder.create().texOffs(0, 87)
						.addBox(5.0F, -6.0F, -59.0F, 7.0F, 10.0F, 8.0F, new CubeDeformation(0.0F)).texOffs(0, 87)
						.addBox(-12.0F, -6.0F, -60.0F, 7.0F, 10.0F, 8.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-7.5F, 9.0F, 0.0F, -1.5708F, 0.0F, 0.0F));

		PartDefinition front_right_leg = partdefinition.addOrReplaceChild("front_right_leg", CubeListBuilder.create(),
				PartPose.offset(-7.5F, 15.0F, -15.0F));

		PartDefinition middle_left_leg = partdefinition.addOrReplaceChild("middle_left_leg", CubeListBuilder.create(),
				PartPose.offset(7.5F, 15.0F, 0.0F));

		PartDefinition middle_right_leg = partdefinition.addOrReplaceChild("middle_right_leg", CubeListBuilder.create(),
				PartPose.offset(-7.5F, 15.0F, 0.0F));

		PartDefinition back_left_leg = partdefinition.addOrReplaceChild("back_left_leg", CubeListBuilder.create()
				.texOffs(0, 123).addBox(-3.5F, -23.0F, -19.0F, 7.0F, 32.0F, 8.0F, new CubeDeformation(0.0F)),
				PartPose.offset(7.5F, 15.0F, 15.0F));

		PartDefinition back_right_leg = partdefinition.addOrReplaceChild("back_right_leg", CubeListBuilder.create()
				.texOffs(32, 123).addBox(-3.5F, -22.0F, -19.0F, 7.0F, 31.0F, 8.0F, new CubeDeformation(0.0F)),
				PartPose.offset(-7.5F, 15.0F, 15.0F));

		PartDefinition back_right_leg_r1 = back_right_leg.addOrReplaceChild("back_right_leg_r1",
				CubeListBuilder.create().texOffs(160, 148).addBox(-1.0F, 35.0F, 34.0F, 7.0F, 31.0F, 8.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(7.5F, 9.0F, -30.0F, 1.5708F, 0.0F, 0.0F));

		return LayerDefinition.create(meshdefinition, 192, 192);
	}

	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw,
			float headPitch) {

	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay,
			float red, float green, float blue, float alpha) {
		head.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		lower_beak.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		nose.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		nose2.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		left_ear.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		right_ear.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		body.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		front_left_leg.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		front_right_leg.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		middle_left_leg.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		middle_right_leg.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		back_left_leg.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		back_right_leg.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}