// Made with Blockbench 4.10.2
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports

public class ModelSkibiratossaurossupremo<T extends Entity> extends EntityModel<T> {
	// This layer location should be baked with EntityRendererProvider.Context in
	// the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(
			new ResourceLocation("modid", "skibiratossaurossupremo"), "main");
	private final ModelPart head;
	private final ModelPart lower_beak;
	private final ModelPart nose;
	private final ModelPart left_ear;
	private final ModelPart right_ear;
	private final ModelPart body;
	private final ModelPart front_left_leg;
	private final ModelPart front_right_leg;
	private final ModelPart middle_left_leg;
	private final ModelPart middle_right_leg;
	private final ModelPart back_left_leg;
	private final ModelPart back_right_leg;

	public ModelSkibiratossaurossupremo(ModelPart root) {
		this.head = root.getChild("head");
		this.lower_beak = root.getChild("lower_beak");
		this.nose = root.getChild("nose");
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

		PartDefinition head = partdefinition.addOrReplaceChild("head", CubeListBuilder.create().texOffs(8, 15)
				.addBox(-6.5F, -64.5F, 12.5F, 13.0F, 18.0F, 11.0F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, 11.5F, -19.5F));

		PartDefinition lower_beak = partdefinition.addOrReplaceChild("lower_beak",
				CubeListBuilder.create().texOffs(11, 29)
						.addBox(-6.5F, -63.0F, 16.0F, 13.0F, 5.0F, 9.0F, new CubeDeformation(0.0F)).texOffs(11, 29)
						.addBox(-6.5F, -58.0F, 16.0F, 13.0F, 5.0F, 9.0F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, 14.0F, -32.0F));

		PartDefinition nose = partdefinition.addOrReplaceChild("nose", CubeListBuilder.create(),
				PartPose.offset(0.0F, 7.0F, -31.0F));

		PartDefinition left_ear = partdefinition.addOrReplaceChild("left_ear", CubeListBuilder.create(),
				PartPose.offset(6.51F, 4.0F, -24.0F));

		PartDefinition right_ear = partdefinition.addOrReplaceChild("right_ear", CubeListBuilder.create(),
				PartPose.offset(-6.51F, 4.0F, -24.0F));

		PartDefinition body = partdefinition.addOrReplaceChild("body", CubeListBuilder.create(),
				PartPose.offset(0.0F, 5.0F, 0.0F));

		PartDefinition body_r1 = body.addOrReplaceChild("body_r1",
				CubeListBuilder.create().texOffs(78, 142).addBox(-3.5F, -48.0F, 21.0F, 6.0F, 4.0F, 40.0F,
						new CubeDeformation(0.5F)),
				PartPose.offsetAndRotation(-1.0F, -22.0F, -38.0F, -1.5708F, 0.0F, 0.0F));

		PartDefinition body_r2 = body.addOrReplaceChild("body_r2",
				CubeListBuilder.create().texOffs(98, 36)
						.addBox(-12.5F, -73.0F, 16.0F, 25.0F, 24.0F, 4.0F, new CubeDeformation(0.5F)).texOffs(62, 0)
						.addBox(-12.5F, -48.0F, -20.0F, 25.0F, 24.0F, 40.0F, new CubeDeformation(0.5F)).texOffs(62, 68)
						.addBox(-12.5F, -47.0F, -20.0F, 25.0F, 29.0F, 40.0F, new CubeDeformation(0.0F)).texOffs(87, 68)
						.addBox(-12.5F, -18.0F, -20.0F, 25.0F, 0.0F, 40.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, -20.0F, -38.0F, -1.5708F, 0.0F, 0.0F));

		PartDefinition front_left_leg = partdefinition.addOrReplaceChild("front_left_leg", CubeListBuilder.create(),
				PartPose.offset(7.5F, 15.0F, -15.0F));

		PartDefinition front_right_leg = partdefinition.addOrReplaceChild("front_right_leg", CubeListBuilder.create(),
				PartPose.offset(-7.5F, 15.0F, -15.0F));

		PartDefinition middle_left_leg = partdefinition.addOrReplaceChild("middle_left_leg", CubeListBuilder.create(),
				PartPose.offset(7.5F, 15.0F, 0.0F));

		PartDefinition middle_right_leg = partdefinition.addOrReplaceChild("middle_right_leg", CubeListBuilder.create(),
				PartPose.offset(-7.5F, 15.0F, 0.0F));

		PartDefinition back_left_leg = partdefinition.addOrReplaceChild("back_left_leg", CubeListBuilder.create()
				.texOffs(33, 114).addBox(-3.5F, -9.0F, -19.0F, 7.0F, 19.0F, 8.0F, new CubeDeformation(0.0F)),
				PartPose.offset(7.5F, 15.0F, 15.0F));

		PartDefinition back_right_leg = partdefinition.addOrReplaceChild("back_right_leg", CubeListBuilder.create()
				.texOffs(0, 113).addBox(-3.5F, -10.0F, -19.0F, 7.0F, 19.0F, 8.0F, new CubeDeformation(0.0F)),
				PartPose.offset(-7.5F, 15.0F, 15.0F));

		PartDefinition back_right_leg_r1 = back_right_leg.addOrReplaceChild("back_right_leg_r1",
				CubeListBuilder.create().texOffs(66, 109)
						.addBox(4.0F, -19.0F, -16.0F, 7.0F, 5.0F, 8.0F, new CubeDeformation(0.0F)).texOffs(66, 109)
						.addBox(-12.0F, -19.0F, -16.0F, 7.0F, 5.0F, 8.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(7.5F, -30.0F, -53.0F, -1.5708F, 0.0F, 0.0F));

		return LayerDefinition.create(meshdefinition, 192, 192);
	}

	@Override
	public void setupAnim(Entity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw,
			float headPitch) {

	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay,
			float red, float green, float blue, float alpha) {
		head.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		lower_beak.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		nose.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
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