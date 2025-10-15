// Made with Blockbench 4.12.2
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports

public class ModelSkibiratozillaEvoluido<T extends Entity> extends EntityModel<T> {
	// This layer location should be baked with EntityRendererProvider.Context in
	// the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(
			new ResourceLocation("modid", "SkibiratozillaEvoluido"), "main");
	private final ModelPart bone;
	private final ModelPart bb_main;

	public ModelSkibiratozillaEvoluido(ModelPart root) {
		this.bone = root.getChild("bone");
		this.bb_main = root.getChild("bb_main");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition bone = partdefinition.addOrReplaceChild("bone", CubeListBuilder.create(),
				PartPose.offset(10.0F, 6.0F, -8.0F));

		PartDefinition cube_r1 = bone.addOrReplaceChild("cube_r1",
				CubeListBuilder.create().texOffs(48, 127)
						.addBox(-2.0F, -2.0F, -2.0F, 1.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(22, 127)
						.addBox(17.0F, -2.0F, -2.0F, 1.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-17.0F, -3.0F, 0.0F, -0.6981F, 0.0F, 0.0F));

		PartDefinition cube_r2 = bone.addOrReplaceChild("cube_r2",
				CubeListBuilder.create().texOffs(94, 132)
						.addBox(-2.0F, -2.0F, -2.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(82, 131)
						.addBox(17.0F, -2.0F, -2.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-17.0F, 0.0F, 1.0F, -0.6981F, 0.0F, 0.0F));

		PartDefinition cube_r3 = bone.addOrReplaceChild("cube_r3",
				CubeListBuilder.create().texOffs(54, 133)
						.addBox(-2.0F, -2.0F, -2.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(8, 131)
						.addBox(17.0F, -2.0F, -2.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-17.0F, -1.0F, 0.0F, -0.6981F, 0.0F, 0.0F));

		PartDefinition cube_r4 = bone.addOrReplaceChild("cube_r4",
				CubeListBuilder.create().texOffs(82, 134)
						.addBox(-2.0F, -2.0F, -2.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(94, 129)
						.addBox(17.0F, -2.0F, -2.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-17.0F, -2.0F, -1.0F, -0.6981F, 0.0F, 0.0F));

		PartDefinition cube_r5 = bone.addOrReplaceChild("cube_r5",
				CubeListBuilder.create().texOffs(0, 123)
						.addBox(-2.0F, -2.0F, -2.0F, 3.0F, 5.0F, 3.0F, new CubeDeformation(0.0F)).texOffs(86, 121)
						.addBox(15.0F, -2.0F, -2.0F, 3.0F, 5.0F, 3.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-17.0F, -6.0F, 3.0F, -0.6981F, 0.0F, 0.0F));

		PartDefinition bb_main = partdefinition.addOrReplaceChild("bb_main",
				CubeListBuilder.create().texOffs(80, 83)
						.addBox(-1.0F, -6.0F, 50.0F, 3.0F, 4.0F, 14.0F, new CubeDeformation(0.0F)).texOffs(28, 103)
						.addBox(-9.0F, -1.0F, 0.0F, 6.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)).texOffs(22, 123)
						.addBox(-9.0F, -1.0F, -2.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(118, 125)
						.addBox(-6.0F, -1.0F, -2.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(130, 111)
						.addBox(-4.0F, -1.0F, -2.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(104, 37)
						.addBox(5.0F, -1.0F, 0.0F, 6.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)).texOffs(132, 42)
						.addBox(5.0F, -1.0F, -2.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(20, 133)
						.addBox(10.0F, -1.0F, -2.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(26, 133)
						.addBox(7.0F, -1.0F, -2.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(0, 39)
						.addBox(-6.0F, -47.0F, -25.0F, 14.0F, 13.0F, 12.0F, new CubeDeformation(0.0F)).texOffs(52, 39)
						.addBox(-6.0F, -47.0F, -37.0F, 14.0F, 8.0F, 12.0F, new CubeDeformation(0.0F)).texOffs(0, 64)
						.addBox(-6.0F, -39.0F, -37.0F, 14.0F, 5.0F, 12.0F, new CubeDeformation(0.0F)).texOffs(134, 117)
						.addBox(0.0F, -10.0F, 46.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(58, 131)
						.addBox(0.0F, -9.0F, 46.0F, 1.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)).texOffs(118, 134)
						.addBox(0.0F, -11.0F, 40.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(66, 131)
						.addBox(0.0F, -10.0F, 40.0F, 1.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)).texOffs(134, 120)
						.addBox(0.0F, -14.0F, 34.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(74, 131)
						.addBox(0.0F, -13.0F, 34.0F, 1.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)).texOffs(134, 123)
						.addBox(0.0F, -17.0F, 30.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(118, 128)
						.addBox(0.0F, -16.0F, 30.0F, 1.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)).texOffs(132, 20)
						.addBox(0.0F, -21.0F, 24.0F, 1.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)).texOffs(124, 134)
						.addBox(0.0F, -22.0F, 24.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(132, 25)
						.addBox(0.0F, -24.0F, 18.0F, 1.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)).texOffs(134, 126)
						.addBox(0.0F, -25.0F, 18.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(134, 129)
						.addBox(0.0F, -43.0F, -4.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(98, 128)
						.addBox(0.0F, -42.0F, -4.0F, 1.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)).texOffs(120, 20)
						.addBox(-9.0F, -32.0F, -6.0F, 3.0F, 7.0F, 3.0F, new CubeDeformation(0.0F)).texOffs(74, 121)
						.addBox(8.0F, -32.0F, -6.0F, 3.0F, 7.0F, 3.0F, new CubeDeformation(0.0F)).texOffs(130, 134)
						.addBox(0.0F, -11.0F, 61.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(32, 127)
						.addBox(0.0F, -10.0F, 61.0F, 1.0F, 5.0F, 3.0F, new CubeDeformation(0.0F)).texOffs(8, 135)
						.addBox(0.0F, 3.0F, 61.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(126, 128)
						.addBox(0.0F, -8.0F, 55.0F, 1.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)).texOffs(14, 135)
						.addBox(0.0F, -9.0F, 55.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(32, 135)
						.addBox(0.0F, 1.0F, 55.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(86, 129)
						.addBox(0.0F, -2.0F, 55.0F, 1.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)).texOffs(32, 127)
						.addBox(0.0F, -2.0F, 61.0F, 1.0F, 5.0F, 3.0F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, 24.0F, 0.0F));

		PartDefinition cube_r6 = bb_main.addOrReplaceChild("cube_r6",
				CubeListBuilder.create().texOffs(112, 132)
						.addBox(0.0F, -2.0F, -1.0F, 1.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(106, 132)
						.addBox(-8.0F, -2.0F, -1.0F, 1.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(4.0F, -43.0F, -7.0F, -0.5672F, 0.0F, 0.0F));

		PartDefinition cube_r7 = bb_main.addOrReplaceChild("cube_r7",
				CubeListBuilder.create().texOffs(126, 46)
						.addBox(0.0F, -3.0F, -1.0F, 1.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(126, 7)
						.addBox(-8.0F, -3.0F, -1.0F, 1.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(4.0F, -41.0F, -8.0F, -0.5672F, 0.0F, 0.0F));

		PartDefinition cube_r8 = bb_main.addOrReplaceChild("cube_r8",
				CubeListBuilder.create().texOffs(132, 87)
						.addBox(0.0F, -2.0F, -1.0F, 1.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(132, 80)
						.addBox(8.0F, -2.0F, -1.0F, 1.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-4.0F, -41.0F, -2.0F, -0.5672F, 0.0F, 0.0F));

		PartDefinition cube_r9 = bb_main.addOrReplaceChild("cube_r9",
				CubeListBuilder.create().texOffs(126, 0)
						.addBox(0.0F, -3.0F, -1.0F, 1.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(108, 125)
						.addBox(8.0F, -3.0F, -1.0F, 1.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-4.0F, -39.0F, -3.0F, -0.5672F, 0.0F, 0.0F));

		PartDefinition cube_r10 = bb_main.addOrReplaceChild("cube_r10",
				CubeListBuilder.create().texOffs(132, 73)
						.addBox(0.0F, -2.0F, -1.0F, 1.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(132, 66)
						.addBox(-8.0F, -2.0F, -1.0F, 1.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(4.0F, -38.0F, 3.0F, -0.5672F, 0.0F, 0.0F));

		PartDefinition cube_r11 = bb_main.addOrReplaceChild("cube_r11",
				CubeListBuilder.create().texOffs(124, 121)
						.addBox(0.0F, -3.0F, -1.0F, 1.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(124, 114)
						.addBox(-8.0F, -3.0F, -1.0F, 1.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(4.0F, -36.0F, 2.0F, -0.5672F, 0.0F, 0.0F));

		PartDefinition cube_r12 = bb_main.addOrReplaceChild("cube_r12",
				CubeListBuilder.create().texOffs(60, 124)
						.addBox(0.0F, -3.0F, -1.0F, 1.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(12, 123)
						.addBox(8.0F, -3.0F, -1.0F, 1.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-4.0F, -33.0F, 7.0F, -0.5672F, 0.0F, 0.0F));

		PartDefinition cube_r13 = bb_main.addOrReplaceChild("cube_r13",
				CubeListBuilder.create().texOffs(132, 59)
						.addBox(0.0F, -2.0F, -1.0F, 1.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(132, 35)
						.addBox(8.0F, -2.0F, -1.0F, 1.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-4.0F, -35.0F, 8.0F, -0.5672F, 0.0F, 0.0F));

		PartDefinition cube_r14 = bb_main.addOrReplaceChild("cube_r14",
				CubeListBuilder.create().texOffs(74, 116)
						.addBox(-1.0F, -2.0F, 1.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(50, 112)
						.addBox(16.0F, -2.0F, 1.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-7.0F, -27.0F, -1.0F, -1.9199F, 0.0F, 0.0F));

		PartDefinition cube_r15 = bb_main.addOrReplaceChild("cube_r15",
				CubeListBuilder.create().texOffs(98, 121)
						.addBox(-1.0F, -3.0F, -1.0F, 1.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(120, 30)
						.addBox(16.0F, -3.0F, -1.0F, 1.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-7.0F, -26.0F, -4.0F, -1.9635F, 0.0F, 0.0F));

		PartDefinition cube_r16 = bb_main.addOrReplaceChild("cube_r16",
				CubeListBuilder.create().texOffs(70, 124).addBox(0.0F, -1.0F, 5.0F, 1.0F, 3.0F, 1.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, -39.0F, 13.0F, -1.0036F, 0.0F, 0.0F));

		PartDefinition cube_r17 = bb_main.addOrReplaceChild("cube_r17",
				CubeListBuilder.create().texOffs(84, 37).addBox(0.0F, -1.0F, 5.0F, 1.0F, 1.0F, 1.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, -33.0F, 9.0F, -0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r18 = bb_main.addOrReplaceChild("cube_r18",
				CubeListBuilder.create().texOffs(70, 128).addBox(0.0F, -1.0F, 5.0F, 1.0F, 2.0F, 1.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, -37.0F, 4.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r19 = bb_main.addOrReplaceChild("cube_r19",
				CubeListBuilder.create().texOffs(46, 81).addBox(0.0F, -1.0F, 5.0F, 1.0F, 1.0F, 1.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, -33.0F, 2.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r20 = bb_main
				.addOrReplaceChild("cube_r20",
						CubeListBuilder.create().texOffs(0, 131).addBox(0.0F, -2.0F, 4.0F, 1.0F, 2.0F, 3.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, -38.0F, 7.0F, -0.48F, 0.0F, 0.0F));

		PartDefinition cube_r21 = bb_main.addOrReplaceChild("cube_r21",
				CubeListBuilder.create().texOffs(130, 106).addBox(0.0F, -2.0F, 4.0F, 1.0F, 2.0F, 3.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, -39.0F, 10.0F, -0.48F, 0.0F, 0.0F));

		PartDefinition cube_r22 = bb_main.addOrReplaceChild("cube_r22",
				CubeListBuilder.create().texOffs(134, 114).addBox(0.0F, -1.0F, 5.0F, 1.0F, 1.0F, 2.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, -41.0F, 10.0F, -0.48F, 0.0F, 0.0F));

		PartDefinition cube_r23 = bb_main.addOrReplaceChild("cube_r23",
				CubeListBuilder.create().texOffs(130, 101).addBox(0.0F, -2.0F, 4.0F, 1.0F, 2.0F, 3.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, -41.0F, 7.0F, -0.3054F, 0.0F, 0.0F));

		PartDefinition cube_r24 = bb_main.addOrReplaceChild("cube_r24",
				CubeListBuilder.create().texOffs(126, 53).addBox(0.0F, -2.0F, 4.0F, 1.0F, 2.0F, 4.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, -40.0F, 6.0F, -0.3054F, 0.0F, 0.0F));

		PartDefinition cube_r25 = bb_main.addOrReplaceChild("cube_r25",
				CubeListBuilder.create().texOffs(134, 97).addBox(0.0F, -1.0F, 5.0F, 1.0F, 1.0F, 2.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, -43.0F, 7.0F, -0.3054F, 0.0F, 0.0F));

		PartDefinition cube_r26 = bb_main.addOrReplaceChild("cube_r26",
				CubeListBuilder.create().texOffs(28, 112).addBox(0.0F, -5.0F, 1.0F, 1.0F, 8.0F, 7.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, -36.0F, 7.0F, -0.5236F, 0.0F, 0.0F));

		PartDefinition cube_r27 = bb_main.addOrReplaceChild("cube_r27",
				CubeListBuilder.create().texOffs(134, 94).addBox(0.0F, -1.0F, 5.0F, 1.0F, 1.0F, 2.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, -40.0F, 1.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r28 = bb_main.addOrReplaceChild("cube_r28",
				CubeListBuilder.create().texOffs(126, 14).addBox(0.0F, -2.0F, 4.0F, 1.0F, 2.0F, 4.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, -37.0F, 0.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r29 = bb_main.addOrReplaceChild("cube_r29",
				CubeListBuilder.create().texOffs(130, 30).addBox(0.0F, -2.0F, 4.0F, 1.0F, 2.0F, 3.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, -38.0F, 1.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r30 = bb_main.addOrReplaceChild("cube_r30",
				CubeListBuilder.create().texOffs(42, 81).addBox(0.0F, -1.0F, 5.0F, 1.0F, 1.0F, 1.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, -41.0F, 2.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r31 = bb_main.addOrReplaceChild("cube_r31",
				CubeListBuilder.create().texOffs(80, 37).addBox(0.0F, -1.0F, 5.0F, 1.0F, 1.0F, 1.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, -44.0F, -2.0F, -0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r32 = bb_main.addOrReplaceChild("cube_r32",
				CubeListBuilder.create().texOffs(48, 133).addBox(0.0F, -1.0F, 5.0F, 1.0F, 1.0F, 2.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, -43.0F, -2.0F, -0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r33 = bb_main.addOrReplaceChild("cube_r33",
				CubeListBuilder.create().texOffs(124, 95).addBox(0.0F, -2.0F, 4.0F, 1.0F, 2.0F, 4.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, -40.0F, -3.0F, -0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r34 = bb_main.addOrReplaceChild("cube_r34",
				CubeListBuilder.create().texOffs(12, 130).addBox(0.0F, -2.0F, 4.0F, 1.0F, 2.0F, 3.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, -41.0F, -2.0F, -0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r35 = bb_main.addOrReplaceChild("cube_r35",
				CubeListBuilder.create().texOffs(60, 116).addBox(0.0F, -2.0F, 1.0F, 1.0F, 2.0F, 6.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, -40.0F, 0.0F, -0.5236F, 0.0F, 0.0F));

		PartDefinition cube_r36 = bb_main.addOrReplaceChild("cube_r36",
				CubeListBuilder.create().texOffs(114, 85).addBox(0.0F, -2.0F, 0.0F, 1.0F, 2.0F, 8.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, -39.0F, -1.0F, -0.5236F, 0.0F, 0.0F));

		PartDefinition cube_r37 = bb_main.addOrReplaceChild("cube_r37",
				CubeListBuilder.create().texOffs(44, 112).addBox(0.0F, -2.0F, 3.0F, 1.0F, 2.0F, 2.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, -50.0F, -8.0F, -0.5236F, 0.0F, 0.0F));

		PartDefinition cube_r38 = bb_main.addOrReplaceChild("cube_r38",
				CubeListBuilder.create().texOffs(114, 95).addBox(0.0F, -2.0F, 2.0F, 1.0F, 2.0F, 4.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, -49.0F, -9.0F, -0.5236F, 0.0F, 0.0F));

		PartDefinition cube_r39 = bb_main.addOrReplaceChild("cube_r39",
				CubeListBuilder.create().texOffs(98, 75).addBox(0.0F, -2.0F, 1.0F, 1.0F, 2.0F, 6.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, -48.0F, -10.0F, -0.5236F, 0.0F, 0.0F));

		PartDefinition cube_r40 = bb_main.addOrReplaceChild("cube_r40",
				CubeListBuilder.create().texOffs(114, 75).addBox(0.0F, -2.0F, 0.0F, 1.0F, 2.0F, 8.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, -47.0F, -11.0F, -0.5236F, 0.0F, 0.0F));

		PartDefinition cube_r41 = bb_main.addOrReplaceChild("cube_r41",
				CubeListBuilder.create().texOffs(108, 101).addBox(0.0F, -2.0F, -1.0F, 1.0F, 3.0F, 10.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, -46.0F, -12.0F, -0.5236F, 0.0F, 0.0F));

		PartDefinition cube_r42 = bb_main.addOrReplaceChild("cube_r42",
				CubeListBuilder.create().texOffs(80, 0).addBox(-6.0F, -12.0F, 5.0F, 14.0F, 11.0F, 9.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, -38.0F, -23.0F, -0.5236F, 0.0F, 0.0F));

		PartDefinition cube_r43 = bb_main.addOrReplaceChild("cube_r43",
				CubeListBuilder.create().texOffs(80, 20).addBox(-6.0F, -12.0F, 6.0F, 14.0F, 11.0F, 6.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, -32.0F, -17.0F, -0.2182F, 0.0F, 0.0F));

		PartDefinition cube_r44 = bb_main.addOrReplaceChild("cube_r44",
				CubeListBuilder.create().texOffs(44, 116)
						.addBox(-3.0F, -7.0F, -3.0F, 4.0F, 7.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(108, 114)
						.addBox(-17.0F, -7.0F, -3.0F, 4.0F, 7.0F, 4.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(9.0F, 0.0F, 7.0F, -0.3491F, 0.0F, 0.0F));

		PartDefinition cube_r45 = bb_main.addOrReplaceChild("cube_r45",
				CubeListBuilder.create().texOffs(104, 46)
						.addBox(-4.0F, -7.0F, -3.0F, 5.0F, 7.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(56, 103)
						.addBox(-18.0F, -7.0F, -3.0F, 5.0F, 7.0F, 6.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(9.0F, -6.0F, 9.0F, 0.48F, 0.0F, 0.0F));

		PartDefinition cube_r46 = bb_main.addOrReplaceChild("cube_r46",
				CubeListBuilder.create().texOffs(0, 103).addBox(-1.0F, -11.0F, -4.0F, 5.0F, 11.0F, 9.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(6.0F, -12.0F, 6.0F, -0.3491F, 0.0F, 0.0F));

		PartDefinition cube_r47 = bb_main.addOrReplaceChild("cube_r47",
				CubeListBuilder.create().texOffs(80, 101).addBox(-1.0F, -11.0F, -4.0F, 5.0F, 11.0F, 9.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-8.0F, -12.0F, 5.0F, -0.3491F, 0.0F, 0.0F));

		PartDefinition cube_r48 = bb_main.addOrReplaceChild("cube_r48",
				CubeListBuilder.create().texOffs(0, 0).addBox(-6.0F, -13.0F, -14.0F, 14.0F, 13.0F, 26.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, -23.0F, 0.0F, -0.6109F, 0.0F, 0.0F));

		PartDefinition cube_r49 = bb_main.addOrReplaceChild("cube_r49",
				CubeListBuilder.create().texOffs(42, 83).addBox(-2.0F, -9.0F, -7.0F, 5.0F, 6.0F, 14.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 42.0F, -0.2182F, 0.0F, 0.0F));

		PartDefinition cube_r50 = bb_main
				.addOrReplaceChild("cube_r50",
						CubeListBuilder.create().texOffs(0, 81).addBox(-3.0F, -10.0F, -7.0F, 7.0F, 8.0F, 14.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, -5.0F, 28.0F, -0.48F, 0.0F, 0.0F));

		PartDefinition cube_r51 = bb_main.addOrReplaceChild("cube_r51",
				CubeListBuilder.create().texOffs(52, 59).addBox(-4.0F, -11.0F, -7.0F, 9.0F, 10.0F, 14.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, -12.0F, 17.0F, -0.48F, 0.0F, 0.0F));

		PartDefinition cube_r52 = bb_main.addOrReplaceChild("cube_r52",
				CubeListBuilder.create().texOffs(98, 59).addBox(-6.0F, -13.0F, 9.0F, 14.0F, 13.0F, 3.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, -32.0F, 6.0F, -0.6109F, 0.0F, 0.0F));

		return LayerDefinition.create(meshdefinition, 256, 256);
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay,
			float red, float green, float blue, float alpha) {
		bone.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		bb_main.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}

	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw,
			float headPitch) {
	}
}