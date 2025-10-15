// Made with Blockbench 4.12.2
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports

public class ModelAdultGarg<T extends Entity> extends EntityModel<T> {
	// This layer location should be baked with EntityRendererProvider.Context in
	// the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(
			new ResourceLocation("modid", "AdultGarg"), "main");
	private final ModelPart AdultGarg;
	private final ModelPart hals;
	private final ModelPart Head;
	private final ModelPart head_fhler_right;
	private final ModelPart head_fhler_left;
	private final ModelPart unterkiefer;
	private final ModelPart body;
	private final ModelPart body2;
	private final ModelPart body3;
	private final ModelPart body4;
	private final ModelPart body5;
	private final ModelPart body6;

	public ModelAdultGarg(ModelPart root) {
		this.AdultGarg = root.getChild("AdultGarg");
		this.hals = this.AdultGarg.getChild("hals");
		this.Head = this.hals.getChild("Head");
		this.head_fhler_right = this.Head.getChild("head_fhler_right");
		this.head_fhler_left = this.Head.getChild("head_fhler_left");
		this.unterkiefer = this.Head.getChild("unterkiefer");
		this.body = this.hals.getChild("body");
		this.body2 = this.body.getChild("body2");
		this.body3 = this.body2.getChild("body3");
		this.body4 = this.body3.getChild("body4");
		this.body5 = this.body4.getChild("body5");
		this.body6 = this.body5.getChild("body6");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition AdultGarg = partdefinition.addOrReplaceChild("AdultGarg", CubeListBuilder.create(),
				PartPose.offset(0.0F, 24.0F, 0.0F));

		PartDefinition hals = AdultGarg.addOrReplaceChild("hals", CubeListBuilder.create().texOffs(328, 488)
				.addBox(-11.0F, -19.0F, 8.0F, 22.0F, 22.0F, 15.0F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition Head = hals.addOrReplaceChild("Head",
				CubeListBuilder.create().texOffs(398, 544)
						.addBox(-8.0F, -8.0F, -6.0F, 16.0F, 16.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(328, 553)
						.addBox(-8.0F, -8.0F, -14.0F, 16.0F, 10.0F, 8.0F, new CubeDeformation(0.0F)).texOffs(472, 488)
						.addBox(-9.0F, -4.5F, -12.1F, 1.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(472, 496)
						.addBox(8.0F, -4.5F, -12.1F, 1.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(442, 544)
						.addBox(-6.0F, -7.0F, -22.0F, 12.0F, 9.0F, 8.0F, new CubeDeformation(0.0F)).texOffs(328, 571)
						.addBox(-5.0F, -6.0F, -30.0F, 10.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)).texOffs(388, 594)
						.addBox(-4.0F, -5.0F, -36.0F, 8.0F, 7.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(330, 653)
						.addBox(-4.0F, 0.1F, -35.5F, 2.0F, 4.0F, 2.0F, new CubeDeformation(-0.2F)).texOffs(398, 525)
						.addBox(-3.5F, -1.4F, -33.0F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.2F)).texOffs(388, 589)
						.addBox(-3.5F, -1.4F, -31.0F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.2F)).texOffs(392, 589)
						.addBox(-4.4F, -1.4F, -29.0F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.2F)).texOffs(396, 589)
						.addBox(-4.4F, -1.4F, -27.0F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.2F)).texOffs(432, 594)
						.addBox(-4.4F, -1.4F, -24.8F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.2F)).texOffs(350, 601)
						.addBox(-5.0F, -1.4F, -22.8F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.2F)).texOffs(456, 617)
						.addBox(-5.4F, -1.4F, -20.9F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.2F)).texOffs(456, 622)
						.addBox(-5.7F, -1.4F, -18.8F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.2F)).texOffs(480, 648)
						.addBox(-6.0F, -1.4F, -16.1F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.2F)).texOffs(376, 653)
						.addBox(2.0F, 0.1F, -35.5F, 2.0F, 4.0F, 2.0F, new CubeDeformation(-0.2F)).texOffs(400, 653)
						.addBox(2.5F, -1.4F, -33.0F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.2F)).texOffs(404, 653)
						.addBox(2.5F, -1.4F, -31.0F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.2F)).texOffs(408, 653)
						.addBox(3.4F, -1.4F, -29.0F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.2F)).texOffs(412, 653)
						.addBox(3.4F, -1.4F, -27.0F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.2F)).texOffs(416, 653)
						.addBox(3.4F, -1.4F, -24.8F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.2F)).texOffs(420, 653)
						.addBox(4.0F, -1.4F, -22.8F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.2F)).texOffs(424, 653)
						.addBox(4.4F, -1.4F, -20.9F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.2F)).texOffs(428, 653)
						.addBox(4.7F, -1.4F, -18.8F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.2F)).texOffs(480, 653)
						.addBox(5.0F, -1.4F, -16.1F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.2F)),
				PartPose.offset(0.0F, -8.0F, 8.0F));

		PartDefinition Head_r1 = Head.addOrReplaceChild("Head_r1",
				CubeListBuilder.create().texOffs(364, 580)
						.addBox(-6.0F, -16.8F, -9.0F, 12.0F, 3.0F, 6.0F, new CubeDeformation(-0.1F)).texOffs(356, 589)
						.addBox(-5.0F, -17.3F, -17.0F, 10.0F, 3.0F, 6.0F, new CubeDeformation(-0.1F)).texOffs(350, 606)
						.addBox(-4.0F, -17.5F, -25.0F, 8.0F, 3.0F, 6.0F, new CubeDeformation(-0.1F)),
				PartPose.offsetAndRotation(0.0F, 8.0F, -8.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition Head_r2 = Head.addOrReplaceChild("Head_r2",
				CubeListBuilder.create().texOffs(364, 653)
						.addBox(-4.2F, -18.8F, -9.9F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(456, 648)
						.addBox(-3.6F, -18.3F, -7.1F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 8.0F, -7.9F, 0.3707F, 0.03F, 0.2905F));

		PartDefinition Head_r3 = Head.addOrReplaceChild("Head_r3",
				CubeListBuilder.create().texOffs(344, 643)
						.addBox(-5.1F, -18.5F, 0.6F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(456, 642)
						.addBox(-3.0F, -17.9F, 0.1F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(318, 653)
						.addBox(1.6F, -16.8F, 0.1F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 8.0F, -5.0F, 0.3707F, -0.03F, -0.2905F));

		PartDefinition Head_r4 = Head.addOrReplaceChild("Head_r4",
				CubeListBuilder.create().texOffs(352, 653).addBox(0.4F, -17.3F, 0.1F, 2.0F, 2.0F, 4.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 8.0F, -4.8F, 0.3707F, -0.03F, -0.2905F));

		PartDefinition Head_r5 = Head.addOrReplaceChild("Head_r5",
				CubeListBuilder.create().texOffs(306, 652)
						.addBox(-3.6F, -16.8F, 0.1F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(440, 642)
						.addBox(-1.0F, -17.9F, 0.1F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(424, 641)
						.addBox(1.1F, -18.5F, 0.6F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 8.0F, -5.0F, 0.3707F, 0.03F, 0.2905F));

		PartDefinition Head_r6 = Head.addOrReplaceChild("Head_r6",
				CubeListBuilder.create().texOffs(294, 652).addBox(-2.4F, -17.3F, 0.1F, 2.0F, 2.0F, 4.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 8.0F, -4.8F, 0.3707F, 0.03F, 0.2905F));

		PartDefinition Head_r7 = Head.addOrReplaceChild("Head_r7",
				CubeListBuilder.create().texOffs(340, 649)
						.addBox(-2.4F, -17.3F, 0.1F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(468, 648)
						.addBox(-3.2F, -17.8F, -3.9F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 8.0F, -7.8F, 0.3707F, 0.03F, 0.2905F));

		PartDefinition Head_r8 = Head.addOrReplaceChild("Head_r8",
				CubeListBuilder.create().texOffs(444, 648)
						.addBox(-3.6F, -16.8F, 0.1F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(360, 647)
						.addBox(-4.4F, -17.3F, -3.9F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(328, 647)
						.addBox(-4.8F, -17.8F, -7.1F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(344, 637)
						.addBox(-1.0F, -17.9F, 0.1F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(460, 636)
						.addBox(-1.8F, -18.4F, -3.9F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(444, 636)
						.addBox(-2.2F, -18.9F, -7.1F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(428, 635)
						.addBox(-2.8F, -19.4F, -9.9F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(412, 635)
						.addBox(-3.6F, -19.9F, -13.9F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(400, 627)
						.addBox(-4.0F, -21.0F, -19.1F, 4.0F, 2.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(396, 635)
						.addBox(1.1F, -18.5F, 0.6F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(380, 635)
						.addBox(0.3F, -19.0F, -3.4F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(364, 635)
						.addBox(-0.1F, -19.5F, -6.6F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(328, 635)
						.addBox(-0.7F, -20.0F, -9.4F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(348, 631)
						.addBox(-1.5F, -20.5F, -13.4F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(328, 627)
						.addBox(-1.9F, -21.6F, -18.6F, 4.0F, 2.0F, 6.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 8.0F, -8.0F, 0.3707F, 0.03F, 0.2905F));

		PartDefinition Head_r9 = Head.addOrReplaceChild("Head_r9",
				CubeListBuilder.create().texOffs(432, 648).addBox(2.4F, -17.3F, -3.9F, 2.0F, 2.0F, 4.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 8.0F, -1.3F, 0.3707F, -0.03F, -0.2905F));

		PartDefinition Head_r10 = Head.addOrReplaceChild("Head_r10",
				CubeListBuilder.create().texOffs(420, 647).addBox(-4.4F, -17.3F, -3.9F, 2.0F, 2.0F, 4.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 8.0F, -1.3F, 0.3707F, 0.03F, 0.2905F));

		PartDefinition Head_r11 = Head.addOrReplaceChild("Head_r11",
				CubeListBuilder.create().texOffs(408, 647).addBox(2.4F, -17.3F, -3.9F, 2.0F, 2.0F, 4.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 8.0F, -3.5F, 0.3707F, -0.03F, -0.2905F));

		PartDefinition Head_r12 = Head.addOrReplaceChild("Head_r12",
				CubeListBuilder.create().texOffs(396, 647).addBox(-4.4F, -17.3F, -3.9F, 2.0F, 2.0F, 4.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 8.0F, -3.5F, 0.3707F, 0.03F, 0.2905F));

		PartDefinition Head_r13 = Head.addOrReplaceChild("Head_r13",
				CubeListBuilder.create().texOffs(384, 647).addBox(2.4F, -17.3F, -3.9F, 2.0F, 2.0F, 4.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 8.0F, -5.4F, 0.3707F, -0.03F, -0.2905F));

		PartDefinition Head_r14 = Head.addOrReplaceChild("Head_r14",
				CubeListBuilder.create().texOffs(372, 647).addBox(-4.4F, -17.3F, -3.9F, 2.0F, 2.0F, 4.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 8.0F, -5.4F, 0.3707F, 0.03F, 0.2905F));

		PartDefinition Head_r15 = Head.addOrReplaceChild("Head_r15",
				CubeListBuilder.create().texOffs(472, 642)
						.addBox(1.6F, -16.8F, 0.1F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(472, 628)
						.addBox(2.4F, -17.3F, -3.9F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(364, 571)
						.addBox(2.8F, -17.8F, -7.1F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(408, 641)
						.addBox(-3.0F, -17.9F, 0.1F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(392, 641)
						.addBox(-2.2F, -18.4F, -3.9F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(376, 641)
						.addBox(-1.8F, -18.9F, -7.1F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(360, 641)
						.addBox(-1.2F, -19.4F, -9.9F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(328, 641)
						.addBox(-0.4F, -19.9F, -13.9F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(420, 627)
						.addBox(0.0F, -21.0F, -19.1F, 4.0F, 2.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(440, 629)
						.addBox(-3.9F, -19.5F, -6.6F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(384, 629)
						.addBox(-4.3F, -19.0F, -3.4F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(368, 629)
						.addBox(-5.1F, -18.5F, 0.6F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(416, 594)
						.addBox(-3.3F, -20.0F, -9.4F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(400, 580)
						.addBox(-2.5F, -20.5F, -13.4F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(348, 623)
						.addBox(-2.1F, -21.6F, -18.6F, 4.0F, 2.0F, 6.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 8.0F, -8.0F, 0.3707F, -0.03F, -0.2905F));

		PartDefinition Head_r16 = Head.addOrReplaceChild("Head_r16",
				CubeListBuilder.create().texOffs(472, 522)
						.addBox(0.4F, -17.3F, 0.1F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(472, 516)
						.addBox(1.2F, -17.8F, -3.9F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 8.0F, -7.8F, 0.3707F, -0.03F, -0.2905F));

		PartDefinition Head_r17 = Head.addOrReplaceChild("Head_r17",
				CubeListBuilder.create().texOffs(472, 510)
						.addBox(1.6F, -18.3F, -7.1F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(472, 504)
						.addBox(2.2F, -18.8F, -9.9F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 8.0F, -7.9F, 0.3707F, -0.03F, -0.2905F));

		PartDefinition Head_r18 = Head.addOrReplaceChild("Head_r18",
				CubeListBuilder.create().texOffs(328, 601)
						.addBox(6.9F, -14.0F, -19.4F, 3.0F, 8.0F, 8.0F, new CubeDeformation(-0.1F)).texOffs(440, 617)
						.addBox(8.4F, -13.0F, -24.4F, 3.0F, 7.0F, 5.0F, new CubeDeformation(-0.1F)).texOffs(416, 600)
						.addBox(6.5F, -15.0F, -11.0F, 3.0F, 9.0F, 8.0F, new CubeDeformation(-0.1F)),
				PartPose.offsetAndRotation(0.0F, 8.0F, -8.0F, 0.0F, 0.3054F, 0.0F));

		PartDefinition Head_r19 = Head.addOrReplaceChild("Head_r19",
				CubeListBuilder.create().texOffs(468, 530)
						.addBox(-11.4F, -13.0F, -24.4F, 3.0F, 7.0F, 5.0F, new CubeDeformation(-0.1F)).texOffs(460, 600)
						.addBox(-9.9F, -14.0F, -19.4F, 3.0F, 8.0F, 8.0F, new CubeDeformation(-0.1F)).texOffs(438, 600)
						.addBox(-9.5F, -15.0F, -11.0F, 3.0F, 9.0F, 8.0F, new CubeDeformation(-0.1F)),
				PartPose.offsetAndRotation(0.0F, 8.0F, -8.0F, 0.0F, -0.3054F, 0.0F));

		PartDefinition Head_r20 = Head.addOrReplaceChild("Head_r20",
				CubeListBuilder.create().texOffs(476, 634)
						.addBox(9.3F, -11.7F, -5.8F, 1.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)).texOffs(368, 623)
						.addBox(9.3F, -11.7F, -9.7F, 1.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 8.0F, -8.0F, 0.0F, 0.3054F, 0.0F));

		PartDefinition Head_r21 = Head.addOrReplaceChild("Head_r21",
				CubeListBuilder.create().texOffs(406, 607)
						.addBox(-10.3F, -11.7F, -9.7F, 1.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)).texOffs(416, 580)
						.addBox(-10.3F, -11.7F, -5.8F, 1.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 8.0F, -8.0F, 0.0F, -0.3054F, 0.0F));

		PartDefinition head_fhler_right = Head.addOrReplaceChild("head_fhler_right", CubeListBuilder.create(),
				PartPose.offset(-3.0F, -5.0F, -33.0F));

		PartDefinition head_fhler_right_r1 = head_fhler_right.addOrReplaceChild("head_fhler_right_r1",
				CubeListBuilder.create().texOffs(436, 586).addBox(-4.2F, -25.9F, -8.7F, 2.0F, 2.0F, 12.0F,
						new CubeDeformation(-0.3F)),
				PartPose.offsetAndRotation(3.0F, 13.0F, 25.0F, 0.3014F, -0.0622F, -0.4004F));

		PartDefinition head_fhler_right_r2 = head_fhler_right.addOrReplaceChild("head_fhler_right_r2",
				CubeListBuilder.create().texOffs(328, 617).addBox(-5.4F, -27.0F, -10.3F, 2.0F, 2.0F, 8.0F,
						new CubeDeformation(-0.1F)),
				PartPose.offsetAndRotation(3.0F, 13.0F, 25.0F, 0.5049F, -0.3321F, -0.5466F));

		PartDefinition head_fhler_right_r3 = head_fhler_right.addOrReplaceChild("head_fhler_right_r3",
				CubeListBuilder.create().texOffs(464, 586).addBox(-5.4F, -28.5F, -4.6F, 2.0F, 2.0F, 8.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(3.0F, 13.0F, 25.0F, 0.9848F, -0.3321F, -0.5466F));

		PartDefinition head_fhler_left = Head.addOrReplaceChild("head_fhler_left", CubeListBuilder.create(),
				PartPose.offset(3.0F, -5.0F, -33.0F));

		PartDefinition head_fhler_left_r1 = head_fhler_left.addOrReplaceChild("head_fhler_left_r1",
				CubeListBuilder.create().texOffs(328, 587).addBox(2.2F, -25.9F, -8.7F, 2.0F, 2.0F, 12.0F,
						new CubeDeformation(-0.3F)),
				PartPose.offsetAndRotation(-3.0F, 13.0F, 25.0F, 0.3014F, 0.0622F, 0.4004F));

		PartDefinition head_fhler_left_r2 = head_fhler_left.addOrReplaceChild("head_fhler_left_r2",
				CubeListBuilder.create().texOffs(420, 617).addBox(3.4F, -27.0F, -10.3F, 2.0F, 2.0F, 8.0F,
						new CubeDeformation(-0.1F)),
				PartPose.offsetAndRotation(-3.0F, 13.0F, 25.0F, 0.5049F, 0.3321F, 0.5466F));

		PartDefinition head_fhler_left_r3 = head_fhler_left.addOrReplaceChild("head_fhler_left_r3",
				CubeListBuilder.create().texOffs(400, 617).addBox(3.4F, -28.5F, -4.6F, 2.0F, 2.0F, 8.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-3.0F, 13.0F, 25.0F, 0.9848F, 0.3321F, 0.5466F));

		PartDefinition unterkiefer = Head.addOrReplaceChild("unterkiefer",
				CubeListBuilder.create().texOffs(378, 607)
						.addBox(-4.0F, -3.0F, -30.0F, 8.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(424, 574)
						.addBox(-5.0F, -3.0F, -24.0F, 10.0F, 4.0F, 8.0F, new CubeDeformation(0.0F)).texOffs(442, 561)
						.addBox(-6.0F, -3.0F, -16.0F, 12.0F, 5.0F, 8.0F, new CubeDeformation(0.0F)).texOffs(376, 566)
						.addBox(-8.0F, -3.0F, -8.0F, 16.0F, 6.0F, 8.0F, new CubeDeformation(0.0F)).texOffs(384, 653)
						.addBox(-3.7F, -6.1F, -29.5F, 2.0F, 4.0F, 2.0F, new CubeDeformation(-0.2F)).texOffs(432, 654)
						.addBox(-3.7F, -4.6F, -27.0F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.2F)).texOffs(436, 654)
						.addBox(-3.7F, -4.6F, -25.0F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.2F)).texOffs(440, 654)
						.addBox(-4.6F, -4.6F, -23.0F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.2F)).texOffs(444, 654)
						.addBox(-4.6F, -4.6F, -18.8F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.2F)).texOffs(448, 654)
						.addBox(-5.2F, -4.6F, -16.8F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.2F)).texOffs(452, 654)
						.addBox(-5.6F, -4.6F, -14.9F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.2F)).texOffs(456, 654)
						.addBox(-5.9F, -4.6F, -12.8F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.2F)).texOffs(460, 654)
						.addBox(-6.2F, -4.6F, -10.1F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.2F)).texOffs(464, 654)
						.addBox(-4.6F, -4.6F, -21.0F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.2F)).texOffs(468, 654)
						.addBox(5.2F, -4.6F, -10.1F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.2F)).texOffs(472, 654)
						.addBox(4.9F, -4.6F, -12.8F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.2F)).texOffs(476, 654)
						.addBox(4.6F, -4.6F, -14.9F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.2F)).texOffs(338, 655)
						.addBox(4.2F, -4.6F, -16.8F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.2F)).texOffs(342, 655)
						.addBox(3.6F, -4.6F, -18.8F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.2F)).texOffs(346, 655)
						.addBox(3.6F, -4.6F, -21.0F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.2F)).texOffs(294, 658)
						.addBox(3.6F, -4.6F, -23.0F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.2F)).texOffs(298, 658)
						.addBox(2.7F, -4.6F, -25.0F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.2F)).texOffs(302, 658)
						.addBox(2.7F, -4.6F, -27.0F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.2F)).texOffs(392, 653)
						.addBox(1.7F, -6.1F, -29.5F, 2.0F, 4.0F, 2.0F, new CubeDeformation(-0.2F)),
				PartPose.offset(0.0F, 5.0F, -6.0F));

		PartDefinition unterkiefer_r1 = unterkiefer.addOrReplaceChild("unterkiefer_r1",
				CubeListBuilder.create().texOffs(350, 615)
						.addBox(-4.0F, 13.5F, -25.0F, 8.0F, 2.0F, 6.0F, new CubeDeformation(-0.1F)).texOffs(356, 598)
						.addBox(-5.0F, 13.3F, -17.0F, 10.0F, 2.0F, 6.0F, new CubeDeformation(-0.1F)).texOffs(400, 586)
						.addBox(-6.0F, 12.8F, -9.0F, 12.0F, 2.0F, 6.0F, new CubeDeformation(-0.1F)),
				PartPose.offsetAndRotation(0.0F, -11.0F, -2.0F, -0.1745F, 0.0F, 0.0F));

		PartDefinition unterkiefer_r2 = unterkiefer.addOrReplaceChild("unterkiefer_r2",
				CubeListBuilder.create().texOffs(378, 616)
						.addBox(6.5F, 8.0F, -11.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(-0.1F)).texOffs(460, 574)
						.addBox(6.9F, 8.0F, -19.4F, 3.0F, 4.0F, 8.0F, new CubeDeformation(-0.1F)).texOffs(424, 566)
						.addBox(8.4F, 8.0F, -24.4F, 3.0F, 3.0F, 5.0F, new CubeDeformation(-0.1F)),
				PartPose.offsetAndRotation(0.0F, -11.0F, -2.0F, 0.0F, 0.3054F, 0.0F));

		PartDefinition unterkiefer_r3 = unterkiefer.addOrReplaceChild("unterkiefer_r3",
				CubeListBuilder.create().texOffs(376, 553)
						.addBox(-9.5F, 8.0F, -11.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(-0.1F)).texOffs(460, 616)
						.addBox(-9.9F, 8.0F, -19.4F, 3.0F, 4.0F, 8.0F, new CubeDeformation(-0.1F)).texOffs(456, 628)
						.addBox(-11.4F, 8.0F, -24.4F, 3.0F, 3.0F, 5.0F, new CubeDeformation(-0.1F)),
				PartPose.offsetAndRotation(0.0F, -11.0F, -2.0F, 0.0F, -0.3054F, 0.0F));

		PartDefinition body = hals.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 0)
				.addBox(-14.0F, -14.0F, -1.0F, 28.0F, 28.0F, 218.0F, new CubeDeformation(0.0F)).texOffs(0, 652)
				.addBox(-68.0F, -11.0F, 115.0F, 15.0F, 17.0F, 132.0F, new CubeDeformation(0.0F)).texOffs(0, 801)
				.addBox(-55.0F, -59.0F, 106.0F, 15.0F, 17.0F, 132.0F, new CubeDeformation(0.0F)).texOffs(882, 873)
				.addBox(-43.0F, 37.0F, 136.0F, 15.0F, 17.0F, 132.0F, new CubeDeformation(0.0F)).texOffs(960, 486)
				.addBox(22.0F, 35.0F, 155.0F, 15.0F, 17.0F, 132.0F, new CubeDeformation(0.0F)).texOffs(588, 873)
				.addBox(34.0F, -54.0F, 122.0F, 15.0F, 17.0F, 132.0F, new CubeDeformation(0.0F)).texOffs(588, 724)
				.addBox(49.0F, -13.0F, 115.0F, 15.0F, 17.0F, 132.0F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, -8.0F, 24.0F));

		PartDefinition body_r1 = body.addOrReplaceChild("body_r1",
				CubeListBuilder.create().texOffs(294, 724).addBox(-9.0F, -27.0F, 23.0F, 15.0F, 17.0F, 132.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-1.0F, 14.0F, -20.0F, 0.0F, 0.3927F, 0.0F));

		PartDefinition body_r2 = body.addOrReplaceChild("body_r2",
				CubeListBuilder.create().texOffs(294, 873).addBox(-9.0F, -22.0F, 23.0F, 15.0F, 17.0F, 132.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(4.0F, 11.0F, -14.0F, 0.3155F, 0.2494F, 0.0804F));

		PartDefinition body_r3 = body.addOrReplaceChild("body_r3",
				CubeListBuilder.create().texOffs(0, 950).addBox(-9.0F, -22.0F, 23.0F, 15.0F, 17.0F, 132.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-1.0F, 17.0F, 13.0F, -0.2704F, 0.2013F, -0.0846F));

		PartDefinition body_r4 = body.addOrReplaceChild("body_r4",
				CubeListBuilder.create().texOffs(882, 724).addBox(-9.0F, -22.0F, 23.0F, 15.0F, 17.0F, 132.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(3.0F, 8.0F, 2.0F, -0.3625F, -0.2368F, 0.1128F));

		PartDefinition body_r5 = body.addOrReplaceChild("body_r5",
				CubeListBuilder.create().texOffs(786, 0).addBox(-9.0F, -22.0F, 23.0F, 15.0F, 17.0F, 132.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(3.0F, 11.0F, -14.0F, 0.3674F, -0.3323F, -0.109F));

		PartDefinition body_r6 = body.addOrReplaceChild("body_r6",
				CubeListBuilder.create().texOffs(492, 0).addBox(-9.0F, -22.0F, 23.0F, 15.0F, 17.0F, 132.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 11.0F, -20.0F, 0.0F, -0.3927F, 0.0F));

		PartDefinition body2 = body.addOrReplaceChild("body2", CubeListBuilder.create().texOffs(0, 488).addBox(-13.0F,
				-13.0F, 109.0F, 26.0F, 26.0F, 138.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 46.0F));

		PartDefinition body3 = body2.addOrReplaceChild("body3", CubeListBuilder.create().texOffs(102, 348)
				.addBox(-12.0F, -12.0F, 195.0F, 24.0F, 24.0F, 116.0F, new CubeDeformation(0.0F)).texOffs(624, 1022)
				.addBox(-7.0F, -4.0F, 47.0F, 12.0F, 12.0F, 700.0F, new CubeDeformation(0.0F)).texOffs(1012, 1410)
				.addBox(-7.0F, -4.0F, -108.0F, 12.0F, 12.0F, 312.0F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, 0.0F, 46.0F));

		PartDefinition body4 = body3.addOrReplaceChild("body4", CubeListBuilder.create().texOffs(530, 292)
				.addBox(-11.0F, -11.0F, 265.0F, 22.0F, 22.0F, 172.0F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, 0.0F, 46.0F));

		PartDefinition body5 = body4.addOrReplaceChild("body5", CubeListBuilder.create().texOffs(502, 504)
				.addBox(-10.0F, -10.0F, 389.0F, 20.0F, 20.0F, 200.0F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, 0.0F, 46.0F));

		PartDefinition body6 = body5.addOrReplaceChild("body6", CubeListBuilder.create().texOffs(492, 149).addBox(-9.0F,
				-9.0F, 542.0F, 18.0F, 18.0F, 75.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 46.0F));

		PartDefinition body6_r1 = body6.addOrReplaceChild("body6_r1",
				CubeListBuilder.create().texOffs(328, 539).addBox(-55.3F, -11.8F, 79.2F, 28.0F, 7.0F, 7.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 8.0F, 519.0F, 0.0F, 0.2618F, 0.0F));

		PartDefinition body6_r2 = body6.addOrReplaceChild("body6_r2",
				CubeListBuilder.create().texOffs(398, 530).addBox(-49.4F, -11.8F, 54.3F, 28.0F, 7.0F, 7.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 8.0F, 526.0F, 0.0F, 0.2618F, 0.0F));

		PartDefinition body6_r3 = body6.addOrReplaceChild("body6_r3",
				CubeListBuilder.create().texOffs(328, 525).addBox(-42.2F, -11.8F, 31.6F, 28.0F, 7.0F, 7.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 8.0F, 532.0F, 0.0F, 0.2618F, 0.0F));

		PartDefinition body6_r4 = body6.addOrReplaceChild("body6_r4",
				CubeListBuilder.create().texOffs(402, 516).addBox(14.2F, -11.8F, 31.6F, 28.0F, 7.0F, 7.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 8.0F, 533.0F, 0.0F, -0.2618F, 0.0F));

		PartDefinition body6_r5 = body6.addOrReplaceChild("body6_r5",
				CubeListBuilder.create().texOffs(402, 502).addBox(21.4F, -11.8F, 54.3F, 28.0F, 7.0F, 7.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 8.0F, 528.0F, 0.0F, -0.2618F, 0.0F));

		PartDefinition body6_r6 = body6.addOrReplaceChild("body6_r6",
				CubeListBuilder.create().texOffs(402, 488).addBox(27.3F, -11.8F, 79.2F, 28.0F, 7.0F, 7.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 8.0F, 521.0F, 0.0F, -0.2618F, 0.0F));

		return LayerDefinition.create(meshdefinition, 2048, 2048);
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay,
			float red, float green, float blue, float alpha) {
		AdultGarg.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}

	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw,
			float headPitch) {
	}
}