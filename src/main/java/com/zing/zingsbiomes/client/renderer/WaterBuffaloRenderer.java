package com.zing.zingsbiomes.client.renderer;

import net.minecraft.resources.Identifier;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

import com.zing.zingsbiomes.entity.WaterBuffaloEntity;
import com.zing.zingsbiomes.entity.MobVariantCatalog;
import com.zing.zingsbiomes.entity.MobVariantData;
import com.zing.zingsbiomes.client.model.Modelwater_buffalo;

public class WaterBuffaloRenderer extends MobRenderer<WaterBuffaloEntity, MobVariantRenderState, Modelwater_buffalo> {
	public WaterBuffaloRenderer(EntityRendererProvider.Context context) {
		super(context, new Modelwater_buffalo(context.bakeLayer(Modelwater_buffalo.LAYER_LOCATION)), 0.5f);
	}

	@Override
	public MobVariantRenderState createRenderState() {
		return new MobVariantRenderState();
	}

	@Override
	public void extractRenderState(WaterBuffaloEntity entity, MobVariantRenderState state, float partialTicks) {
		super.extractRenderState(entity, state, partialTicks);
		state.variantIndex = MobVariantData.get(entity);
	}

	@Override
	public Identifier getTextureLocation(MobVariantRenderState state) {
		return MobVariantCatalog.texture(WaterBuffaloEntity.class, state.variantIndex, state.isBaby);
	}
}