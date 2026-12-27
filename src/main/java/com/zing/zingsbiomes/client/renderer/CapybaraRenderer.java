package com.zing.zingsbiomes.client.renderer;

import net.minecraft.resources.Identifier;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

import com.zing.zingsbiomes.entity.CapybaraEntity;
import com.zing.zingsbiomes.client.model.Modelcapybara;

import com.mojang.blaze3d.vertex.PoseStack;

public class CapybaraRenderer extends BabyMobRenderer<CapybaraEntity, LivingEntityRenderState, Modelcapybara> {
	private final Identifier entityTexture = Identifier.parse("zings_biomes:textures/entities/capybara.png");

	public CapybaraRenderer(EntityRendererProvider.Context context) {
		 super(context, new Modelcapybara(context.bakeLayer(Modelcapybara.LAYER_LOCATION)), BabyModelGeometry.makeBaby(new Modelcapybara(context.bakeLayer(Modelcapybara.LAYER_LOCATION))), 0.5f);
	}

	@Override
	public LivingEntityRenderState createRenderState() {
		return new LivingEntityRenderState();
	}

	@Override
	public void extractRenderState(CapybaraEntity entity, LivingEntityRenderState state, float partialTicks) {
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