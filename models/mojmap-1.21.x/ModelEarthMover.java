// Made with Blockbench 4.12.4
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports

public class ModelEarthMover<T extends Entity> extends EntityModel<T> {
	// This layer location should be baked with EntityRendererProvider.Context in
	// the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(
			new ResourceLocation("modid", "earthmover"), "main");
	private final ModelPart bb_main;

	public ModelEarthMover(ModelPart root) {
		this.bb_main = root.getChild("bb_main");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition bb_main = partdefinition.addOrReplaceChild("bb_main",
				CubeListBuilder.create().texOffs(0, 72)
						.addBox(5.0F, -30.0F, -18.0F, 6.0F, 24.0F, 5.0F, new CubeDeformation(0.0F)).texOffs(98, 45)
						.addBox(7.0F, -11.0F, -17.0F, 3.0F, 11.0F, 3.0F, new CubeDeformation(0.0F)).texOffs(98, 59)
						.addBox(-13.0F, -11.0F, -17.0F, 3.0F, 11.0F, 3.0F, new CubeDeformation(0.0F)).texOffs(0, 72)
						.addBox(-14.0F, -30.0F, -18.0F, 6.0F, 24.0F, 5.0F, new CubeDeformation(0.0F)).texOffs(0, 72)
						.addBox(5.0F, -30.0F, 8.0F, 6.0F, 24.0F, 5.0F, new CubeDeformation(0.0F)).texOffs(100, 73)
						.addBox(7.0F, -11.0F, 9.0F, 3.0F, 11.0F, 3.0F, new CubeDeformation(0.0F)).texOffs(0, 72)
						.addBox(-14.0F, -30.0F, 8.0F, 6.0F, 24.0F, 5.0F, new CubeDeformation(0.0F)).texOffs(100, 87)
						.addBox(-13.0F, -11.0F, 9.0F, 3.0F, 11.0F, 3.0F, new CubeDeformation(0.0F)).texOffs(0, 0)
						.addBox(-14.0F, -44.0F, -18.0F, 25.0F, 14.0F, 31.0F, new CubeDeformation(0.0F)).texOffs(52, 45)
						.addBox(-7.0F, -70.0F, -18.0F, 11.0F, 26.0F, 8.0F, new CubeDeformation(0.0F)).texOffs(0, 45)
						.addBox(-9.0F, -86.0F, -20.0F, 15.0F, 16.0F, 11.0F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, 24.0F, 0.0F));

		PartDefinition cube_r1 = bb_main.addOrReplaceChild("cube_r1",
				CubeListBuilder.create().texOffs(48, 12).addBox(1.0F, -26.0F, -1.0F, 8.0F, 19.0F, 2.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-12.0F, -61.0F, -16.0F, 0.0F, 0.7854F, 0.0F));

		PartDefinition cube_r2 = bb_main.addOrReplaceChild("cube_r2",
				CubeListBuilder.create().texOffs(48, 12).addBox(1.0F, -26.0F, -1.0F, 8.0F, 19.0F, 2.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(3.0F, -61.0F, -22.0F, 0.0F, -0.7854F, 0.0F));

		PartDefinition cube_r3 = bb_main.addOrReplaceChild("cube_r3",
				CubeListBuilder.create().texOffs(88, 79).addBox(-5.0F, -16.0F, 7.0F, 3.0F, 26.0F, 3.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-10.0F, -48.0F, -20.0F, 1.5708F, 0.0F, 0.0F));

		PartDefinition cube_r4 = bb_main.addOrReplaceChild("cube_r4",
				CubeListBuilder.create().texOffs(90, 45).addBox(-4.0F, -16.0F, 8.0F, 2.0F, 26.0F, 2.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-8.0F, -66.0F, -23.0F, 0.0F, 0.0F, 0.2182F));

		PartDefinition cube_r5 = bb_main.addOrReplaceChild("cube_r5",
				CubeListBuilder.create().texOffs(0, 101).addBox(1.0F, -5.0F, -1.0F, 4.0F, 5.0F, 4.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-3.0F, -44.0F, -3.0F, 0.0F, 2.4871F, 0.0F));

		PartDefinition cube_r6 = bb_main.addOrReplaceChild("cube_r6",
				CubeListBuilder.create().texOffs(16, 110).addBox(1.0F, -5.0F, -1.0F, 4.0F, 5.0F, 4.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(4.0F, -44.0F, -7.0F, 0.0F, -0.0436F, 0.0F));

		PartDefinition cube_r7 = bb_main.addOrReplaceChild("cube_r7",
				CubeListBuilder.create().texOffs(0, 110).addBox(1.0F, -5.0F, -1.0F, 4.0F, 5.0F, 4.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-3.0F, -44.0F, 4.0F, 0.0F, 2.4871F, 0.0F));

		PartDefinition cube_r8 = bb_main.addOrReplaceChild("cube_r8",
				CubeListBuilder.create().texOffs(80, 108).addBox(1.0F, -5.0F, -1.0F, 4.0F, 5.0F, 4.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-9.0F, -44.0F, 1.0F, 0.0F, 2.2689F, 0.0F));

		PartDefinition cube_r9 = bb_main.addOrReplaceChild("cube_r9",
				CubeListBuilder.create().texOffs(64, 108).addBox(1.0F, -5.0F, -1.0F, 4.0F, 5.0F, 4.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-2.0F, -44.0F, -2.0F, 0.0F, 0.5672F, 0.0F));

		PartDefinition cube_r10 = bb_main.addOrReplaceChild("cube_r10",
				CubeListBuilder.create().texOffs(48, 108).addBox(1.0F, -5.0F, -1.0F, 4.0F, 5.0F, 4.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(4.0F, -44.0F, 0.0F, 0.0F, -0.0436F, 0.0F));

		PartDefinition cube_r11 = bb_main.addOrReplaceChild("cube_r11",
				CubeListBuilder.create().texOffs(32, 108).addBox(1.0F, -5.0F, -1.0F, 4.0F, 5.0F, 4.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-3.0F, -44.0F, 13.0F, 0.0F, 2.4871F, 0.0F));

		PartDefinition cube_r12 = bb_main.addOrReplaceChild("cube_r12",
				CubeListBuilder.create().texOffs(0, 101).addBox(1.0F, -5.0F, -1.0F, 4.0F, 5.0F, 4.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-9.0F, -44.0F, 10.0F, 0.0F, 2.2689F, 0.0F));

		PartDefinition cube_r13 = bb_main.addOrReplaceChild("cube_r13",
				CubeListBuilder.create().texOffs(16, 101).addBox(1.0F, -5.0F, -1.0F, 4.0F, 5.0F, 4.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-2.0F, -44.0F, 7.0F, 0.0F, 0.5672F, 0.0F));

		PartDefinition cube_r14 = bb_main.addOrReplaceChild("cube_r14",
				CubeListBuilder.create().texOffs(0, 101).addBox(1.0F, -5.0F, -1.0F, 4.0F, 5.0F, 4.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(4.0F, -44.0F, 9.0F, 0.0F, -0.0436F, 0.0F));

		return LayerDefinition.create(meshdefinition, 128, 128);
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay,
			float red, float green, float blue, float alpha) {
		bb_main.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}

	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw,
			float headPitch) {
	}
}