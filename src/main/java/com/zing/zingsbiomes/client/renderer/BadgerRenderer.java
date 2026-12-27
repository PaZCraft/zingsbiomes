package com.zing.zingsbiomes.client.renderer;

import net.minecraft.resources.Identifier;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

import com.zing.zingsbiomes.entity.BadgerEntity;
import com.zing.zingsbiomes.client.model.Modelbadger;

import com.mojang.blaze3d.vertex.PoseStack;

public class BadgerRenderer extends BabyMobRenderer<BadgerEntity, LivingEntityRenderState, Modelbadger> {
	private final Identifier entityTexture = Identifier.parse("zings_biomes:textures/entities/badger.png");

	public BadgerRenderer(EntityRendererProvider.Context context) {
		 super(context, new Modelbadger(context.bakeLayer(Modelbadger.LAYER_LOCATION)), BabyModelGeometry.makeBaby(new Modelbadger(context.bakeLayer(Modelbadger.LAYER_LOCATION))), 0.5f);
	}

	@Override
	public LivingEntityRenderState createRenderState() {
		return new LivingEntityRenderState();
	}

	@Override
	public void extractRenderState(BadgerEntity entity, LivingEntityRenderState state, float partialTicks) {
		super.extractRenderState(entity, state, partialTicks);
	}

	@Override
	public Identifier getTextureLocation(LivingEntityRenderState state) {
		return entityTexture;
	}

	@Override
	protected void scale(LivingEntityRenderState state, PoseStack poseStack) {
		poseStack.scale(state.ageScale, state.ageScale, state.ageScale);
	}
}