package com.zing.zingsbiomes.client.renderer;

import net.minecraft.resources.Identifier;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

import com.zing.zingsbiomes.entity.CoyoteEntity;
import com.zing.zingsbiomes.client.model.Modelcoyote;

import com.mojang.blaze3d.vertex.PoseStack;

public class CoyoteRenderer extends BabyMobRenderer<CoyoteEntity, LivingEntityRenderState, Modelcoyote> {
	private final Identifier entityTexture = Identifier.parse("zings_biomes:textures/entities/coyote.png");

	public CoyoteRenderer(EntityRendererProvider.Context context) {
		 super(context, new Modelcoyote(context.bakeLayer(Modelcoyote.LAYER_LOCATION)), BabyModelGeometry.makeBaby(new Modelcoyote(context.bakeLayer(Modelcoyote.LAYER_LOCATION))), 0.5f);
	}

	@Override
	public LivingEntityRenderState createRenderState() {
		return new LivingEntityRenderState();
	}

	@Override
	public void extractRenderState(CoyoteEntity entity, LivingEntityRenderState state, float partialTicks) {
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