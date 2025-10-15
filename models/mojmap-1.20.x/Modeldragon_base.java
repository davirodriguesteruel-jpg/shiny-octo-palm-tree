// Made with Blockbench 4.10.3
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports

public class Modeldragon_base<T extends Entity> extends EntityModel<T> {
	// This layer location should be baked with EntityRendererProvider.Context in
	// the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(
			new ResourceLocation("modid", "dragon_base"), "main");
	private final ModelPart head;
	private final ModelPart mirrored;
	private final ModelPart spine;
	private final ModelPart jaw;
	private final ModelPart body;
	private final ModelPart left_wing;
	private final ModelPart left_wing_tip;
	private final ModelPart right_wing;
	private final ModelPart right_wing_tip;
	private final ModelPart front_left_leg;
	private final ModelPart front_left_shin;
	private final ModelPart front_left_foot;
	private final ModelPart back_left_leg;
	private final ModelPart back_left_shin;
	private final ModelPart back_left_foot;
	private final ModelPart front_right_leg;
	private final ModelPart front_right_shin;
	private final ModelPart front_right_foot;
	private final ModelPart back_right_leg;
	private final ModelPart back_right_shin;
	private final ModelPart back_right_foot;

	public Modeldragon_base(ModelPart root) {
		this.head = root.getChild("head");
		this.mirrored = root.getChild("mirrored");
		this.spine = root.getChild("spine");
		this.jaw = root.getChild("jaw");
		this.body = root.getChild("body");
		this.left_wing = root.getChild("left_wing");
		this.left_wing_tip = root.getChild("left_wing_tip");
		this.right_wing = root.getChild("right_wing");
		this.right_wing_tip = root.getChild("right_wing_tip");
		this.front_left_leg = root.getChild("front_left_leg");
		this.front_left_shin = root.getChild("front_left_shin");
		this.front_left_foot = root.getChild("front_left_foot");
		this.back_left_leg = root.getChild("back_left_leg");
		this.back_left_shin = root.getChild("back_left_shin");
		this.back_left_foot = root.getChild("back_left_foot");
		this.front_right_leg = root.getChild("front_right_leg");
		this.front_right_shin = root.getChild("front_right_shin");
		this.front_right_foot = root.getChild("front_right_foot");
		this.back_right_leg = root.getChild("back_right_leg");
		this.back_right_shin = root.getChild("back_right_shin");
		this.back_right_foot = root.getChild("back_right_foot");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition head = partdefinition.addOrReplaceChild("head",
				CubeListBuilder.create().texOffs(176, 44)
						.addBox(-6.0F, -1.0F, -38.0F, 12.0F, 5.0F, 16.0F, new CubeDeformation(0.0F)).texOffs(112, 30)
						.addBox(-8.0F, -8.0F, -24.0F, 16.0F, 16.0F, 16.0F, new CubeDeformation(0.0F)).texOffs(0, 0)
						.addBox(3.0F, -12.0F, -18.0F, 2.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(112, 0)
						.addBox(3.0F, -3.0F, -36.0F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, 18.0F, -24.0F));

		PartDefinition mirrored = head.addOrReplaceChild("mirrored",
				CubeListBuilder.create().texOffs(0, 0).mirror()
						.addBox(-5.0F, -18.0F, -42.0F, 2.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)).mirror(false)
						.texOffs(112, 0).mirror()
						.addBox(-5.0F, -9.0F, -60.0F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)).mirror(false),
				PartPose.offset(0.0F, 6.0F, 24.0F));

		PartDefinition spine = partdefinition.addOrReplaceChild("spine",
				CubeListBuilder.create().texOffs(192, 104)
						.addBox(-5.0F, -5.0F, -5.0F, 10.0F, 10.0F, 10.0F, new CubeDeformation(0.0F)).texOffs(48, 0)
						.addBox(-1.0F, -9.0F, -3.0F, 2.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(192, 104)
						.addBox(-5.0F, -5.0F, -15.0F, 10.0F, 10.0F, 10.0F, new CubeDeformation(0.0F)).texOffs(48, 0)
						.addBox(-1.0F, -9.0F, -13.0F, 2.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(192, 104)
						.addBox(-5.0F, -5.0F, -25.0F, 10.0F, 10.0F, 10.0F, new CubeDeformation(0.0F)).texOffs(48, 0)
						.addBox(-1.0F, -9.0F, -23.0F, 2.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(192, 104)
						.addBox(-5.0F, -12.0F, 70.0F, 10.0F, 10.0F, 10.0F, new CubeDeformation(0.0F)).texOffs(48, 0)
						.addBox(-1.0F, -16.0F, 72.0F, 2.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(192, 104)
						.addBox(-5.0F, -12.0F, 80.0F, 10.0F, 10.0F, 10.0F, new CubeDeformation(0.0F)).texOffs(48, 0)
						.addBox(-1.0F, -16.0F, 82.0F, 2.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(48, 0)
						.addBox(-1.0F, -16.0F, 92.0F, 2.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(192, 104)
						.addBox(-5.0F, -12.0F, 90.0F, 10.0F, 10.0F, 10.0F, new CubeDeformation(0.0F)).texOffs(192, 104)
						.addBox(-5.0F, -12.0F, 100.0F, 10.0F, 10.0F, 10.0F, new CubeDeformation(0.0F)).texOffs(48, 0)
						.addBox(-1.0F, -16.0F, 102.0F, 2.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(192, 104)
						.addBox(-5.0F, -12.0F, 110.0F, 10.0F, 10.0F, 10.0F, new CubeDeformation(0.0F)).texOffs(48, 0)
						.addBox(-1.0F, -16.0F, 112.0F, 2.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(48, 0)
						.addBox(-1.0F, -16.0F, 122.0F, 2.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(192, 104)
						.addBox(-5.0F, -12.0F, 120.0F, 10.0F, 10.0F, 10.0F, new CubeDeformation(0.0F)).texOffs(192, 104)
						.addBox(-5.0F, -12.0F, 150.0F, 10.0F, 10.0F, 10.0F, new CubeDeformation(0.0F)).texOffs(48, 0)
						.addBox(-1.0F, -16.0F, 152.0F, 2.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(192, 104)
						.addBox(-5.0F, -12.0F, 140.0F, 10.0F, 10.0F, 10.0F, new CubeDeformation(0.0F)).texOffs(48, 0)
						.addBox(-1.0F, -16.0F, 142.0F, 2.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(192, 104)
						.addBox(-5.0F, -12.0F, 130.0F, 10.0F, 10.0F, 10.0F, new CubeDeformation(0.0F)).texOffs(48, 0)
						.addBox(-1.0F, -16.0F, 132.0F, 2.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, 19.0F, -13.0F));

		PartDefinition jaw = partdefinition.addOrReplaceChild("jaw", CubeListBuilder.create().texOffs(176, 65)
				.addBox(-6.0F, 0.0F, -30.0F, 12.0F, 4.0F, 16.0F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, 22.0F, -32.0F));

		PartDefinition body = partdefinition.addOrReplaceChild("body",
				CubeListBuilder.create().texOffs(0, 0)
						.addBox(-12.0F, 0.0F, -16.0F, 24.0F, 24.0F, 64.0F, new CubeDeformation(0.0F)).texOffs(220, 53)
						.addBox(-1.0F, -6.0F, -10.0F, 2.0F, 6.0F, 12.0F, new CubeDeformation(0.0F)).texOffs(220, 53)
						.addBox(-1.0F, -6.0F, 10.0F, 2.0F, 6.0F, 12.0F, new CubeDeformation(0.0F)).texOffs(220, 53)
						.addBox(-1.0F, -6.0F, 30.0F, 2.0F, 6.0F, 12.0F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, 4.0F, 8.0F));

		PartDefinition left_wing = partdefinition.addOrReplaceChild("left_wing",
				CubeListBuilder.create().texOffs(112, 88).mirror()
						.addBox(0.0F, -4.0F, -4.0F, 56.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)).mirror(false)
						.texOffs(-56, 88).mirror()
						.addBox(0.0F, 0.0F, 2.0F, 56.0F, 0.0F, 56.0F, new CubeDeformation(0.0F)).mirror(false),
				PartPose.offset(12.0F, 5.0F, 2.0F));

		PartDefinition left_wing_tip = partdefinition.addOrReplaceChild("left_wing_tip",
				CubeListBuilder.create().texOffs(112, 136).mirror()
						.addBox(0.0F, -2.0F, -2.0F, 56.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)).mirror(false)
						.texOffs(-56, 144).mirror()
						.addBox(0.0F, 0.0F, 2.0F, 56.0F, 0.0F, 56.0F, new CubeDeformation(0.0F)).mirror(false),
				PartPose.offset(68.0F, 5.0F, 2.0F));

		PartDefinition right_wing = partdefinition.addOrReplaceChild("right_wing",
				CubeListBuilder.create().texOffs(-56, 88)
						.addBox(-56.0F, 0.0F, 2.0F, 56.0F, 0.0F, 56.0F, new CubeDeformation(0.0F)).texOffs(112, 88)
						.addBox(-56.0F, -4.0F, -4.0F, 56.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)),
				PartPose.offset(-12.0F, 5.0F, 2.0F));

		PartDefinition right_wing_tip = partdefinition.addOrReplaceChild("right_wing_tip",
				CubeListBuilder.create().texOffs(-56, 144)
						.addBox(-56.0F, 0.0F, 2.0F, 56.0F, 0.0F, 56.0F, new CubeDeformation(0.0F)).texOffs(112, 136)
						.addBox(-56.0F, -2.0F, -2.0F, 56.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)),
				PartPose.offset(-68.0F, 5.0F, 2.0F));

		PartDefinition front_left_leg = partdefinition.addOrReplaceChild("front_left_leg",
				CubeListBuilder.create().texOffs(112, 104)
						.addBox(-4.0F, -4.0F, -4.0F, 8.0F, 24.0F, 8.0F, new CubeDeformation(0.0F)).texOffs(112, 104)
						.addBox(-29.0F, -4.0F, -4.0F, 8.0F, 24.0F, 8.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(12.0F, 20.0F, 2.0F, 0.5672F, 0.0F, 0.0F));

		PartDefinition front_left_shin = partdefinition.addOrReplaceChild("front_left_shin",
				CubeListBuilder.create().texOffs(226, 138)
						.addBox(-3.0F, -1.0F, -3.0F, 6.0F, 24.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(226, 138)
						.addBox(-28.0F, -1.0F, -3.0F, 6.0F, 24.0F, 6.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(12.0F, 36.0F, 13.0F, 0.5672F, 0.0F, 0.0F));

		PartDefinition front_left_foot = partdefinition.addOrReplaceChild("front_left_foot",
				CubeListBuilder.create().texOffs(144, 104)
						.addBox(-3.0F, -10.0F, 9.0F, 8.0F, 4.0F, 16.0F, new CubeDeformation(0.0F)).texOffs(144, 104)
						.addBox(-28.0F, -10.0F, 9.0F, 8.0F, 4.0F, 16.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(11.0F, 76.0F, 12.0F, 0.5672F, 0.0F, 0.0F));

		PartDefinition back_left_leg = partdefinition.addOrReplaceChild("back_left_leg",
				CubeListBuilder.create().texOffs(0, 0)
						.addBox(-8.0F, -4.0F, -8.0F, 16.0F, 32.0F, 16.0F, new CubeDeformation(0.0F)).texOffs(0, 0)
						.addBox(-44.0F, -4.0F, -8.0F, 16.0F, 32.0F, 16.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(16.0F, 16.0F, 42.0F, 0.5672F, 0.0F, 0.0F));

		PartDefinition back_left_shin = partdefinition.addOrReplaceChild("back_left_shin",
				CubeListBuilder.create().texOffs(196, 0)
						.addBox(-6.0F, -2.0F, 17.0F, 12.0F, 32.0F, 12.0F, new CubeDeformation(0.0F)).texOffs(196, 0)
						.addBox(-42.0F, -2.0F, 17.0F, 12.0F, 32.0F, 12.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(16.0F, 46.0F, 36.0F, 0.5672F, 0.0F, 0.0F));

		PartDefinition back_left_foot = partdefinition.addOrReplaceChild("back_left_foot",
				CubeListBuilder.create().texOffs(112, 0)
						.addBox(-9.0F, 0.0F, 14.0F, 18.0F, 6.0F, 24.0F, new CubeDeformation(0.0F)).texOffs(112, 0)
						.addBox(-45.0F, 0.0F, 14.0F, 18.0F, 6.0F, 24.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(16.0F, 76.0F, 44.0F, 0.5672F, 0.0F, 0.0F));

		PartDefinition front_right_leg = partdefinition.addOrReplaceChild("front_right_leg", CubeListBuilder.create(),
				PartPose.offset(-12.0F, 20.0F, 2.0F));

		PartDefinition front_right_shin = partdefinition.addOrReplaceChild("front_right_shin", CubeListBuilder.create(),
				PartPose.offset(-12.0F, 41.0F, 2.0F));

		PartDefinition front_right_foot = partdefinition.addOrReplaceChild("front_right_foot", CubeListBuilder.create(),
				PartPose.offset(-12.0F, 64.0F, 2.0F));

		PartDefinition back_right_leg = partdefinition.addOrReplaceChild("back_right_leg", CubeListBuilder.create(),
				PartPose.offset(-16.0F, 16.0F, 42.0F));

		PartDefinition back_right_shin = partdefinition.addOrReplaceChild("back_right_shin", CubeListBuilder.create(),
				PartPose.offset(-16.0F, 46.0F, 36.0F));

		PartDefinition back_right_foot = partdefinition.addOrReplaceChild("back_right_foot", CubeListBuilder.create(),
				PartPose.offset(-16.0F, 76.0F, 44.0F));

		return LayerDefinition.create(meshdefinition, 256, 256);
	}

	@Override
	public void setupAnim(Entity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw,
			float headPitch) {

	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay,
			float red, float green, float blue, float alpha) {
		head.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		spine.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		jaw.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		body.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		left_wing.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		left_wing_tip.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		right_wing.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		right_wing_tip.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		front_left_leg.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		front_left_shin.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		front_left_foot.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		back_left_leg.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		back_left_shin.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		back_left_foot.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		front_right_leg.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		front_right_shin.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		front_right_foot.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		back_right_leg.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		back_right_shin.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		back_right_foot.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}