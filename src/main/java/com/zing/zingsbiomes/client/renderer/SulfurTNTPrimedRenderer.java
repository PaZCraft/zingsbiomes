package com.zing.zingsbiomes.client.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import com.zing.zingsbiomes.entity.SulfurTNTPrimedEntity;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.block.BlockModelResolver;
import net.minecraft.client.renderer.block.model.BlockDisplayContext;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.TntMinecartRenderer;
import net.minecraft.client.renderer.entity.state.TntRenderState;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.util.Mth;

public class SulfurTNTPrimedRenderer extends EntityRenderer<SulfurTNTPrimedEntity, TntRenderState> {
	private static final BlockDisplayContext BLOCK_DISPLAY_CONTEXT = BlockDisplayContext.create();
	private final BlockModelResolver blockModelResolver;

	public SulfurTNTPrimedRenderer(EntityRendererProvider.Context context) {
		super(context);
		this.shadowRadius = 0.5F;
		this.blockModelResolver = context.getBlockModelResolver();
	}

	@Override
	public void submit(TntRenderState state, PoseStack poseStack, SubmitNodeCollector submitNodeCollector, CameraRenderState camera) {
		poseStack.pushPose();
		poseStack.translate(0.0F, 0.5F, 0.0F);
		float fuse = state.fuseRemainingInTicks;
		if (fuse < 10.0F) {
			float scale = 1.0F + getSwellAmount(fuse);
			poseStack.scale(scale, scale, scale);
		}

		poseStack.rotateDegrees(Axis.YP, -90.0F);
		poseStack.translate(-0.5F, -0.5F, 0.5F);
		poseStack.rotateDegrees(Axis.YP, 90.0F);
		if (!state.blockState.isEmpty()) {
			TntMinecartRenderer.submitWhiteSolidBlock(state.blockState, poseStack, submitNodeCollector, state.lightCoords, isLit(fuse), state.outlineColor);
		}
		poseStack.popPose();
		super.submit(state, poseStack, submitNodeCollector, camera);
	}

	private static float getSwellAmount(float fuse) {
		float amount = Mth.clamp(1.0F - fuse / 10.0F, 0.0F, 1.0F);
		return amount * amount * amount * amount * 0.3F;
	}

	private static boolean isLit(float fuse) {
		return fuse >= 0.0F && (int)(fuse / 5.0F) % 2 == 0;
	}

	@Override
	public TntRenderState createRenderState() {
		return new TntRenderState();
	}

	@Override
	public void extractRenderState(SulfurTNTPrimedEntity entity, TntRenderState state, float partialTicks) {
		super.extractRenderState(entity, state, partialTicks);
		state.fuseRemainingInTicks = entity.getFuse() - partialTicks + 1.0F;
		this.blockModelResolver.update(state.blockState, entity.getBlockState(), BLOCK_DISPLAY_CONTEXT);
	}
}
