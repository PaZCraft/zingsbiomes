package com.zing.zingsbiomes.client.renderer;

import net.minecraft.resources.Identifier;
import com.zing.zingsbiomes.client.renderer.BabyMobRenderer;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

import com.zing.zingsbiomes.entity.LemurEntity;
import com.zing.zingsbiomes.entity.MobVariantCatalog;
import com.zing.zingsbiomes.entity.MobVariantData;
import com.zing.zingsbiomes.client.model.Modellemur;

import com.mojang.blaze3d.vertex.PoseStack;

public class LemurRenderer extends BabyMobRenderer<LemurEntity, MobVariantRenderState, Modellemur> {
	public LemurRenderer(EntityRendererProvider.Context context) {
		 super(context, new Modellemur(context.bakeLayer(Modellemur.LAYER_LOCATION)), BabyModelGeometry.makeBaby(new Modellemur(context.bakeLayer(Modellemur.LAYER_LOCATION))), 0.5f);
	}

	@Override
	public MobVariantRenderState createRenderState() {
		return new MobVariantRenderState();
	}

	@Override
	public void extractRenderState(LemurEntity entity, MobVariantRenderState state, float partialTicks) {
		super.extractRenderState(entity, state, partialTicks);
		state.variantIndex = MobVariantData.get(entity);
	}

	@Override
	public Identifier getTextureLocation(MobVariantRenderState state) {
		return MobVariantCatalog.texture(LemurEntity.class, state.variantIndex, state.isBaby);
	}

	@Override
	protected void scale(MobVariantRenderState state, PoseStack poseStack) {
		poseStack.scale(state.ageScale, state.ageScale, state.ageScale);
	}
}