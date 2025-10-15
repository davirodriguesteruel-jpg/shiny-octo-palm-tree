// Made with Blockbench 4.10.4
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports

public class Modelshopee_boss_Converted<T extends Entity> extends EntityModel<T> {
	// This layer location should be baked with EntityRendererProvider.Context in
	// the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(
			new ResourceLocation("modid", "shopee_boss_converted"), "main");
	private final ModelPart bone;

	public Modelshopee_boss_Converted(ModelPart root) {
		this.bone = root.getChild("bone");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition bone = partdefinition.addOrReplaceChild("bone",
				CubeListBuilder.create().texOffs(0, 0)
						.addBox(-16.0F, -32.0F, 5.0F, 16.0F, 18.0F, 9.0F, new CubeDeformation(0.0F)).texOffs(8, 27)
						.addBox(-2.0F, -14.0F, 8.0F, 2.0F, 14.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(38, 38)
						.addBox(1.5F, -24.0F, 8.0F, 2.0F, 10.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(43, 27)
						.addBox(-19.5F, -23.0F, 8.0F, 2.0F, 9.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(0, 27)
						.addBox(-16.0F, -14.0F, 8.0F, 2.0F, 14.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(34, 31)
						.addBox(-2.0F, -2.0F, 6.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(34, 27)
						.addBox(-16.0F, -2.0F, 6.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(21, 27)
						.addBox(-20.0F, -15.0F, 4.0F, 2.0F, 2.0F, 9.0F, new CubeDeformation(0.0F)).texOffs(0, 27)
						.addBox(-20.0F, -9.0F, 0.0F, 2.0F, 8.0F, 17.0F, new CubeDeformation(0.0F)),
				PartPose.offset(8.0F, 24.0F, -8.0F));

		PartDefinition cube_r1 = bone.addOrReplaceChild("cube_r1",
				CubeListBuilder.create().texOffs(0, 0).addBox(-2.0F, -2.5F, 0.0F, 2.0F, 7.0F, 2.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-18.0F, -12.0F, 13.0F, 0.3927F, 0.0F, 0.0F));

		PartDefinition cube_r2 = bone.addOrReplaceChild("cube_r2",
				CubeListBuilder.create().texOffs(21, 27).addBox(-2.0F, -2.5F, 0.0F, 2.0F, 7.0F, 2.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-18.0F, -13.0F, 2.0F, -0.3927F, 0.0F, 0.0F));

		PartDefinition cube_r3 = bone.addOrReplaceChild("cube_r3",
				CubeListBuilder.create().texOffs(46, 38).addBox(-2.0F, -5.0F, 0.0F, 2.0F, 9.0F, 2.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-16.0F, -26.0F, 8.0F, 0.0F, 0.0F, 0.3927F));

		PartDefinition cube_r4 = bone.addOrReplaceChild("cube_r4",
				CubeListBuilder.create().texOffs(44, 49).addBox(-2.0F, -5.0F, 0.0F, 2.0F, 9.0F, 2.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(2.0F, -27.0F, 8.0F, 0.0F, 0.0F, -0.3927F));

		return LayerDefinition.create(meshdefinition, 64, 64);
	}

	@Override
	public void setupAnim(Entity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw,
			float headPitch) {

	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay,
			float red, float green, float blue, float alpha) {
		bone.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}