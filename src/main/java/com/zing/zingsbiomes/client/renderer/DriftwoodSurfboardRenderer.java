package com.zing.zingsbiomes.client.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.model.EntityModel;
import net.minecraft.resources.Identifier;
import org.joml.Matrix4f;

import com.zing.zingsbiomes.entity.DriftwoodSurfboardEntity;
import com.zing.zingsbiomes.client.model.Modelsurfboard;

public class DriftwoodSurfboardRenderer extends EntityRenderer<DriftwoodSurfboardEntity, LivingEntityRenderState> {
	private final Identifier entityTexture = Identifier.parse("zings_biomes:textures/entities/surfboard_driftwood.png");
	private final Modelsurfboard model;

	public DriftwoodSurfboardRenderer(EntityRendererProvider.Context context) {
		super(context);
		this.model = new Modelsurfboard(context.bakeLayer(Modelsurfboard.LAYER_LOCATION));
	}

	@Override
	public LivingEntityRenderState createRenderState() {
		return new LivingEntityRenderState();
	}

	@Override
	public void extractRenderState(DriftwoodSurfboardEntity entity, LivingEntityRenderState state, float partialTicks) {
		super.extractRenderState(entity, state, partialTicks);
	}

	@Override
	public void submit(LivingEntityRenderState state, PoseStack poseStack, SubmitNodeCollector submitNodeCollector, CameraRenderState camera) {
		poseStack.pushPose();
		poseStack.mulPose(new Matrix4f().rotate(Axis.YP.rotationDegrees(180.0F - state.yRot)));
		model.setupAnim(state);
		submitNodeCollector.submitModel(model, state, poseStack, model.renderType(entityTexture), state.lightCoords, 0, state.outlineColor);
		poseStack.popPose();
		super.submit(state, poseStack, submitNodeCollector, camera);
	}
}