// Made with Blockbench 4.10.4
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports

public class Modelmegafone<T extends Entity> extends EntityModel<T> {
	// This layer location should be baked with EntityRendererProvider.Context in
	// the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(
			new ResourceLocation("modid", "megafone"), "main");
	private final ModelPart head;
	private final ModelPart body;
	private final ModelPart leg1;
	private final ModelPart leg2;
	private final ModelPart leg3;
	private final ModelPart leg4;
	private final ModelPart chest_left;
	private final ModelPart chest_right;
	private final ModelPart bb_main;

	public Modelmegafone(ModelPart root) {
		this.head = root.getChild("head");
		this.body = root.getChild("body");
		this.leg1 = root.getChild("leg1");
		this.leg2 = root.getChild("leg2");
		this.leg3 = root.getChild("leg3");
		this.leg4 = root.getChild("leg4");
		this.chest_left = root.getChild("chest_left");
		this.chest_right = root.getChild("chest_right");
		this.bb_main = root.getChild("bb_main");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition head = partdefinition.addOrReplaceChild("head",
				CubeListBuilder.create().texOffs(0, 0)
						.addBox(-2.0F, -14.0F, -10.0F, 4.0F, 4.0F, 9.0F, new CubeDeformation(0.0F)).texOffs(0, 0)
						.addBox(-2.0F, -32.0F, -10.0F, 4.0F, 4.0F, 9.0F, new CubeDeformation(0.0F)).texOffs(0, 14)
						.addBox(-4.0F, -16.0F, -6.0F, 8.0F, 18.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(0, 14)
						.addBox(-4.0F, -34.0F, -6.0F, 8.0F, 18.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(0, 0)
						.addBox(-2.0F, -50.0F, -10.0F, 4.0F, 4.0F, 9.0F, new CubeDeformation(0.0F)).texOffs(0, 14)
						.addBox(-4.0F, -52.0F, -6.0F, 8.0F, 18.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(0, 14)
						.addBox(-4.0F, -70.0F, -6.0F, 8.0F, 18.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(0, 0)
						.addBox(-2.0F, -68.0F, -10.0F, 4.0F, 4.0F, 9.0F, new CubeDeformation(0.0F)).texOffs(0, 14)
						.addBox(-4.0F, -88.0F, -6.0F, 8.0F, 18.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(0, 0)
						.addBox(-2.0F, -86.0F, -10.0F, 4.0F, 4.0F, 9.0F, new CubeDeformation(0.0F)).texOffs(0, 14)
						.addBox(-4.0F, -106.0F, -6.0F, 8.0F, 18.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(0, 0)
						.addBox(-2.0F, -104.0F, -10.0F, 4.0F, 4.0F, 9.0F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, 7.0F, -6.0F));

		PartDefinition body = partdefinition
				.addOrReplaceChild("body",
						CubeListBuilder.create().texOffs(29, 0).addBox(-6.0F, -10.0F, -7.0F, 12.0F, 18.0F, 10.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 5.0F, 2.0F, 1.5708F, 0.0F, 0.0F));

		PartDefinition leg1 = partdefinition.addOrReplaceChild("leg1",
				CubeListBuilder.create().texOffs(29, 29)
						.addBox(-2.0F, 0.0F, -2.0F, 4.0F, 11.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(29, 29)
						.addBox(-2.0F, 0.0F, -12.0F, 4.0F, 11.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(29, 29)
						.addBox(5.0F, 0.0F, -12.0F, 4.0F, 11.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(29, 29)
						.addBox(5.0F, 0.0F, -2.0F, 4.0F, 11.0F, 4.0F, new CubeDeformation(0.0F)),
				PartPose.offset(-3.5F, 10.0F, 6.0F));

		PartDefinition leg2 = partdefinition.addOrReplaceChild("leg2", CubeListBuilder.create(),
				PartPose.offset(3.5F, 10.0F, 6.0F));

		PartDefinition leg3 = partdefinition.addOrReplaceChild("leg3", CubeListBuilder.create(),
				PartPose.offset(-3.5F, 10.0F, -5.0F));

		PartDefinition leg4 = partdefinition.addOrReplaceChild("leg4", CubeListBuilder.create(),
				PartPose.offset(3.5F, 10.0F, -5.0F));

		PartDefinition chest_left = partdefinition.addOrReplaceChild("chest_left",
				CubeListBuilder.create().texOffs(45, 41)
						.addBox(2.0F, 0.0F, 0.0F, 8.0F, 8.0F, 3.0F, new CubeDeformation(0.0F)).texOffs(45, 41)
						.addBox(-7.0F, 0.0F, 0.0F, 8.0F, 8.0F, 3.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(5.5F, 3.0F, 3.0F, 0.0F, 1.5708F, 0.0F));

		PartDefinition chest_left_r1 = chest_left.addOrReplaceChild("chest_left_r1",
				CubeListBuilder.create().texOffs(45, 41)
						.addBox(2.5F, -14.0F, 3.0F, 8.0F, 8.0F, 3.0F, new CubeDeformation(0.0F)).texOffs(45, 41)
						.addBox(12.5F, -14.0F, 3.0F, 8.0F, 8.0F, 3.0F, new CubeDeformation(0.0F)).texOffs(45, 41)
						.addBox(12.5F, -21.0F, 3.0F, 8.0F, 8.0F, 3.0F, new CubeDeformation(0.0F)).texOffs(45, 41)
						.addBox(2.5F, -21.0F, 3.0F, 8.0F, 8.0F, 3.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-9.5F, 24.0F, 8.0F, 1.5708F, 0.0F, 0.0F));

		PartDefinition chest_left_r2 = chest_left.addOrReplaceChild("chest_left_r2",
				CubeListBuilder.create().texOffs(45, 41)
						.addBox(2.5F, -17.0F, 3.0F, 8.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)).texOffs(45, 41)
						.addBox(11.5F, -17.0F, 3.0F, 8.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-11.5F, 3.0F, 6.0F, 1.5708F, 0.0F, 0.0F));

		PartDefinition chest_left_r3 = chest_left.addOrReplaceChild("chest_left_r3",
				CubeListBuilder.create().texOffs(45, 41)
						.addBox(2.5F, -21.0F, 3.0F, 8.0F, 8.0F, 3.0F, new CubeDeformation(0.0F)).texOffs(45, 41)
						.addBox(11.5F, -21.0F, 3.0F, 8.0F, 8.0F, 3.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-11.5F, 3.0F, 14.0F, 1.5708F, 0.0F, 0.0F));

		PartDefinition chest_right = partdefinition.addOrReplaceChild("chest_right",
				CubeListBuilder.create().texOffs(45, 28)
						.addBox(2.0F, 0.0F, 0.0F, 8.0F, 8.0F, 3.0F, new CubeDeformation(0.0F)).texOffs(45, 28)
						.addBox(-7.0F, 0.0F, 0.0F, 8.0F, 8.0F, 3.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-8.5F, 3.0F, 3.0F, 0.0F, 1.5708F, 0.0F));

		PartDefinition bb_main = partdefinition.addOrReplaceChild("bb_main",
				CubeListBuilder.create().texOffs(74, 0)
						.addBox(-20.0F, -162.0F, -10.0F, 19.0F, 40.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(74, 0)
						.addBox(-1.0F, -162.0F, -10.0F, 19.0F, 40.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(74, 0)
						.addBox(-20.0F, -202.0F, -10.0F, 19.0F, 40.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(74, 0)
						.addBox(-1.0F, -202.0F, -10.0F, 19.0F, 40.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(74, 0)
						.addBox(18.0F, -162.0F, -10.0F, 19.0F, 40.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(74, 0)
						.addBox(37.0F, -162.0F, -10.0F, 19.0F, 40.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(74, 0)
						.addBox(18.0F, -202.0F, -10.0F, 19.0F, 40.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(74, 0)
						.addBox(37.0F, -202.0F, -10.0F, 19.0F, 40.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(74, 0)
						.addBox(-57.0F, -162.0F, -10.0F, 19.0F, 40.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(74, 0)
						.addBox(-38.0F, -162.0F, -10.0F, 19.0F, 40.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(74, 0)
						.addBox(-57.0F, -202.0F, -10.0F, 19.0F, 40.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(74, 0)
						.addBox(-38.0F, -202.0F, -10.0F, 19.0F, 40.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(74, 0)
						.addBox(37.0F, -282.0F, -10.0F, 19.0F, 40.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(74, 0)
						.addBox(18.0F, -282.0F, -10.0F, 19.0F, 40.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(74, 0)
						.addBox(-1.0F, -282.0F, -10.0F, 19.0F, 40.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(74, 0)
						.addBox(-20.0F, -282.0F, -10.0F, 19.0F, 40.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(74, 0)
						.addBox(-38.0F, -282.0F, -10.0F, 19.0F, 40.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(74, 0)
						.addBox(-57.0F, -282.0F, -10.0F, 19.0F, 40.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(74, 0)
						.addBox(-57.0F, -242.0F, -10.0F, 19.0F, 40.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(74, 0)
						.addBox(-38.0F, -242.0F, -10.0F, 19.0F, 40.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(74, 0)
						.addBox(-20.0F, -242.0F, -10.0F, 19.0F, 40.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(74, 0)
						.addBox(-1.0F, -242.0F, -10.0F, 19.0F, 40.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(74, 0)
						.addBox(18.0F, -242.0F, -10.0F, 19.0F, 40.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(74, 0)
						.addBox(37.0F, -242.0F, -10.0F, 19.0F, 40.0F, 2.0F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, 24.0F, 0.0F));

		return LayerDefinition.create(meshdefinition, 128, 64);
	}

	@Override
	public void setupAnim(Entity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw,
			float headPitch) {

	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay,
			float red, float green, float blue, float alpha) {
		head.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		body.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		leg1.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		leg2.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		leg3.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		leg4.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		chest_left.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		chest_right.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		bb_main.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}