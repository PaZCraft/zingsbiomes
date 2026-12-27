package com.zing.zingsbiomes.client.renderer;

import net.minecraft.resources.Identifier;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.model.animal.cow.CowModel;

import com.zing.zingsbiomes.entity.InvertedShamrockCowEntity;

import com.mojang.blaze3d.vertex.PoseStack;

public class InvertedShamrockCowRenderer extends BabyMobRenderer<InvertedShamrockCowEntity, LivingEntityRenderState, CowModel> {
	private final Identifier entityTexture = Identifier.parse("zings_biomes:textures/entities/inverted_shamrock_cow.png");

	public InvertedShamrockCowRenderer(EntityRendererProvider.Context context) {
		 super(context, new CowModel(context.bakeLayer(ModelLayers.COW)), BabyModelGeometry.makeBaby(new CowModel(context.bakeLayer(ModelLayers.COW))), 0.5f);
	}

	@Override
	public LivingEntityRenderState createRenderState() {
		return new LivingEntityRenderState();
	}

	@Override
	public void extractRenderState(InvertedShamrockCowEntity entity, LivingEntityRenderState state, float partialTicks) {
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