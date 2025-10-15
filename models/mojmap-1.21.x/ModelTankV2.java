// Made with Blockbench 4.12.4
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports

public class ModelTankV2<T extends Entity> extends EntityModel<T> {
	// This layer location should be baked with EntityRendererProvider.Context in
	// the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(
			new ResourceLocation("modid", "tankv2"), "main");
	private final ModelPart bb_main;

	public ModelTankV2(ModelPart root) {
		this.bb_main = root.getChild("bb_main");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition bb_main = partdefinition.addOrReplaceChild("bb_main",
				CubeListBuilder.create().texOffs(0, 0)
						.addBox(-11.0F, -18.0F, -23.0F, 22.0F, 12.0F, 44.0F, new CubeDeformation(0.0F)).texOffs(23, 3)
						.addBox(11.0F, -15.0F, -23.0F, 4.0F, 7.0F, 44.0F, new CubeDeformation(0.0F)).texOffs(0, 56)
						.addBox(11.0F, -8.0F, -23.0F, 4.0F, 8.0F, 44.0F, new CubeDeformation(0.0F)).texOffs(18, 2)
						.addBox(-15.0F, -15.0F, -23.0F, 4.0F, 7.0F, 44.0F, new CubeDeformation(0.0F)).texOffs(96, 56)
						.addBox(-15.0F, -8.0F, -23.0F, 4.0F, 8.0F, 44.0F, new CubeDeformation(0.0F)).texOffs(29, 26)
						.addBox(-7.0F, -23.0F, -21.0F, 16.0F, 5.0F, 24.0F, new CubeDeformation(0.0F)).texOffs(132, 29)
						.addBox(-2.0F, -23.0F, -45.0F, 4.0F, 3.0F, 24.0F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, 24.0F, 0.0F));

		return LayerDefinition.create(meshdefinition, 256, 256);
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