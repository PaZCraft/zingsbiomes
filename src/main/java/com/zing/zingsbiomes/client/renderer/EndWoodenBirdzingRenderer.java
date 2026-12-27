package com.zing.zingsbiomes.client.renderer;

import net.minecraft.resources.Identifier;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

import com.zing.zingsbiomes.entity.EndWoodenBirdzingEntity;
import com.zing.zingsbiomes.entity.MobVariantCatalog;
import com.zing.zingsbiomes.client.model.Modelwooden_birdzing_end;
import com.zing.zingsbiomes.client.model.Modelwooden_birdzing_baby;
import com.zing.zingsbiomes.init.ZingsBiomesModBlocks;

import com.mojang.blaze3d.vertex.PoseStack;

public class EndWoodenBirdzingRenderer extends WoodenBirdzingRenderer<EndWoodenBirdzingEntity, Modelwooden_birdzing_end> {
	public EndWoodenBirdzingRenderer(EntityRendererProvider.Context context) {
		super(context, new Modelwooden_birdzing_end(context.bakeLayer(Modelwooden_birdzing_end.LAYER_LOCATION)),
				new Modelwooden_birdzing_baby(context.bakeLayer(Modelwooden_birdzing_baby.LAYER_LOCATION)), ZingsBiomesModBlocks.CHORUS_SAPLING.get().defaultBlockState());
	}

	@Override
	public Identifier getTextureLocation(WoodenBirdzingRenderState state) {
		return MobVariantCatalog.texture(state.variantClass, state.variantIndex, state.isBaby);
	}

	@Override
	protected void scale(WoodenBirdzingRenderState state, PoseStack poseStack) {
		poseStack.scale(state.ageScale, state.ageScale, state.ageScale);
	}
}