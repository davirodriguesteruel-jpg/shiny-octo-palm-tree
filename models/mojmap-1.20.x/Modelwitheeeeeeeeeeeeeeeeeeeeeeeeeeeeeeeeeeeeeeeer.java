// Made with Blockbench 4.10.1
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports

public class Modelwitheeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeer<T extends Entity> extends EntityModel<T> {
	// This layer location should be baked with EntityRendererProvider.Context in
	// the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(
			new ResourceLocation("modid", "witheeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeer"), "main");
	private final ModelPart head1;
	private final ModelPart head2;
	private final ModelPart head3;
	private final ModelPart body1;
	private final ModelPart body2;
	private final ModelPart body3;

	public Modelwitheeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeer(ModelPart root) {
		this.head1 = root.getChild("head1");
		this.head2 = root.getChild("head2");
		this.head3 = root.getChild("head3");
		this.body1 = root.getChild("body1");
		this.body2 = root.getChild("body2");
		this.body3 = root.getChild("body3");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition head1 = partdefinition.addOrReplaceChild("head1", CubeListBuilder.create().texOffs(0, 0).addBox(
				-4.0F, -4.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition head2 = partdefinition.addOrReplaceChild("head2",
				CubeListBuilder.create().texOffs(32, 0)
						.addBox(-4.0F, -4.0F, -4.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(32, 0)
						.addBox(-12.0F, -4.0F, -4.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(32, 0)
						.addBox(-20.0F, -4.0F, -4.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(32, 0)
						.addBox(-29.0F, -4.0F, -4.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(32, 0)
						.addBox(-38.0F, -4.0F, -4.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(32, 0)
						.addBox(-46.0F, -4.0F, -4.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(32, 0)
						.addBox(-80.0F, -4.0F, -4.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(32, 0)
						.addBox(-72.0F, -4.0F, -4.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(32, 0)
						.addBox(-63.0F, -4.0F, -4.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(32, 0)
						.addBox(-54.0F, -4.0F, -4.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(32, 0)
						.addBox(-114.0F, -4.0F, -4.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(32, 0)
						.addBox(-106.0F, -4.0F, -4.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(32, 0)
						.addBox(-97.0F, -4.0F, -4.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(32, 0)
						.addBox(-88.0F, -4.0F, -4.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(32, 0)
						.addBox(-149.0F, -4.0F, -4.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(32, 0)
						.addBox(-141.0F, -4.0F, -4.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(32, 0)
						.addBox(-132.0F, -4.0F, -4.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(32, 0)
						.addBox(-123.0F, -4.0F, -4.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(32, 0)
						.addBox(-157.0F, -4.0F, -4.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(32, 0)
						.addBox(-165.0F, -4.0F, -4.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(32, 0)
						.addBox(-173.0F, -4.0F, -4.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(32, 0)
						.addBox(-182.0F, -4.0F, -4.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(32, 0)
						.addBox(-191.0F, -4.0F, -4.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(32, 0)
						.addBox(-207.0F, -4.0F, -4.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(32, 0)
						.addBox(-216.0F, -4.0F, -4.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(32, 0)
						.addBox(-225.0F, -4.0F, -4.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(32, 0)
						.addBox(-233.0F, -4.0F, -4.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(32, 0)
						.addBox(-241.0F, -4.0F, -4.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(32, 0)
						.addBox(-250.0F, -4.0F, -4.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(32, 0)
						.addBox(-259.0F, -4.0F, -4.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(32, 0)
						.addBox(-267.0F, -4.0F, -4.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(32, 0)
						.addBox(-276.0F, -4.0F, -4.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(32, 0)
						.addBox(-285.0F, -4.0F, -4.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(32, 0)
						.addBox(-294.0F, -4.0F, -4.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(32, 0)
						.addBox(-302.0F, -4.0F, -4.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(32, 0)
						.addBox(-199.0F, -4.0F, -4.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)),
				PartPose.offset(-8.0F, 4.0F, 0.0F));

		PartDefinition head3 = partdefinition.addOrReplaceChild("head3",
				CubeListBuilder.create().texOffs(32, 0)
						.addBox(-4.0F, -4.0F, -4.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(32, 0)
						.addBox(5.0F, -4.0F, -4.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(32, 0)
						.addBox(14.0F, -4.0F, -4.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(32, 0)
						.addBox(23.0F, -4.0F, -4.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(32, 0)
						.addBox(31.0F, -4.0F, -4.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(32, 0)
						.addBox(40.0F, -4.0F, -4.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(32, 0)
						.addBox(48.0F, -4.0F, -4.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(32, 0)
						.addBox(57.0F, -4.0F, -4.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(32, 0)
						.addBox(65.0F, -4.0F, -4.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(32, 0)
						.addBox(74.0F, -4.0F, -4.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(32, 0)
						.addBox(83.0F, -4.0F, -4.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(32, 0)
						.addBox(92.0F, -4.0F, -4.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(32, 0)
						.addBox(100.0F, -4.0F, -4.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(32, 0)
						.addBox(109.0F, -4.0F, -4.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(32, 0)
						.addBox(118.0F, -4.0F, -4.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(32, 0)
						.addBox(127.0F, -4.0F, -4.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(32, 0)
						.addBox(135.0F, -4.0F, -4.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(32, 0)
						.addBox(144.0F, -4.0F, -4.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(32, 0)
						.addBox(152.0F, -4.0F, -4.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(32, 0)
						.addBox(161.0F, -4.0F, -4.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(32, 0)
						.addBox(170.0F, -4.0F, -4.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(32, 0)
						.addBox(179.0F, -4.0F, -4.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(32, 0)
						.addBox(187.0F, -4.0F, -4.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(32, 0)
						.addBox(196.0F, -4.0F, -4.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(32, 0)
						.addBox(204.0F, -4.0F, -4.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(32, 0)
						.addBox(213.0F, -4.0F, -4.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(32, 0)
						.addBox(221.0F, -4.0F, -4.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(32, 0)
						.addBox(230.0F, -4.0F, -4.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(32, 0)
						.addBox(239.0F, -4.0F, -4.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(32, 0)
						.addBox(248.0F, -4.0F, -4.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(32, 0)
						.addBox(256.0F, -4.0F, -4.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(32, 0)
						.addBox(265.0F, -4.0F, -4.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(32, 0)
						.addBox(274.0F, -4.0F, -4.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(32, 0)
						.addBox(283.0F, -4.0F, -4.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(32, 0)
						.addBox(291.0F, -4.0F, -4.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(32, 0)
						.addBox(300.0F, -4.0F, -4.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(32, 0)
						.addBox(612.0F, -4.0F, -4.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(32, 0)
						.addBox(603.0F, -4.0F, -4.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(32, 0)
						.addBox(595.0F, -4.0F, -4.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(32, 0)
						.addBox(586.0F, -4.0F, -4.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(32, 0)
						.addBox(577.0F, -4.0F, -4.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(32, 0)
						.addBox(568.0F, -4.0F, -4.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(32, 0)
						.addBox(560.0F, -4.0F, -4.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(32, 0)
						.addBox(551.0F, -4.0F, -4.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(32, 0)
						.addBox(542.0F, -4.0F, -4.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(32, 0)
						.addBox(533.0F, -4.0F, -4.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(32, 0)
						.addBox(525.0F, -4.0F, -4.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(32, 0)
						.addBox(516.0F, -4.0F, -4.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(32, 0)
						.addBox(508.0F, -4.0F, -4.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(32, 0)
						.addBox(499.0F, -4.0F, -4.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(32, 0)
						.addBox(491.0F, -4.0F, -4.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(32, 0)
						.addBox(482.0F, -4.0F, -4.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(32, 0)
						.addBox(473.0F, -4.0F, -4.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(32, 0)
						.addBox(464.0F, -4.0F, -4.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(32, 0)
						.addBox(456.0F, -4.0F, -4.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(32, 0)
						.addBox(447.0F, -4.0F, -4.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(32, 0)
						.addBox(439.0F, -4.0F, -4.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(32, 0)
						.addBox(430.0F, -4.0F, -4.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(32, 0)
						.addBox(421.0F, -4.0F, -4.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(32, 0)
						.addBox(412.0F, -4.0F, -4.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(32, 0)
						.addBox(404.0F, -4.0F, -4.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(32, 0)
						.addBox(395.0F, -4.0F, -4.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(32, 0)
						.addBox(386.0F, -4.0F, -4.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(32, 0)
						.addBox(377.0F, -4.0F, -4.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(32, 0)
						.addBox(369.0F, -4.0F, -4.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(32, 0)
						.addBox(360.0F, -4.0F, -4.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(32, 0)
						.addBox(352.0F, -4.0F, -4.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(32, 0)
						.addBox(343.0F, -4.0F, -4.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(32, 0)
						.addBox(335.0F, -4.0F, -4.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(32, 0)
						.addBox(326.0F, -4.0F, -4.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(32, 0)
						.addBox(317.0F, -4.0F, -4.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(32, 0)
						.addBox(308.0F, -4.0F, -4.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)),
				PartPose.offset(10.0F, 4.0F, 0.0F));

		PartDefinition body1 = partdefinition.addOrReplaceChild("body1",
				CubeListBuilder.create().texOffs(-7, 16)
						.addBox(-17.0F, 3.9F, -0.5F, 37.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)).texOffs(-7, 16)
						.addBox(-53.0F, 3.9F, -0.5F, 37.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)).texOffs(-7, 16)
						.addBox(-87.0F, 3.9F, -0.5F, 37.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)).texOffs(-7, 16)
						.addBox(-121.0F, 3.9F, -0.5F, 37.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)).texOffs(-7, 16)
						.addBox(-156.0F, 3.9F, -0.5F, 37.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)).texOffs(-7, 16)
						.addBox(-170.0F, 3.9F, -0.5F, 37.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)).texOffs(-7, 16)
						.addBox(-206.0F, 3.9F, -0.5F, 37.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)).texOffs(-7, 16)
						.addBox(-240.0F, 3.9F, -0.5F, 37.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)).texOffs(-7, 16)
						.addBox(-274.0F, 3.9F, -0.5F, 37.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)).texOffs(-7, 16)
						.addBox(-309.0F, 3.9F, -0.5F, 37.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)).texOffs(-7, 16)
						.addBox(20.0F, 3.9F, -0.5F, 37.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)).texOffs(-7, 16)
						.addBox(54.0F, 3.9F, -0.5F, 37.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)).texOffs(-7, 16)
						.addBox(89.0F, 3.9F, -0.5F, 37.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)).texOffs(-7, 16)
						.addBox(498.0F, 3.9F, -0.5F, 37.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)).texOffs(-7, 16)
						.addBox(463.0F, 3.9F, -0.5F, 37.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)).texOffs(-7, 16)
						.addBox(428.0F, 3.9F, -0.5F, 37.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)).texOffs(-7, 16)
						.addBox(394.0F, 3.9F, -0.5F, 37.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)).texOffs(-7, 16)
						.addBox(357.0F, 3.9F, -0.5F, 37.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)).texOffs(-7, 16)
						.addBox(342.0F, 3.9F, -0.5F, 37.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)).texOffs(-7, 16)
						.addBox(307.0F, 3.9F, -0.5F, 37.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)).texOffs(-7, 16)
						.addBox(595.0F, 3.9F, -0.5F, 37.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)).texOffs(-7, 16)
						.addBox(560.0F, 3.9F, -0.5F, 37.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)).texOffs(-7, 16)
						.addBox(525.0F, 3.9F, -0.5F, 37.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)).texOffs(-7, 16)
						.addBox(491.0F, 3.9F, -0.5F, 37.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)).texOffs(-7, 16)
						.addBox(454.0F, 3.9F, -0.5F, 37.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)).texOffs(-7, 16)
						.addBox(439.0F, 3.9F, -0.5F, 37.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)).texOffs(-7, 16)
						.addBox(404.0F, 3.9F, -0.5F, 37.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)).texOffs(-7, 16)
						.addBox(124.0F, 3.9F, -0.5F, 37.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)).texOffs(-7, 16)
						.addBox(139.0F, 3.9F, -0.5F, 37.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)).texOffs(-7, 16)
						.addBox(176.0F, 3.9F, -0.5F, 37.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)).texOffs(-7, 16)
						.addBox(210.0F, 3.9F, -0.5F, 37.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)).texOffs(-7, 16)
						.addBox(245.0F, 3.9F, -0.5F, 37.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)).texOffs(-7, 16)
						.addBox(280.0F, 3.9F, -0.5F, 37.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition body2 = partdefinition.addOrReplaceChild("body2",
				CubeListBuilder.create().texOffs(0, 22)
						.addBox(0.0F, 0.0F, 0.0F, 3.0F, 10.0F, 3.0F, new CubeDeformation(0.0F)).texOffs(24, 22)
						.addBox(-4.0F, 1.5F, 0.5F, 11.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(24, 22)
						.addBox(-4.0F, 4.0F, 0.5F, 11.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(24, 22)
						.addBox(-4.0F, 6.5F, 0.5F, 11.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(24, 22)
						.addBox(-4.0F, 9.5F, 0.5F, 11.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)),
				PartPose.offset(-2.0F, 6.9F, -0.5F));

		PartDefinition body3 = partdefinition.addOrReplaceChild("body3", CubeListBuilder.create().texOffs(12, 22)
				.addBox(0.0F, 0.0F, 0.0F, 3.0F, 6.0F, 3.0F, new CubeDeformation(0.0F)),
				PartPose.offset(-2.0F, 16.9F, -0.5F));

		return LayerDefinition.create(meshdefinition, 64, 64);
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay,
			float red, float green, float blue, float alpha) {
		head1.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		head2.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		head3.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		body1.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		body2.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		body3.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}

	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw,
			float headPitch) {
	}
}