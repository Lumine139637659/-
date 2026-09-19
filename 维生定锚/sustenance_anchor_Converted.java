// Made with Blockbench 5.1.6
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


public class sustenance_anchor_Converted<T extends Entity> extends EntityModel<T> {
	// This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("modid", "sustenance_anchor_converted"), "main");
	private final ModelPart 基座2;
	private final ModelPart group2;
	private final ModelPart 主体;
	private final ModelPart 外框;
	private final ModelPart group3;
	private final ModelPart group4;
	private final ModelPart group5;
	private final ModelPart group6;
	private final ModelPart 约束器;
	private final ModelPart 角点;
	private final ModelPart 面;
	private final ModelPart group7;
	private final ModelPart group8;
	private final ModelPart group9;
	private final ModelPart group10;
	private final ModelPart group11;
	private final ModelPart group12;
	private final ModelPart group13;
	private final ModelPart group14;
	private final ModelPart group15;
	private final ModelPart group16;
	private final ModelPart group17;
	private final ModelPart group18;
	private final ModelPart group19;
	private final ModelPart group20;
	private final ModelPart group21;
	private final ModelPart group22;
	private final ModelPart group23;
	private final ModelPart group24;
	private final ModelPart 内部立方;
	private final ModelPart 基座;
	private final ModelPart group;

