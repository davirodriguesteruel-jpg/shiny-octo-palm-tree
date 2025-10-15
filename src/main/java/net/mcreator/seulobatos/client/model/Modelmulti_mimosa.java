package net.mcreator.seulobatos.client.model;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.EntityModel;

// Made with Blockbench 4.12.3
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports
public class Modelmulti_mimosa extends EntityModel<LivingEntityRenderState> {
	// This layer location should be baked with EntityRendererProvider.Context in
	// the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath("seu_lobatos", "modelmulti_mimosa"), "main");
	public final ModelPart bb_main;

	public Modelmulti_mimosa(ModelPart root) {
		super(root);
		this.bb_main = root.getChild("bb_main");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();
		PartDefinition bb_main = partdefinition.addOrReplaceChild("bb_main",
				CubeListBuilder.create().texOffs(0, 0).addBox(-22.0F, -24.0F, -14.0F, 8.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(22, 0).addBox(-14.0F, -25.0F, -12.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(22, 0)
						.addBox(-23.0F, -25.0F, -12.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(0, 16).addBox(-24.0F, -12.0F, 5.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(0, 16)
						.addBox(-16.0F, -12.0F, 5.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(0, 16).addBox(-24.0F, -12.0F, -7.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(0, 16)
						.addBox(-16.0F, -12.0F, -7.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(0, 16).addBox(-3.0F, -12.0F, -7.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(0, 16)
						.addBox(-11.0F, -12.0F, -7.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(0, 16).addBox(-3.0F, -12.0F, 5.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(0, 16)
						.addBox(-11.0F, -12.0F, 5.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(22, 0).addBox(-10.0F, -25.0F, -12.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(22, 0)
						.addBox(-1.0F, -25.0F, -12.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(0, 0).addBox(-9.0F, -24.0F, -14.0F, 8.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(0, 16)
						.addBox(-42.0F, -12.0F, -7.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(0, 16).addBox(-50.0F, -12.0F, -7.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(0, 16)
						.addBox(-42.0F, -12.0F, 5.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(0, 16).addBox(-50.0F, -12.0F, 5.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(22, 0)
						.addBox(-49.0F, -25.0F, -12.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(22, 0).addBox(-40.0F, -25.0F, -12.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(0, 0)
						.addBox(-48.0F, -24.0F, -14.0F, 8.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(0, 16).addBox(-29.0F, -12.0F, -7.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(0, 16)
						.addBox(-37.0F, -12.0F, -7.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(0, 16).addBox(-29.0F, -12.0F, 5.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(0, 16)
						.addBox(-37.0F, -12.0F, 5.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(22, 0).addBox(-36.0F, -25.0F, -12.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(22, 0)
						.addBox(-27.0F, -25.0F, -12.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(0, 0).addBox(-35.0F, -24.0F, -14.0F, 8.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(0, 0)
						.addBox(-9.0F, -46.0F, -14.0F, 8.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(22, 0).addBox(-1.0F, -47.0F, -12.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(22, 0)
						.addBox(-10.0F, -47.0F, -12.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(0, 16).addBox(-11.0F, -34.0F, 5.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(0, 16)
						.addBox(-3.0F, -34.0F, 5.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(0, 16).addBox(-11.0F, -34.0F, -7.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(0, 16)
						.addBox(-3.0F, -34.0F, -7.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(0, 16).addBox(-16.0F, -34.0F, -7.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(0, 16)
						.addBox(-24.0F, -34.0F, -7.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(0, 16).addBox(-16.0F, -34.0F, 5.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(0, 16)
						.addBox(-24.0F, -34.0F, 5.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(22, 0).addBox(-23.0F, -47.0F, -12.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(22, 0)
						.addBox(-14.0F, -47.0F, -12.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(0, 0).addBox(-22.0F, -46.0F, -14.0F, 8.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(0, 16)
						.addBox(-42.0F, -34.0F, -7.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(0, 16).addBox(-50.0F, -34.0F, -7.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(0, 16)
						.addBox(-42.0F, -34.0F, 5.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(0, 16).addBox(-50.0F, -34.0F, 5.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(22, 0)
						.addBox(-49.0F, -47.0F, -12.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(22, 0).addBox(-40.0F, -47.0F, -12.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(0, 0)
						.addBox(-48.0F, -46.0F, -14.0F, 8.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(0, 16).addBox(-29.0F, -34.0F, -7.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(0, 16)
						.addBox(-37.0F, -34.0F, -7.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(0, 16).addBox(-29.0F, -34.0F, 5.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(0, 16)
						.addBox(-37.0F, -34.0F, 5.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(22, 0).addBox(-36.0F, -47.0F, -12.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(22, 0)
						.addBox(-27.0F, -47.0F, -12.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(0, 0).addBox(-35.0F, -46.0F, -14.0F, 8.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(0, 0)
						.addBox(17.0F, -24.0F, -14.0F, 8.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(22, 0).addBox(25.0F, -25.0F, -12.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(22, 0)
						.addBox(16.0F, -25.0F, -12.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(0, 16).addBox(15.0F, -12.0F, 5.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(0, 16)
						.addBox(23.0F, -12.0F, 5.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(0, 16).addBox(15.0F, -12.0F, -7.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(0, 16)
						.addBox(23.0F, -12.0F, -7.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(0, 0).addBox(4.0F, -24.0F, -14.0F, 8.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(22, 0)
						.addBox(12.0F, -25.0F, -12.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(22, 0).addBox(3.0F, -25.0F, -12.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(0, 16)
						.addBox(2.0F, -12.0F, 5.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(0, 16).addBox(10.0F, -12.0F, 5.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(0, 16)
						.addBox(2.0F, -12.0F, -7.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(0, 16).addBox(10.0F, -12.0F, -7.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(0, 0)
						.addBox(43.0F, -24.0F, -14.0F, 8.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(22, 0).addBox(51.0F, -25.0F, -12.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(22, 0)
						.addBox(42.0F, -25.0F, -12.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(0, 16).addBox(41.0F, -12.0F, 5.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(0, 16)
						.addBox(49.0F, -12.0F, 5.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(0, 16).addBox(41.0F, -12.0F, -7.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(0, 16)
						.addBox(49.0F, -12.0F, -7.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(0, 16).addBox(36.0F, -12.0F, -7.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(0, 16)
						.addBox(28.0F, -12.0F, -7.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(0, 16).addBox(36.0F, -12.0F, 5.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(0, 16)
						.addBox(28.0F, -12.0F, 5.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(22, 0).addBox(29.0F, -25.0F, -12.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(22, 0)
						.addBox(38.0F, -25.0F, -12.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(0, 0).addBox(30.0F, -24.0F, -14.0F, 8.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(0, 0)
						.addBox(43.0F, -46.0F, -14.0F, 8.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(22, 0).addBox(51.0F, -47.0F, -12.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(22, 0)
						.addBox(42.0F, -47.0F, -12.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(0, 16).addBox(41.0F, -34.0F, 5.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(0, 16)
						.addBox(49.0F, -34.0F, 5.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(0, 16).addBox(41.0F, -34.0F, -7.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(0, 16)
						.addBox(49.0F, -34.0F, -7.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(0, 16).addBox(36.0F, -34.0F, -7.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(0, 16)
						.addBox(28.0F, -34.0F, -7.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(0, 16).addBox(36.0F, -34.0F, 5.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(0, 16)
						.addBox(28.0F, -34.0F, 5.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(22, 0).addBox(29.0F, -47.0F, -12.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(22, 0)
						.addBox(38.0F, -47.0F, -12.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(0, 0).addBox(30.0F, -46.0F, -14.0F, 8.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(0, 16)
						.addBox(10.0F, -34.0F, -7.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(0, 16).addBox(2.0F, -34.0F, -7.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(0, 16)
						.addBox(10.0F, -34.0F, 5.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(0, 16).addBox(2.0F, -34.0F, 5.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(22, 0)
						.addBox(3.0F, -47.0F, -12.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(22, 0).addBox(12.0F, -47.0F, -12.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(0, 0)
						.addBox(4.0F, -46.0F, -14.0F, 8.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(0, 16).addBox(23.0F, -34.0F, -7.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(0, 16)
						.addBox(15.0F, -34.0F, -7.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(0, 16).addBox(23.0F, -34.0F, 5.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(0, 16)
						.addBox(15.0F, -34.0F, 5.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(22, 0).addBox(16.0F, -47.0F, -12.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(22, 0)
						.addBox(25.0F, -47.0F, -12.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(0, 0).addBox(17.0F, -46.0F, -14.0F, 8.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(0, 0)
						.addBox(-35.0F, -90.0F, -14.0F, 8.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(22, 0).addBox(-27.0F, -91.0F, -12.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(22, 0)
						.addBox(-36.0F, -91.0F, -12.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(0, 16).addBox(-37.0F, -78.0F, 5.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(0, 16)
						.addBox(-29.0F, -78.0F, 5.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(0, 16).addBox(-37.0F, -78.0F, -7.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(0, 16)
						.addBox(-29.0F, -78.0F, -7.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(0, 0).addBox(-48.0F, -90.0F, -14.0F, 8.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(22, 0)
						.addBox(-40.0F, -91.0F, -12.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(22, 0).addBox(-49.0F, -91.0F, -12.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(0, 16)
						.addBox(-50.0F, -78.0F, 5.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(0, 16).addBox(-42.0F, -78.0F, 5.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(0, 16)
						.addBox(-50.0F, -78.0F, -7.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(0, 16).addBox(-42.0F, -78.0F, -7.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(0, 0)
						.addBox(-22.0F, -90.0F, -14.0F, 8.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(22, 0).addBox(-14.0F, -91.0F, -12.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(22, 0)
						.addBox(-23.0F, -91.0F, -12.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(0, 16).addBox(-24.0F, -78.0F, 5.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(0, 16)
						.addBox(-16.0F, -78.0F, 5.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(0, 16).addBox(-24.0F, -78.0F, -7.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(0, 16)
						.addBox(-16.0F, -78.0F, -7.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(0, 16).addBox(-3.0F, -78.0F, -7.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(0, 16)
						.addBox(-11.0F, -78.0F, -7.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(0, 16).addBox(-3.0F, -78.0F, 5.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(0, 16)
						.addBox(-11.0F, -78.0F, 5.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(22, 0).addBox(-10.0F, -91.0F, -12.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(22, 0)
						.addBox(-1.0F, -91.0F, -12.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(0, 0).addBox(-9.0F, -90.0F, -14.0F, 8.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(0, 0)
						.addBox(-35.0F, -68.0F, -14.0F, 8.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(22, 0).addBox(-27.0F, -69.0F, -12.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(22, 0)
						.addBox(-36.0F, -69.0F, -12.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(0, 16).addBox(-37.0F, -56.0F, 5.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(0, 16)
						.addBox(-29.0F, -56.0F, 5.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(0, 16).addBox(-37.0F, -56.0F, -7.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(0, 16)
						.addBox(-29.0F, -56.0F, -7.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(0, 0).addBox(-48.0F, -68.0F, -14.0F, 8.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(22, 0)
						.addBox(-40.0F, -69.0F, -12.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(22, 0).addBox(-49.0F, -69.0F, -12.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(0, 16)
						.addBox(-50.0F, -56.0F, 5.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(0, 16).addBox(-42.0F, -56.0F, 5.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(0, 16)
						.addBox(-50.0F, -56.0F, -7.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(0, 16).addBox(-42.0F, -56.0F, -7.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(0, 0)
						.addBox(-9.0F, -68.0F, -14.0F, 8.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(22, 0).addBox(-1.0F, -69.0F, -12.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(22, 0)
						.addBox(-10.0F, -69.0F, -12.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(0, 16).addBox(-11.0F, -56.0F, 5.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(0, 16)
						.addBox(-3.0F, -56.0F, 5.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(0, 16).addBox(-11.0F, -56.0F, -7.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(0, 16)
						.addBox(-3.0F, -56.0F, -7.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(0, 16).addBox(-16.0F, -56.0F, -7.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(0, 16)
						.addBox(-24.0F, -56.0F, -7.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(0, 16).addBox(-16.0F, -56.0F, 5.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(0, 16)
						.addBox(-24.0F, -56.0F, 5.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(22, 0).addBox(-23.0F, -69.0F, -12.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(22, 0)
						.addBox(-14.0F, -69.0F, -12.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(0, 0).addBox(-22.0F, -68.0F, -14.0F, 8.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(0, 0)
						.addBox(17.0F, -68.0F, -14.0F, 8.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(22, 0).addBox(25.0F, -69.0F, -12.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(22, 0)
						.addBox(16.0F, -69.0F, -12.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(0, 16).addBox(15.0F, -56.0F, 5.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(0, 16)
						.addBox(23.0F, -56.0F, 5.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(0, 16).addBox(15.0F, -56.0F, -7.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(0, 16)
						.addBox(23.0F, -56.0F, -7.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(0, 0).addBox(4.0F, -68.0F, -14.0F, 8.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(22, 0)
						.addBox(12.0F, -69.0F, -12.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(22, 0).addBox(3.0F, -69.0F, -12.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(0, 16)
						.addBox(2.0F, -56.0F, 5.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(0, 16).addBox(10.0F, -56.0F, 5.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(0, 16)
						.addBox(2.0F, -56.0F, -7.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(0, 16).addBox(10.0F, -56.0F, -7.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(0, 0)
						.addBox(43.0F, -68.0F, -14.0F, 8.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(22, 0).addBox(51.0F, -69.0F, -12.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(22, 0)
						.addBox(42.0F, -69.0F, -12.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(0, 16).addBox(41.0F, -56.0F, 5.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(0, 16)
						.addBox(49.0F, -56.0F, 5.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(0, 16).addBox(41.0F, -56.0F, -7.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(0, 16)
						.addBox(49.0F, -56.0F, -7.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(0, 16).addBox(36.0F, -56.0F, -7.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(0, 16)
						.addBox(28.0F, -56.0F, -7.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(0, 16).addBox(36.0F, -56.0F, 5.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(0, 16)
						.addBox(28.0F, -56.0F, 5.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(22, 0).addBox(29.0F, -69.0F, -12.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(22, 0)
						.addBox(38.0F, -69.0F, -12.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(0, 0).addBox(30.0F, -68.0F, -14.0F, 8.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(0, 0)
						.addBox(43.0F, -90.0F, -14.0F, 8.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(22, 0).addBox(51.0F, -91.0F, -12.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(22, 0)
						.addBox(42.0F, -91.0F, -12.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(0, 16).addBox(41.0F, -78.0F, 5.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(0, 16)
						.addBox(49.0F, -78.0F, 5.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(0, 16).addBox(41.0F, -78.0F, -7.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(0, 16)
						.addBox(49.0F, -78.0F, -7.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(0, 16).addBox(36.0F, -78.0F, -7.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(0, 16)
						.addBox(28.0F, -78.0F, -7.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(0, 16).addBox(36.0F, -78.0F, 5.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(0, 16)
						.addBox(28.0F, -78.0F, 5.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(22, 0).addBox(29.0F, -91.0F, -12.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(22, 0)
						.addBox(38.0F, -91.0F, -12.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(0, 0).addBox(30.0F, -90.0F, -14.0F, 8.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(0, 16)
						.addBox(10.0F, -78.0F, -7.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(0, 16).addBox(2.0F, -78.0F, -7.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(0, 16)
						.addBox(10.0F, -78.0F, 5.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(0, 16).addBox(2.0F, -78.0F, 5.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(22, 0)
						.addBox(3.0F, -91.0F, -12.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(22, 0).addBox(12.0F, -91.0F, -12.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(0, 0)
						.addBox(4.0F, -90.0F, -14.0F, 8.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(0, 16).addBox(23.0F, -78.0F, -7.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(0, 16)
						.addBox(15.0F, -78.0F, -7.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(0, 16).addBox(23.0F, -78.0F, 5.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(0, 16)
						.addBox(15.0F, -78.0F, 5.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(22, 0).addBox(16.0F, -91.0F, -12.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(22, 0)
						.addBox(25.0F, -91.0F, -12.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(0, 0).addBox(17.0F, -90.0F, -14.0F, 8.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, 24.0F, 0.0F));
		PartDefinition body_r1 = bb_main.addOrReplaceChild("body_r1",
				CubeListBuilder.create().texOffs(18, 4).addBox(-6.0F, -29.0F, -5.0F, 12.0F, 18.0F, 10.0F, new CubeDeformation(0.0F)).texOffs(52, 0).addBox(-2.0F, -17.0F, -6.0F, 4.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(18, 4)
						.addBox(-19.0F, -29.0F, -5.0F, 12.0F, 18.0F, 10.0F, new CubeDeformation(0.0F)).texOffs(52, 0).addBox(-15.0F, -17.0F, -6.0F, 4.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(18, 4)
						.addBox(7.0F, -29.0F, -5.0F, 12.0F, 18.0F, 10.0F, new CubeDeformation(0.0F)).texOffs(52, 0).addBox(11.0F, -17.0F, -6.0F, 4.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(52, 0)
						.addBox(24.0F, -17.0F, -6.0F, 4.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(18, 4).addBox(20.0F, -29.0F, -5.0F, 12.0F, 18.0F, 10.0F, new CubeDeformation(0.0F)).texOffs(18, 4)
						.addBox(-32.0F, -29.0F, -5.0F, 12.0F, 18.0F, 10.0F, new CubeDeformation(0.0F)).texOffs(52, 0).addBox(-28.0F, -17.0F, -6.0F, 4.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(52, 0)
						.addBox(-41.0F, -17.0F, -6.0F, 4.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(18, 4).addBox(-45.0F, -29.0F, -5.0F, 12.0F, 18.0F, 10.0F, new CubeDeformation(0.0F)).texOffs(52, 0)
						.addBox(-67.0F, -17.0F, -6.0F, 4.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(18, 4).addBox(-71.0F, -29.0F, -5.0F, 12.0F, 18.0F, 10.0F, new CubeDeformation(0.0F)).texOffs(52, 0)
						.addBox(-54.0F, -17.0F, -6.0F, 4.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(18, 4).addBox(-58.0F, -29.0F, -5.0F, 12.0F, 18.0F, 10.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(21.0F, -83.0F, 21.0F, 1.5708F, 0.0F, 0.0F));
		PartDefinition body_r2 = bb_main.addOrReplaceChild("body_r2",
				CubeListBuilder.create().texOffs(18, 4).addBox(-6.0F, -29.0F, -5.0F, 12.0F, 18.0F, 10.0F, new CubeDeformation(0.0F)).texOffs(52, 0).addBox(-2.0F, -17.0F, -6.0F, 4.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(52, 0)
						.addBox(11.0F, -17.0F, -6.0F, 4.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(18, 4).addBox(7.0F, -29.0F, -5.0F, 12.0F, 18.0F, 10.0F, new CubeDeformation(0.0F)).texOffs(52, 0)
						.addBox(-28.0F, -17.0F, -6.0F, 4.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(18, 4).addBox(-32.0F, -29.0F, -5.0F, 12.0F, 18.0F, 10.0F, new CubeDeformation(0.0F)).texOffs(52, 0)
						.addBox(-15.0F, -17.0F, -6.0F, 4.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(18, 4).addBox(-19.0F, -29.0F, -5.0F, 12.0F, 18.0F, 10.0F, new CubeDeformation(0.0F)).texOffs(18, 4)
						.addBox(-58.0F, -29.0F, -5.0F, 12.0F, 18.0F, 10.0F, new CubeDeformation(0.0F)).texOffs(52, 0).addBox(-54.0F, -17.0F, -6.0F, 4.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(52, 0)
						.addBox(-41.0F, -17.0F, -6.0F, 4.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(18, 4).addBox(-45.0F, -29.0F, -5.0F, 12.0F, 18.0F, 10.0F, new CubeDeformation(0.0F)).texOffs(52, 0)
						.addBox(-80.0F, -17.0F, -6.0F, 4.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(18, 4).addBox(-84.0F, -29.0F, -5.0F, 12.0F, 18.0F, 10.0F, new CubeDeformation(0.0F)).texOffs(52, 0)
						.addBox(-67.0F, -17.0F, -6.0F, 4.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(18, 4).addBox(-71.0F, -29.0F, -5.0F, 12.0F, 18.0F, 10.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(34.0F, -61.0F, 21.0F, 1.5708F, 0.0F, 0.0F));
		PartDefinition body_r3 = bb_main.addOrReplaceChild("body_r3",
				CubeListBuilder.create().texOffs(18, 4).addBox(-6.0F, -29.0F, -5.0F, 12.0F, 18.0F, 10.0F, new CubeDeformation(0.0F)).texOffs(52, 0).addBox(-2.0F, -17.0F, -6.0F, 4.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(18, 4)
						.addBox(-19.0F, -29.0F, -5.0F, 12.0F, 18.0F, 10.0F, new CubeDeformation(0.0F)).texOffs(52, 0).addBox(-15.0F, -17.0F, -6.0F, 4.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(18, 4)
						.addBox(7.0F, -29.0F, -5.0F, 12.0F, 18.0F, 10.0F, new CubeDeformation(0.0F)).texOffs(52, 0).addBox(11.0F, -17.0F, -6.0F, 4.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(52, 0)
						.addBox(24.0F, -17.0F, -6.0F, 4.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(18, 4).addBox(20.0F, -29.0F, -5.0F, 12.0F, 18.0F, 10.0F, new CubeDeformation(0.0F)).texOffs(18, 4)
						.addBox(-58.0F, -29.0F, -5.0F, 12.0F, 18.0F, 10.0F, new CubeDeformation(0.0F)).texOffs(52, 0).addBox(-54.0F, -17.0F, -6.0F, 4.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(18, 4)
						.addBox(-71.0F, -29.0F, -5.0F, 12.0F, 18.0F, 10.0F, new CubeDeformation(0.0F)).texOffs(52, 0).addBox(-67.0F, -17.0F, -6.0F, 4.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(18, 4)
						.addBox(-45.0F, -29.0F, -5.0F, 12.0F, 18.0F, 10.0F, new CubeDeformation(0.0F)).texOffs(52, 0).addBox(-41.0F, -17.0F, -6.0F, 4.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(52, 0)
						.addBox(-28.0F, -17.0F, -6.0F, 4.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(18, 4).addBox(-32.0F, -29.0F, -5.0F, 12.0F, 18.0F, 10.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(21.0F, -39.0F, 21.0F, 1.5708F, 0.0F, 0.0F));
		PartDefinition body_r4 = bb_main.addOrReplaceChild("body_r4",
				CubeListBuilder.create().texOffs(18, 4).addBox(-6.0F, -29.0F, -5.0F, 12.0F, 18.0F, 10.0F, new CubeDeformation(0.0F)).texOffs(52, 0).addBox(-2.0F, -17.0F, -6.0F, 4.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(52, 0)
						.addBox(11.0F, -17.0F, -6.0F, 4.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(18, 4).addBox(7.0F, -29.0F, -5.0F, 12.0F, 18.0F, 10.0F, new CubeDeformation(0.0F)).texOffs(52, 0)
						.addBox(-28.0F, -17.0F, -6.0F, 4.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(18, 4).addBox(-32.0F, -29.0F, -5.0F, 12.0F, 18.0F, 10.0F, new CubeDeformation(0.0F)).texOffs(52, 0)
						.addBox(-15.0F, -17.0F, -6.0F, 4.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(18, 4).addBox(-19.0F, -29.0F, -5.0F, 12.0F, 18.0F, 10.0F, new CubeDeformation(0.0F)).texOffs(18, 4)
						.addBox(-71.0F, -29.0F, -5.0F, 12.0F, 18.0F, 10.0F, new CubeDeformation(0.0F)).texOffs(52, 0).addBox(-67.0F, -17.0F, -6.0F, 4.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(18, 4)
						.addBox(-84.0F, -29.0F, -5.0F, 12.0F, 18.0F, 10.0F, new CubeDeformation(0.0F)).texOffs(52, 0).addBox(-80.0F, -17.0F, -6.0F, 4.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(18, 4)
						.addBox(-45.0F, -29.0F, -5.0F, 12.0F, 18.0F, 10.0F, new CubeDeformation(0.0F)).texOffs(52, 0).addBox(-41.0F, -17.0F, -6.0F, 4.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(52, 0)
						.addBox(-54.0F, -17.0F, -6.0F, 4.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(18, 4).addBox(-58.0F, -29.0F, -5.0F, 12.0F, 18.0F, 10.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(34.0F, -17.0F, 21.0F, 1.5708F, 0.0F, 0.0F));
		return LayerDefinition.create(meshdefinition, 64, 32);
	}

	public void setupAnim(LivingEntityRenderState state) {
		float limbSwing = state.walkAnimationPos;
		float limbSwingAmount = state.walkAnimationSpeed;
		float ageInTicks = state.ageInTicks;
		float netHeadYaw = state.yRot;
		float headPitch = state.xRot;

	}
}