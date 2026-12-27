package com.zing.zingsbiomes.client.renderer;

import net.minecraft.resources.Identifier;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

import com.zing.zingsbiomes.entity.ElkEntity;
import com.zing.zingsbiomes.client.model.Modelelk;

import com.mojang.blaze3d.vertex.PoseStack;

public class ElkRenderer extends BabyMobRenderer<ElkEntity, LivingEntityRenderState, Modelelk> {
	private final Identifier entityTexture = Identifier.parse("zings_biomes:textures/entities/elk.png");

	public ElkRenderer(EntityRendererProvider.Context context) {
		 super(context, new Modelelk(context.bakeLayer(Modelelk.LAYER_LOCATION)), BabyModelGeometry.makeBaby(new Modelelk(context.bakeLayer(Modelelk.LAYER_LOCATION))), 0.5f);
	}

	@Override
	public LivingEntityRenderState createRenderState() {
		return new LivingEntityRenderState();
	}

	@Override
	public void extractRenderState(ElkEntity entity, LivingEntityRenderState state, float partialTicks) {
		super.extractRenderState(entity, state, partialTicks);
	}

	@Override
	public Identifier getTextureLocation(LivingEntityRenderState state) {
		return entityTexture;
	}

	@Override
	protected void scale(LivingEntityRenderState state, PoseStack poseStack) {
		poseStack.scale(1.35f, 1.35f, 1.35f);
		poseStack.scale(state.ageScale, state.ageScale, state.ageScale);
	}
}