	public sustenance_anchor_Converted(ModelPart root) {
		this.基座2 = root.getChild("基座2");
		this.group2 = this.基座2.getChild("group2");
		this.主体 = root.getChild("主体");
		this.外框 = this.主体.getChild("外框");
		this.group3 = this.外框.getChild("group3");
		this.group4 = this.外框.getChild("group4");
		this.group5 = this.外框.getChild("group5");
		this.group6 = this.外框.getChild("group6");
		this.约束器 = this.主体.getChild("约束器");
		this.角点 = this.约束器.getChild("角点");
		this.面 = this.约束器.getChild("面");
		this.group7 = this.面.getChild("group7");
		this.group8 = this.group7.getChild("group8");
		this.group9 = this.group7.getChild("group9");
		this.group10 = this.面.getChild("group10");
		this.group11 = this.group10.getChild("group11");
		this.group12 = this.group10.getChild("group12");
		this.group13 = this.面.getChild("group13");
		this.group14 = this.group13.getChild("group14");
		this.group15 = this.group13.getChild("group15");
		this.group16 = this.面.getChild("group16");
		this.group17 = this.group16.getChild("group17");
		this.group18 = this.group16.getChild("group18");
		this.group19 = this.面.getChild("group19");
		this.group20 = this.group19.getChild("group20");
		this.group21 = this.group19.getChild("group21");
		this.group22 = this.面.getChild("group22");
		this.group23 = this.group22.getChild("group23");
		this.group24 = this.group22.getChild("group24");
		this.内部立方 = this.主体.getChild("内部立方");
		this.基座 = root.getChild("基座");
		this.group = this.基座.getChild("group");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition 基座2 = partdefinition.addOrReplaceChild("基座2", CubeListBuilder.create().texOffs(14, 2).addBox(-2.0F, -12.0F, 0.0F, 2.0F, 12.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(1.0F, 40.0F, -1.0F));

		PartDefinition group2 = 基座2.addOrReplaceChild("group2", CubeListBuilder.create(), PartPose.offset(2.5F, -7.5F, 1.0F));

		PartDefinition cube_r1 = group2.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(0, 0).addBox(-3.0F, -0.5F, -4.0F, 7.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(0, 2).addBox(3.0F, -0.5F, -3.0F, 1.0F, 1.0F, 7.0F, new CubeDeformation(0.0F))
		.texOffs(0, 2).addBox(-4.0F, -0.5F, -4.0F, 1.0F, 1.0F, 7.0F, new CubeDeformation(0.0F))
		.texOffs(0, 2).addBox(-4.0F, -0.5F, 3.0F, 7.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.5F, 2.0F, 0.0F, 0.0F, 0.0F, 0.3927F));

		PartDefinition 主体 = partdefinition.addOrReplaceChild("主体", CubeListBuilder.create(), PartPose.offset(7.0F, 23.0F, 6.0F));

		PartDefinition 外框 = 主体.addOrReplaceChild("外框", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition group3 = 外框.addOrReplaceChild("group3", CubeListBuilder.create(), PartPose.offset(-1.0F, 0.0F, -13.0F));

		PartDefinition cube_r2 = group3.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(0, 1).addBox(-6.0F, 6.0F, -7.0F, 12.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(0, 2).addBox(6.0F, 6.0F, -7.0F, 1.0F, 1.0F, 13.0F, new CubeDeformation(0.0F))
		.texOffs(0, 1).addBox(-7.0F, -7.0F, -7.0F, 1.0F, 14.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.0F, -7.0F, 7.0F, 0.7854F, 0.0F, 0.0F));

		PartDefinition group4 = 外框.addOrReplaceChild("group4", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition cube_r3 = group4.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(0, 1).addBox(6.0F, -7.0F, 6.0F, 1.0F, 14.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(0, 1).addBox(-6.0F, -7.0F, 6.0F, 12.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(0, 2).addBox(-7.0F, -7.0F, -6.0F, 1.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.0F, -7.0F, -6.0F, 0.7854F, 0.0F, 0.0F));

		PartDefinition group5 = 外框.addOrReplaceChild("group5", CubeListBuilder.create(), PartPose.offset(-1.0F, 0.0F, -13.0F));

		PartDefinition cube_r4 = group5.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(1, 3).addBox(6.0F, -6.0F, -7.0F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(1, 4).mirror().addBox(1.0F, -7.0F, -7.0F, 5.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false)
		.texOffs(6, 4).addBox(6.0F, -7.0F, -7.0F, 1.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.0F, -7.0F, 7.0F, 0.7854F, 0.0F, 0.0F));

		PartDefinition group6 = 外框.addOrReplaceChild("group6", CubeListBuilder.create(), PartPose.offset(-1.0F, 0.0F, -13.0F));

		PartDefinition cube_r5 = group6.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(6, 2).addBox(-7.0F, -6.0F, 6.0F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(0, 3).addBox(-6.0F, -7.0F, 6.0F, 5.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(0, 3).addBox(-7.0F, -7.0F, 1.0F, 1.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.0F, -7.0F, 7.0F, -0.7854F, 0.0F, 0.0F));

		PartDefinition 约束器 = 主体.addOrReplaceChild("约束器", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition 角点 = 约束器.addOrReplaceChild("角点", CubeListBuilder.create(), PartPose.offset(-7.0F, -7.5F, -6.0F));

		PartDefinition cube_r6 = 角点.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(14, 14).addBox(-6.0F, 4.0F, -6.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(14, 14).addBox(4.0F, 4.0F, -6.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(14, 14).addBox(4.0F, -6.0F, -6.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(14, 14).addBox(-6.0F, -6.0F, -6.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(14, 14).addBox(-6.0F, 4.0F, 4.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(14, 14).addBox(4.0F, 4.0F, 4.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(14, 14).addBox(4.0F, -6.0F, 4.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(14, 14).addBox(-6.0F, -6.0F, 4.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.5F, 0.0F, 0.7854F, 0.0F, 0.0F));

		PartDefinition 面 = 约束器.addOrReplaceChild("面", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition group7 = 面.addOrReplaceChild("group7", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition group8 = group7.addOrReplaceChild("group8", CubeListBuilder.create(), PartPose.offset(-9.0F, -3.0F, -10.0F));

		PartDefinition cube_r7 = group8.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(14, 15).addBox(2.0F, -4.0F, 4.0F, 1.0F, 8.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(14, 15).addBox(1.0F, -4.0F, 4.0F, 1.0F, 8.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(14, 15).addBox(0.0F, -4.0F, 4.0F, 1.0F, 8.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(14, 15).addBox(3.0F, -4.0F, 4.0F, 1.0F, 8.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(14, 15).addBox(-1.0F, -4.0F, 4.0F, 1.0F, 8.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(14, 15).addBox(-2.0F, -4.0F, 4.0F, 1.0F, 8.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(14, 15).addBox(-3.0F, -4.0F, 4.0F, 1.0F, 8.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(14, 15).addBox(-4.0F, -4.0F, 4.0F, 1.0F, 8.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0F, -4.0F, 4.0F, 0.7854F, 0.0F, 0.0F));

		PartDefinition group9 = group7.addOrReplaceChild("group9", CubeListBuilder.create(), PartPose.offset(-9.0F, -3.0F, -10.0F));

		PartDefinition cube_r8 = group9.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(14, 15).addBox(-4.0F, -3.0F, 4.0F, 8.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(14, 15).addBox(-4.0F, -2.0F, 4.0F, 8.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(14, 15).addBox(-4.0F, -1.0F, 4.0F, 8.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(14, 15).addBox(-4.0F, -4.0F, 4.0F, 8.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(14, 15).addBox(-4.0F, 0.0F, 4.0F, 8.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(14, 15).addBox(-4.0F, 1.0F, 4.0F, 8.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(14, 15).addBox(-4.0F, 2.0F, 4.0F, 8.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(14, 15).addBox(-4.0F, 3.0F, 4.0F, 8.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0F, -4.0F, 4.0F, 0.7854F, 0.0F, 0.0F));

		PartDefinition group10 = 面.addOrReplaceChild("group10", CubeListBuilder.create(), PartPose.offset(-9.0F, -3.0F, -10.0F));

		PartDefinition group11 = group10.addOrReplaceChild("group11", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition cube_r9 = group11.addOrReplaceChild("cube_r9", CubeListBuilder.create().texOffs(14, 15).addBox(-4.0F, -3.0F, -4.0F, 8.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(14, 15).addBox(-4.0F, -2.0F, -4.0F, 8.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(14, 15).addBox(-4.0F, -1.0F, -4.0F, 8.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(14, 15).addBox(-4.0F, -4.0F, -4.0F, 8.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(14, 15).addBox(-4.0F, 0.0F, -4.0F, 8.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(14, 15).addBox(-4.0F, 1.0F, -4.0F, 8.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(14, 15).addBox(-4.0F, 2.0F, -4.0F, 8.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(14, 15).addBox(-4.0F, 3.0F, -4.0F, 8.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0F, -4.0F, 4.0F, 0.7854F, 0.0F, 0.0F));

		PartDefinition group12 = group10.addOrReplaceChild("group12", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition cube_r10 = group12.addOrReplaceChild("cube_r10", CubeListBuilder.create().texOffs(14, 15).addBox(2.0F, -4.0F, -4.0F, 1.0F, 8.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(14, 15).addBox(1.0F, -4.0F, -4.0F, 1.0F, 8.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(14, 15).addBox(0.0F, -4.0F, -4.0F, 1.0F, 8.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(14, 15).addBox(3.0F, -4.0F, -4.0F, 1.0F, 8.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(14, 15).addBox(-1.0F, -4.0F, -4.0F, 1.0F, 8.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(14, 15).addBox(-2.0F, -4.0F, -4.0F, 1.0F, 8.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(14, 15).addBox(-3.0F, -4.0F, -4.0F, 1.0F, 8.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(14, 15).addBox(-4.0F, -4.0F, -4.0F, 1.0F, 8.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0F, -4.0F, 4.0F, 0.7854F, 0.0F, 0.0F));

		PartDefinition group13 = 面.addOrReplaceChild("group13", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition group14 = group13.addOrReplaceChild("group14", CubeListBuilder.create(), PartPose.offset(-9.0F, -3.0F, -10.0F));

		PartDefinition cube_r11 = group14.addOrReplaceChild("cube_r11", CubeListBuilder.create().texOffs(14, 3).addBox(-4.0F, -4.0F, 2.0F, 8.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(14, 3).addBox(-4.0F, -4.0F, 1.0F, 8.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(14, 3).addBox(-4.0F, -4.0F, 0.0F, 8.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(14, 3).addBox(-4.0F, -4.0F, 3.0F, 8.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(14, 3).addBox(-4.0F, -4.0F, -1.0F, 8.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(14, 3).addBox(-4.0F, -4.0F, -2.0F, 8.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(14, 3).addBox(-4.0F, -4.0F, -3.0F, 8.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(14, 3).addBox(-4.0F, -4.0F, -4.0F, 8.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0F, -4.0F, 4.0F, 0.7854F, 0.0F, 0.0F));

		PartDefinition group15 = group13.addOrReplaceChild("group15", CubeListBuilder.create(), PartPose.offset(-9.0F, -3.0F, -10.0F));

		PartDefinition cube_r12 = group15.addOrReplaceChild("cube_r12", CubeListBuilder.create().texOffs(14, 3).addBox(2.0F, -4.0F, -4.0F, 1.0F, 0.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(14, 3).addBox(1.0F, -4.0F, -4.0F, 1.0F, 0.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(14, 3).addBox(0.0F, -4.0F, -4.0F, 1.0F, 0.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(14, 3).addBox(3.0F, -4.0F, -4.0F, 1.0F, 0.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(14, 3).addBox(-1.0F, -4.0F, -4.0F, 1.0F, 0.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(14, 3).addBox(-2.0F, -4.0F, -4.0F, 1.0F, 0.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(14, 3).addBox(-3.0F, -4.0F, -4.0F, 1.0F, 0.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(14, 3).addBox(-4.0F, -4.0F, -4.0F, 1.0F, 0.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0F, -4.0F, 4.0F, 0.7854F, 0.0F, 0.0F));

		PartDefinition group16 = 面.addOrReplaceChild("group16", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition group17 = group16.addOrReplaceChild("group17", CubeListBuilder.create(), PartPose.offset(-9.0F, -3.0F, -10.0F));

		PartDefinition cube_r13 = group17.addOrReplaceChild("cube_r13", CubeListBuilder.create().texOffs(14, 3).addBox(-4.0F, 4.0F, 2.0F, 8.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(14, 3).addBox(-4.0F, 4.0F, 1.0F, 8.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(14, 3).addBox(-4.0F, 4.0F, 0.0F, 8.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(14, 3).addBox(-4.0F, 4.0F, 3.0F, 8.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(14, 3).addBox(-4.0F, 4.0F, -1.0F, 8.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(14, 3).addBox(-4.0F, 4.0F, -2.0F, 8.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(14, 3).addBox(-4.0F, 4.0F, -3.0F, 8.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(14, 3).addBox(-4.0F, 4.0F, -4.0F, 8.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0F, -4.0F, 4.0F, 0.7854F, 0.0F, 0.0F));

		PartDefinition group18 = group16.addOrReplaceChild("group18", CubeListBuilder.create(), PartPose.offset(-9.0F, -3.0F, -10.0F));

		PartDefinition cube_r14 = group18.addOrReplaceChild("cube_r14", CubeListBuilder.create().texOffs(14, 3).addBox(2.0F, 4.0F, -4.0F, 1.0F, 0.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(14, 3).addBox(1.0F, 4.0F, -4.0F, 1.0F, 0.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(14, 3).addBox(0.0F, 4.0F, -4.0F, 1.0F, 0.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(14, 3).addBox(3.0F, 4.0F, -4.0F, 1.0F, 0.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(14, 3).addBox(-1.0F, 4.0F, -4.0F, 1.0F, 0.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(14, 3).addBox(-2.0F, 4.0F, -4.0F, 1.0F, 0.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(14, 3).addBox(-3.0F, 4.0F, -4.0F, 1.0F, 0.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(14, 3).addBox(-4.0F, 4.0F, -4.0F, 1.0F, 0.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0F, -4.0F, 4.0F, 0.7854F, 0.0F, 0.0F));

		PartDefinition group19 = 面.addOrReplaceChild("group19", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition group20 = group19.addOrReplaceChild("group20", CubeListBuilder.create(), PartPose.offset(-9.0F, -3.0F, -10.0F));

		PartDefinition cube_r15 = group20.addOrReplaceChild("cube_r15", CubeListBuilder.create().texOffs(0, 15).addBox(4.0F, -4.0F, 2.0F, 0.0F, 8.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(0, 15).addBox(4.0F, -4.0F, 1.0F, 0.0F, 8.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(0, 15).addBox(4.0F, -4.0F, 0.0F, 0.0F, 8.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(0, 15).addBox(4.0F, -4.0F, 3.0F, 0.0F, 8.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(0, 15).addBox(4.0F, -4.0F, -1.0F, 0.0F, 8.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(0, 15).addBox(4.0F, -4.0F, -2.0F, 0.0F, 8.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(0, 15).addBox(4.0F, -4.0F, -3.0F, 0.0F, 8.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(0, 15).addBox(4.0F, -4.0F, -4.0F, 0.0F, 8.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0F, -4.0F, 4.0F, 0.7854F, 0.0F, 0.0F));

		PartDefinition group21 = group19.addOrReplaceChild("group21", CubeListBuilder.create(), PartPose.offset(-9.0F, -3.0F, -10.0F));

		PartDefinition cube_r16 = group21.addOrReplaceChild("cube_r16", CubeListBuilder.create().texOffs(0, 15).addBox(4.0F, -3.0F, -4.0F, 0.0F, 1.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(0, 15).addBox(4.0F, -2.0F, -4.0F, 0.0F, 1.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(0, 15).addBox(4.0F, -1.0F, -4.0F, 0.0F, 1.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(0, 15).addBox(4.0F, -4.0F, -4.0F, 0.0F, 1.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(0, 15).addBox(4.0F, 0.0F, -4.0F, 0.0F, 1.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(0, 15).addBox(4.0F, 1.0F, -4.0F, 0.0F, 1.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(0, 15).addBox(4.0F, 2.0F, -4.0F, 0.0F, 1.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(0, 15).addBox(4.0F, 3.0F, -4.0F, 0.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0F, -4.0F, 4.0F, 0.7854F, 0.0F, 0.0F));

		PartDefinition group22 = 面.addOrReplaceChild("group22", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition group23 = group22.addOrReplaceChild("group23", CubeListBuilder.create(), PartPose.offset(-9.0F, -3.0F, -10.0F));

		PartDefinition cube_r17 = group23.addOrReplaceChild("cube_r17", CubeListBuilder.create().texOffs(0, 15).addBox(-4.0F, -3.0F, -4.0F, 0.0F, 1.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(0, 15).addBox(-4.0F, -2.0F, -4.0F, 0.0F, 1.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(0, 15).addBox(-4.0F, -1.0F, -4.0F, 0.0F, 1.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(0, 15).addBox(-4.0F, -4.0F, -4.0F, 0.0F, 1.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(0, 15).addBox(-4.0F, 0.0F, -4.0F, 0.0F, 1.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(0, 15).addBox(-4.0F, 1.0F, -4.0F, 0.0F, 1.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(0, 15).addBox(-4.0F, 2.0F, -4.0F, 0.0F, 1.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(0, 15).addBox(-4.0F, 3.0F, -4.0F, 0.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0F, -4.0F, 4.0F, 0.7854F, 0.0F, 0.0F));

		PartDefinition group24 = group22.addOrReplaceChild("group24", CubeListBuilder.create(), PartPose.offset(-9.0F, -3.0F, -10.0F));

		PartDefinition cube_r18 = group24.addOrReplaceChild("cube_r18", CubeListBuilder.create().texOffs(0, 15).addBox(-4.0F, -4.0F, 2.0F, 0.0F, 8.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(0, 15).addBox(-4.0F, -4.0F, 1.0F, 0.0F, 8.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(0, 15).addBox(-4.0F, -4.0F, 0.0F, 0.0F, 8.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(0, 15).addBox(-4.0F, -4.0F, 3.0F, 0.0F, 8.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(0, 15).addBox(-4.0F, -4.0F, -1.0F, 0.0F, 8.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(0, 15).addBox(-4.0F, -4.0F, -2.0F, 0.0F, 8.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(0, 15).addBox(-4.0F, -4.0F, -3.0F, 0.0F, 8.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(0, 15).addBox(-4.0F, -4.0F, -4.0F, 0.0F, 8.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0F, -4.0F, 4.0F, 0.7854F, 0.0F, 0.0F));

		PartDefinition 内部立方 = 主体.addOrReplaceChild("内部立方", CubeListBuilder.create(), PartPose.offset(-11.0F, -1.0F, -12.0F));

		PartDefinition cube_r19 = 内部立方.addOrReplaceChild("cube_r19", CubeListBuilder.create().texOffs(15, 15).addBox(2.0F, -2.0F, 2.0F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(15, 15).addBox(2.0F, -2.0F, -3.0F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(15, 15).addBox(-3.0F, -2.0F, 2.0F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(15, 15).addBox(-3.0F, -2.0F, -3.0F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(15, 15).addBox(-3.0F, -3.0F, -3.0F, 1.0F, 1.0F, 5.0F, new CubeDeformation(0.0F))
		.texOffs(15, 15).addBox(-3.0F, -3.0F, 2.0F, 5.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(15, 15).addBox(-2.0F, -3.0F, -3.0F, 5.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(15, 15).addBox(2.0F, -3.0F, -2.0F, 1.0F, 1.0F, 5.0F, new CubeDeformation(0.0F))
		.texOffs(15, 15).addBox(2.0F, 2.0F, -2.0F, 1.0F, 1.0F, 5.0F, new CubeDeformation(0.0F))
		.texOffs(15, 15).addBox(-3.0F, 2.0F, -3.0F, 1.0F, 1.0F, 5.0F, new CubeDeformation(0.0F))
		.texOffs(15, 15).addBox(-3.0F, 2.0F, 2.0F, 5.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(15, 15).addBox(-2.0F, 2.0F, -3.0F, 5.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.0F, -6.0F, 6.0F, 0.0F, 0.0F, -0.7854F));

		PartDefinition 基座 = partdefinition.addOrReplaceChild("基座", CubeListBuilder.create().texOffs(14, 0).addBox(-2.0F, -48.0F, 0.0F, 2.0F, 12.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(1.0F, 40.0F, -1.0F));

		PartDefinition group = 基座.addOrReplaceChild("group", CubeListBuilder.create(), PartPose.offset(2.5F, -7.5F, 1.0F));

		PartDefinition cube_r20 = group.addOrReplaceChild("cube_r20", CubeListBuilder.create().texOffs(0, 0).mirror().addBox(-4.0F, -0.5F, -4.0F, 7.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false)
		.texOffs(0, 0).mirror().addBox(-4.0F, -0.5F, -3.0F, 1.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)).mirror(false)
		.texOffs(0, 0).mirror().addBox(3.0F, -0.5F, -4.0F, 1.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)).mirror(false)
		.texOffs(0, 2).mirror().addBox(-3.0F, -0.5F, 3.0F, 7.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-3.5F, -34.0F, 0.0F, 0.0F, 0.0F, -0.3927F));

		return LayerDefinition.create(meshdefinition, 16, 16);
	}

	@Override
	public void setupAnim(Entity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {

	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		基座2.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		主体.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		基座.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}