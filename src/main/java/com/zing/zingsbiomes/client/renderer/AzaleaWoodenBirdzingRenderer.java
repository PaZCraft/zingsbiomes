package com.zing.zingsbiomes.client.renderer;

import net.minecraft.resources.Identifier;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.world.level.block.Blocks;

import com.zing.zingsbiomes.entity.AzaleaWoodenBirdzingEntity;
import com.zing.zingsbiomes.entity.MobVariantCatalog;
import com.zing.zingsbiomes.client.model.Modelwooden_birdzing_azalea;
import com.zing.zingsbiomes.client.model.Modelwooden_birdzing_baby;

import com.mojang.blaze3d.vertex.PoseStack;

public class AzaleaWoodenBirdzingRenderer extends WoodenBirdzingRenderer<AzaleaWoodenBirdzingEntity, Modelwooden_birdzing_azalea> {
	public AzaleaWoodenBirdzingRenderer(EntityRendererProvider.Context context) {
		super(context, new Modelwooden_birdzing_azalea(context.bakeLayer(Modelwooden_birdzing_azalea.LAYER_LOCATION)),
				new Modelwooden_birdzing_baby(context.bakeLayer(Modelwooden_birdzing_baby.LAYER_LOCATION)), Blocks.FLOWERING_AZALEA.defaultBlockState());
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