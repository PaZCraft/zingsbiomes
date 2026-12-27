package com.zing.zingsbiomes.client.renderer;

import net.minecraft.resources.Identifier;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

import com.zing.zingsbiomes.entity.BlackBearEntity;
import com.zing.zingsbiomes.client.model.Modelblack_bear;

import com.mojang.blaze3d.vertex.PoseStack;

public class BlackBearRenderer extends BabyMobRenderer<BlackBearEntity, LivingEntityRenderState, Modelblack_bear> {
	private final Identifier entityTexture = Identifier.parse("zings_biomes:textures/entities/bear_black.png");

	public BlackBearRenderer(EntityRendererProvider.Context context) {
		 super(context, new Modelblack_bear(context.bakeLayer(Modelblack_bear.LAYER_LOCATION)), BabyModelGeometry.makeBaby(new Modelblack_bear(context.bakeLayer(Modelblack_bear.LAYER_LOCATION))), 0.5f);
	}

	@Override
	public LivingEntityRenderState createRenderState() {
		return new LivingEntityRenderState();
	}

	@Override
	public void extractRenderState(BlackBearEntity entity, LivingEntityRenderState state, float partialTicks) {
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