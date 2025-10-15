// Made with Blockbench 4.10.4
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports

public class Modelmissile<T extends Entity> extends EntityModel<T> {
	// This layer location should be baked with EntityRendererProvider.Context in
	// the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(
			new ResourceLocation("modid", "missile"), "main");
	private final ModelPart bone;

	public Modelmissile(ModelPart root) {
		this.bone = root.getChild("bone");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition bone = partdefinition.addOrReplaceChild("bone",
				CubeListBuilder.create().texOffs(0, 0)
						.addBox(-12.0F, -8.0F, 0.0F, 8.0F, 8.0F, 32.0F, new CubeDeformation(0.0F)).texOffs(0, 7)
						.addBox(-4.0F, -5.0F, 27.0F, 4.0F, 2.0F, 5.0F, new CubeDeformation(0.0F)).texOffs(0, 0)
						.addBox(-16.0F, -5.0F, 27.0F, 4.0F, 2.0F, 5.0F, new CubeDeformation(0.0F)).texOffs(13, 11)
						.addBox(-9.0F, -12.0F, 27.0F, 2.0F, 4.0F, 5.0F, new CubeDeformation(0.0F)).texOffs(13, 2)
						.addBox(-9.0F, 0.0F, 27.0F, 2.0F, 4.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offset(8.0F, 24.0F, -8.0F));

		return LayerDefinition.create(meshdefinition, 128, 128);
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