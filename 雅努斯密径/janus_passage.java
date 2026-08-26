// Made with Blockbench 5.0.7
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


public class janus_passage<T extends Entity> extends EntityModel<T> {
	// This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("modid", "janus_passage"), "main");
	private final ModelPart bone2;
	private final ModelPart bone;
	private final ModelPart right;
	private final ModelPart bone5;
	private final ModelPart left;
	private final ModelPart bone6;
	private final ModelPart core;
	private final ModelPart down;
	private final ModelPart up;

	public janus_passage(ModelPart root) {
		this.bone2 = root.getChild("bone2");
		this.bone = this.bone2.getChild("bone");
		this.right = this.bone2.getChild("right");
		this.bone5 = this.right.getChild("bone5");
		this.left = this.bone2.getChild("left");
		this.bone6 = this.left.getChild("bone6");
		this.core = this.bone2.getChild("core");
		this.down = this.core.getChild("down");
		this.up = this.core.getChild("up");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition bone2 = partdefinition.addOrReplaceChild("bone2", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));

		PartDefinition bone = bone2.addOrReplaceChild("bone", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition cube_r1 = bone.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(0, 0).addBox(-1.0F, -1.0F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -1.0F, 0.0F, 0.0F, -0.7854F, 0.9599F));

		PartDefinition right = bone2.addOrReplaceChild("right", CubeListBuilder.create(), PartPose.offset(-0.5F, -3.0F, 1.0F));

		PartDefinition cube_r2 = right.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(1, 1).addBox(-0.5F, -8.0F, 0.0F, 1.0F, 9.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0837F, -3.4245F, 4.9363F, 0.0873F, 0.1745F, 0.0F));

		PartDefinition cube_r3 = right.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(0, 0).addBox(-0.5F, -7.0F, 0.0F, 1.0F, 8.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.7854F, 0.0F, -0.2618F));

		PartDefinition bone5 = right.addOrReplaceChild("bone5", CubeListBuilder.create(), PartPose.offsetAndRotation(-1.1673F, -12.3378F, 4.0561F, 0.0F, 0.0F, 0.0436F));

		PartDefinition cube_r4 = bone5.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(1, 1).addBox(-1.0F, -9.0F, 0.0F, 1.0F, 9.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4701F, 1.2048F, -1.7025F, 0.127F, -0.0929F, 0.0871F));

		PartDefinition cube_r5 = bone5.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(1, 1).addBox(-0.5F, -6.0F, -1.0F, 1.0F, 12.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.2618F, 0.0873F, 0.0436F));

		PartDefinition left = bone2.addOrReplaceChild("left", CubeListBuilder.create(), PartPose.offset(-0.5F, -3.0F, -1.0F));

		PartDefinition cube_r6 = left.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(1, 1).addBox(-0.5F, -8.0F, -2.0F, 1.0F, 9.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0837F, -3.4245F, -4.9363F, -0.0873F, -0.1745F, 0.0F));

		PartDefinition cube_r7 = left.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(0, 0).addBox(-0.5F, -7.0F, -3.0F, 1.0F, 8.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.7854F, 0.0F, -0.2618F));

		PartDefinition bone6 = left.addOrReplaceChild("bone6", CubeListBuilder.create(), PartPose.offsetAndRotation(-1.1673F, -12.3378F, -4.0561F, 0.0F, 0.0F, 0.0436F));

		PartDefinition cube_r8 = bone6.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(1, 1).addBox(-1.0F, -9.0F, -2.0F, 1.0F, 9.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4701F, 1.2048F, 1.7025F, -0.127F, 0.0929F, 0.0871F));

		PartDefinition cube_r9 = bone6.addOrReplaceChild("cube_r9", CubeListBuilder.create().texOffs(1, 1).addBox(-0.5F, -6.0F, -1.0F, 1.0F, 12.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.2618F, -0.0873F, 0.0436F));

		PartDefinition core = bone2.addOrReplaceChild("core", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition cube_r10 = core.addOrReplaceChild("cube_r10", CubeListBuilder.create().texOffs(-4, -2).mirror().addBox(-2.0F, -2.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-2.0F, -10.0F, 0.0F, -0.7854F, 0.0F, 0.0F));

		PartDefinition down = core.addOrReplaceChild("down", CubeListBuilder.create(), PartPose.offset(-2.0F, -6.5F, 0.0F));

		PartDefinition cube_r11 = down.addOrReplaceChild("cube_r11", CubeListBuilder.create().texOffs(1, 0).mirror().addBox(-0.5F, -1.5F, -1.5F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.0F, 1.0F, 0.0F, -0.7854F, 0.0F, 0.0F));

		PartDefinition cube_r12 = down.addOrReplaceChild("cube_r12", CubeListBuilder.create().texOffs(2, 1).mirror().addBox(-0.5F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.0F, 2.0F, 0.0F, -0.7854F, 0.0F, 0.0F));

		PartDefinition up = core.addOrReplaceChild("up", CubeListBuilder.create(), PartPose.offset(-2.0F, -15.5F, 0.0F));

		PartDefinition cube_r13 = up.addOrReplaceChild("cube_r13", CubeListBuilder.create().texOffs(1, 0).mirror().addBox(-0.5F, -1.5F, -1.5F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.0F, 2.0F, 0.0F, -0.7854F, 0.0F, 0.0F));

		PartDefinition cube_r14 = up.addOrReplaceChild("cube_r14", CubeListBuilder.create().texOffs(2, 1).mirror().addBox(-0.5F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.7854F, 0.0F, 0.0F));

		return LayerDefinition.create(meshdefinition, 16, 16);
	}

	@Override
	public void setupAnim(Entity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {

	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		bone2.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}