// Made with Blockbench 4.12.5
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports

public class ModelBewilderbeast<T extends Entity> extends EntityModel<T> {
	// This layer location should be baked with EntityRendererProvider.Context in
	// the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(
			new ResourceLocation("modid", "bewilderbeast"), "main");
	private final ModelPart bb_main;

	public ModelBewilderbeast(ModelPart root) {
		this.bb_main = root.getChild("bb_main");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition bb_main = partdefinition.addOrReplaceChild("bb_main",
				CubeListBuilder.create().texOffs(148, 112)
						.addBox(-10.0F, -43.0F, -44.0F, 18.0F, 13.0F, 17.0F, new CubeDeformation(0.0F)).texOffs(0, 174)
						.addBox(8.0F, -37.0F, -45.0F, 8.0F, 8.0F, 13.0F, new CubeDeformation(0.0F)).texOffs(108, 179)
						.addBox(-18.0F, -37.0F, -45.0F, 8.0F, 8.0F, 13.0F, new CubeDeformation(0.0F)).texOffs(0, 0)
						.addBox(-14.0F, -42.0F, -27.0F, 27.0F, 17.0F, 48.0F, new CubeDeformation(0.0F)).texOffs(148, 65)
						.addBox(-14.0F, -25.0F, -22.0F, 27.0F, 4.0F, 43.0F, new CubeDeformation(0.0F)).texOffs(82, 200)
						.addBox(4.0F, -21.0F, -20.0F, 9.0F, 9.0F, 11.0F, new CubeDeformation(0.0F)).texOffs(204, 47)
						.addBox(4.0F, -5.0F, -21.0F, 9.0F, 4.0F, 11.0F, new CubeDeformation(0.0F)).texOffs(122, 216)
						.addBox(-14.0F, -5.0F, -21.0F, 9.0F, 4.0F, 11.0F, new CubeDeformation(0.0F)).texOffs(176, 200)
						.addBox(-14.0F, -21.0F, -20.0F, 9.0F, 9.0F, 11.0F, new CubeDeformation(0.0F)).texOffs(204, 27)
						.addBox(-14.0F, -21.0F, 10.0F, 9.0F, 9.0F, 11.0F, new CubeDeformation(0.0F)).texOffs(216, 179)
						.addBox(-14.0F, -5.0F, 9.0F, 9.0F, 4.0F, 11.0F, new CubeDeformation(0.0F)).texOffs(216, 194)
						.addBox(4.0F, -5.0F, 9.0F, 9.0F, 4.0F, 11.0F, new CubeDeformation(0.0F)).texOffs(40, 208)
						.addBox(4.0F, -21.0F, 10.0F, 9.0F, 9.0F, 11.0F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, 24.0F, 0.0F));

		PartDefinition cube_r1 = bb_main.addOrReplaceChild("cube_r1",
				CubeListBuilder.create().texOffs(54, 169).addBox(-6.0F, -6.0F, -8.0F, 9.0F, 0.0F, 18.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(4.0F, -42.0F, 34.0F, 0.3927F, 0.0F, 3.1416F));

		PartDefinition cube_r2 = bb_main.addOrReplaceChild("cube_r2",
				CubeListBuilder.create().texOffs(54, 169).addBox(-6.0F, -6.0F, -8.0F, 9.0F, 0.0F, 18.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-6.0F, -33.0F, 29.0F, -0.3927F, 0.0F, 0.0F));

		PartDefinition cube_r3 = bb_main.addOrReplaceChild("cube_r3",
				CubeListBuilder.create().texOffs(54, 169).addBox(-6.0F, -6.0F, -8.0F, 9.0F, 0.0F, 18.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(4.0F, -36.0F, 50.0F, 0.3927F, 0.0F, 3.1416F));

		PartDefinition cube_r4 = bb_main.addOrReplaceChild("cube_r4",
				CubeListBuilder.create().texOffs(54, 169).addBox(-6.0F, -6.0F, -8.0F, 9.0F, 0.0F, 18.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-6.0F, -27.0F, 45.0F, -0.3927F, 0.0F, 0.0F));

		PartDefinition cube_r5 = bb_main.addOrReplaceChild("cube_r5",
				CubeListBuilder.create().texOffs(54, 169).addBox(-6.0F, -6.0F, -8.0F, 9.0F, 0.0F, 18.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(3.0F, -29.0F, 65.0F, 0.7854F, 0.0F, 3.1416F));

		PartDefinition cube_r6 = bb_main.addOrReplaceChild("cube_r6",
				CubeListBuilder.create().texOffs(54, 169).addBox(-6.0F, -6.0F, -8.0F, 9.0F, 0.0F, 18.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-7.0F, -20.0F, 57.0F, -0.7854F, 0.0F, 0.0F));

		PartDefinition cube_r7 = bb_main.addOrReplaceChild("cube_r7",
				CubeListBuilder.create().texOffs(60, 175).addBox(-6.0F, -6.0F, -8.0F, 9.0F, 0.0F, 12.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(3.0F, -12.0F, 21.0F, -1.5708F, 1.5708F, 0.0F));

		PartDefinition cube_r8 = bb_main.addOrReplaceChild("cube_r8",
				CubeListBuilder.create().texOffs(60, 175).addBox(-6.0F, -6.0F, -8.0F, 9.0F, 0.0F, 12.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-15.0F, -12.0F, 21.0F, -1.5708F, 1.5708F, 0.0F));

		PartDefinition cube_r9 = bb_main.addOrReplaceChild("cube_r9",
				CubeListBuilder.create().texOffs(60, 175).addBox(-6.0F, -6.0F, -8.0F, 9.0F, 0.0F, 12.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(3.0F, -12.0F, -9.0F, -1.5708F, 1.5708F, 0.0F));

		PartDefinition cube_r10 = bb_main.addOrReplaceChild("cube_r10",
				CubeListBuilder.create().texOffs(60, 175).addBox(-6.0F, -6.0F, -8.0F, 9.0F, 0.0F, 12.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-15.0F, -12.0F, -9.0F, -1.5708F, 1.5708F, 0.0F));

		PartDefinition cube_r11 = bb_main.addOrReplaceChild("cube_r11",
				CubeListBuilder.create().texOffs(221, 115).addBox(4.0F, -7.0F, 30.0F, 3.0F, 14.0F, 3.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-7.0F, -37.0F, 33.0F, -0.3491F, 0.0F, 0.0F));

		PartDefinition cube_r12 = bb_main.addOrReplaceChild("cube_r12",
				CubeListBuilder.create().texOffs(221, 115).addBox(4.0F, -7.0F, 30.0F, 3.0F, 14.0F, 3.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-7.0F, -43.0F, 20.0F, -0.3491F, 0.0F, 0.0F));

		PartDefinition cube_r13 = bb_main.addOrReplaceChild("cube_r13",
				CubeListBuilder.create().texOffs(221, 115).addBox(4.0F, -7.0F, 30.0F, 3.0F, 14.0F, 3.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-7.0F, -48.0F, 10.0F, -0.3491F, 0.0F, 0.0F));

		PartDefinition cube_r14 = bb_main.addOrReplaceChild("cube_r14",
				CubeListBuilder.create().texOffs(221, 115).addBox(4.0F, -7.0F, 30.0F, 3.0F, 14.0F, 3.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-8.0F, -52.0F, 1.0F, -0.3491F, 0.0F, 0.0F));

		PartDefinition cube_r15 = bb_main.addOrReplaceChild("cube_r15",
				CubeListBuilder.create().texOffs(108, 262).mirror()
						.addBox(0.0F, 13.0F, -8.0F, 3.0F, 7.0F, 4.0F, new CubeDeformation(0.0F)).mirror(false),
				PartPose.offsetAndRotation(-14.0F, -36.0F, 75.0F, -0.6981F, -0.48F, 0.0F));

		PartDefinition cube_r16 = bb_main.addOrReplaceChild("cube_r16",
				CubeListBuilder.create().texOffs(108, 262).mirror()
						.addBox(0.0F, 13.0F, -8.0F, 3.0F, 7.0F, 4.0F, new CubeDeformation(0.0F)).mirror(false),
				PartPose.offsetAndRotation(-15.0F, -43.0F, 63.0F, -0.6981F, -0.48F, 0.0F));

		PartDefinition cube_r17 = bb_main.addOrReplaceChild("cube_r17",
				CubeListBuilder.create().texOffs(108, 262).mirror()
						.addBox(0.0F, 13.0F, -8.0F, 3.0F, 7.0F, 4.0F, new CubeDeformation(0.0F)).mirror(false),
				PartPose.offsetAndRotation(-16.0F, -50.0F, 42.0F, -0.6981F, -0.48F, 0.0F));

		PartDefinition cube_r18 = bb_main.addOrReplaceChild("cube_r18",
				CubeListBuilder.create().texOffs(108, 262).addBox(-3.0F, 13.0F, -8.0F, 3.0F, 7.0F, 4.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(11.0F, -36.0F, 75.0F, -0.6981F, 0.48F, 0.0F));

		PartDefinition cube_r19 = bb_main.addOrReplaceChild("cube_r19",
				CubeListBuilder.create().texOffs(108, 262).addBox(-3.0F, 13.0F, -8.0F, 3.0F, 7.0F, 4.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(12.0F, -44.0F, 63.0F, -0.6981F, 0.48F, 0.0F));

		PartDefinition cube_r20 = bb_main.addOrReplaceChild("cube_r20",
				CubeListBuilder.create().texOffs(108, 262).addBox(-3.0F, 13.0F, -8.0F, 3.0F, 7.0F, 4.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(12.0F, -50.0F, 42.0F, -0.6981F, 0.48F, 0.0F));

		PartDefinition cube_r21 = bb_main.addOrReplaceChild("cube_r21",
				CubeListBuilder.create().texOffs(0, 108).mirror()
						.addBox(-10.0F, -10.0F, -8.0F, 26.0F, 0.0F, 43.0F, new CubeDeformation(0.0F)).mirror(false),
				PartPose.offsetAndRotation(26.0F, -40.0F, -19.0F, 0.0F, 0.0F, -0.7854F));

		PartDefinition cube_r22 = bb_main.addOrReplaceChild("cube_r22",
				CubeListBuilder.create().texOffs(14, 235).mirror()
						.addBox(0.0F, -18.0F, -8.0F, 3.0F, 7.0F, 4.0F, new CubeDeformation(0.0F)).mirror(false),
				PartPose.offsetAndRotation(-7.0F, -37.0F, -45.0F, -3.0543F, 0.0F, 0.0873F));

		PartDefinition cube_r23 = bb_main.addOrReplaceChild("cube_r23",
				CubeListBuilder.create().texOffs(14, 235).addBox(-3.0F, -18.0F, -8.0F, 3.0F, 7.0F, 4.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, -37.0F, -45.0F, -3.0543F, 0.0F, 0.0F));

		PartDefinition cube_r24 = bb_main.addOrReplaceChild("cube_r24",
				CubeListBuilder.create().texOffs(14, 235).addBox(-3.0F, -18.0F, -8.0F, 3.0F, 7.0F, 4.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(5.0F, -37.0F, -45.0F, -3.0543F, 0.0F, -0.0873F));

		PartDefinition cube_r25 = bb_main.addOrReplaceChild("cube_r25",
				CubeListBuilder.create().texOffs(322, 226).addBox(-13.0F, 2.0F, 30.0F, 18.0F, 5.0F, 17.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(3.0F, -28.0F, -74.0F, 0.0873F, 0.0F, 0.0F));

		PartDefinition cube_r26 = bb_main.addOrReplaceChild("cube_r26",
				CubeListBuilder.create().texOffs(348, 134).mirror()
						.addBox(-10.0F, -10.0F, 8.0F, 7.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false),
				PartPose.offsetAndRotation(-1.0F, -30.0F, -53.0F, 0.0F, 0.0F, 0.1745F));

		PartDefinition cube_r27 = bb_main.addOrReplaceChild("cube_r27",
				CubeListBuilder.create().texOffs(348, 134).addBox(3.0F, -10.0F, 8.0F, 7.0F, 2.0F, 1.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-2.0F, -30.0F, -53.0F, 0.0F, 0.0F, -0.1745F));

		PartDefinition cube_r28 = bb_main.addOrReplaceChild("cube_r28",
				CubeListBuilder.create().texOffs(122, 262).addBox(0.0F, 2.0F, -8.0F, 3.0F, 18.0F, 4.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-18.0F, -50.0F, -2.0F, -0.6981F, -0.48F, 0.0F));

		PartDefinition cube_r29 = bb_main.addOrReplaceChild("cube_r29",
				CubeListBuilder.create().texOffs(54, 169)
						.addBox(-6.0F, -6.0F, -8.0F, 9.0F, 0.0F, 18.0F, new CubeDeformation(0.0F)).texOffs(54, 151)
						.addBox(12.0F, -6.0F, -8.0F, 9.0F, 0.0F, 18.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-9.0F, -10.0F, 68.0F, -0.7854F, 0.0F, 0.0F));

		PartDefinition cube_r30 = bb_main.addOrReplaceChild("cube_r30",
				CubeListBuilder.create().texOffs(150, 27).addBox(-6.0F, -6.0F, -8.0F, 9.0F, 6.0F, 18.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, -11.0F, 70.0F, -0.7854F, 0.0F, 0.0F));

		PartDefinition cube_r31 = bb_main.addOrReplaceChild("cube_r31",
				CubeListBuilder.create().texOffs(0, 151).addBox(-8.0F, -7.0F, -8.0F, 11.0F, 7.0F, 16.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(1.0F, -20.0F, 58.0F, -0.6545F, 0.0F, 0.0F));

		PartDefinition cube_r32 = bb_main.addOrReplaceChild("cube_r32",
				CubeListBuilder.create().texOffs(66, 259).addBox(-3.0F, -12.0F, -8.0F, 3.0F, 20.0F, 4.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(10.0F, -41.0F, -25.0F, -0.6981F, 0.2618F, 0.3927F));

		PartDefinition cube_r33 = bb_main.addOrReplaceChild("cube_r33",
				CubeListBuilder.create().texOffs(150, 0).addBox(-10.0F, -9.0F, -8.0F, 13.0F, 9.0F, 18.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(2.0F, -25.0F, 45.0F, -0.3491F, 0.0F, 0.0F));

		PartDefinition cube_r34 = bb_main.addOrReplaceChild("cube_r34",
				CubeListBuilder.create().texOffs(148, 147).addBox(-12.0F, -10.0F, -8.0F, 15.0F, 11.0F, 21.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(3.0F, -30.0F, 26.0F, -0.2182F, 0.0F, 0.0F));

		PartDefinition cube_r35 = bb_main.addOrReplaceChild("cube_r35",
				CubeListBuilder.create().texOffs(0, 195).addBox(1.0F, -9.0F, -8.0F, 9.0F, 10.0F, 11.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(3.0F, -4.0F, 17.0F, -0.1292F, 0.0F, 0.0F));

		PartDefinition cube_r36 = bb_main.addOrReplaceChild("cube_r36",
				CubeListBuilder.create().texOffs(42, 187).addBox(1.0F, -9.0F, -8.0F, 9.0F, 10.0F, 11.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-15.0F, -4.0F, 17.0F, -0.1309F, 0.0F, 0.0F));

		PartDefinition cube_r37 = bb_main.addOrReplaceChild("cube_r37",
				CubeListBuilder.create().texOffs(176, 179)
						.addBox(1.0F, -9.0F, -8.0F, 9.0F, 10.0F, 11.0F, new CubeDeformation(0.0F)).texOffs(108, 151)
						.addBox(19.0F, -9.0F, -8.0F, 9.0F, 10.0F, 11.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-15.0F, -4.0F, -13.0F, -0.1309F, 0.0F, 0.0F));

		PartDefinition cube_r38 = bb_main.addOrReplaceChild("cube_r38",
				CubeListBuilder.create().texOffs(0, 108).addBox(-16.0F, -10.0F, -8.0F, 26.0F, 0.0F, 43.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-26.0F, -40.0F, -19.0F, 0.0F, 0.0F, 0.7854F));

		PartDefinition cube_r39 = bb_main.addOrReplaceChild("cube_r39",
				CubeListBuilder.create().texOffs(136, 262).addBox(0.0F, 2.0F, -8.0F, 3.0F, 18.0F, 4.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-17.0F, -50.0F, 23.0F, -0.6981F, -0.48F, 0.0F));

		PartDefinition cube_r40 = bb_main.addOrReplaceChild("cube_r40",
				CubeListBuilder.create().texOffs(122, 262).addBox(0.0F, 2.0F, -8.0F, 3.0F, 18.0F, 4.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-18.0F, -50.0F, 12.0F, -0.6981F, -0.48F, 0.0F));

		PartDefinition cube_r41 = bb_main.addOrReplaceChild("cube_r41",
				CubeListBuilder.create().texOffs(108, 262).addBox(-3.0F, 2.0F, -8.0F, 3.0F, 18.0F, 4.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(18.0F, -50.0F, 23.0F, -0.6981F, 0.48F, 0.0F));

		PartDefinition cube_r42 = bb_main.addOrReplaceChild("cube_r42",
				CubeListBuilder.create().texOffs(28, 262).addBox(-3.0F, 2.0F, -8.0F, 3.0F, 18.0F, 4.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(18.0F, -50.0F, 12.0F, -0.6981F, 0.48F, 0.0F));

		PartDefinition cube_r43 = bb_main.addOrReplaceChild("cube_r43",
				CubeListBuilder.create().texOffs(38, 228).addBox(-3.0F, -10.0F, -8.0F, 3.0F, 30.0F, 4.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(13.0F, -58.0F, -11.0F, -0.6981F, 0.48F, 0.0F));

		PartDefinition cube_r44 = bb_main.addOrReplaceChild("cube_r44",
				CubeListBuilder.create().texOffs(218, 112).addBox(4.0F, -17.0F, 30.0F, 5.0F, 24.0F, 6.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-8.0F, -52.0F, -21.0F, -0.3491F, 0.0F, 0.0F));

		PartDefinition cube_r45 = bb_main.addOrReplaceChild("cube_r45",
				CubeListBuilder.create().texOffs(150, 179).addBox(3.0F, -24.0F, 30.0F, 7.0F, 31.0F, 6.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-7.0F, -56.0F, -31.0F, -0.3491F, 0.0F, 0.0F));

		PartDefinition cube_r46 = bb_main.addOrReplaceChild("cube_r46",
				CubeListBuilder.create().texOffs(216, 209).addBox(4.0F, -17.0F, 30.0F, 5.0F, 24.0F, 6.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-6.0F, -56.0F, -43.0F, -0.3491F, 0.0F, 0.0F));

		PartDefinition cube_r47 = bb_main.addOrReplaceChild("cube_r47",
				CubeListBuilder.create().texOffs(256, 164).addBox(-3.0F, -14.0F, -8.0F, 3.0F, 22.0F, 4.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(3.0F, -45.0F, -25.0F, -0.6981F, 0.0436F, 0.0F));

		PartDefinition cube_r48 = bb_main.addOrReplaceChild("cube_r48",
				CubeListBuilder.create().texOffs(94, 237).addBox(-3.0F, -18.0F, -8.0F, 3.0F, 26.0F, 4.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(6.0F, -45.0F, -25.0F, -0.6981F, 0.2618F, 0.0F));

		PartDefinition cube_r49 = bb_main.addOrReplaceChild("cube_r49",
				CubeListBuilder.create().texOffs(244, 19).addBox(0.0F, -15.0F, -8.0F, 3.0F, 23.0F, 4.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-11.0F, -45.0F, -25.0F, -0.6981F, -0.2618F, 0.0F));

		PartDefinition cube_r50 = bb_main.addOrReplaceChild("cube_r50",
				CubeListBuilder.create().texOffs(184, 254).addBox(0.0F, -14.0F, -8.0F, 3.0F, 22.0F, 4.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.0F, -45.0F, -25.0F, -0.6981F, -0.0436F, 0.0F));

		PartDefinition cube_r51 = bb_main.addOrReplaceChild("cube_r51",
				CubeListBuilder.create().texOffs(0, 235).addBox(0.0F, -10.0F, -8.0F, 3.0F, 27.0F, 4.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-8.0F, -52.0F, -18.0F, -0.6981F, -0.0436F, 0.0F));

		PartDefinition cube_r52 = bb_main.addOrReplaceChild("cube_r52",
				CubeListBuilder.create().texOffs(142, 231).addBox(0.0F, -10.0F, -8.0F, 3.0F, 27.0F, 4.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-17.0F, -52.0F, -18.0F, -0.6981F, -0.3491F, -0.1745F));

		PartDefinition cube_r53 = bb_main.addOrReplaceChild("cube_r53",
				CubeListBuilder.create().texOffs(190, 220).addBox(-3.0F, -10.0F, -8.0F, 3.0F, 30.0F, 4.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(14.0F, -52.0F, -18.0F, -0.6981F, 0.48F, 0.1745F));

		PartDefinition cube_r54 = bb_main.addOrReplaceChild("cube_r54",
				CubeListBuilder.create().texOffs(238, 238).addBox(-3.0F, -10.0F, -8.0F, 3.0F, 25.0F, 4.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, -58.0F, -11.0F, -0.6981F, -0.0436F, 0.0F));

		PartDefinition cube_r55 = bb_main.addOrReplaceChild("cube_r55",
				CubeListBuilder.create().texOffs(260, 262).addBox(-3.0F, 2.0F, -8.0F, 3.0F, 18.0F, 4.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(18.0F, -50.0F, -2.0F, -0.6981F, 0.48F, 0.0F));

		PartDefinition cube_r56 = bb_main.addOrReplaceChild("cube_r56",
				CubeListBuilder.create().texOffs(128, 231).addBox(0.0F, -10.0F, -8.0F, 3.0F, 27.0F, 4.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-14.0F, -58.0F, -11.0F, -0.6981F, -0.3491F, 0.0F));

		PartDefinition cube_r57 = bb_main.addOrReplaceChild("cube_r57",
				CubeListBuilder.create().texOffs(114, 231).addBox(0.0F, -10.0F, -8.0F, 3.0F, 27.0F, 4.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-8.0F, -58.0F, -11.0F, -0.6981F, -0.0436F, 0.0F));

		PartDefinition cube_r58 = bb_main.addOrReplaceChild("cube_r58",
				CubeListBuilder.create().texOffs(170, 254).addBox(0.0F, -14.0F, -8.0F, 3.0F, 22.0F, 4.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.0F, -51.0F, -18.0F, -0.6981F, -0.0436F, 0.0F));

		PartDefinition cube_r59 = bb_main.addOrReplaceChild("cube_r59",
				CubeListBuilder.create().texOffs(240, 112).addBox(0.0F, -15.0F, -8.0F, 3.0F, 23.0F, 4.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-11.0F, -51.0F, -18.0F, -0.6981F, -0.2618F, 0.0F));

		PartDefinition cube_r60 = bb_main.addOrReplaceChild("cube_r60",
				CubeListBuilder.create().texOffs(254, 139).addBox(-3.0F, -14.0F, -8.0F, 3.0F, 22.0F, 4.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(3.0F, -51.0F, -18.0F, -0.6981F, 0.0436F, 0.0F));

		PartDefinition cube_r61 = bb_main.addOrReplaceChild("cube_r61",
				CubeListBuilder.create().texOffs(52, 259).addBox(0.0F, -12.0F, -8.0F, 3.0F, 20.0F, 4.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-13.0F, -41.0F, -25.0F, -0.6981F, -0.2618F, -0.3927F));

		PartDefinition cube_r62 = bb_main.addOrReplaceChild("cube_r62",
				CubeListBuilder.create().texOffs(258, 26).addBox(0.0F, -12.0F, -8.0F, 3.0F, 20.0F, 4.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-13.0F, -41.0F, -31.0F, -0.6981F, -0.2618F, -0.3927F));

		PartDefinition cube_r63 = bb_main.addOrReplaceChild("cube_r63",
				CubeListBuilder.create().texOffs(258, 0).addBox(-3.0F, -12.0F, -8.0F, 3.0F, 20.0F, 4.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(10.0F, -41.0F, -31.0F, -0.6981F, 0.2618F, 0.3927F));

		PartDefinition cube_r64 = bb_main.addOrReplaceChild("cube_r64",
				CubeListBuilder.create().texOffs(254, 112).addBox(-3.0F, -14.0F, -8.0F, 3.0F, 22.0F, 4.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(3.0F, -51.0F, -24.0F, -0.6981F, 0.0436F, 0.0F));

		PartDefinition cube_r65 = bb_main.addOrReplaceChild("cube_r65",
				CubeListBuilder.create().texOffs(80, 237).addBox(-3.0F, -18.0F, -8.0F, 3.0F, 26.0F, 4.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(6.0F, -51.0F, -24.0F, -0.6981F, 0.2618F, 0.0F));

		PartDefinition cube_r66 = bb_main.addOrReplaceChild("cube_r66",
				CubeListBuilder.create().texOffs(218, 239).addBox(0.0F, -15.0F, -8.0F, 3.0F, 23.0F, 4.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-11.0F, -51.0F, -24.0F, -0.6981F, -0.2618F, 0.0F));

		PartDefinition cube_r67 = bb_main.addOrReplaceChild("cube_r67",
				CubeListBuilder.create().texOffs(238, 238).addBox(0.0F, -14.0F, -8.0F, 3.0F, 22.0F, 4.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.0F, -51.0F, -24.0F, -0.6981F, -0.0436F, 0.0F));

		PartDefinition cube_r68 = bb_main.addOrReplaceChild("cube_r68",
				CubeListBuilder.create().texOffs(176, 220).addBox(-3.0F, -10.0F, -8.0F, 3.0F, 30.0F, 4.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(13.0F, -58.0F, -17.0F, -0.6981F, 0.48F, 0.0F));

		PartDefinition cube_r69 = bb_main.addOrReplaceChild("cube_r69",
				CubeListBuilder.create().texOffs(238, 209).addBox(-3.0F, -10.0F, -8.0F, 3.0F, 25.0F, 4.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, -49.0F, -26.0F, -0.6981F, -0.0436F, 0.0F));

		PartDefinition cube_r70 = bb_main.addOrReplaceChild("cube_r70",
				CubeListBuilder.create().texOffs(162, 216).addBox(-3.0F, -10.0F, -8.0F, 3.0F, 30.0F, 4.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(14.0F, -52.0F, -24.0F, -0.6981F, 0.48F, 0.1745F));

		PartDefinition cube_r71 = bb_main.addOrReplaceChild("cube_r71",
				CubeListBuilder.create().texOffs(66, 228).addBox(0.0F, -10.0F, -8.0F, 3.0F, 27.0F, 4.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-17.0F, -50.0F, -24.0F, -0.6981F, -0.3491F, -0.1745F));

		PartDefinition cube_r72 = bb_main.addOrReplaceChild("cube_r72",
				CubeListBuilder.create().texOffs(52, 228).addBox(0.0F, -10.0F, -8.0F, 3.0F, 27.0F, 4.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-8.0F, -51.0F, -24.0F, -0.6981F, -0.0436F, 0.0F));

		PartDefinition cube_r73 = bb_main.addOrReplaceChild("cube_r73",
				CubeListBuilder.create().texOffs(252, 209).addBox(0.0F, -14.0F, -8.0F, 3.0F, 22.0F, 4.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.0F, -44.0F, -31.0F, -0.6981F, -0.0436F, 0.0F));

		PartDefinition cube_r74 = bb_main.addOrReplaceChild("cube_r74",
				CubeListBuilder.create().texOffs(204, 239).addBox(0.0F, -15.0F, -8.0F, 3.0F, 23.0F, 4.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-11.0F, -44.0F, -31.0F, -0.6981F, -0.2618F, 0.0F));

		PartDefinition cube_r75 = bb_main.addOrReplaceChild("cube_r75",
				CubeListBuilder.create().texOffs(14, 235).addBox(-3.0F, -18.0F, -8.0F, 3.0F, 26.0F, 4.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(6.0F, -43.0F, -31.0F, -0.6981F, 0.2618F, 0.0F));

		PartDefinition cube_r76 = bb_main.addOrReplaceChild("cube_r76",
				CubeListBuilder.create().texOffs(156, 250).addBox(-3.0F, -14.0F, -8.0F, 3.0F, 22.0F, 4.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(3.0F, -44.0F, -31.0F, -0.6981F, 0.0436F, 0.0F));

		PartDefinition cube_r77 = bb_main.addOrReplaceChild("cube_r77",
				CubeListBuilder.create().texOffs(0, 216).addBox(-2.0F, -8.0F, -13.0F, 6.0F, 6.0F, 13.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-15.0F, -28.0F, -45.0F, 0.0F, -0.1309F, 0.0F));

		PartDefinition cube_r78 = bb_main.addOrReplaceChild("cube_r78",
				CubeListBuilder.create().texOffs(220, 142).addBox(-2.0F, -6.0F, -13.0F, 4.0F, 4.0F, 13.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-13.0F, -29.0F, -57.0F, 0.0F, -0.2618F, 0.0F));

		PartDefinition cube_r79 = bb_main.addOrReplaceChild("cube_r79",
				CubeListBuilder.create().texOffs(80, 220).addBox(-2.0F, -6.0F, -13.0F, 4.0F, 4.0F, 13.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(11.0F, -29.0F, -57.0F, 0.0F, 0.2618F, 0.0F));

		PartDefinition cube_r80 = bb_main.addOrReplaceChild("cube_r80",
				CubeListBuilder.create().texOffs(212, 0).addBox(-4.0F, -8.0F, -13.0F, 6.0F, 6.0F, 13.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(13.0F, -28.0F, -45.0F, 0.0F, 0.1309F, 0.0F));

		return LayerDefinition.create(meshdefinition, 512, 512);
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