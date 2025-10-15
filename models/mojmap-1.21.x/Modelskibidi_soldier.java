// Made with Blockbench 4.12.4
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports

public class Modelskibidi_soldier<T extends Entity> extends EntityModel<T> {
	// This layer location should be baked with EntityRendererProvider.Context in
	// the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(
			new ResourceLocation("modid", "skibidi_soldier"), "main");
	private final ModelPart neck;
	private final ModelPart toilet;
	private final ModelPart head;

	public Modelskibidi_soldier(ModelPart root) {
		this.neck = root.getChild("neck");
		this.toilet = root.getChild("toilet");
		this.head = root.getChild("head");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition neck = partdefinition
				.addOrReplaceChild("neck",
						CubeListBuilder.create().texOffs(128, 142).addBox(-2.0F, -5.0F, 0.0F, 4.0F, 10.0F, 4.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 9.0F, 2.0F, 0.0F, 3.1416F, 0.0F));

		PartDefinition toilet = partdefinition.addOrReplaceChild("toilet", CubeListBuilder.create().texOffs(0, 38)
				.addBox(-5.0F, 5.8889F, -4.8333F, 10.0F, 7.0F, 11.0F, new CubeDeformation(0.0F)).texOffs(19, 23)
				.addBox(-7.0F, -3.1111F, -6.8333F, 14.0F, 9.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(0, 9)
				.addBox(-7.0F, -3.1111F, 6.1667F, 14.0F, 9.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(35, 10)
				.addBox(5.0F, -3.1111F, -6.8333F, 2.0F, 9.0F, 13.0F, new CubeDeformation(0.0F)).texOffs(38, 9)
				.addBox(-7.0F, -3.1111F, -6.8333F, 2.0F, 9.0F, 13.0F, new CubeDeformation(0.0F)).texOffs(34, 139)
				.addBox(-9.0F, -4.1111F, -4.8333F, 2.0F, 2.0F, 15.0F, new CubeDeformation(0.0F)).texOffs(34, 139)
				.addBox(7.0F, -4.1111F, -4.8333F, 2.0F, 2.0F, 15.0F, new CubeDeformation(0.0F)).texOffs(39, 24)
				.addBox(-8.0F, -17.1111F, -8.8333F, 16.0F, 19.0F, 3.0F, new CubeDeformation(0.0F)).texOffs(51, 54)
				.addBox(-5.0F, -2.1111F, -4.8333F, 10.0F, 2.0F, 11.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 11.1111F, 0.8333F, 0.0F, 3.1416F, 0.0F));

		PartDefinition head = partdefinition
				.addOrReplaceChild("head",
						CubeListBuilder.create().texOffs(155, 112).addBox(-4.0F, -4.0F, -2.0F, 8.0F, 8.0F, 8.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 0.0F, 2.0F, 0.0F, 3.1416F, 0.0F));

		return LayerDefinition.create(meshdefinition, 188, 188);
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay,
			float red, float green, float blue, float alpha) {
		neck.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		toilet.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		head.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}

	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw,
			float headPitch) {
	}
}