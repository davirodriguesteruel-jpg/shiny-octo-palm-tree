// Made with Blockbench 4.12.2
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports

public class ModelGargantuanLeviathanJuvenile<T extends Entity> extends EntityModel<T> {
	// This layer location should be baked with EntityRendererProvider.Context in
	// the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(
			new ResourceLocation("modid", "GargantuanLeviathanJuvenile"), "main");
	private final ModelPart GargantuanLeviathanJuvenile;
	private final ModelPart hals;
	private final ModelPart Head;
	private final ModelPart head_fhler_right;
	private final ModelPart head_fhler_left;
	private final ModelPart unterkiefer;
	private final ModelPart unterkiefer2;
	private final ModelPart left_tentacle_1;
	private final ModelPart left_tentacle;
	private final ModelPart left_tentacle2;
	private final ModelPart left_tentacle3;
	private final ModelPart left_tentacle4;
	private final ModelPart body;
	private final ModelPart body2;
	private final ModelPart body3;
	private final ModelPart body4;
	private final ModelPart body5;
	private final ModelPart body6;
	private final ModelPart bb_main;

	public ModelGargantuanLeviathanJuvenile(ModelPart root) {
		this.GargantuanLeviathanJuvenile = root.getChild("GargantuanLeviathanJuvenile");
		this.hals = this.GargantuanLeviathanJuvenile.getChild("hals");
		this.Head = this.hals.getChild("Head");
		this.head_fhler_right = this.Head.getChild("head_fhler_right");
		this.head_fhler_left = this.Head.getChild("head_fhler_left");
		this.unterkiefer = this.Head.getChild("unterkiefer");
		this.unterkiefer2 = this.unterkiefer.getChild("unterkiefer2");
		this.left_tentacle_1 = this.unterkiefer.getChild("left_tentacle_1");
		this.left_tentacle = this.left_tentacle_1.getChild("left_tentacle");
		this.left_tentacle2 = this.left_tentacle.getChild("left_tentacle2");
		this.left_tentacle3 = this.left_tentacle2.getChild("left_tentacle3");
		this.left_tentacle4 = this.left_tentacle3.getChild("left_tentacle4");
		this.body = this.hals.getChild("body");
		this.body2 = this.body.getChild("body2");
		this.body3 = this.body2.getChild("body3");
		this.body4 = this.body3.getChild("body4");
		this.body5 = this.body4.getChild("body5");
		this.body6 = this.body5.getChild("body6");
		this.bb_main = root.getChild("bb_main");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition GargantuanLeviathanJuvenile = partdefinition.addOrReplaceChild("GargantuanLeviathanJuvenile",
				CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));

		PartDefinition hals = GargantuanLeviathanJuvenile.addOrReplaceChild("hals", CubeListBuilder.create()
				.texOffs(330, 178).addBox(-11.0F, -19.0F, 8.0F, 22.0F, 22.0F, 15.0F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition Head = hals.addOrReplaceChild("Head",
				CubeListBuilder.create().texOffs(140, 197)
						.addBox(-8.0F, -8.0F, -6.0F, 16.0F, 16.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(332, 271)
						.addBox(-8.0F, -8.0F, -14.0F, 16.0F, 10.0F, 8.0F, new CubeDeformation(0.0F)).texOffs(324, 96)
						.addBox(-9.0F, -4.5F, -12.1F, 1.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(362, 99)
						.addBox(8.0F, -4.5F, -12.1F, 1.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(140, 219)
						.addBox(-6.0F, -7.0F, -22.0F, 12.0F, 9.0F, 8.0F, new CubeDeformation(0.0F)).texOffs(96, 267)
						.addBox(-5.0F, -6.0F, -30.0F, 10.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)).texOffs(334, 96)
						.addBox(-4.0F, -5.0F, -36.0F, 8.0F, 7.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(368, 327)
						.addBox(-4.0F, 0.1F, -35.5F, 2.0F, 4.0F, 2.0F, new CubeDeformation(-0.2F)).texOffs(180, 219)
						.addBox(-3.5F, -1.4F, -33.0F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.2F)).texOffs(180, 224)
						.addBox(-3.5F, -1.4F, -31.0F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.2F)).texOffs(180, 229)
						.addBox(-4.4F, -1.4F, -29.0F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.2F)).texOffs(180, 234)
						.addBox(-4.4F, -1.4F, -27.0F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.2F)).texOffs(180, 239)
						.addBox(-4.4F, -1.4F, -24.8F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.2F)).texOffs(180, 244)
						.addBox(-5.0F, -1.4F, -22.8F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.2F)).texOffs(136, 316)
						.addBox(-5.4F, -1.4F, -20.9F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.2F)).texOffs(136, 321)
						.addBox(-5.7F, -1.4F, -18.8F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.2F)).texOffs(64, 356)
						.addBox(-6.0F, -1.4F, -16.1F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.2F)).texOffs(88, 367)
						.addBox(2.0F, 0.1F, -35.5F, 2.0F, 4.0F, 2.0F, new CubeDeformation(-0.2F)).texOffs(68, 356)
						.addBox(2.5F, -1.4F, -33.0F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.2F)).texOffs(72, 356)
						.addBox(2.5F, -1.4F, -31.0F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.2F)).texOffs(364, 321)
						.addBox(3.4F, -1.4F, -29.0F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.2F)).texOffs(12, 366)
						.addBox(3.4F, -1.4F, -27.0F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.2F)).texOffs(368, 333)
						.addBox(3.4F, -1.4F, -24.8F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.2F)).texOffs(368, 338)
						.addBox(4.0F, -1.4F, -22.8F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.2F)).texOffs(368, 343)
						.addBox(4.4F, -1.4F, -20.9F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.2F)).texOffs(368, 348)
						.addBox(4.7F, -1.4F, -18.8F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.2F)).texOffs(368, 353)
						.addBox(5.0F, -1.4F, -16.1F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.2F)),
				PartPose.offset(0.0F, -8.0F, 8.0F));

		PartDefinition Head_r1 = Head.addOrReplaceChild("Head_r1",
				CubeListBuilder.create().texOffs(96, 295)
						.addBox(-6.0F, -16.8F, -9.0F, 12.0F, 3.0F, 6.0F, new CubeDeformation(-0.1F)).texOffs(332, 317)
						.addBox(-5.0F, -17.3F, -17.0F, 10.0F, 3.0F, 6.0F, new CubeDeformation(-0.1F)).texOffs(0, 343)
						.addBox(-4.0F, -17.5F, -25.0F, 8.0F, 3.0F, 6.0F, new CubeDeformation(-0.1F)),
				PartPose.offsetAndRotation(0.0F, 8.0F, -8.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition Head_r2 = Head.addOrReplaceChild("Head_r2",
				CubeListBuilder.create().texOffs(368, 321)
						.addBox(-4.2F, -18.8F, -9.9F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(64, 367)
						.addBox(-3.6F, -18.3F, -7.1F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 8.0F, -7.9F, 0.3707F, 0.03F, 0.2905F));

		PartDefinition Head_r3 = Head.addOrReplaceChild("Head_r3",
				CubeListBuilder.create().texOffs(362, 93)
						.addBox(-5.1F, -18.5F, 0.6F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(48, 362)
						.addBox(-3.0F, -17.9F, 0.1F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(368, 73)
						.addBox(1.6F, -16.8F, 0.1F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 8.0F, -5.0F, 0.3707F, -0.03F, -0.2905F));

		PartDefinition Head_r4 = Head.addOrReplaceChild("Head_r4",
				CubeListBuilder.create().texOffs(368, 79).addBox(0.4F, -17.3F, 0.1F, 2.0F, 2.0F, 4.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 8.0F, -4.8F, 0.3707F, -0.03F, -0.2905F));

		PartDefinition Head_r5 = Head.addOrReplaceChild("Head_r5",
				CubeListBuilder.create().texOffs(368, 67)
						.addBox(-3.6F, -16.8F, 0.1F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(80, 361)
						.addBox(-1.0F, -17.9F, 0.1F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(64, 361)
						.addBox(1.1F, -18.5F, 0.6F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 8.0F, -5.0F, 0.3707F, 0.03F, 0.2905F));

		PartDefinition Head_r6 = Head.addOrReplaceChild("Head_r6",
				CubeListBuilder.create().texOffs(52, 368).addBox(-2.4F, -17.3F, 0.1F, 2.0F, 2.0F, 4.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 8.0F, -4.8F, 0.3707F, 0.03F, 0.2905F));

		PartDefinition Head_r7 = Head.addOrReplaceChild("Head_r7",
				CubeListBuilder.create().texOffs(40, 368)
						.addBox(-2.4F, -17.3F, 0.1F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(76, 367)
						.addBox(-3.2F, -17.8F, -3.9F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 8.0F, -7.8F, 0.3707F, 0.03F, 0.2905F));

		PartDefinition Head_r8 = Head.addOrReplaceChild("Head_r8",
				CubeListBuilder.create().texOffs(366, 30)
						.addBox(-3.6F, -16.8F, 0.1F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(364, 315)
						.addBox(-4.4F, -17.3F, -3.9F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(364, 85)
						.addBox(-4.8F, -17.8F, -7.1F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(356, 169)
						.addBox(-1.0F, -17.9F, 0.1F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(356, 163)
						.addBox(-1.8F, -18.4F, -3.9F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(356, 157)
						.addBox(-2.2F, -18.9F, -7.1F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(356, 151)
						.addBox(-2.8F, -19.4F, -9.9F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(356, 145)
						.addBox(-3.6F, -19.9F, -13.9F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(116, 318)
						.addBox(-4.0F, -21.0F, -19.1F, 4.0F, 2.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(356, 139)
						.addBox(1.1F, -18.5F, 0.6F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(356, 133)
						.addBox(0.3F, -19.0F, -3.4F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(356, 127)
						.addBox(-0.1F, -19.5F, -6.6F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(356, 121)
						.addBox(-0.7F, -20.0F, -9.4F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(356, 115)
						.addBox(-1.5F, -20.5F, -13.4F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(96, 318)
						.addBox(-1.9F, -21.6F, -18.6F, 4.0F, 2.0F, 6.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 8.0F, -8.0F, 0.3707F, 0.03F, 0.2905F));

		PartDefinition Head_r9 = Head.addOrReplaceChild("Head_r9",
				CubeListBuilder.create().texOffs(366, 24).addBox(2.4F, -17.3F, -3.9F, 2.0F, 2.0F, 4.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 8.0F, -1.3F, 0.3707F, -0.03F, -0.2905F));

		PartDefinition Head_r10 = Head.addOrReplaceChild("Head_r10",
				CubeListBuilder.create().texOffs(366, 18).addBox(-4.4F, -17.3F, -3.9F, 2.0F, 2.0F, 4.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 8.0F, -1.3F, 0.3707F, 0.03F, 0.2905F));

		PartDefinition Head_r11 = Head.addOrReplaceChild("Head_r11",
				CubeListBuilder.create().texOffs(366, 12).addBox(2.4F, -17.3F, -3.9F, 2.0F, 2.0F, 4.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 8.0F, -3.5F, 0.3707F, -0.03F, -0.2905F));

		PartDefinition Head_r12 = Head.addOrReplaceChild("Head_r12",
				CubeListBuilder.create().texOffs(366, 6).addBox(-4.4F, -17.3F, -3.9F, 2.0F, 2.0F, 4.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 8.0F, -3.5F, 0.3707F, 0.03F, 0.2905F));

		PartDefinition Head_r13 = Head.addOrReplaceChild("Head_r13",
				CubeListBuilder.create().texOffs(366, 0).addBox(2.4F, -17.3F, -3.9F, 2.0F, 2.0F, 4.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 8.0F, -5.4F, 0.3707F, -0.03F, -0.2905F));

		PartDefinition Head_r14 = Head.addOrReplaceChild("Head_r14",
				CubeListBuilder.create().texOffs(0, 366).addBox(-4.4F, -17.3F, -3.9F, 2.0F, 2.0F, 4.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 8.0F, -5.4F, 0.3707F, 0.03F, 0.2905F));

		PartDefinition Head_r15 = Head.addOrReplaceChild("Head_r15",
				CubeListBuilder.create().texOffs(364, 61)
						.addBox(1.6F, -16.8F, 0.1F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(364, 55)
						.addBox(2.4F, -17.3F, -3.9F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(364, 49)
						.addBox(2.8F, -17.8F, -7.1F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(360, 309)
						.addBox(-3.0F, -17.9F, 0.1F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(360, 303)
						.addBox(-2.2F, -18.4F, -3.9F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(0, 360)
						.addBox(-1.8F, -18.9F, -7.1F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(32, 358)
						.addBox(-1.2F, -19.4F, -9.9F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(16, 358)
						.addBox(-0.4F, -19.9F, -13.9F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(348, 77)
						.addBox(0.0F, -21.0F, -19.1F, 4.0F, 2.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(356, 109)
						.addBox(-3.9F, -19.5F, -6.6F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(48, 356)
						.addBox(-4.3F, -19.0F, -3.4F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(78, 355)
						.addBox(-5.1F, -18.5F, 0.6F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(32, 352)
						.addBox(-3.3F, -20.0F, -9.4F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(16, 352)
						.addBox(-2.5F, -20.5F, -13.4F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(304, 96)
						.addBox(-2.1F, -21.6F, -18.6F, 4.0F, 2.0F, 6.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 8.0F, -8.0F, 0.3707F, -0.03F, -0.2905F));

		PartDefinition Head_r16 = Head.addOrReplaceChild("Head_r16",
				CubeListBuilder.create().texOffs(364, 43)
						.addBox(0.4F, -17.3F, 0.1F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(364, 37)
						.addBox(1.2F, -17.8F, -3.9F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 8.0F, -7.8F, 0.3707F, -0.03F, -0.2905F));

		PartDefinition Head_r17 = Head.addOrReplaceChild("Head_r17",
				CubeListBuilder.create().texOffs(28, 364)
						.addBox(1.6F, -18.3F, -7.1F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(16, 364)
						.addBox(2.2F, -18.8F, -9.9F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 8.0F, -7.9F, 0.3707F, -0.03F, -0.2905F));

		PartDefinition Head_r18 = Head.addOrReplaceChild("Head_r18",
				CubeListBuilder.create().texOffs(334, 159)
						.addBox(6.9F, -14.0F, -19.4F, 3.0F, 8.0F, 8.0F, new CubeDeformation(-0.1F)).texOffs(78, 343)
						.addBox(8.4F, -13.0F, -24.4F, 3.0F, 7.0F, 5.0F, new CubeDeformation(-0.1F)).texOffs(334, 109)
						.addBox(6.5F, -15.0F, -11.0F, 3.0F, 9.0F, 8.0F, new CubeDeformation(-0.1F)),
				PartPose.offsetAndRotation(0.0F, 8.0F, -8.0F, 0.0F, 0.3054F, 0.0F));

		PartDefinition Head_r19 = Head.addOrReplaceChild("Head_r19",
				CubeListBuilder.create().texOffs(124, 304)
						.addBox(-11.4F, -13.0F, -24.4F, 3.0F, 7.0F, 5.0F, new CubeDeformation(-0.1F)).texOffs(334, 143)
						.addBox(-9.9F, -14.0F, -19.4F, 3.0F, 8.0F, 8.0F, new CubeDeformation(-0.1F)).texOffs(334, 126)
						.addBox(-9.5F, -15.0F, -11.0F, 3.0F, 9.0F, 8.0F, new CubeDeformation(-0.1F)),
				PartPose.offsetAndRotation(0.0F, 8.0F, -8.0F, 0.0F, -0.3054F, 0.0F));

		PartDefinition Head_r20 = Head.addOrReplaceChild("Head_r20",
				CubeListBuilder.create().texOffs(132, 285)
						.addBox(9.3F, -11.7F, -5.8F, 1.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)).texOffs(132, 279)
						.addBox(9.3F, -11.7F, -9.7F, 1.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 8.0F, -8.0F, 0.0F, 0.3054F, 0.0F));

		PartDefinition Head_r21 = Head.addOrReplaceChild("Head_r21",
				CubeListBuilder.create().texOffs(132, 273)
						.addBox(-10.3F, -11.7F, -9.7F, 1.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)).texOffs(132, 267)
						.addBox(-10.3F, -11.7F, -5.8F, 1.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 8.0F, -8.0F, 0.0F, -0.3054F, 0.0F));

		PartDefinition head_fhler_right = Head.addOrReplaceChild("head_fhler_right", CubeListBuilder.create(),
				PartPose.offset(-3.0F, -5.0F, -33.0F));

		PartDefinition head_fhler_right_r1 = head_fhler_right.addOrReplaceChild("head_fhler_right_r1",
				CubeListBuilder.create().texOffs(96, 304).addBox(-4.2F, -25.9F, -8.7F, 2.0F, 2.0F, 12.0F,
						new CubeDeformation(-0.3F)),
				PartPose.offsetAndRotation(3.0F, 13.0F, 25.0F, 0.3014F, -0.0622F, -0.4004F));

		PartDefinition head_fhler_right_r2 = head_fhler_right.addOrReplaceChild("head_fhler_right_r2",
				CubeListBuilder.create().texOffs(344, 47).addBox(-5.4F, -27.0F, -10.3F, 2.0F, 2.0F, 8.0F,
						new CubeDeformation(-0.1F)),
				PartPose.offsetAndRotation(3.0F, 13.0F, 25.0F, 0.5049F, -0.3321F, -0.5466F));

		PartDefinition head_fhler_right_r3 = head_fhler_right.addOrReplaceChild("head_fhler_right_r3",
				CubeListBuilder.create().texOffs(344, 37).addBox(-5.4F, -28.5F, -4.6F, 2.0F, 2.0F, 8.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(3.0F, 13.0F, 25.0F, 0.9848F, -0.3321F, -0.5466F));

		PartDefinition head_fhler_left = Head.addOrReplaceChild("head_fhler_left", CubeListBuilder.create(),
				PartPose.offset(3.0F, -5.0F, -33.0F));

		PartDefinition head_fhler_left_r1 = head_fhler_left.addOrReplaceChild("head_fhler_left_r1",
				CubeListBuilder.create().texOffs(332, 303).addBox(2.2F, -25.9F, -8.7F, 2.0F, 2.0F, 12.0F,
						new CubeDeformation(-0.3F)),
				PartPose.offsetAndRotation(-3.0F, 13.0F, 25.0F, 0.3014F, 0.0622F, 0.4004F));

		PartDefinition head_fhler_left_r2 = head_fhler_left.addOrReplaceChild("head_fhler_left_r2",
				CubeListBuilder.create().texOffs(348, 67).addBox(3.4F, -27.0F, -10.3F, 2.0F, 2.0F, 8.0F,
						new CubeDeformation(-0.1F)),
				PartPose.offsetAndRotation(-3.0F, 13.0F, 25.0F, 0.5049F, 0.3321F, 0.5466F));

		PartDefinition head_fhler_left_r3 = head_fhler_left.addOrReplaceChild("head_fhler_left_r3",
				CubeListBuilder.create().texOffs(344, 57).addBox(3.4F, -28.5F, -4.6F, 2.0F, 2.0F, 8.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-3.0F, 13.0F, 25.0F, 0.9848F, 0.3321F, 0.5466F));

		PartDefinition unterkiefer = Head.addOrReplaceChild("unterkiefer",
				CubeListBuilder.create().texOffs(132, 291)
						.addBox(-3.7F, -6.1F, -29.5F, 2.0F, 4.0F, 2.0F, new CubeDeformation(-0.2F)).texOffs(12, 371)
						.addBox(-3.7F, -4.6F, -27.0F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.2F)).texOffs(0, 372)
						.addBox(-3.7F, -4.6F, -25.0F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.2F)).texOffs(4, 372)
						.addBox(-4.6F, -4.6F, -23.0F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.2F)).texOffs(372, 99)
						.addBox(-4.6F, -4.6F, -18.8F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.2F)).texOffs(372, 104)
						.addBox(-5.2F, -4.6F, -16.8F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.2F)).texOffs(372, 109)
						.addBox(-5.6F, -4.6F, -14.9F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.2F)).texOffs(372, 114)
						.addBox(-5.9F, -4.6F, -12.8F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.2F)).texOffs(372, 119)
						.addBox(-6.2F, -4.6F, -10.1F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.2F)).texOffs(8, 372)
						.addBox(-4.6F, -4.6F, -21.0F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.2F)).texOffs(368, 358)
						.addBox(5.2F, -4.6F, -10.1F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.2F)).texOffs(368, 363)
						.addBox(4.9F, -4.6F, -12.8F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.2F)).texOffs(368, 368)
						.addBox(4.6F, -4.6F, -14.9F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.2F)).texOffs(16, 370)
						.addBox(4.2F, -4.6F, -16.8F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.2F)).texOffs(20, 370)
						.addBox(3.6F, -4.6F, -18.8F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.2F)).texOffs(24, 370)
						.addBox(3.6F, -4.6F, -21.0F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.2F)).texOffs(28, 370)
						.addBox(3.6F, -4.6F, -23.0F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.2F)).texOffs(32, 370)
						.addBox(2.7F, -4.6F, -25.0F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.2F)).texOffs(36, 370)
						.addBox(2.7F, -4.6F, -27.0F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.2F)).texOffs(132, 297)
						.addBox(1.7F, -6.1F, -29.5F, 2.0F, 4.0F, 2.0F, new CubeDeformation(-0.2F)),
				PartPose.offset(0.0F, 5.0F, -6.0F));

		PartDefinition unterkiefer2 = unterkiefer.addOrReplaceChild("unterkiefer2",
				CubeListBuilder.create().texOffs(332, 289)
						.addBox(-8.0F, 8.0F, -6.0F, 16.0F, 6.0F, 8.0F, new CubeDeformation(0.0F)).texOffs(140, 236)
						.addBox(-6.0F, 8.0F, -14.0F, 12.0F, 5.0F, 8.0F, new CubeDeformation(0.0F)).texOffs(96, 283)
						.addBox(-5.0F, 8.0F, -22.0F, 10.0F, 4.0F, 8.0F, new CubeDeformation(0.0F)).texOffs(28, 343)
						.addBox(-4.0F, 8.0F, -28.0F, 8.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, -11.0F, -2.0F));

		PartDefinition unterkiefer_r1 = unterkiefer2.addOrReplaceChild("unterkiefer_r1",
				CubeListBuilder.create().texOffs(348, 85)
						.addBox(8.4F, 8.0F, -24.4F, 3.0F, 3.0F, 5.0F, new CubeDeformation(-0.1F)).texOffs(344, 13)
						.addBox(6.9F, 8.0F, -19.4F, 3.0F, 4.0F, 8.0F, new CubeDeformation(-0.1F)).texOffs(344, 0)
						.addBox(6.5F, 8.0F, -11.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(-0.1F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.3054F, 0.0F));

		PartDefinition unterkiefer_r2 = unterkiefer2.addOrReplaceChild("unterkiefer_r2",
				CubeListBuilder.create().texOffs(0, 352)
						.addBox(-11.4F, 8.0F, -24.4F, 3.0F, 3.0F, 5.0F, new CubeDeformation(-0.1F)).texOffs(344, 25)
						.addBox(-9.9F, 8.0F, -19.4F, 3.0F, 4.0F, 8.0F, new CubeDeformation(-0.1F)).texOffs(56, 343)
						.addBox(-9.5F, 8.0F, -11.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(-0.1F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -0.3054F, 0.0F));

		PartDefinition unterkiefer_r3 = unterkiefer2.addOrReplaceChild("unterkiefer_r3",
				CubeListBuilder.create().texOffs(276, 96)
						.addBox(-4.0F, 13.5F, -25.0F, 8.0F, 2.0F, 6.0F, new CubeDeformation(-0.1F)).texOffs(244, 96)
						.addBox(-5.0F, 13.3F, -17.0F, 10.0F, 2.0F, 6.0F, new CubeDeformation(-0.1F)).texOffs(208, 96)
						.addBox(-6.0F, 12.8F, -9.0F, 12.0F, 2.0F, 6.0F, new CubeDeformation(-0.1F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.1745F, 0.0F, 0.0F));

		PartDefinition left_tentacle_1 = unterkiefer.addOrReplaceChild("left_tentacle_1", CubeListBuilder.create(),
				PartPose.offsetAndRotation(7.6F, -13.0F, 14.4F, 0.0F, -0.48F, 0.0F));

		PartDefinition left_tentacle = left_tentacle_1.addOrReplaceChild("left_tentacle", CubeListBuilder.create(),
				PartPose.offset(9.4F, -9.3F, 0.0F));

		PartDefinition left_tentacle2 = left_tentacle.addOrReplaceChild("left_tentacle2", CubeListBuilder.create(),
				PartPose.offset(10.0F, -10.0F, 0.0F));

		PartDefinition left_tentacle3 = left_tentacle2.addOrReplaceChild("left_tentacle3", CubeListBuilder.create(),
				PartPose.offset(11.9F, -12.0F, 0.0F));

		PartDefinition left_tentacle4 = left_tentacle3.addOrReplaceChild("left_tentacle4", CubeListBuilder.create(),
				PartPose.offset(12.0F, -12.0F, 0.0F));

		PartDefinition body = hals.addOrReplaceChild("body", CubeListBuilder.create().texOffs(186, 104).addBox(-14.0F,
				-14.0F, -1.0F, 28.0F, 28.0F, 46.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -8.0F, 24.0F));

		PartDefinition body2 = body.addOrReplaceChild("body2", CubeListBuilder.create().texOffs(186, 178).addBox(-13.0F,
				-13.0F, -1.0F, 26.0F, 26.0F, 46.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 46.0F));

		PartDefinition body3 = body2.addOrReplaceChild("body3", CubeListBuilder.create().texOffs(0, 197).addBox(-12.0F,
				-12.0F, -1.0F, 24.0F, 24.0F, 46.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 46.0F));

		PartDefinition body4 = body3.addOrReplaceChild("body4", CubeListBuilder.create().texOffs(208, 0).addBox(-11.0F,
				-11.0F, -1.0F, 22.0F, 22.0F, 46.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 46.0F));

		PartDefinition body5 = body4.addOrReplaceChild("body5", CubeListBuilder.create().texOffs(0, 0).addBox(-10.0F,
				-10.0F, -1.0F, 20.0F, 20.0F, 84.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 46.0F));

		PartDefinition body6 = body5.addOrReplaceChild("body6", CubeListBuilder.create().texOffs(0, 104).addBox(-9.0F,
				-9.0F, 33.0F, 18.0F, 18.0F, 75.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 46.0F));

		PartDefinition body6_r1 = body6
				.addOrReplaceChild("body6_r1",
						CubeListBuilder.create().texOffs(330, 229).addBox(-55.3F, -11.8F, 79.2F, 28.0F, 7.0F, 7.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 8.0F, 10.0F, 0.0F, 0.2618F, 0.0F));

		PartDefinition body6_r2 = body6
				.addOrReplaceChild("body6_r2",
						CubeListBuilder.create().texOffs(330, 215).addBox(-49.4F, -11.8F, 54.3F, 28.0F, 7.0F, 7.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 8.0F, 20.0F, 0.0F, 0.2618F, 0.0F));

		PartDefinition body7_r1 = body6
				.addOrReplaceChild("body7_r1",
						CubeListBuilder.create().texOffs(332, 243).addBox(-42.2F, -11.8F, 31.6F, 28.0F, 7.0F, 7.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 8.0F, 11.0F, 0.0F, 0.2618F, 0.0F));

		PartDefinition body7_r2 = body6.addOrReplaceChild("body7_r2",
				CubeListBuilder.create().texOffs(332, 257).addBox(14.2F, -11.8F, 31.6F, 28.0F, 7.0F, 7.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 8.0F, 14.0F, 0.0F, -0.2618F, 0.0F));

		PartDefinition body6_r3 = body6
				.addOrReplaceChild("body6_r3",
						CubeListBuilder.create().texOffs(278, 82).addBox(-42.2F, -11.8F, 31.6F, 28.0F, 7.0F, 7.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 8.0F, 28.0F, 0.0F, 0.2618F, 0.0F));

		PartDefinition body6_r4 = body6.addOrReplaceChild("body6_r4",
				CubeListBuilder.create().texOffs(278, 68).addBox(14.2F, -11.8F, 31.6F, 28.0F, 7.0F, 7.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 8.0F, 31.0F, 0.0F, -0.2618F, 0.0F));

		PartDefinition body6_r5 = body6.addOrReplaceChild("body6_r5",
				CubeListBuilder.create().texOffs(208, 82).addBox(21.4F, -11.8F, 54.3F, 28.0F, 7.0F, 7.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 8.0F, 23.0F, 0.0F, -0.2618F, 0.0F));

		PartDefinition body6_r6 = body6.addOrReplaceChild("body6_r6",
				CubeListBuilder.create().texOffs(208, 68).addBox(27.3F, -11.8F, 79.2F, 28.0F, 7.0F, 7.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 8.0F, 10.0F, 0.0F, -0.2618F, 0.0F));

		PartDefinition bb_main = partdefinition.addOrReplaceChild("bb_main", CubeListBuilder.create(),
				PartPose.offset(0.0F, 24.0F, 0.0F));

		PartDefinition cube_r1 = bb_main.addOrReplaceChild("cube_r1",
				CubeListBuilder.create().texOffs(144, 326).addBox(-1.0F, -64.0F, -4.0F, 12.0F, 64.0F, 12.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-38.0F, -7.0F, 75.0F, -1.5708F, 0.0F, 0.0F));

		PartDefinition cube_r2 = bb_main.addOrReplaceChild("cube_r2",
				CubeListBuilder.create().texOffs(96, 326).addBox(-1.0F, -64.0F, -4.0F, 12.0F, 64.0F, 12.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-14.0F, -7.0F, 21.0F, -1.5708F, -0.3927F, 0.0F));

		PartDefinition cube_r3 = bb_main.addOrReplaceChild("cube_r3",
				CubeListBuilder.create().texOffs(284, 250).addBox(-1.0F, -64.0F, -4.0F, 12.0F, 64.0F, 12.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(27.0F, -7.0F, 78.0F, -1.5708F, 0.0F, 0.0F));

		PartDefinition cube_r4 = bb_main.addOrReplaceChild("cube_r4",
				CubeListBuilder.create().texOffs(48, 267).addBox(-1.0F, -64.0F, -4.0F, 12.0F, 64.0F, 12.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(4.0F, -7.0F, 24.0F, -1.5708F, 0.3927F, 0.0F));

		PartDefinition cube_r5 = bb_main.addOrReplaceChild("cube_r5",
				CubeListBuilder.create().texOffs(0, 267).addBox(-1.0F, -64.0F, -4.0F, 12.0F, 64.0F, 12.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(10.0F, 19.0F, 81.0F, -1.5708F, 0.0F, 0.0F));

		PartDefinition cube_r6 = bb_main.addOrReplaceChild("cube_r6",
				CubeListBuilder.create().texOffs(324, 326).addBox(-1.0F, -68.0F, -1.0F, 12.0F, 68.0F, 10.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(11.0F, 27.0F, 83.0F, 1.2385F, 0.0207F, -0.3309F));

		PartDefinition cube_r7 = bb_main.addOrReplaceChild("cube_r7",
				CubeListBuilder.create().texOffs(280, 326).addBox(-1.0F, -68.0F, -1.0F, 12.0F, 68.0F, 10.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-27.0F, 24.0F, 83.0F, 1.13F, -0.0195F, 0.4461F));

		PartDefinition cube_r8 = bb_main.addOrReplaceChild("cube_r8",
				CubeListBuilder.create().texOffs(236, 250).addBox(-1.0F, -64.0F, -4.0F, 12.0F, 64.0F, 12.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-26.0F, 19.0F, 81.0F, -1.5708F, 0.0F, 0.0F));

		PartDefinition cube_r9 = bb_main.addOrReplaceChild("cube_r9",
				CubeListBuilder.create().texOffs(188, 250).addBox(-1.0F, -64.0F, -4.0F, 12.0F, 64.0F, 12.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-24.0F, -40.0F, 73.0F, -1.5708F, 0.0F, 0.0F));

		PartDefinition cube_r10 = bb_main.addOrReplaceChild("cube_r10",
				CubeListBuilder.create().texOffs(236, 326).addBox(-1.0F, -68.0F, -1.0F, 12.0F, 68.0F, 10.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-12.0F, -7.0F, 20.0F, -1.0441F, 0.1321F, -0.6332F));

		PartDefinition cube_r11 = bb_main.addOrReplaceChild("cube_r11",
				CubeListBuilder.create().texOffs(140, 250).addBox(-1.0F, -64.0F, -4.0F, 12.0F, 64.0F, 12.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(15.0F, -38.0F, 79.0F, -1.5708F, 0.0F, 0.0F));

		PartDefinition cube_r12 = bb_main.addOrReplaceChild("cube_r12",
				CubeListBuilder.create().texOffs(192, 326).addBox(-1.0F, -68.0F, -1.0F, 12.0F, 68.0F, 10.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(2.0F, -19.0F, 20.0F, -1.1345F, 0.0F, 0.6109F));

		return LayerDefinition.create(meshdefinition, 512, 512);
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay,
			float red, float green, float blue, float alpha) {
		GargantuanLeviathanJuvenile.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue,
				alpha);
		bb_main.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}

	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw,
			float headPitch) {
	}
}