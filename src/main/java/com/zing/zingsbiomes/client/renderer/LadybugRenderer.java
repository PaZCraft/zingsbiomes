package com.zing.zingsbiomes.client.renderer;

import net.minecraft.resources.Identifier;
import com.zing.zingsbiomes.client.renderer.BabyMobRenderer;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.animation.KeyframeAnimation;
import net.minecraft.client.animation.AnimationDefinition;

import com.zing.zingsbiomes.entity.LadybugEntity;
import com.zing.zingsbiomes.entity.MobVariantCatalog;
import com.zing.zingsbiomes.entity.MobVariantData;
import com.zing.zingsbiomes.client.model.animations.ladybugAnimation;
import com.zing.zingsbiomes.client.model.Modelladybug;

import java.util.Map;

import com.mojang.blaze3d.vertex.PoseStack;

public class LadybugRenderer extends BabyMobRenderer<LadybugEntity, MobVariantRenderState, Modelladybug> {
	public LadybugRenderer(EntityRendererProvider.Context context) {
		 super(context, new AnimatedModel(context.bakeLayer(Modelladybug.LAYER_LOCATION)), BabyModelGeometry.makeBaby(new AnimatedModel(context.bakeLayer(Modelladybug.LAYER_LOCATION))), 0.5f);
	}

	@Override
	public MobVariantRenderState createRenderState() {
		return new MobVariantRenderState();
	}

	@Override
	public void extractRenderState(LadybugEntity entity, MobVariantRenderState state, float partialTicks) {
		super.extractRenderState(entity, state, partialTicks);
		state.variantIndex = MobVariantData.get(entity);
	}

	@Override
	public Identifier getTextureLocation(MobVariantRenderState state) {
		return MobVariantCatalog.texture(LadybugEntity.class, state.variantIndex, state.isBaby);
	}

	@Override
	protected void scale(MobVariantRenderState state, PoseStack poseStack) {
		poseStack.scale(0.9f, 0.9f, 0.9f);
		poseStack.scale(state.ageScale, state.ageScale, state.ageScale);
	}

	private static final class AnimatedModel extends Modelladybug {
		private final KeyframeAnimation keyframeAnimation0;

		public AnimatedModel(ModelPart root) {
			super(root);
			this.keyframeAnimation0 = safeBake(ladybugAnimation.idle);
		}

		private KeyframeAnimation safeBake(AnimationDefinition source) {
			try {
				return source.bake(root);
			} catch (IllegalArgumentException e) {
				return new AnimationDefinition(0, false, Map.of()).bake(root);
			}
		}

		@Override
		public void setupAnim(LivingEntityRenderState state) {
			this.root().getAllParts().forEach(ModelPart::resetPose);
			this.keyframeAnimation0.applyWalk(state.walkAnimationPos, state.walkAnimationSpeed, 1f, 1f);
			super.setupAnim(state);
		}
	}
}