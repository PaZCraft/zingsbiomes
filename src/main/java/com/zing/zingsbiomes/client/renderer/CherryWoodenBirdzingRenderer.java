package com.zing.zingsbiomes.client.renderer;

import net.neoforged.neoforge.client.renderstate.RegisterRenderStateModifiersEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.api.distmarker.Dist;

import net.minecraft.util.context.ContextKey;
import net.minecraft.resources.Identifier;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.animation.KeyframeAnimation;
import net.minecraft.client.animation.AnimationDefinition;

import com.zing.zingsbiomes.entity.CherryWoodenBirdzingEntity;
import com.zing.zingsbiomes.entity.MobVariantCatalog;
import com.zing.zingsbiomes.client.model.animations.wooden_birdzing_entity_modelAnimation;
import com.zing.zingsbiomes.client.model.Modelwooden_birdzing_woodland;
import com.zing.zingsbiomes.client.model.Modelwooden_birdzing_baby;

import java.util.Map;

import com.mojang.blaze3d.vertex.PoseStack;

public class CherryWoodenBirdzingRenderer extends WoodenBirdzingRenderer<CherryWoodenBirdzingEntity, Modelwooden_birdzing_woodland> {
	public CherryWoodenBirdzingRenderer(EntityRendererProvider.Context context) {
		super(context, new AnimatedModel(context.bakeLayer(Modelwooden_birdzing_woodland.LAYER_LOCATION)),
				new Modelwooden_birdzing_baby(context.bakeLayer(Modelwooden_birdzing_baby.LAYER_LOCATION)), Blocks.CHERRY_SAPLING.defaultBlockState());
	}

	@Override
	public Identifier getTextureLocation(WoodenBirdzingRenderState state) {
		return MobVariantCatalog.texture(state.variantClass, state.variantIndex, state.isBaby);
	}

	@Override
	protected void scale(WoodenBirdzingRenderState state, PoseStack poseStack) {
		poseStack.scale(state.ageScale, state.ageScale, state.ageScale);
	}

	private static final class AnimatedModel extends Modelwooden_birdzing_woodland {
		private final KeyframeAnimation keyframeAnimation0;
		private final KeyframeAnimation keyframeAnimation1;

		public AnimatedModel(ModelPart root) {
			super(root);
			this.keyframeAnimation0 = safeBake(wooden_birdzing_entity_modelAnimation.idle);
			this.keyframeAnimation1 = safeBake(wooden_birdzing_entity_modelAnimation.walk);
		}

		private KeyframeAnimation safeBake(AnimationDefinition source) {
			try {
				return source.bake(root);
			} catch (IllegalArgumentException e) {
				return new AnimationDefinition(0, false, Map.of()).bake(root);
			}
		}

		@Override
		public void setupAnim(WoodenBirdzingRenderState state) {
			this.root().getAllParts().forEach(ModelPart::resetPose);
			CherryWoodenBirdzingEntity entity = state.getRenderData(ENTITY_KEY);
			this.keyframeAnimation0.apply(entity.animationState0, state.ageInTicks, 1f);
			this.keyframeAnimation1.applyWalk(state.walkAnimationPos, state.walkAnimationSpeed, 1f, 1f);
			super.setupAnim(state);
		}
	}

	public static final ContextKey<CherryWoodenBirdzingEntity> ENTITY_KEY = new ContextKey<>(Identifier.parse("zings_biomes:berry_wooden_birdzing_entity"));

	@EventBusSubscriber(Dist.CLIENT)
	public static class EntityStateAdder {
		@SubscribeEvent
		private static void registerRenderStateModifiersEvent(RegisterRenderStateModifiersEvent event) {
			event.registerEntityModifier(CherryWoodenBirdzingRenderer.class, (entity, state) -> state.setRenderData(ENTITY_KEY, entity));
		}
	}
}