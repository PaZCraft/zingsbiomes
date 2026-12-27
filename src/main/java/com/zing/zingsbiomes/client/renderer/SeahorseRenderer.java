package com.zing.zingsbiomes.client.renderer;

import net.neoforged.neoforge.client.renderstate.RegisterRenderStateModifiersEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.api.distmarker.Dist;

import net.minecraft.util.context.ContextKey;
import net.minecraft.resources.Identifier;
import com.zing.zingsbiomes.client.renderer.BabyMobRenderer;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.animation.KeyframeAnimation;
import net.minecraft.client.animation.AnimationDefinition;

import com.zing.zingsbiomes.entity.SeahorseEntity;
import com.zing.zingsbiomes.entity.MobVariantCatalog;
import com.zing.zingsbiomes.entity.MobVariantData;
import com.zing.zingsbiomes.client.model.animations.seahorseAnimation;
import com.zing.zingsbiomes.client.model.Modelseahorse;

import java.util.Map;

import com.mojang.blaze3d.vertex.PoseStack;

public class SeahorseRenderer extends BabyMobRenderer<SeahorseEntity, MobVariantRenderState, Modelseahorse> {
	public SeahorseRenderer(EntityRendererProvider.Context context) {
		 super(context, new AnimatedModel(context.bakeLayer(Modelseahorse.LAYER_LOCATION)), BabyModelGeometry.makeBaby(new AnimatedModel(context.bakeLayer(Modelseahorse.LAYER_LOCATION))), 0.5f);
	}

	@Override
	public MobVariantRenderState createRenderState() {
		return new MobVariantRenderState();
	}

	@Override
	public void extractRenderState(SeahorseEntity entity, MobVariantRenderState state, float partialTicks) {
		super.extractRenderState(entity, state, partialTicks);
		state.variantIndex = MobVariantData.get(entity);
	}

	@Override
	public Identifier getTextureLocation(MobVariantRenderState state) {
		return MobVariantCatalog.texture(SeahorseEntity.class, state.variantIndex, state.isBaby);
	}

	@Override
	protected void scale(MobVariantRenderState state, PoseStack poseStack) {
		poseStack.scale(state.ageScale, state.ageScale, state.ageScale);
	}

	private static final class AnimatedModel extends Modelseahorse {
		private final KeyframeAnimation keyframeAnimation0;

		public AnimatedModel(ModelPart root) {
			super(root);
			this.keyframeAnimation0 = safeBake(seahorseAnimation.idle);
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
			SeahorseEntity entity = state.getRenderData(ENTITY_KEY);
			this.keyframeAnimation0.apply(entity.animationState0, state.ageInTicks, 1f);
			super.setupAnim(state);
		}
	}

	public static final ContextKey<SeahorseEntity> ENTITY_KEY = new ContextKey<>(Identifier.parse("zings_biomes:seahorse_entity"));

	@EventBusSubscriber(Dist.CLIENT)
	public static class EntityStateAdder {
		@SubscribeEvent
		private static void registerRenderStateModifiersEvent(RegisterRenderStateModifiersEvent event) {
			event.registerEntityModifier(SeahorseRenderer.class, (entity, state) -> state.setRenderData(ENTITY_KEY, entity));
		}
	}
}